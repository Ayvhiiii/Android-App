package com.example.learningcontract

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import com.example.learningcontract.ui.theme.LearningContractTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningContractTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    AndroidView(
                        factory = { context ->

                            android.view.LayoutInflater.from(context).inflate(R.layout.mainlayout, null, false)
                        },
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        update = { view ->
                        }
                    )
                }
            }
        }
    }
}
