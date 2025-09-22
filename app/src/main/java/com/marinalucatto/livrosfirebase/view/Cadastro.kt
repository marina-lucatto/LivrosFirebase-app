package com.marinalucatto.livrosfirebase.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.marinalucatto.livrosfirebase.datasource.Authentication
import com.marinalucatto.livrosfirebase.ui.theme.Purple40
import com.marinalucatto.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Cadastro(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmaSenha by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    val auth = Authentication()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFFE8F5E9)
            ) {
                Text(
                    text = "📖 Menu do usuário",
                    modifier = Modifier.padding(16.dp),
                    color = Color(0xFF1B5E20),
                    fontWeight = FontWeight.Bold
                )
                HorizontalDivider(color = Color(0xFF81C784))
                NavigationDrawerItem(
                    label = { Text("Login do Usuário") },
                    selected = false,
                    onClick = { navController.navigate("Login") },
                    icon = { Icon(Icons.Default.Face, contentDescription = null) }
                )
                NavigationDrawerItem(
                    label = { Text("Cadastro do Usuário") },
                    selected = true,
                    onClick = { navController.navigate("Cadastro") },
                    icon = { Icon(Icons.Default.AccountCircle, contentDescription = null) }
                )
            }
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Cadastro de Usuário") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF2E7D32),
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.apply { if (isClosed) open() else close() }
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar(containerColor = Color(0xFF388E3C)) {
                    Text(
                        "Feito com 💚",
                        color = Color.White,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Digite seu email") }
                )
                Spacer(modifier = Modifier.size(12.dp))
                OutlinedTextField(
                    value = senha,
                    onValueChange = { senha = it },
                    label = { Text("Digite sua senha") }
                )
                Spacer(modifier = Modifier.size(12.dp))
                OutlinedTextField(
                    value = confirmaSenha,
                    onValueChange = { confirmaSenha = it },
                    label = { Text("Confirme sua senha") }
                )
                Spacer(modifier = Modifier.size(16.dp))
                Button(
                    onClick = {
                        if (senha == confirmaSenha && email.isNotBlank()) {
                            auth.cadastro(email, senha) { resultado ->
                                if (resultado == "ok") {
                                    navController.navigate("Login")
                                } else {
                                    mensagem = resultado
                                }
                            }
                        } else {
                            mensagem = "Senhas não conferem ou email inválido"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E20),
                        contentColor = Color.White
                    )
                ) {
                    Text("Cadastrar")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(
                    text = mensagem,
                    color = Color(0xFF2E7D32),
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.size(12.dp))
                Text(
                    text = "Faça o Login aqui!",
                    modifier = Modifier.clickable { navController.navigate("Login") },
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}