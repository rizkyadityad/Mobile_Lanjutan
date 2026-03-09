package pnm.ti.myheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import pnm.ti.myheroes.ui.theme.MyHeroesTheme

class PotterActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val characters = remember { mutableStateListOf<Character>() }

            LaunchedEffect(Unit) {
                try {
                    val response = RetrofitAPI.potterService.getCharacters()
                    characters.addAll(response)

                } catch (e: Exception) {
                    println(e.message)
                }
            }

            MyHeroesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CharacterListScreen(
                        characters = characters,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterListScreen(characters: List<Character>, modifier: Modifier = Modifier) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        items(characters) { character ->
            CharacterItem(character)
        }

    }

}

@Composable
fun CharacterItem(character: Character) {

    Card(modifier = Modifier.fillMaxWidth()) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {

            AsyncImage(
                model = character.image,
                contentDescription = character.fullName,
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 16.dp)
            )

            Column {

                Text(text = character.fullName ?: "Unknown")

                Text(text = character.hogwartsHouse ?: "No House")

            }
        }
    }
}