package com.example.lemonadeappxavier

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonadeappxavier.ui.theme.LemonadeAppXavierTheme
import com.example.lemonadeappxavier.ui.theme.Gold
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeAppXavierTheme {
                LemonadeApp()
            }
        }
    }
}

@Composable
fun LemonadeApp() {
    val context = LocalContext.current

    var nomUsuari by remember {
        mutableStateOf("")
    }

    var opcio by remember {
        mutableStateOf(0)
    }

    var clicsRestants by remember {
        mutableStateOf(0)
    }

    var valoracio by remember {
        mutableStateOf("")
    }

    var valorIntroduit by remember {
        mutableStateOf(false)
    }

    var valorFinal by remember {
        mutableStateOf(0)
    }

    /*
    0 Nom
    1 Agafar llimona
    2 Esprem llimona
    3 Beure llimona
    4 Valoració
    5 Got buit
    */

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (opcio) {
            0 -> {
                Text(text = "Introdueix el teu nom")
                Spacer(modifier = Modifier.height(16.dp))
                TextField(
                    value = nomUsuari,
                    onValueChange = {
                        nomUsuari = it
                    },
                    label = {
                        Text("Nom d'usuari")
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {
                    if (nomUsuari.isNotBlank()) {
                        opcio = 1
                    } else {
                        Toast.makeText(context, "Introdueix un nom!", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Continuar")
                }
            }
            1 -> {
                Image(
                    painter = painterResource(R.drawable.lemon_tree),
                    contentDescription = "Llimoner",
                    modifier = Modifier
                        .size(250.dp)
                        .clickable {
                            clicsRestants = Random.nextInt(1, 11)
                            opcio = 2
                        }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Agafa una llimona: $nomUsuari")
            }
            2 -> {
                Image(
                    painter = painterResource(R.drawable.lemon_squeeze),
                    contentDescription = "Esprem la llimona",
                    modifier = Modifier
                    .size(250.dp)
                    .clickable {
                        clicsRestants--
                        if (clicsRestants <= 0) {
                            opcio = 3
                        }
                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Esprem la llimona: $nomUsuari")
            }
            3 -> {
                Image(
                    painter = painterResource(R.drawable.lemon_drink),
                    contentDescription = "Beu la llimonada",
                    modifier = Modifier
                        .size(250.dp)
                        .clickable {
                            opcio = 4
                        }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Beu-te-la: $nomUsuari")
            }
            4 -> {
                Text("Valora la llimonada (1-5 estrelles)")
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = valoracio,
                    onValueChange = {
                        valoracio = it
                    },
                    label = {
                        Text("Valoració (1-5)")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {
                    val num = valoracio.toIntOrNull()
                    if (num in 1..5) {
                        valorIntroduit = true
                        valorFinal = num!!
                        Toast.makeText(context, "Has posat $num estrelles!", Toast.LENGTH_SHORT).show()
                        opcio = 5
                    } else {
                        Toast.makeText(context, "Escriu un número si us plau ", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Enviar valoració")
                }
            }
            5 -> {
                Image(
                    painter = painterResource(R.drawable.lemon_restart),
                    contentDescription = "Got buit",
                    modifier = Modifier
                        .size(250.dp)
                        .clickable {
                            Toast.makeText(context, "Començar de nou $nomUsuari", Toast.LENGTH_SHORT).show()
                            opcio = 1
                        }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Comença de nou $nomUsuari")

                Spacer(modifier = Modifier.height(24.dp))

                if (valorIntroduit) {
                    Text("Has valorat la llimonada amb:")
                    Spacer(modifier = Modifier.height(8.dp))

                    Row {
                        for (i in 1..5) {
                            if (i <= valorFinal) {
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = "Estrella plena",
                                    tint = Gold,
                                    modifier = Modifier.size(40.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Outlined.Star,
                                    contentDescription = "Estrella buida",
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeAppXavierTheme {
        LemonadeApp()
    }
}
