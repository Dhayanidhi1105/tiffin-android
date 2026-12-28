
package com.dhaya.tiffin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dhaya.tiffin.data.model.Kitchen
import com.dhaya.tiffin.presentation.kitchendetails.KitchenDetailsScreen
import com.dhaya.tiffin.presentation.kitchenlist.KitchenListScreen
import com.dhaya.tiffin.presentation.kitchenlist.KitchenViewModel
import com.dhaya.tiffin.ui.theme.TiffinTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TiffinTheme {
                val kitchenViewModel: KitchenViewModel = viewModel()

                var selectedKitchen by remember {
                    mutableStateOf<Kitchen?>(null)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    if (selectedKitchen == null) {
                        KitchenListScreen(
                            viewModel = kitchenViewModel,
                            onKitchenClick = { kitchen ->
                                selectedKitchen = kitchen
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        KitchenDetailsScreen(
                            kitchen = selectedKitchen!!,
                            onBackClick = {
                                selectedKitchen = null
                            },
                            onSubscribeClick = {
                                // Paywall navigation will be added next.
                            }
                        )
                    }
                }
            }
        }
    }
}
