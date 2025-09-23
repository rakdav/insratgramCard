package com.example.insratgramcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.insratgramcard.ui.theme.InsratgramCardTheme
import com.example.insratgramcard.ui.theme.InstagramProfileCard
import com.example.insratgramcard.ui.theme.PostCard
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAppBar()
//            InsratgramCardTheme {
//                Box(
//                    modifier = Modifier.fillMaxSize()
//                        .background(MaterialTheme.colorScheme.background)
//                )
//                {
//                   // InstagramProfileCard()
//                    PostCard()
//                }
//            }
        }
    }
}


@Composable
private fun TestAppBar()
{
    val isAdded= remember { mutableStateOf(false) }
    val snackbarHostState= remember { SnackbarHostState() }
    val scope= rememberCoroutineScope()
    val count= remember { mutableStateOf(0) }
    Scaffold(
        topBar =
        {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = {
                    Text(text = "My Application", fontSize = 22.sp)
                },
                navigationIcon = { IconButton({}){ Icon(Icons.Filled.Menu, contentDescription = "Меню") } },
                actions = {
                    IconButton({}) { Icon(Icons.Filled.Info, contentDescription = "О приложении") }
                    IconButton({}) { Icon(Icons.Filled.Search, contentDescription = "Поиск") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.DarkGray,
                    titleContentColor = Color.LightGray,
                    navigationIconContentColor = Color.LightGray,
                    actionIconContentColor = Color.LightGray))
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(content =
                {
                    if(isAdded.value) Icon(Icons.Filled.Clear, contentDescription = "Удалить")
                    else Icon(Icons.Filled.Add, contentDescription = "Удалить")},
                    onClick = {
                        isAdded.value=!isAdded.value
                        scope.launch {
                           val result=
                            snackbarHostState.showSnackbar(
                                "Count:${++count.value}",
                                actionLabel = "Подтвердить",
                                withDismissAction = true,
                                duration = SnackbarDuration.Short)
                            when(result){
                                SnackbarResult.ActionPerformed->{count.value++}
                                SnackbarResult.Dismissed->{snackbarHostState.showSnackbar("Действие отменено")}
                            }
                        }
                    }
                )
        },
        floatingActionButtonPosition = FabPosition.End,
        bottomBar = {
            BottomAppBar(containerColor = Color.DarkGray,
                contentColor =Color.LightGray ){
                IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, contentDescription = "Избранное") }
                Spacer(Modifier.weight(1f,true))
                IconButton(onClick = {}) { Icon(Icons.Filled.Info, contentDescription = "Справка") }
            }
        }
    )
    {
        Text(modifier = Modifier.padding(it),text="Count:${count.value}")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InsratgramCardTheme {
        Greeting("Android")
    }
}