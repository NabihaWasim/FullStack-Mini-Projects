
package com.example.aitextsummarizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aitextsummarizer.ui.theme.AITextSummarizerTheme
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Call
import okhttp3.Callback
import okhttp3.Response
import java.io.IOException

private val client = OkHttpClient()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AITextSummarizerTheme {
                SummarizerScreen()
            }
        }
    }
}

@Composable
fun SummarizerScreen() {

    var inputText by remember { mutableStateOf("") }
    var summaryText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text(
                text = "AI Text Summarizer",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Turn long messages into clear summaries."
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                label = { Text("Write your message") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (inputText.isBlank()) {
                        summaryText = "Please enter some text first."
                    } else {

                        isLoading = true
                        summaryText = "Generating summary..."

                        val requestBody = inputText.toRequestBody(
                            "text/plain; charset=utf-8".toMediaType()
                        )

                        val request = Request.Builder()
                            .url("http://10.0.2.2:8080/api/summarize")
                            .post(requestBody)
                            .build()

                        client.newCall(request).enqueue(object : Callback {

                            override fun onFailure(call: Call, e: IOException) {
                                summaryText = "Error: ${e.message}"
                                isLoading = false
                            }

                            override fun onResponse(call: Call, response: Response) {
                                val result = response.body?.string().orEmpty()

                                summaryText = if (response.isSuccessful) {
                                    result
                                } else {
                                    "Server error: ${response.code} - $result"
                                }

                                isLoading = false
                            }
                        })
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Summarize")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Your Summary",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = summaryText.ifEmpty {
                    "Your result will appear here."
                }
            )
        }
    }
}


/*Urban forests play an important role in improving the quality of life in cities.
 Trees absorb carbon dioxide, release oxygen, reduce air pollution and provide shade
 during hot weather. They also help control rainwater, reduce flooding and create
 habitats for birds and other wildlife. Despite these benefits, rapid urbanisation
 often leads to the removal of trees to make space for buildings and roads. Cities
 should therefore invest in planting native trees, protecting existing green spaces
 and encouraging communities to participate in environmental conservation. A greener
 urban environment can improve public health, reduce temperatures and make cities more
  sustainable for future generations.
 */