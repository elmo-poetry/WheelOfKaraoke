package com.example.wheelofkaraoke

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wheelofkaraoke.ui.theme.WheelOfKaraokeTheme
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WheelOfKaraokeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    VerticalSpinner(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable fun VerticalSpinner(modifier: Modifier = Modifier) {
    val items = listOf(
        "Bohemian Rhapsody - Queen",
        "Don't Stop Believin' - Journey",
        "Mr. Brightside - The Killers",
        "Thunderstruck - AC/DC",
        "Seven Nation Army - The White Stripes",
        "I Love Rock 'n' Roll - Joan Jett & the Blackhearts",
        "Born To Run - Bruce Springsteen",
        "Welcome To The Jungle - Guns N' Roses",
        "Wonderwall - Oasis",
        "Livin' on a Prayer - Bon Jovi",
        "Sweet Child o' Mine - Guns N' Roses",
        "Hotel California - The Eagles",
        "Zombie - The Cranberries",
        "Stairway to Heaven - Led Zeppelin",
        "Summer of '69 - Bryan Adams",
        "You Shook Me All Night Long - AC/DC",
        "Smells Like Teen Spirit - Nirvana",
        "Creep - Radiohead",
        "Come on Eileen - Dexys Midnight Runners",
        "I Bet You Look Good On The Dance Floor - Arctic Monkeys",
        "Baba O'Riley - The Who",
        "Killing In The Name - Rage Against The Machine",
        "Rock And Roll All Nite - Kiss",
        "The Boys Are Back In Town - Thin Lizzy",
        "Jumpin' Jack Flash - The Rolling Stones",
        "Simple Man - Lynyrd Skynyrd",
        "What's Up? - 4 Non Blondes",
        "Free Bird - Lynyrd Skynyrd",
        "Go Your Own Way - Fleetwood Mac",
        "Dream On - Aerosmith",
        "Another One Bites the Dust - Queen",
        "Purple Rain - Prince",
        "Kryptonite - 3 Doors Down",
        "Iris - The Goo Goo Dolls",
        "Under the Bridge - Red Hot Chili Peppers",
        "Losing My Religion - R.E.M.",
        "Hit Me With Your Best Shot - Pat Benatar",
        "Wanted Dead Or Alive - Bon Jovi",
        "Take It Easy - The Eagles",
        "Brown Eyed Girl - Van Morrison",
        "Here I Go Again - Whitesnake",
        "Every Breath You Take - The Police",
        "Sweet Home Alabama - Lynyrd Skynyrd",
        "Enter Sandman - Metallica",
        "In the End - Linkin Park",
        "Should I Stay or Should I Go - The Clash",
        "We Will Rock You - Queen",
        "Song 2 - Blur",
        "One - U2",
        "American Woman - The Guess Who"
    )
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val centeredItemIndex by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val visibleItemsInfo = layoutInfo.visibleItemsInfo
            if (visibleItemsInfo.isEmpty()) {
                -1
            } else {
                val viewportCenter = (layoutInfo.viewportStartOffset + layoutInfo.viewportEndOffset) / 2
                val centerItem = visibleItemsInfo.minByOrNull { abs((it.offset + it.size / 2) - viewportCenter) }
                centerItem?.index ?: -1
            }
        }
    }

    LaunchedEffect(key1 = Unit) {
        val middleIndex = Int.MAX_VALUE / 2
        listState.scrollToItem(middleIndex - middleIndex % items.size)
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .height(200.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                flingBehavior = rememberSnapFlingBehavior(lazyListState = listState),
                contentPadding = PaddingValues(vertical = 70.dp)
            ) {
                items(Int.MAX_VALUE) { index ->
                    val itemIndex = index % items.size
                    Text(
                        text = items[itemIndex],
                        fontSize = 16.sp,
                        modifier = Modifier.padding(vertical = 16.dp),
                        textAlign = TextAlign.Center,
                        color = if (index == centeredItemIndex) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }

        Button(
            onClick = {
                coroutineScope.launch {
                    val randomScroll = Random.nextInt(items.size * 2, items.size * 5)
                    val targetIndex = listState.firstVisibleItemIndex + randomScroll
                    listState.animateScrollToItem(targetIndex)
                }
            },
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Spin")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VerticalSpinnerPreview() {
    WheelOfKaraokeTheme {
        VerticalSpinner()
    }
}
