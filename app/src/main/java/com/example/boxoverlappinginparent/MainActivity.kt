package com.example.boxoverlappinginparent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boxoverlappinginparent.ui.theme.BoxOverlappinginParentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BoxOverlappinginParentTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var id = remember{
        mutableStateOf(0)
    }
    Column(
        modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Box(
            modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Column(
                modifier
                    .fillMaxSize()
                    .background(Color.Gray)
            ) {
                LazyColumn(){
                    items(50){item ->
                        Card(
                            modifier
                                .fillMaxSize()
                                .padding(2.dp)
                                .clickable {
                                    id.value = item
                                },
                        ) {
                            Text(text = "Text One goes here",modifier.padding(10.dp))
                        }
                    }
                }
            }
            Column(
                modifier
                    .height(40.dp)
                    .fillMaxWidth(0.9f)
                    .alpha(0.9f)
                    .background(Color.Green)
            ) {
                //Text(text = "Hi You Just Clickd ${id.value}")
                myTxt(id)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BoxOverlappinginParentTheme {
        Greeting()
    }
}

@Composable
fun myTxt(id: MutableState<Int>? =null) {
    Text(text = "Hi You Just Clickd ${id?.value}")
}