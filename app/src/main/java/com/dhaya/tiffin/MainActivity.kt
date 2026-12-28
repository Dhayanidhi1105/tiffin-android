
package com.dhaya.tiffin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dhaya.tiffin.data.local.SubscriptionPreferences
import com.dhaya.tiffin.presentation.analytics.LogcatAnalytics
import com.dhaya.tiffin.presentation.kitchendetails.KitchenDetailsScreen
import com.dhaya.tiffin.presentation.kitchenlist.KitchenListScreen
import com.dhaya.tiffin.presentation.kitchenlist.KitchenViewModel
import com.dhaya.tiffin.presentation.paywall.PaywallScreen
import com.dhaya.tiffin.ui.theme.TiffinTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TiffinTheme {

                val kitchenViewModel: KitchenViewModel = viewModel()

                val preferences = remember {
                    SubscriptionPreferences(applicationContext)
                }

                val analytics = remember {
                    LogcatAnalytics()
                }

                val coroutineScope = rememberCoroutineScope()

                // Observe kitchen data so a saved kitchen ID can be restored.
                val kitchenUiState by kitchenViewModel.uiState.collectAsState()

                // Save only the kitchen ID, not the complete Kitchen object.
                var selectedKitchenId by rememberSaveable {
                    mutableStateOf<Int?>(null)
                }

                var showPaywall by rememberSaveable {
                    mutableStateOf(false)
                }

                var isPaid by rememberSaveable {
                    mutableStateOf(false)
                }

                var isReady by rememberSaveable {
                    mutableStateOf(false)
                }

                val selectedKitchen = selectedKitchenId?.let { id ->
                    kitchenUiState.kitchens.find { it.id == id }
                }

                LaunchedEffect(Unit) {
                    if (!isReady) {

                        val launchCount =
                            if (savedInstanceState == null) {
                                preferences.recordLaunch()
                            } else {
                                null
                            }

                        isPaid = preferences.hasPaid()

                        if (launchCount == 3 && !isPaid) {
                            showPaywall = true
                            analytics.trackEvent("paywall_viewed")
                        }

                        isReady = true
                        analytics.trackEvent("kitchen_list_viewed")
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when {

                        // Wait until subscription information is loaded.
                        !isReady -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }

                        // Screen 3: Paywall
                        showPaywall && !isPaid -> {
                            PaywallScreen(
                                onBackClick = {
                                    showPaywall = false
                                },
                                onStartTrialClick = {
                                    coroutineScope.launch {
                                        preferences.markAsPaid()

                                        isPaid = true
                                        showPaywall = false
                                        selectedKitchenId = null

                                        analytics.trackEvent(
                                            "purchase_completed"
                                        )
                                    }
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        // Screen 2: Restore selected kitchen details.
                        selectedKitchenId != null && selectedKitchen != null -> {
                            KitchenDetailsScreen(
                                kitchen = selectedKitchen,
                                onBackClick = {
                                    selectedKitchenId = null
                                },
                                onSubscribeClick = {
                                    if (!isPaid) {
                                        showPaywall = true
                                        analytics.trackEvent("paywall_viewed")
                                    }
                                },
                                isPaid = isPaid,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        // Wait for kitchen data if restoring a saved ID.
                        selectedKitchenId != null && kitchenUiState.isLoading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }

                        // Screen 1: Kitchen List
                        else -> {
                            KitchenListScreen(
                                viewModel = kitchenViewModel,
                                onKitchenClick = { kitchen ->
                                    selectedKitchenId = kitchen.id

                                    analytics.trackEvent(
                                        "kitchen_details_opened"
                                    )
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}
