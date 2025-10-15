package com.post.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ambil tombol dari XML
        val buttonKucing1 = findViewById<Button>(R.id.btnKucing1)
        val buttonKucing2 = findViewById<Button>(R.id.btnKucing2)
        val buttonKucing3 = findViewById<Button>(R.id.btnKucing3)

        // Tambahkan aksi
        buttonKucing1.setOnClickListener {
            Toast.makeText(this, "Ini Kucing Oren Lucu ", Toast.LENGTH_SHORT).show()
        }
        buttonKucing2.setOnClickListener {
            Toast.makeText(this, "Ini Kucing Putih Imut ", Toast.LENGTH_SHORT).show()
        }
        buttonKucing3.setOnClickListener {
            Toast.makeText(this, "Ini Kucing Hitam Elegan ", Toast.LENGTH_SHORT).show()
        }
    }
}
