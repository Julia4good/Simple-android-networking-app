package com.example.myapplication// com.example.myapplication/MainActivity.kt


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.Composable

import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.MyViewModel // Import your ViewModel
import com.example.myapplication.ui.screen.PostScreen // Import your PostScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Scaffold { innerPadding ->
                    // Get an instance of the ViewModel. `viewModel()` handles creation and persistence across configuration changes.
                    val myViewModel: MyViewModel = viewModel()

                    PostScreen(
                        myViewModel = myViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
