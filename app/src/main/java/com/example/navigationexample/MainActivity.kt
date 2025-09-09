package com.example.navigationexample

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navigationexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val launcherToThirdActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            result ->
        if (result.resultCode == RESULT_OK){
            val data = result.data

            val name = data?.getStringExtra("new_name")

            binding.txtOne.text = "Updated Main Activity ${name}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        with(binding){
            txtOne.text = "Selamat Datang"
            btnNext.setOnClickListener {
                txtOne.text = "Mamah Papah, saya diklik :("
                val intent = Intent(this@MainActivity, SecondActivity::class.java)
                intent.putExtra("name", "Zayyan")
                startActivity(intent)
            }

            btnToThird.setOnClickListener {
                val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)
                launcherToThirdActivity.launch(intentToThirdActivity)
            }
        }
    }
}