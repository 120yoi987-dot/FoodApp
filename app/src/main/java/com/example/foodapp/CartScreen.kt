package com.example.foodapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.item.CartItem
import com.example.foodapp.item.Product
import com.example.foodapp.ui.theme.*

private val products = listOf(
    Product("Michelin Corn", R.drawable.salmon, "5Kg", "29.5 SR"),
    Product("Michelin Corn", R.drawable.broccoli, "5Kg", "29.5 SR"),
    Product("Michelin Corn", R.drawable.corn, "14Kg", "29.5 SR"),
    Product("Michelin Corn", R.drawable.salmon, "5Kg", "29.5 SR"),
    Product("Michelin Corn", R.drawable.broccoli, "5Kg", "29.5 SR"),
    Product("Michelin Corn", R.drawable.corn, "14Kg", "29.5 SR")
)

@Composable
fun CartScreen(navController: NavController) {
    Scaffold(
        containerColor = PageColor,
        topBar = { ScreenTopBar("Cart", navController, "5  items") },
        bottomBar = {
            Button(
                onClick = {
                    navController.popBackStack()
                    navController.navigate("contact")
                },
                modifier = Modifier.fillMaxWidth().background(Green)
                    .navigationBarsPadding().height(64.dp),
                shape = RoundedCornerShape(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Green)
            ) {
                Text("Check Out  (25 SR)", fontSize = 18.sp, fontFamily = Sansation)
            }
        }
    ) { innerPadding ->
        Card(
            modifier = Modifier.padding(innerPadding)
                .padding(horizontal = 10.dp, vertical = 22.dp).fillMaxWidth(),
            shape = RoundedCornerShape(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            LazyColumn {
                items(products) { product ->
                    CartItem(product)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenTopBar(title: String, navController: NavController, count: String = "") {
    TopAppBar(
        modifier = Modifier.background(Color(0xFFD9D9D9)).statusBarsPadding(),
        title = {
            Text(
                text = title,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontFamily = Sansation,
                color = Color.White
            )
        },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        },
        actions = {
            Text(
                text = count,
                modifier = Modifier.width(62.dp),
                fontSize = 15.sp,
                fontFamily = Sansation,
                color = Color.White
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Green),
        expandedHeight = 48.dp
    )
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun CartPreview() {
    FoodAppTheme { CartScreen(rememberNavController()) }
}
