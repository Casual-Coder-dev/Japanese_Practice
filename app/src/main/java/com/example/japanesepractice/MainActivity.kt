package com.example.japanesepractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.japanesepractice.ui.theme.JapannesePracticeTheme

// Navigation States
enum class AppScreen { MENU, HIRAGANA, KATAKANA, KANJI }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JapannesePracticeTheme {
                // This state controls which screen is visible
                var currentScreen by remember { mutableStateOf(AppScreen.MENU) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (currentScreen) {
                        AppScreen.MENU -> MainMenu(onSelection = { currentScreen = it })
                        AppScreen.HIRAGANA -> StudySession(hiraganaList) { currentScreen = AppScreen.MENU }
                        AppScreen.KATAKANA -> StudySession(katakanaList) { currentScreen = AppScreen.MENU }
                        AppScreen.KANJI -> StudySession(hiraganaList) { currentScreen = AppScreen.MENU } // Placeholder using hiragana for now
                    }
                }
            }
        }
    }
}

// --- SCREENS ---

@Composable
fun MainMenu(onSelection: (AppScreen) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Japanese Practice",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        MenuButton("Practice Hiragana", Color(0xFFFF005C)) { onSelection(AppScreen.HIRAGANA) }
        MenuButton("Practice Katakana", Color(0xFF00FFD0)) { onSelection(AppScreen.KATAKANA) }
        MenuButton("Practice Kanji", Color(0xFFFFBD00)) { onSelection(AppScreen.KANJI) }
    }
}

@Composable
fun StudySession(dataList: List<HiraganaCard>, onBack: () -> Unit) {
    // reshuffle only when the list changes (i.e. switching modes)
    val shuffledDeck = remember(dataList) { dataList.shuffled() }
    var currentIndex by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Back Button Logic
        Button(
            onClick = onBack,
            modifier = Modifier.padding(16.dp)
            .align(Alignment.End),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text("Menu")
        }

        // The Flashcard Area
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            val currentCard = shuffledDeck[currentIndex]
            // Key ensures the card resets its flip state when the character changes
            key(currentCard.character) {
                SimpleFlashcard(
                    hiragana = currentCard.character,
                    romaji = currentCard.romaji
                )
            }
        }

        // Next Button
        Button(
            onClick = { currentIndex = (currentIndex + 1) % shuffledDeck.size },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 60.dp)
                .height(56.dp)
                .width(200.dp)
        ) {
            Text("Next Character", fontSize = 18.sp)
        }
    }
}

@Composable
fun MenuButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(0.7f)
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(text, fontSize = 18.sp, color = Color.White)
    }
}

// --- DATA ---

data class HiraganaCard(val character: String, val romaji: String)

val hiraganaList = listOf(
    HiraganaCard("あ", "a"), HiraganaCard("い", "i"), HiraganaCard("う", "u"), HiraganaCard("え", "e"), HiraganaCard("お", "o"),
    HiraganaCard("か", "ka"), HiraganaCard("き", "ki"), HiraganaCard("く", "ku"), HiraganaCard("け", "ke"), HiraganaCard("こ", "ko"),
    HiraganaCard("さ", "sa"), HiraganaCard("し", "shi"), HiraganaCard("す", "su"), HiraganaCard("せ", "se"), HiraganaCard("そ", "so"),
    HiraganaCard("た", "ta"), HiraganaCard("ち", "chi"), HiraganaCard("つ", "tsu"), HiraganaCard("て", "te"), HiraganaCard("と", "to"),
    HiraganaCard("な", "na"), HiraganaCard("に", "ni"), HiraganaCard("ぬ", "nu"), HiraganaCard("ね", "ne"), HiraganaCard("の", "no"),
    HiraganaCard("は", "ha"), HiraganaCard("ひ", "hi"), HiraganaCard("ふ", "fu"), HiraganaCard("へ", "he"), HiraganaCard("ほ", "ho"),
    HiraganaCard("ま", "ma"), HiraganaCard("み", "mi"), HiraganaCard("む", "mu"), HiraganaCard("め", "me"), HiraganaCard("も", "mo"),
    HiraganaCard("や", "ya"), HiraganaCard("ゆ", "yu"), HiraganaCard("よ", "yo"),
    HiraganaCard("ら", "ra"), HiraganaCard("り", "ri"), HiraganaCard("る", "ru"), HiraganaCard("れ", "re"), HiraganaCard("ろ", "ro"),
    HiraganaCard("わ", "wa"), HiraganaCard("を", "wo"), HiraganaCard("ん", "n")
)

val katakanaList = listOf(
    HiraganaCard("ア", "a"), HiraganaCard("イ", "i"), HiraganaCard("ウ", "u"), HiraganaCard("エ", "e"), HiraganaCard("オ", "o"),
    HiraganaCard("カ", "ka"), HiraganaCard("キ", "ki"), HiraganaCard("ク", "ku"), HiraganaCard("ケ", "ke"), HiraganaCard("コ", "ko"),
    HiraganaCard("サ", "sa"), HiraganaCard("シ", "shi"), HiraganaCard("ス", "su"), HiraganaCard("セ", "se"), HiraganaCard("ソ", "so"),
    HiraganaCard("タ", "ta"), HiraganaCard("チ", "chi"), HiraganaCard("ツ", "tsu"), HiraganaCard("テ", "te"), HiraganaCard("ト", "to"),
    HiraganaCard("ナ", "na"), HiraganaCard("ニ", "ni"), HiraganaCard("ヌ", "nu"), HiraganaCard("ネ", "ne"), HiraganaCard("ノ", "no"),
    HiraganaCard("ハ", "ha"), HiraganaCard("ヒ", "hi"), HiraganaCard("フ", "fu"), HiraganaCard("ヘ", "he"), HiraganaCard("ホ", "ho"),
    HiraganaCard("マ", "ma"), HiraganaCard("ミ", "mi"), HiraganaCard("ム", "mu"), HiraganaCard("メ", "me"), HiraganaCard("モ", "mo"),
    HiraganaCard("ヤ", "ya"), HiraganaCard("ユ", "yu"), HiraganaCard("ヨ", "yo"),
    HiraganaCard("ラ", "ra"), HiraganaCard("リ", "ri"), HiraganaCard("ル", "ru"), HiraganaCard("レ", "re"), HiraganaCard("ロ", "ro"),
    HiraganaCard("ワ", "wa"), HiraganaCard("ヲ", "wo"), HiraganaCard("ン", "n")
)