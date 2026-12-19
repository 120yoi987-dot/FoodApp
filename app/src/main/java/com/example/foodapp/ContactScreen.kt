package com.example.foodapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.ui.theme.*

@Composable
fun ContactScreen(navController: NavController) {
    Scaffold(
        containerColor = PageColor,
        topBar = { ScreenTopBar("Contact", navController) }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Box(Modifier.fillMaxWidth().height(41.dp).background(Green))
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 14.dp),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 18.dp)) {
                    Spacer(Modifier.height(24.dp))
                    Text("Contact Info", color = Green, fontFamily = Sansation, fontSize = 18.sp,
                        lineHeight = 21.sp, letterSpacing = 0.sp)
                    Spacer(Modifier.height(20.dp))
                    ContactField("Full Name", "Full Name")
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        ContactField(
                            "Phone", "966 XXXX XXXX",
                            modifier = Modifier.weight(1f), keyboardType = KeyboardType.Phone
                        )
                        ContactField(
                            "Email", "Email",
                            modifier = Modifier.weight(1f), keyboardType = KeyboardType.Email
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    ContactField("Address Details", "like Dubai, emara street,...", multiline = true)
                    Spacer(Modifier.height(34.dp))
                    Button(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Green),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text("Send", fontSize = 18.sp, fontFamily = Sansation,
                            letterSpacing = 1.28.sp, color = Color.White)
                    }
                    Spacer(Modifier.height(36.dp))
                }
            }
        }
    }
}

@Composable
private fun ContactField(
    title: String,
    hint: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    multiline: Boolean = false
) {
    val myText = remember { mutableStateOf(TextFieldValue()) }

    Column(modifier) {
        Text(
            text = title,
            fontSize = 14.sp,
            lineHeight = 16.sp,
            fontFamily = Sansation,
            color = if (title == "Full Name") Color(0xFF382F2F) else Color(0xFF455A70)
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = myText.value,
            onValueChange = { myText.value = it },
            modifier = Modifier.fillMaxWidth().height(if (multiline) 144.dp else 50.dp),
            placeholder = {
                Text(hint, fontFamily = Sansation, fontSize = if (multiline) 16.sp else 14.sp,
                    lineHeight = 17.sp, maxLines = 1, letterSpacing = 0.sp)
            },
            textStyle = TextStyle(fontFamily = Sansation, fontSize = 14.sp, lineHeight = 17.sp),
            singleLine = !multiline,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFDFE4E8),
                focusedBorderColor = Green,
                unfocusedPlaceholderColor = if (multiline) Color(0xFFBFBABA) else Color(0xFFCBD2D8),
                focusedPlaceholderColor = GrayText,
                cursorColor = Green
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun ContactPreview() {
    FoodAppTheme { ContactScreen(rememberNavController()) }
}

