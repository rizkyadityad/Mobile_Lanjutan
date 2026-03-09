package pnm.ti.myheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import pnm.ti.myheroes.ui.theme.MyHeroesTheme
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyHeroesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        RetrofitAPI.service.getHeroes().enqueue(object: Callback<List<hero>> {

            //if success
            override fun onResponse(
                call: Call<List<hero>?>,
                response: Response<List<hero>?>
            ) {
                val myHeroes = response.body()
                if (myHeroes != null) {
                    for (hero in myHeroes) {

                    }
                }

            }


            //if failed
            override fun onFailure(
                call: Call<List<hero>?>,
                t: Throwable
            ) {
                println("Error: ${t.message}")
            }

        })

    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyHeroesTheme {
        Greeting("Android")
    }
}