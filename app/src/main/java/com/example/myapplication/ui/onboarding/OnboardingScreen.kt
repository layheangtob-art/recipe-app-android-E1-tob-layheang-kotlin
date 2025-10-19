package com.example.myapplication.ui.onboarding

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter

@Composable
fun OnboardingScreen(navController: NavHostController) {
    val imageUrl = "https://img.freepik.com/premium-photo/young-happy-woman-talking-with-her-boyfriend-while-serving-him-food-dining-room_926199-4405976.jpg?w=2000"

    // Animation states
    val infiniteTransition = rememberInfiniteTransition(label = "float")
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float_animation"
    )

    val scaleAnimation by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale_animation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFCFCFE),
                        Color(0xFFF5F3FF)
                    )
                )
            )
    ) {
        // Decorative background elements
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(y = (-50).dp, x = (-80).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF6C63FF).copy(alpha = 0.08f),
                            Color.Transparent
                        ),
                        radius = 150f
                    )
                )
                .clip(CircleShape)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Image Section with enhanced styling
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(300.dp)
                        .offset(y = floatOffset.dp)
                        .shadow(
                            elevation = 32.dp,
                            shape = RoundedCornerShape(40.dp),
                            spotColor = Color(0xFF6C63FF).copy(alpha = 0.25f)
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(scaleAnimation)
                            .clip(RoundedCornerShape(40.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFFE8DFF5),
                                        Color(0xFFDCC9FF)
                                    )
                                )
                            )
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(imageUrl),
                            contentDescription = "Onboarding Image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        // Enhanced gradient overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color(0xFF6C63FF).copy(alpha = 0.25f)
                                        ),
                                        startY = 400f
                                    )
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(56.dp))

                // Animated indicator dots
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.offset(y = floatOffset.dp)
                ) {
                    repeat(3) { index ->
                        val dotScale by infiniteTransition.animateFloat(
                            initialValue = if (index == 0) 1f else 0.7f,
                            targetValue = if (index == 0) 1.1f else 0.75f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1500, easing = EaseInOutCubic, delayMillis = index * 150),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "dot_scale_$index"
                        )

                        Box(
                            modifier = Modifier
                                .size(if (index == 0) 10.dp else 6.dp)
                                .scale(dotScale)
                                .clip(CircleShape)
                                .background(
                                    if (index == 0) Color(0xFF6C63FF)
                                    else Color(0xFFE0E0E0)
                                )
                        )
                    }
                }
            }

            // Text and Button Section
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                Text(
                    text = "Discover Delicious\nRecipes",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 36.sp,
                        lineHeight = 44.sp,
                        letterSpacing = (-0.5).sp
                    ),
                    color = Color(0xFF1A1A2E),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Explore culinary wonders and master\ncooking techniques from around the globe",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = 15.sp,
                        lineHeight = 26.sp
                    ),
                    color = Color(0xFF757575),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Primary Button
                Button(
                    onClick = { navController.navigate("home") },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6C63FF)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .shadow(
                            elevation = 16.dp,
                            shape = RoundedCornerShape(20.dp),
                            spotColor = Color(0xFF6C63FF).copy(alpha = 0.35f)
                        ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Get Started",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            letterSpacing = 0.3.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Secondary Button
                OutlinedButton(
                    onClick = { navController.navigate("home") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.5.dp, Color(0xFFE0E0E0))
                ) {
                    Text(
                        text = "Skip for now",
                        color = Color(0xFF666666),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp
                        )
                    )
                }
            }
        }
    }
}