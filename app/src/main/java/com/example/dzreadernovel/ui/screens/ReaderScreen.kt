package com.example.dzreadernovel.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dzreadernovel.model.*
import com.example.dzreadernovel.ui.components.DictionaryDialog
import com.example.dzreadernovel.ui.components.ReaderSettingsSheet
import com.example.dzreadernovel.ui.theme.*
import com.example.dzreadernovel.viewmodel.NovelViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    novelId: String,
    chapterId: String,
    viewModel: NovelViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val readerState by viewModel.readerState.collectAsState()
    val preferences by viewModel.readerPrefs.collectAsState()

    var showSettingsSheet by remember { mutableStateOf(false) }
    var bookmarkSnackbarText by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    val novel = readerState.currentNovel
    val chapter = readerState.currentChapter

    // Theme color resolution
    val (bgColor, textColor) = when (preferences.theme) {
        ReaderTheme.AMOLED_BLACK -> ReaderBgAmoled to ReaderTextAmoled
        ReaderTheme.DARK_SLATE -> ReaderBgDarkSlate to ReaderTextDarkSlate
        ReaderTheme.SEPIA -> ReaderBgSepia to ReaderTextSepia
        ReaderTheme.PAPER -> ReaderBgPaper to ReaderTextPaper
        ReaderTheme.LIGHT -> ReaderBgLight to ReaderTextLight
    }

    // Auto-scroll effect
    LaunchedEffect(preferences.autoScrollSpeed) {
        if (preferences.autoScrollSpeed > 0f) {
            while (true) {
                delay((1200L / preferences.autoScrollSpeed).toLong())
                listState.dispatchRawDelta(18f)
            }
        }
    }

    // Track scroll progress
    val totalItems = (chapter?.paragraphsAr?.size ?: 1).coerceAtLeast(1)
    val progress = remember(listState.firstVisibleItemIndex, totalItems) {
        (listState.firstVisibleItemIndex.toFloat() / totalItems.toFloat()).coerceIn(0f, 1f)
    }

    LaunchedEffect(progress) {
        viewModel.updateReadingProgress(progress)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        if (chapter != null) {
            val count = maxOf(chapter.paragraphsAr.size, chapter.paragraphsEn.size)

            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 80.dp,
                    bottom = 120.dp
                ),
                verticalArrangement = Arrangement.spacedBy(preferences.paragraphSpacingDp.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        viewModel.toggleReaderControls()
                    }
                    .testTag("reader_content_list")
            ) {
                // Chapter Header
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = novel?.title ?: "",
                            fontSize = (preferences.fontSizeSp - 2).sp,
                            color = textColor.copy(alpha = 0.65f),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (preferences.translationMode == TranslationMode.ORIGINAL) chapter.title else chapter.titleAr,
                            fontSize = (preferences.fontSizeSp + 6).sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(
                            modifier = Modifier.width(60.dp),
                            thickness = 2.dp,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        )
                    }
                }

                // Chapter Paragraphs
                itemsIndexed((0 until count).toList()) { index, _ ->
                    val enPara = chapter.paragraphsEn.getOrNull(index) ?: ""
                    val arPara = chapter.paragraphsAr.getOrNull(index) ?: ""
                    val isTtsActive = readerState.isTtsPlaying && readerState.currentParagraphIndex == index

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (isTtsActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                                else Color.Transparent
                            )
                            .padding(if (isTtsActive) 8.dp else 0.dp)
                    ) {
                        when (preferences.translationMode) {
                            TranslationMode.TRANSLATED -> {
                                Text(
                                    text = arPara.ifEmpty { enPara },
                                    fontSize = preferences.fontSizeSp.sp,
                                    lineHeight = (preferences.fontSizeSp * preferences.lineHeightMultiplier).sp,
                                    color = textColor,
                                    textAlign = TextAlign.Right,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            TranslationMode.ORIGINAL -> {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = enPara.ifEmpty { arPara },
                                        fontSize = preferences.fontSizeSp.sp,
                                        lineHeight = (preferences.fontSizeSp * preferences.lineHeightMultiplier).sp,
                                        color = textColor,
                                        textAlign = TextAlign.Left,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    // Quick word lookup button for this paragraph
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        TextButton(
                                            onClick = {
                                                val firstInterestingWord = enPara.split(" ")
                                                    .firstOrNull { it.length > 4 } ?: "beyonder"
                                                viewModel.lookupWord(firstInterestingWord)
                                            },
                                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Translate,
                                                contentDescription = null,
                                                modifier = Modifier.size(12.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Look up word", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                                        }
                                    }
                                }
                            }
                            TranslationMode.BILINGUAL -> {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Original English
                                    Text(
                                        text = enPara,
                                        fontSize = (preferences.fontSizeSp - 1).sp,
                                        lineHeight = ((preferences.fontSizeSp - 1) * preferences.lineHeightMultiplier).sp,
                                        color = textColor.copy(alpha = 0.85f),
                                        textAlign = TextAlign.Left
                                    )
                                    // Translated Arabic box
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (preferences.theme == ReaderTheme.AMOLED_BLACK) Color(0xFF161520) else textColor.copy(alpha = 0.08f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = arPara,
                                            fontSize = preferences.fontSizeSp.sp,
                                            lineHeight = (preferences.fontSizeSp * preferences.lineHeightMultiplier).sp,
                                            color = textColor,
                                            textAlign = TextAlign.Right,
                                            modifier = Modifier.padding(8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // End of Chapter Footer
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "End of Chapter (نهاية الفصل)",
                            fontSize = 12.sp,
                            color = textColor.copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { viewModel.nextChapter() },
                            modifier = Modifier.testTag("next_chapter_bottom_btn")
                        ) {
                            Icon(imageVector = Icons.Default.SkipNext, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Next Chapter (الفصل التالي)")
                        }
                    }
                }
            }
        }

        // Top Overlay Bar (Animated)
        AnimatedVisibility(
            visible = readerState.showControls,
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("reader_back_button")) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = chapter?.title ?: "Reading",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Text(
                            text = "${((progress * 100).toInt())}% Read",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // TTS Toggle Button
                    IconButton(
                        onClick = { viewModel.toggleTts() },
                        modifier = Modifier.testTag("tts_toggle_btn")
                    ) {
                        Icon(
                            imageVector = if (readerState.isTtsPlaying) Icons.Default.PauseCircle else Icons.Default.VolumeUp,
                            contentDescription = "Text to Speech",
                            tint = if (readerState.isTtsPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Translation Quick Switcher
                    IconButton(
                        onClick = {
                            val nextMode = when (preferences.translationMode) {
                                TranslationMode.TRANSLATED -> TranslationMode.BILINGUAL
                                TranslationMode.BILINGUAL -> TranslationMode.ORIGINAL
                                TranslationMode.ORIGINAL -> TranslationMode.TRANSLATED
                            }
                            viewModel.setTranslationMode(nextMode)
                        },
                        modifier = Modifier.testTag("toggle_trans_mode_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = "Translation Mode",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }

                    // Settings Button
                    IconButton(
                        onClick = { showSettingsSheet = true },
                        modifier = Modifier.testTag("reader_settings_button")
                    ) {
                        Icon(imageVector = Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            }
        }

        // Bottom Overlay Bar (Animated)
        AnimatedVisibility(
            visible = readerState.showControls,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    // Slider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "0%",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Slider(
                            value = progress,
                            onValueChange = {},
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 8.dp)
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Action Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledTonalButton(
                            onClick = { viewModel.previousChapter() },
                            modifier = Modifier.testTag("reader_prev_ch_btn"),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Icon(imageVector = Icons.Default.SkipPrevious, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Prev", fontSize = 12.sp)
                        }

                        IconButton(
                            onClick = {
                                val currentSnippet = chapter?.paragraphsAr?.getOrNull(listState.firstVisibleItemIndex)
                                    ?: chapter?.paragraphsEn?.getOrNull(listState.firstVisibleItemIndex) ?: ""
                                viewModel.addBookmarkCurrent(
                                    paragraphIndex = listState.firstVisibleItemIndex,
                                    snippet = currentSnippet.take(80) + "..."
                                )
                                bookmarkSnackbarText = "Bookmark saved (تم حفظ الإشارة)!"
                            },
                            modifier = Modifier.testTag("bookmark_reader_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.BookmarkAdd,
                                contentDescription = "Add Bookmark",
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }

                        FilledTonalButton(
                            onClick = { viewModel.nextChapter() },
                            modifier = Modifier.testTag("reader_next_ch_btn"),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("Next", fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(imageVector = Icons.Default.SkipNext, contentDescription = null)
                        }
                    }
                }
            }
        }

        // Bookmark saved notification pill
        if (bookmarkSnackbarText != null) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            ) {
                Text(
                    text = bookmarkSnackbarText ?: "",
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            LaunchedEffect(bookmarkSnackbarText) {
                delay(1800)
                bookmarkSnackbarText = null
            }
        }

        // Dictionary Popup Dialog
        if (readerState.isDictionaryOpen) {
            DictionaryDialog(
                word = readerState.selectedLookupWord,
                entry = readerState.dictionaryEntry,
                onDismiss = { viewModel.dismissDictionary() }
            )
        }

        // Reader Settings BottomSheet
        if (showSettingsSheet) {
            ReaderSettingsSheet(
                preferences = preferences,
                onFontSizeDelta = { viewModel.updateFontSize(it) },
                onLineHeightChange = { viewModel.updateLineHeight(it) },
                onThemeSelect = { viewModel.setReaderTheme(it) },
                onReadingModeSelect = { viewModel.setReadingMode(it) },
                onTranslationModeSelect = { viewModel.setTranslationMode(it) },
                onAutoScrollToggle = { viewModel.toggleAutoScroll() },
                onAutoScrollSpeedChange = { viewModel.setAutoScrollSpeed(it) },
                onDismiss = { showSettingsSheet = false }
            )
        }
    }
}
