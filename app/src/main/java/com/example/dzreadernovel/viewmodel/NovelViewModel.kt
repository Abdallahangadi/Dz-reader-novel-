package com.example.dzreadernovel.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dzreadernovel.data.NovelRepository
import com.example.dzreadernovel.data.translation.OfflineTranslator
import com.example.dzreadernovel.model.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ReaderUiState(
    val currentNovel: Novel? = null,
    val currentChapter: Chapter? = null,
    val currentParagraphIndex: Int = 0,
    val isTtsPlaying: Boolean = false,
    val showControls: Boolean = true,
    val dictionaryEntry: DictionaryEntry? = null,
    val isDictionaryOpen: Boolean = false,
    val selectedLookupWord: String = ""
)

class NovelViewModel(
    private val repository: NovelRepository = NovelRepository()
) : ViewModel() {

    val novels = repository.novels
    val chapters = repository.chapters
    val bookmarks = repository.bookmarks

    // Filter states
    val libraryCategory = MutableStateFlow(LibraryCategory.ALL)
    val librarySearchQuery = MutableStateFlow("")
    val exploreSearchQuery = MutableStateFlow("")
    val selectedGenre = MutableStateFlow<String?>("All")

    // Reader Preferences
    private val _readerPrefs = MutableStateFlow(ReaderPreferences())
    val readerPrefs: StateFlow<ReaderPreferences> = _readerPrefs.asStateFlow()

    // Reader UI State
    private val _readerState = MutableStateFlow(ReaderUiState())
    val readerState: StateFlow<ReaderUiState> = _readerState.asStateFlow()

    // Active screen navigation state
    val selectedNovelId = MutableStateFlow<String?>("lotm")

    // TTS coroutine job
    private var ttsJob: Job? = null

    // Filtered library novels
    val filteredLibraryNovels: StateFlow<List<Novel>> = combine(
        novels,
        libraryCategory,
        librarySearchQuery
    ) { allNovels, category, query ->
        allNovels.filter { novel ->
            novel.inLibrary &&
                    (category == LibraryCategory.ALL || novel.category == category) &&
                    (query.isBlank() || novel.title.contains(query, ignoreCase = true) || novel.titleAr.contains(query))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Filtered explore novels
    val filteredExploreNovels: StateFlow<List<Novel>> = combine(
        novels,
        selectedGenre,
        exploreSearchQuery
    ) { allNovels, genre, query ->
        allNovels.filter { novel ->
            (genre == null || genre == "All" || novel.genres.contains(genre)) &&
                    (query.isBlank() || novel.title.contains(query, ignoreCase = true) ||
                            novel.titleAr.contains(query) || novel.author.contains(query, ignoreCase = true))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectNovel(novelId: String) {
        selectedNovelId.value = novelId
    }

    fun openChapter(novelId: String, chapterId: String) {
        stopTts()
        val novel = repository.getNovel(novelId)
        val chapter = repository.getChapter(novelId, chapterId)
        _readerState.update {
            it.copy(
                currentNovel = novel,
                currentChapter = chapter,
                currentParagraphIndex = 0,
                isTtsPlaying = false,
                showControls = true,
                isDictionaryOpen = false
            )
        }
    }

    fun toggleReaderControls() {
        _readerState.update { it.copy(showControls = !it.showControls) }
    }

    fun updateFontSize(delta: Float) {
        _readerPrefs.update {
            val newSize = (it.fontSizeSp + delta).coerceIn(12f, 32f)
            it.copy(fontSizeSp = newSize)
        }
    }

    fun updateLineHeight(multiplier: Float) {
        _readerPrefs.update { it.copy(lineHeightMultiplier = multiplier.coerceIn(1.2f, 2.4f)) }
    }

    fun setReaderTheme(theme: ReaderTheme) {
        _readerPrefs.update { it.copy(theme = theme) }
    }

    fun setReadingMode(mode: ReadingMode) {
        _readerPrefs.update { it.copy(readingMode = mode) }
    }

    fun setTranslationMode(mode: TranslationMode) {
        _readerPrefs.update { it.copy(translationMode = mode) }
    }

    fun toggleAutoScroll() {
        _readerPrefs.update {
            val nextSpeed = if (it.autoScrollSpeed == 0f) 2.0f else 0f
            it.copy(autoScrollSpeed = nextSpeed)
        }
    }

    fun setAutoScrollSpeed(speed: Float) {
        _readerPrefs.update { it.copy(autoScrollSpeed = speed) }
    }

    fun updateReadingProgress(progress: Float) {
        val novel = _readerState.value.currentNovel ?: return
        val chapter = _readerState.value.currentChapter ?: return
        repository.updateReadingProgress(novel.id, chapter.id, progress)
    }

    fun nextChapter() {
        val novel = _readerState.value.currentNovel ?: return
        val currentChapter = _readerState.value.currentChapter ?: return
        val chapterList = repository.getChapters(novel.id)
        val currentIndex = chapterList.indexOfFirst { it.id == currentChapter.id }
        if (currentIndex != -1 && currentIndex < chapterList.size - 1) {
            val nextCh = chapterList[currentIndex + 1]
            openChapter(novel.id, nextCh.id)
        }
    }

    fun previousChapter() {
        val novel = _readerState.value.currentNovel ?: return
        val currentChapter = _readerState.value.currentChapter ?: return
        val chapterList = repository.getChapters(novel.id)
        val currentIndex = chapterList.indexOfFirst { it.id == currentChapter.id }
        if (currentIndex > 0) {
            val prevCh = chapterList[currentIndex - 1]
            openChapter(novel.id, prevCh.id)
        }
    }

    fun lookupWord(word: String) {
        val entry = OfflineTranslator.lookup(word)
        _readerState.update {
            it.copy(
                selectedLookupWord = word,
                dictionaryEntry = entry,
                isDictionaryOpen = true
            )
        }
    }

    fun dismissDictionary() {
        _readerState.update { it.copy(isDictionaryOpen = false) }
    }

    fun toggleTts() {
        val isPlaying = _readerState.value.isTtsPlaying
        if (isPlaying) {
            stopTts()
        } else {
            startTts()
        }
    }

    private fun startTts() {
        ttsJob?.cancel()
        _readerState.update { it.copy(isTtsPlaying = true) }
        ttsJob = viewModelScope.launch {
            val chapter = _readerState.value.currentChapter ?: return@launch
            val totalParas = chapter.paragraphsAr.size.coerceAtLeast(chapter.paragraphsEn.size)
            var currentIdx = _readerState.value.currentParagraphIndex

            while (currentIdx < totalParas && _readerState.value.isTtsPlaying) {
                _readerState.update { it.copy(currentParagraphIndex = currentIdx) }
                // Simulate spoken duration based on word count & speed
                val para = if (_readerPrefs.value.translationMode == TranslationMode.ORIGINAL) {
                    chapter.paragraphsEn.getOrNull(currentIdx) ?: ""
                } else {
                    chapter.paragraphsAr.getOrNull(currentIdx) ?: ""
                }
                val wordCount = para.split(" ").size.coerceAtLeast(5)
                val durationMs = ((wordCount * 300L) / _readerPrefs.value.ttsSpeed).toLong().coerceIn(1200L, 8000L)
                delay(durationMs)
                currentIdx++
            }
            _readerState.update { it.copy(isTtsPlaying = false, currentParagraphIndex = 0) }
        }
    }

    fun stopTts() {
        ttsJob?.cancel()
        ttsJob = null
        _readerState.update { it.copy(isTtsPlaying = false) }
    }

    fun addBookmarkCurrent(paragraphIndex: Int, snippet: String, note: String = "") {
        val novel = _readerState.value.currentNovel ?: return
        val chapter = _readerState.value.currentChapter ?: return
        repository.addBookmark(novel.id, chapter.id, chapter.title, paragraphIndex, snippet, note)
    }

    fun removeBookmark(id: String) {
        repository.removeBookmark(id)
    }

    fun toggleLibrary(novelId: String, category: LibraryCategory = LibraryCategory.READING) {
        repository.toggleLibrary(novelId, category)
    }

    fun updateNovelCategory(novelId: String, category: LibraryCategory) {
        repository.updateNovelCategory(novelId, category)
    }

    fun toggleDownloadChapter(novelId: String, chapterId: String) {
        repository.toggleDownloadChapter(novelId, chapterId)
    }

    fun downloadAll(novelId: String) {
        repository.downloadAllChapters(novelId)
    }

    fun clearAllDownloads() {
        repository.clearAllDownloads()
    }

    fun getStorageMb(): Float = repository.getEstimatedStorageMb()
    fun getDownloadedCount(): Int = repository.getDownloadedChaptersCount()
}
