package com.finalgames.ecompose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ecompose.composeapp.generated.resources.Res
import ecompose.composeapp.generated.resources.Federo_Regular
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.Font

@Composable
fun getFederoFontFamily() = FontFamily(
    Font(Res.font.Federo_Regular)
)

@Composable
@Preview
fun App() {
    val federoFamily = getFederoFontFamily()
    
    val typography = Typography(
        displayLarge = TextStyle(fontFamily = federoFamily),
        displayMedium = TextStyle(fontFamily = federoFamily),
        displaySmall = TextStyle(fontFamily = federoFamily),
        headlineLarge = TextStyle(fontFamily = federoFamily),
        headlineMedium = TextStyle(fontFamily = federoFamily),
        headlineSmall = TextStyle(fontFamily = federoFamily),
        titleLarge = TextStyle(fontFamily = federoFamily),
        titleMedium = TextStyle(fontFamily = federoFamily),
        titleSmall = TextStyle(fontFamily = federoFamily),
        bodyLarge = TextStyle(fontFamily = federoFamily),
        bodyMedium = TextStyle(fontFamily = federoFamily),
        bodySmall = TextStyle(fontFamily = federoFamily),
        labelLarge = TextStyle(fontFamily = federoFamily),
        labelMedium = TextStyle(fontFamily = federoFamily),
        labelSmall = TextStyle(fontFamily = federoFamily)
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF5D4037),
            secondary = Color(0xFFD81B60),
            background = Color(0xFFFFF9F5),
            surface = Color.White
        ),
        typography = typography
    ) {
        val scrollState = rememberScrollState()
        val coroutineScope = rememberCoroutineScope()
        val sectionOffsets = remember { mutableStateMapOf<String, Float>() }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Header(onItemClick = { section ->
                sectionOffsets[section]?.let { offset ->
                    coroutineScope.launch {
                        scrollState.animateScrollTo(offset.toInt())
                    }
                }
            })

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
            ) {
                Box(Modifier.onGloballyPositioned { sectionOffsets["Home"] = it.positionInParent().y }) {
                    HeroSection {
                        sectionOffsets["Collections"]?.let { offset ->
                            coroutineScope.launch {
                                scrollState.animateScrollTo(offset.toInt())
                            }
                        }
                    }
                }
                Box(Modifier.onGloballyPositioned { sectionOffsets["Collections"] = it.positionInParent().y }) {
                    FeaturedCollections()
                }
                Box(Modifier.onGloballyPositioned { sectionOffsets["About"] = it.positionInParent().y }) {
                    AboutSection()
                }
                Box(Modifier.onGloballyPositioned { sectionOffsets["Contact"] = it.positionInParent().y }) {
                    ContactSection()
                }
                Footer()
            }
        }
    }
}

@Composable
fun Header(onItemClick: (String) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "NADHIKA™",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp,
                color = MaterialTheme.colorScheme.primary
            )
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavBarItem("Home") { onItemClick("Home") }
                NavBarItem("Collections") { onItemClick("Collections") }
                NavBarItem("About") { onItemClick("About") }
                NavBarItem("Contact") { onItemClick("Contact") }
            }
        }
    }
}

@Composable
fun NavBarItem(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.clickable { onClick() }
    )
}

@Composable
fun HeroSection(onExploreClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(550.dp)
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                text = "Curated Elegance for Every Occasion",
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.Center,
                lineHeight = 56.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Discover timeless designs that celebrate your unique style.",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = { onExploreClick() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                shape = RoundedCornerShape(0.dp),
                contentPadding = PaddingValues(horizontal = 40.dp, vertical = 18.dp)
            ) {
                Text("EXPLORE COLLECTIONS", fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            }
        }
    }
}

@Composable
fun FeaturedCollections() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 80.dp, horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "OUR COLLECTIONS",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.width(60.dp).height(2.dp).background(MaterialTheme.colorScheme.secondary))
        Spacer(modifier = Modifier.height(60.dp))

        val collections = listOf(
            "Silk Heritage" to "Hand-woven masterworks",
            "Modern Ethic" to "Contemporary silhouettes",
            "Bridal Suite" to "Timeless elegance for your big day",
            "Daily Luxury" to "Effortless style for every day"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            collections.take(2).forEach { (title, subtitle) ->
                CollectionCard(title, subtitle, Modifier.weight(1f))
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            collections.drop(2).forEach { (title, subtitle) ->
                CollectionCard(title, subtitle, Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun CollectionCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(300.dp),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomStart
        ) {
            // Placeholder for an image
            Box(modifier = Modifier.fillMaxSize().background(Color.LightGray.copy(alpha = 0.2f)))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.9f))
                    .padding(20.dp)
            ) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(text = subtitle, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun AboutSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFEFEBE9))
            .padding(vertical = 100.dp, horizontal = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.widthIn(max = 800.dp)
        ) {
            Text(
                text = "THE NADHIKA STORY",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "At Nadhika, we believe that fashion is a language of self-expression. Since our inception, we have been dedicated to sourcing the finest fabrics and collaborating with traditional artisans to bring you pieces that are as unique as you are. Our boutique is a celebration of heritage, quality, and modern sophistication.",
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                lineHeight = 32.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun ContactSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 80.dp, horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "VISIT US",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )
        Spacer(modifier = Modifier.height(60.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ContactInfo("ADDRESS", "Cholayil Tower, First Floor, Ring Road, Tirur,\nMalappuram, Kerala - 676301")
            ContactInfo("HOURS", "All days\n10:30 AM - 8:30 PM")
            ContactInfo("CONNECT", "+91 999 554 9898")
        }
    }
}

@Composable
fun ContactInfo(label: String, detail: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.secondary)
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = detail, textAlign = TextAlign.Center, fontSize = 16.sp, color = Color.Gray)
    }
}

@Composable
fun Footer() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "NADHIKA™",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "©2026 NADHIKA. All rights reserved.",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 12.sp
            )
        }
    }
}
