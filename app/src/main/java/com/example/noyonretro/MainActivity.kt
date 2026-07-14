package com.example.noyonretro

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.noyonretro.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var api: PostInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        api = Instance.getRetrofitInstance().create(PostInterface::class.java)

        lifecycleScope.launch {

            val response = api.getPosts()

            if (response.isSuccessful) {

                val data = response.body()

                binding.textID.text = data?.get(0)?.id.toString()

                binding.textTitle.text = data?.get(0)?.title

                binding.Body.text = data?.get(0)?.body

            }
        }
    }
}