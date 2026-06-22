package com.example.quoteoftheday

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quoteoftheday.domain.model.Quote
import com.example.quoteoftheday.ui.FavoriteScreen
import com.example.quoteoftheday.ui.viewmodel.QuoteViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController =
                rememberNavController()

            NavHost(
                navController = navController,
                startDestination = Screen.Main.route
            ) {

                composable(
                    Screen.Main.route
                ) {
                    MainScreen(
                        navController = navController
                    )
                }

                composable(
                    Screen.Favorite.route
                ) {
                    FavoriteScreen(
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    navController: NavController,
    viewModel: QuoteViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Quote Of The Day",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(Modifier.height(16.dp))

            if (state.isError != null) {
                Text("Cannot get the Data")
            }

            if (state.isLoading == true) {
                CircularProgressIndicator()
            }

            if (state.isError == null && state.isLoading == false && state.isSuccess == true) {
                state.let {
                    CardQuote(
                        quote = it.quote!!,
                        onSaveFavorite = { quote ->
                            viewModel.saveFavoriteQuote(quote)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {
                    viewModel.getQuoteOfTheDay()
                }
            ) {
                Text("Refresh")
            }

            Spacer(
                modifier = Modifier.width(8.dp)
            )

            Button(
                onClick = {
                    navController.navigate(
                        Screen.Favorite.route
                    )
                }
            ) {
                Text("Favorites")
            }
        }
    }
}

@Composable
fun CardQuote(
    quote: Quote,
    onSaveFavorite: (Quote) -> Unit,
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
) {
    val context = LocalContext.current

    var isFavorite by remember {
        mutableStateOf(false)
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = quote.body,
                style = TextStyle(
                    fontSize = 18.sp
                ),
                modifier = modifier
            )
        }
        Text(
            text = "~ ${quote.author}",
            modifier = modifier
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button(
                onClick = {
                    onSaveFavorite(quote)
                    isFavorite = true
                    Toast
                        .makeText(
                            context,
                            "Quote added to favorite db",
                            Toast.LENGTH_SHORT
                        )
                        .show()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red.copy(alpha = 0.5f),
                )
            ) {
                Text("Save Favorite")
                Spacer(Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favorite",
                    tint =
                        if (isFavorite)
                            Color.Cyan
                        else
                            Color.Gray
                )
            }
        }
        Spacer(Modifier.height(8.dp))

    }

}



sealed class Screen(
    val route: String
) {
    data object Main : Screen("main")
    data object Favorite : Screen("favorite")
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    QuoteofTheDayTheme {
//        MainScreen("Android")
//    }
//}