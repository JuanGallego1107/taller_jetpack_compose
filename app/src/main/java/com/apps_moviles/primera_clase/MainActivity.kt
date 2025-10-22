package com.apps_moviles.primera_clase

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apps_moviles.primera_clase.ui.theme.Avpp_moviles_introTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TextoBienvenida()
        }
    }
}

@Composable
fun TextoBienvenida() {
    Avpp_moviles_introTheme {
        Column(modifier = Modifier.padding(start = 8.dp).background(MaterialTheme.colorScheme.background)) {
            Text(
                "1. Bienvenido a Jetpack Compose",
                style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "2. Explorando modificadores",
                modifier = Modifier
                    .padding(24.dp)
                    .background(Color.LightGray),
                style = TextStyle(
                    fontSize = 20.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column {
                Text("3. Nombre", modifier = Modifier.padding(8.dp))
                Text("3. Edad", modifier = Modifier.padding(8.dp))
                Text("3. Ciudad", modifier = Modifier.padding(8.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Text("4. Inicio")
                Spacer(modifier = Modifier.width(16.dp))
                Text("4. Perfil")
                Spacer(modifier = Modifier.width(16.dp))
                Text("4. Configuración")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "5. Texto dentro de un recuadro",
                modifier = Modifier
                    .border(
                        width = 2.dp,
                        color = Color.Blue,
                        shape = RoundedCornerShape(8.dp)
                    ),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "7. Texto en cursiva",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontStyle = FontStyle.Italic
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painterResource(R.drawable.img),
                contentDescription = "Mi imagen",
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .border(4.dp, Color.White, CircleShape)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img),
                    contentDescription = "Punto 8",
                    modifier = Modifier
                        .size(150.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "10. App Jetpack Compose",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Mi primer app en Kotlin",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontStyle = FontStyle.Italic
                    )
                )
            }
        }
    }
}