package com.example.foodapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.foodapp.ui.theme.*

@Composable
fun WelcomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().background(PageColor)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(R.drawable.welcome_basket),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().padding(top = 72.dp, bottom = 16.dp).height(213.dp)
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Find food you love",
                fontSize = 24.sp,
                lineHeight = 28.sp,
                fontFamily = Sansation,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.84.sp,
                color = Green
            )
            Spacer(Modifier.height(11.dp))
            Box(Modifier.width(20.dp).height(2.dp).background(Green))
        }

        Text(
            text = "Discover the best menus from over\n100 cuisins and restaruants.",
            modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 76.dp),
            color = GrayText,
            fontSize = 18.sp,
            letterSpacing = 0.sp,
            lineHeight = 20.sp,
            textAlign = TextAlign.Center,
            fontFamily = Sansation
        )

        Column {
            Button(
                onClick = { navController.navigate("cart") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Green)
            ) {
                Text(
                    text = "Go to Use",
                    fontFamily = Sansation,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    letterSpacing = 0.75.sp
                )
            }

            Spacer(Modifier.height(24.dp))
            Box(
                modifier = Modifier.fillMaxWidth().height(150.dp)
                    .background(Color(0xFFEAEAEA)).padding(24.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.navigate("contact") },
                    modifier = Modifier.fillMaxWidth().height(49.dp),
                    border = BorderStroke(0.7.dp, Color(0xFF8DA7A3)),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
                ) {
                    Text(
                        text = "Contact",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Sansation,
                        color = Green
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun WelcomePreview() {
    FoodAppTheme { Navigation() }
}
