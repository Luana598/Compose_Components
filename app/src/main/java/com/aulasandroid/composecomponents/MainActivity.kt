package com.aulasandroid.composecomponents

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aulasandroid.composecomponents.ui.theme.ComposeComponentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeComponentsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TesteEstadosScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TesteEstadosScreen(modifier: Modifier = Modifier) {
    var backgroundColor by remember{
        mutableStateOf(Color(187, 154, 245, 255))
    }

    Column(
        modifier = modifier
            .background(backgroundColor)
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Váriáveis de estado dos elementos

        //primeira caixa de texto
        var nome by remember {
            mutableStateOf("")
        }

        //segunda caixa de texto
        var idade by remember {
            mutableStateOf("")
        }

        //caixa de texto sublinhada
        var email by remember{
            mutableStateOf("batata@email")
        }

        //checkbox
        var jCompose by remember{
            mutableStateOf(false)
        }

        //checkbox
        var xml by remember{
            mutableStateOf(false)
        }

        //radiobuttons
        var sOperacional by remember{
            mutableStateOf("")
        }

        TextField(
            value = nome,
            onValueChange = {
                    novoValor -> Log.i("teste", novoValor)
                    nome = novoValor
            },

            //teclado em caixa alta
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters
            ),

            //inserindo placeholder na caixa de texto
            placeholder = {
                Text(text = "insira seu nome e sobrenome")
            },

            label = {
                Text(text = "nome completo:")
            },
            //inserindo ícone com o imageVector
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "person icon",
                    tint = Color(137, 86, 227, 255)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "person icon",
                    tint = Color(137, 86, 227, 255)
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = idade,
            onValueChange = {
                    novoValor -> Log.i("teste", novoValor)
                    idade = novoValor
            },

            //inserindo placeholder na caixa de texto
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

//            label = {
//                Text(text = "idade:")
//            },

            placeholder = {
                Text(text = "insira seu nome e sobrenome")
            },

            colors = TextFieldDefaults.colors(
                focusedTextColor = Color(137, 86, 227, 255),
                unfocusedTextColor = Color(137, 86, 227, 255),
                unfocusedPlaceholderColor = Color(175, 84, 196, 255)
            ),
            singleLine = true,
            shape = RoundedCornerShape(topEnd = 20.dp, bottomStart = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "email")
            },
            placeholder = {
                Text(text = "digite seu email")
            },

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(137, 86, 227, 255),
                unfocusedTextColor = Color(63, 81, 181, 255),
                unfocusedPlaceholderColor = Color(137, 86, 227, 255)
            )
        )

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = jCompose,
                onCheckedChange = {jCompose = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(137, 86, 227, 255),
                    uncheckedColor = Color(137, 86, 227, 255)
                )
            )

            Text(text = "Jetpack Compose")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = xml,
                onCheckedChange = {xml = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(137, 86, 227, 255),
                    uncheckedColor = Color(137, 86, 227, 255)
                )
            )
            Text(text = "XML")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "android",
                onClick = { sOperacional = "android" }
            )

            Text(text = "Android")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "ios",
                onClick = { sOperacional = "ios" }
            )

            Text(text = "IOS")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = sOperacional == "wPhone",
                onClick = { sOperacional = "wPhone" }
            )

            Text(text = "Windows Phone")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {backgroundColor = Color(151, 153, 255, 185) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(137, 86, 227, 255),
                    contentColor = Color(219, 198, 255, 255)
                ),
                border = BorderStroke(4.dp, color = Color(164, 128, 239, 255)),
                shape = RoundedCornerShape(topEnd = 10.dp, bottomStart = 10.dp)


            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star icon"
                )
                Text(text = "first color")
            }

            OutlinedButton(
                onClick = {backgroundColor = Color(187, 154, 245, 255) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(137, 86, 227, 255),
                    contentColor = Color(219, 198, 255, 255)
                ),
                border = BorderStroke(4.dp, color = Color(164, 128, 239, 255)),
                shape = RoundedCornerShape(topEnd = 10.dp, bottomStart = 10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star icon"
                )
                Text(text = "second color")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            var favorite  by remember{
                mutableStateOf(false)
            }
            if (favorite){
                Icon(
                    modifier = Modifier.clickable{
                        favorite = false
                    },
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "favorite icon"
                )
            } else{
                Icon(
                    modifier = Modifier.clickable{
                        favorite = true
                    },
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "favorite icon"
                )
            }

        }

    }
}
