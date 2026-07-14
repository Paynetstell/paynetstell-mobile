package org.paynetstell.app.screens.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.paynetstell.app.ui.components.PayNetStellButton
import org.paynetstell.app.ui.components.PayNetStellTextButton
import org.paynetstell.app.ui.theme.PayNetStellTheme
import paynetstell.composeapp.generated.resources.Res
import paynetstell.composeapp.generated.resources.paynetstell_logo

/**
 * Welcome screen for PayNetStell application
 */
@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    PayNetStellTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colors.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo
                Image(
                    painter = painterResource(Res.drawable.paynetstell_logo),
                    contentDescription = "PayNetStell Logo",
                    modifier = Modifier.size(150.dp)
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "PayNetStell",
                    style = MaterialTheme.typography.h3.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colors.primary,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Fast, secure payments with Stellar",
                    style = MaterialTheme.typography.h6,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                
                Spacer(modifier = Modifier.height(64.dp))
                
                PayNetStellButton(
                    text = "Get Started",
                    onClick = onGetStartedClick
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                PayNetStellTextButton(
                    text = "I already have an account",
                    onClick = onLoginClick
                )
            }
        }
    }
} 