package com.example.weather.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.weather.ui.theme.CatalogTheme

class UiCatalogActivity : ComponentActivity() { // for ui demo
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CatalogTheme {
                UiCatalogNavGraph()
            }
        }
    }
}
