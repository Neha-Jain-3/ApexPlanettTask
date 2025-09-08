package com.example.apexplanettask // Make sure this package name matches yours

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val resultTextView = findViewById<TextView>(R.id.result_textview)

        // Setup Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        // Make the API call
        apiService.getPosts().enqueue(object : Callback<List<Post>> {
            // This function runs if the API call is successful
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                if (response.isSuccessful) {
                    val posts = response.body()
                    if (!posts.isNullOrEmpty()) {
                        // Display the title of the first post
                        resultTextView.text = posts[0].title
                    } else {
                        resultTextView.text = "No posts found."
                    }
                } else {
                    resultTextView.text = "Response was not successful."
                }
            }

            // This function runs if the API call fails (e.g., no internet)
            // THIS IS YOUR ERROR HANDLING
            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                resultTextView.text = "API Call Failed: ${t.message}"
                Log.e("API_FAILURE", "Error: ", t)
            }
        })
    }
}