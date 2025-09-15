package com.marinalucatto.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.marinalucatto.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.marinalucatto.livrosfirebase.view.descricaoTarefa
import com.marinalucatto.tarefafirebase.view.CadastroLivros
import com.marinalucatto.tarefafirebase.view.ListaLivros


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {
                val navController = rememberNavController()
                NavHost(navController, startDestination = "CadastroLivros") {
                    composable(route="CadastroLivros") {
                        CadastroLivros(navController)
                    }
                    composable(route = "ListaLivros"){
                        ListaLivros(navController)
                    }
                    composable("exibirDescricao/{titulo}/{genero}/{autor}/{descricao}") {
                        descricaoTarefa(navController = navController,
                                        titulo = it.arguments?.getString("titulo") ?: "",
                                        genero = it.arguments?.getString("genero") ?: "",
                                        autor = it.arguments?.getString("autor") ?: "",
                                        descricao = it.arguments?.getString("descricao") ?: "",

                            )
                    }
                }
            }
        }
    }
}


