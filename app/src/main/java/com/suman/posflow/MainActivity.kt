package com.suman.posflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.suman.posflow.navigation.POSFlowNavHost
import com.suman.posflow.ui.dashboard.DashboardScreen
import com.suman.posflow.ui.theme.POSFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            POSFlowTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    POSFlowNavHost(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

/*
* .\gradlew.bat --version	Check Gradle and JVM versions
.\gradlew.bat projects	List project modules
.\gradlew.bat tasks	List available build tasks
.\gradlew.bat assembleDebug	Build debug APK
.\gradlew.bat testDebugUnitTest	Run local unit tests
.\gradlew.bat :app:dependencies	Inspect dependency tree
* */