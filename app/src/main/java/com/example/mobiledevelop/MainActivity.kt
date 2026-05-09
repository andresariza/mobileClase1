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


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Patalla1TallerFinalClase() {

    Column(
        modifier = Modifier
            .padding(15.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Encabezado",
            modifier = Modifier
                .padding(15.dp)
                .background(Color.Cyan)
                .padding(15.dp),
            textAlign = TextAlign.Center
        );

        Row(
            modifier = Modifier
                .background(Color(0xFF88E788))
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Item 1",
                modifier = Modifier
                    .padding(15.dp)
                    .background(Color.Yellow)
                    .padding(15.dp)
                    .weight(1f),
                textAlign = TextAlign.Center
            );

            Text(
                text = "Item 2",
                modifier = Modifier
                    .padding(15.dp)
                    .background(Color(0xFFFF8000))
                    .padding(15.dp)
                    .weight(1f),
                textAlign = TextAlign.Center,
            );

            Text(
                text = "Item 3",
                modifier = Modifier
                    .padding(15.dp)
                    .background(Color(0xFF965DA8))
                    .padding(15.dp)
                    .weight(1f),
                textAlign = TextAlign.Center,
            );
        }


        Text(
            text = "Pie de página",
            modifier = Modifier
                .padding(15.dp)
                .background(Color(0xFFFFB5C0))
                .padding(15.dp),
            textAlign = TextAlign.Center
        );
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Patalla2TallerFinalClase() {


    Scaffold() { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            BoddyScreen2();
        }
    }

}

@Composable
fun BoddyScreen2() {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,) {


        Image(
            painter = painterResource(R.drawable.bodoque),
            contentDescription = "Bodoque",
            modifier = Modifier
                .width(120.dp)
                .height(120.dp)
                .clip(CircleShape)

        )


        Text(
            text = "Andres Ariza",
            modifier = Modifier
                .padding(0.dp, 24.dp, 0.dp, 0.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        );

        Text(
            text = "Ing de sistemas, lider tecnico, Desarrollador fullstak",
            modifier = Modifier
                .padding(0.dp, 24.dp, 0.dp, 8.dp),
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        );

        Row(
            modifier = Modifier
                .padding(0.dp, 16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,) {

                Text(
                    text = "150",
                    modifier = Modifier
                        .padding(15.dp, 0.dp, 15.dp, 0.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                );
                Text(
                    text = "Item 1",
                    modifier = Modifier
                        .padding(15.dp),
                    textAlign = TextAlign.Center
                );

            }
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,) {

                Text(
                    text = "2.3K",
                    modifier = Modifier
                        .padding(15.dp, 0.dp, 15.dp, 0.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                );
                Text(
                    text = "Followers",
                    modifier = Modifier
                        .padding(15.dp),
                    textAlign = TextAlign.Center
                );
            }
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,) {

                Text(
                    text = "980",
                    modifier = Modifier
                        .padding(15.dp, 0.dp, 15.dp, 0.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                );
                Text(
                    text = "Likes",
                    modifier = Modifier
                        .padding(15.dp),
                    textAlign = TextAlign.Center
                );
            }
        }



        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Button(onClick = {}) {
                Text(
                    "Seguir",
                    modifier = Modifier.padding(16.dp, 0.dp)
                )
            }

            Button(onClick = {}) {
                Text(
                    "Mensaje",
                    modifier = Modifier.padding(16.dp, 0.dp)
                )
            }

        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column() {
                Text(
                    text = "Intereses",
                    modifier = Modifier
                        .padding(0.dp, 22.dp, 0.dp, 0.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                );
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Ciclismo",
                        modifier = Modifier
                            .background(Color.Gray)
                            .padding(16.dp)
                            .clip(CircleShape),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                    Text(
                        text = "Programacion",
                        modifier = Modifier
                            .background(Color.Gray)
                            .padding(16.dp)
                            .clip(CircleShape),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                    Text(
                        text = "Ux/Ui",
                        modifier = Modifier
                            .background(Color.Gray)
                            .padding(16.dp)
                            .clip(CircleShape),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Musica",
                        modifier = Modifier
                            .background(Color.Gray)
                            .clip(CircleShape)
                            .padding(16.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                    Text(
                        text = "Viajes",
                        modifier = Modifier
                            .background(Color.Gray)
                            .padding(16.dp)
                            .clip(CircleShape),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                    Text(
                        text = "Comida",
                        modifier = Modifier
                            .background(Color.Gray)
                            .padding(16.dp)
                            .clip(CircleShape),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    );
                }

            }

        }

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column() {
                Text(
                    text = "Proyectos Recientes",
                    modifier = Modifier
                        .padding(0.dp, 22.dp, 0.dp, 0.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                );
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Gray),
                    horizontalArrangement = Arrangement.Start
                ) {

                    Image(
                        painter = painterResource(R.drawable.bodoque),
                        contentDescription = "Bodoque",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)

                    )

                    Column() {

                        Text(
                            text = "App de Bodoque",
                            modifier = Modifier
                                .background(Color.Gray)
                                .padding(16.dp)
                                .clip(CircleShape),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        );
                        Text(
                            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. In non nibh eu sapien ",
                            modifier = Modifier
                                .background(Color.Gray)
                                .padding(16.dp)
                                .clip(CircleShape),
                            fontSize = 16.sp
                        );

                        Button(onClick = {}) {
                            Text(
                                "Ver mas",
                                modifier = Modifier.padding(16.dp, 0.dp)
                            )
                        }
                    }
                }

            }

        }
    }

}
