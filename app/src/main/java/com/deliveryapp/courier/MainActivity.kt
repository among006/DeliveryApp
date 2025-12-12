package com.deliveryapp.courier

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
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
import com.deliveryapp.courier.ui.theme.DeliveryCourierAppTheme
import com.google.gson.Gson
import retrofit2.Callback
import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    private lateinit var api: ApiService
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val text = findViewById<TextView> (R.id.textView4)
        val btnChange = findViewById<Button>(R.id.button)
        val retrofit = Retrofit.Builder()
            .baseUrl("https://example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        api = retrofit.create(ApiService::class.java)


        btnChange.setOnClickListener {
            text.text = "Делаю запрос..."
            val call = api.getHello()
            call.enqueue(object : Callback<String>{
                override fun onResponse(call: Call<String>, response: Response<String>){
                    if (response.isSuccessful){
                        val body = response.body()
                        text.text = "Ответ сервера: $body"
                    } else {
                        text.text = "Ошибка ${response.code()}"
                    }
                }

                override fun onFailure(call: Call<String>, t: Throwable) {
//                    text.text = "Ошюика сети: ${t.message}"
                }
            })
        }

        text.setOnClickListener {
            btnChange.text = "Booo!"
        }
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
    DeliveryCourierAppTheme {
        Greeting("Android")
    }
}