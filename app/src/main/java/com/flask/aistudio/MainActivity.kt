
package com.flask.aistudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlaskStudio()
        }
    }
}

@Composable
fun FlaskStudio() {
    var selectedModule by remember { mutableStateOf("AI Brain") }

    val background = Color(0xFF080D19)
    val cyan = Color(0xFF00D9FF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF14243D),
                            background,
                            Color(0xFF050810)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Spacer(Modifier.height(20.dp))

            Text(
                "FLASK",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                "AI STUDIO",
                color = cyan,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 5.sp
            )

            Spacer(Modifier.height(30.dp))

            Text(
                "YOUR PERSONAL AI COMMAND CENTER",
                color = Color.LightGray,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF17283E)
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🧠", fontSize = 48.sp)
                    Text(
                        "FLASK AI BRAIN",
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Coding • Apps • Security • Games",
                        color = cyan,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(22.dp))

            Text(
                "SELECT YOUR MODULE",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            val modules = listOf(
                "AI Brain",
                "Coding & Debugging",
                "App Development",
                "Ethical Hacking",
                "Game Development"
            )

            modules.forEach { module ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    onClick = { selectedModule = module },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedModule == module)
                            Color(0xFF12445A)
                        else Color(0xFF152033)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        module,
                        color = Color.White,
                        modifier = Modifier.padding(16.dp),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { selectedModule = "Voice Assistant" },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = cyan
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "🎙  OPEN VOICE ASSISTANT",
                    color = Color(0xFF06101A),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "Selected: $selectedModule",
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}
