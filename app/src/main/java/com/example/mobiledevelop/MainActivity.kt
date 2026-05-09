package com.example.mobiledevelop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobiledevelop.ui.theme.MobiledevelopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp();
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MyApp() {
    Column(
        modifier = Modifier
            .background(Color.Blue)
            .padding(15.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .background(Color.Gray)
                .padding(30.dp)
                .fillMaxWidth(),
        ) {
            Text(
                text = "Row 1",
                modifier = Modifier
                    .padding(15.dp)
                    .background(Color.Cyan)
                    .padding(15.dp)
                    .weight(1f),
                textAlign = TextAlign.Center
            );

            Text(
                text = "Inicio",
                modifier = Modifier
                    .padding(15.dp)
                    .background(Color.Cyan)
                    .padding(15.dp)
                    .weight(1f),
                textAlign = TextAlign.Center,
            );
        }

        Image(
            painter = painterResource(R.drawable.bodoque),
            contentDescription = "Bodoque",
            modifier = Modifier
                .width(300.dp)
                .height(300.dp)
                .clip(CircleShape)

        )

        Text(
            text = "Text 3",
            modifier = Modifier
                .padding(15.dp)
                .background(Color.Cyan)
                .padding(15.dp),
            textAlign = TextAlign.Center
        );

        Text(
            text = "Text 4",
            modifier = Modifier
                .padding(15.dp)
                .background(Color.Cyan)
                .padding(15.dp),
            textAlign = TextAlign.Center,
        );

        Text(
            text = "Text 5",
            modifier = Modifier
                .padding(15.dp)
                .background(Color.Cyan)
                .padding(15.dp),
            textAlign = TextAlign.Center,
        );
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaEjercicio() {
    Column(
        modifier = Modifier
            .padding(15.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {


        Image(
            painter = painterResource(R.drawable.bodoque),
            contentDescription = "Bodoque",
            modifier = Modifier
                .width(300.dp)
                .height(300.dp)
                .clip(CircleShape)

        )

        Text(
            text = "All Tasks Completed",
            modifier = Modifier
                .padding(0.dp, 24.dp, 0.dp, 8.dp),
            fontWeight = FontWeight.Bold
        );

        Text(
            text = "Nice Work",
            fontSize = 16.sp,
        );
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaEjercicio2() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Red)
                .weight(1f),
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFEADDFF))
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Text Composable",
                    modifier = Modifier
                        .padding(0.dp, 0.dp, 0.dp, 16.dp),
                    fontWeight = FontWeight.Bold,
                );

                Text(
                    text = "Nice Work",
                    fontSize = 16.sp,
                );
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFD0BCFF))
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "All Tasks Completed",
                    modifier = Modifier
                        .padding(0.dp, 24.dp, 0.dp, 8.dp),
                    fontWeight = FontWeight.Bold,
                );

                Text(
                    text = "Nice Work",
                    fontSize = 16.sp,
                );
            }

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFD0BCFF))
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "All Tasks Completed",
                    modifier = Modifier
                        .padding(0.dp, 24.dp, 0.dp, 8.dp),
                    fontWeight = FontWeight.Bold,
                );

                Text(
                    text = "Nice Work",
                    fontSize = 16.sp,
                );
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFEADDFF))
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Text Composable",
                    modifier = Modifier
                        .padding(0.dp, 0.dp, 0.dp, 16.dp),
                    fontWeight = FontWeight.Bold,
                );

                Text(
                    text = "Nice Work",
                    fontSize = 16.sp,
                );
            }

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaScaffold() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Top App Bar")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    Icon(Icons.Default.Add, contentDescription = null)
                }
            )
        },
        bottomBar = {
            BottonBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            BoddyScreen();
        }
    }


}

@Composable
fun BoddyScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            label = {Text("Escribe algo")},
            trailingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Home")
            }
        )

        Button(onClick = {}) {
            Icon(Icons.Default.Add, contentDescription = "Home")
            Text("Save")
        }

        FilledTonalButton(onClick = {}) {
            Icon(Icons.Default.Add, contentDescription = "Home")
            Text("Save")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = true, onCheckedChange = {})
            Text("Check")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = true, onCheckedChange = {})
            Text("Check")
        }

        Card() {
            Column(modifier = Modifier.padding(18.dp)) {
                Text("Carta de presentación")
            }
        }
    }

}

@Composable
fun BottonBar() {
    NavigationBar() {
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorite") },
            label = { Text("Favoritos") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Settings, contentDescription = "Home") },
            label = { Text("Ajuste") }
        )

    }
}