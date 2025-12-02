package com.example.jobtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text

import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.jobtracker.security.AuthenticationManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var authenticationManager: AuthenticationManager
    private var lastActiveTimestamp: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        authenticationManager = AuthenticationManager(this)
        setContent {
            Text("JobTracker App")
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                if (System.currentTimeMillis() - lastActiveTimestamp > 10000) {
                    if (authenticationManager.isBiometricAvailable()) {
                        authenticationManager.showBiometricPrompt(
                            this@MainActivity,
                            onSuccess = { /* Do nothing */ },
                            onError = { finish() }
                        )
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        lastActiveTimestamp = System.currentTimeMillis()
    }
}
