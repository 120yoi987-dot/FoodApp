package com.example.foodapp.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodapp.ui.theme.*

data class Product(val name: String, val image: Int, val weight: String, val price: String)

@Composable
fun CartItem(product: Product) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 86.dp)
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(product.image),
            contentDescription = null,
            modifier = Modifier.size(60.dp)
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(product.name, fontSize = 15.sp, lineHeight = 17.sp, color = TextColor, fontFamily = Sansation)
            Row(Modifier.padding(vertical = 4.dp)) {
                Text("2x ", fontSize = 13.sp, lineHeight = 15.sp, color = Green, fontFamily = Sansation)
                Text(
                    text = "items    |     " + product.weight,
                    fontSize = 13.sp,
                    lineHeight = 15.sp,
                    color = GrayText,
                    fontFamily = Sansation
                )
            }
            Text(product.price, fontSize = 15.sp, lineHeight = 17.sp, color = Green, fontFamily = Sansation)
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(start = 21.dp, end = 28.dp),
        color = Color(0xFFECECF2)
    )
    Spacer(Modifier.height(12.dp))
}
