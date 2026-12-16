package com.ainiftypro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val bg = Color(0xFF080D18)
val card = Color(0xFF151E30)
val green = Color(0xFF00D68F)
val red = Color(0xFFFF5263)
val yellow = Color(0xFFFFC857)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Dashboard()
        }
    }
}

@Composable
fun Dashboard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            "AI NIFTY PRO",
            color = green,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "SMART TRADING ANALYSIS",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(Modifier.height(24.dp))

        InfoCard(
            "NIFTY 50",
            "Waiting for live market data"
        )

        Spacer(Modifier.height(14.dp))

        InfoCard(
            "MARKET TREND",
            "WAITING FOR DATA"
        )

        Spacer(Modifier.height(14.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = card
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(Modifier.padding(18.dp)) {

                Text(
                    "AI TRADING SIGNAL",
                    color = Color.White,
                    fontSize = 15.sp
                )

                Spacer(Modifier.height(14.dp))

                Text(
                    "NO TRADE",
                    color = yellow,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Waiting for verified market data",
                    color = Color.Gray,
                    fontSize = 12.sp
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 14.dp),
                    color = Color.DarkGray
                )

                SignalRow("Entry", "--")
                SignalRow("Stop Loss", "--")
                SignalRow("Target 1", "--")
                SignalRow("Target 2", "--")
                SignalRow("Confidence", "--")
            }
        }

        Spacer(Modifier.height(14.dp))

        InfoCard(
            "TECHNICAL INDICATORS",
            "RSI: --\nMACD: --\nVWAP: --\nEMA 9/21: --\nSupertrend: --"
        )

        Spacer(Modifier.height(14.dp))

        InfoCard(
            "TIMEFRAMES",
            "1m     3m     5m     15m     1H"
        )

        Spacer(Modifier.height(14.dp))

        InfoCard(
            "OPTION CHAIN",
            "Open Interest: --\nPCR: --\nVolume: --"
        )

        Spacer(Modifier.height(14.dp))

        InfoCard(
            "PAPER TRADING",
            "Virtual Balance: ₹100,000\nTrades: 0\nProfit/Loss: ₹0"
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "DEMO MODE | LIVE DATA NOT CONNECTED",
            color = yellow,
            fontSize = 11.sp,
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            )
        )

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = card
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                title,
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(9.dp))

            Text(
                value,
                color = Color.White,
                fontSize = 16.sp,
                lineHeight = 25.sp
            )
        }
    }
}

@Composable
fun SignalRow(title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = Color.Gray)
        Text(
            value,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
