package com.example.androiduidemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androiduidemo.ui.theme.AndroidUIDemoTheme

// ---------------------------------------------------------------------------
// BRAND COLORS (Extracted directly from BITS Pilani Logo)
// ---------------------------------------------------------------------------
val BitsNavy = Color(0xFF293382)       // Deep Blue from the outer ring
val BitsGold = Color(0xFFB9913E)       // Gold from the gear and right section
val BitsRed = Color(0xFFC2272D)        // Crimson from the center lotus section
val BitsLightBlue = Color(0xFF75C5F0)  // Light blue from the left atom section

// Premium Dark Theme Backgrounds
val DarkBackground = Color(0xFF121619)
val SurfaceDark = Color(0xFF1E2329)
val TextPrimary = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidUIDemoTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = DarkBackground
                ) { innerPadding ->
                    SdpdDemoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// MAIN DEMO SCREEN
// ---------------------------------------------------------------------------
@Composable
fun SdpdDemoScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(40.dp))
        SpacingDemoSection()
        Spacer(modifier = Modifier.height(40.dp))
        StateDemoSection()
    }
}

// ---------------------------------------------------------------------------
// 1. BASIC UI ELEMENTS (Branded Header)
// ---------------------------------------------------------------------------
@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BitsNavy)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome to SDPD",
            fontFamily = FontFamily.SansSerif,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = BitsGold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "BITS Pilani WILP",
            fontFamily = FontFamily.SansSerif,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = BitsLightBlue, // Using the light blue for a nice accent against the navy
            letterSpacing = 2.sp
        )
    }
}

// ---------------------------------------------------------------------------
// 2. LAYOUT & SPACING (Premium Card Demo)
// ---------------------------------------------------------------------------
@Composable
fun SpacingDemoSection() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Layout & Spacing Demo",
            fontFamily = FontFamily.SansSerif,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceDark)
                .padding(24.dp)
        ) {
            Button(
                onClick = { /* Demo purpose */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BitsRed, // Using the Crimson Red for action emphasis
                    contentColor = TextPrimary
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Button with Spacing",
                    fontFamily = FontFamily.SansSerif,
                    modifier = Modifier.padding(8.dp),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// 3. STATE & RECOMPOSITION (Interactive State)
// ---------------------------------------------------------------------------
@Composable
fun StateDemoSection() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "State & Recomposition",
            fontFamily = FontFamily.SansSerif,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(16.dp))

        var count by remember { mutableStateOf(0) }

        Button(
            onClick = { count++ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = BitsGold, // Primary action uses the BITS Gold
                contentColor = BitsNavy    // High contrast Navy text on Gold background
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Clicked $count times",
                fontFamily = FontFamily.SansSerif,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(8.dp)
            )
        }

        if (count > 0) {
            Text(
                text = "Notice how the UI updates automatically without finding views by ID!",
                fontFamily = FontFamily.SansSerif,
                fontSize = 14.sp,
                color = BitsLightBlue, // Light blue for informative text
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )
        }
    }
}

// ---------------------------------------------------------------------------
// PREVIEW
// ---------------------------------------------------------------------------
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SdpdDemoPreview() {
    AndroidUIDemoTheme {
        Scaffold(containerColor = DarkBackground) { innerPadding ->
            SdpdDemoScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}