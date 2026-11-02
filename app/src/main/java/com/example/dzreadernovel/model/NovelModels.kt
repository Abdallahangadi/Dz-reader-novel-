package com.example.dzreadernovel.model

enum class LibraryCategory(val displayNameEn: String, val displayNameAr: String) {
    ALL("All", "الكل"),
    READING("Reading", "أقرأ حالياً"),
    COMPLETED("Completed", "مكتملة"),
    PLAN_TO_READ("Plan to Read", "قائمة الانتظار"),
    FAVORITES("Favorites", "المفضلة"),
    DOWNLOADED("Downloaded", "المحملة")
}

enum class NovelStatus(val labelEn: String, val labelAr: String) {
    ONGOING("Ongoing", "مستمرة"),
    COMPLETED("Completed", "مكتملة")
}

enum class ReaderTheme(val titleEn: String, val titleAr: String) {
    AMOLED_BLACK("AMOLED Black", "أسود داكن"),
    DARK_SLATE("Dark Slate", "رمادي ليلي"),
    SEPIA("Eye-Care Sepia", "بني مريح للعين"),
    PAPER("Warm Paper", "ورقي دافئ"),
    LIGHT("Classic Light", "أبيض ناصع")
}

enum class ReadingMode(val labelEn: String, val labelAr: String) {
    CONTINUOUS("Web Scroll", "تمرير مستمر"),
    PAGED("Paged View", "صفحات كتاب")
}

enum class TranslationMode(val labelEn: String, val labelAr: String) {
    TRANSLATED("Arabic (Offline)", "مترجم (بدون نت)"),
    BILINGUAL("Bilingual Parallel", "عرض ثنائي متوازي"),
    ORIGINAL("English Original", "النص الأصلي")
}

data class Novel(
    val id: String,
    val title: String,
    val titleAr: String,
    val author: String,
    val artist: String = "Various",
    val description: String,
    val descriptionAr: String,
    val genres: List<String>,
    val status: NovelStatus,
    val rating: Float,
    val sourceName: String = "DZ WebNovel Hub",
    val inLibrary: Boolean = false,
    val category: LibraryCategory = LibraryCategory.READING,
    val totalChapters: Int = 0,
    val unreadChapters: Int = 0,
    val lastReadChapterId: String? = null,
    val lastReadChapterTitle: String? = null,
    val lastReadProgress: Float = 0f,
    val lastReadTimestamp: Long? = null,
    val coverAccentHex: Long = 0xFF6C5CE7
)

data class Chapter(
    val id: String,
    val novelId: String,
    val chapterNumber: Int,
    val title: String,
    val titleAr: String,
    val releaseDate: String,
    val wordCount: Int,
    val isRead: Boolean = false,
    val isDownloaded: Boolean = false,
    val downloadProgress: Float = 0f,
    val lastScrollPosition: Float = 0f,
    val paragraphsEn: List<String> = emptyList(),
    val paragraphsAr: List<String> = emptyList()
)

data class ReaderPreferences(
    val fontSizeSp: Float = 17f,
    val lineHeightMultiplier: Float = 1.6f,
    val paragraphSpacingDp: Int = 14,
    val theme: ReaderTheme = ReaderTheme.DARK_SLATE,
    val readingMode: ReadingMode = ReadingMode.CONTINUOUS,
    val translationMode: TranslationMode = TranslationMode.TRANSLATED,
    val autoScrollSpeed: Float = 0f, // 0 = off, 1f to 5f
    val ttsSpeed: Float = 1.0f
)

data class Bookmark(
    val id: String,
    val novelId: String,
    val chapterId: String,
    val chapterTitle: String,
    val paragraphIndex: Int,
    val snippet: String,
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class DictionaryEntry(
    val word: String,
    val arabic: String,
    val partOfSpeech: String,
    val definition: String,
    val example: String
)
