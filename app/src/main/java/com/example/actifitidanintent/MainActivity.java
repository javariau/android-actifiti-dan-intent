package com.example.actifitidanintent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        getSupportActionBar().setTitle("Actifity utama ");
    }
    public void bukakedua (View view){
        EditText txtpesan = findViewById(R.id.txtpesan);
        String data = txtpesan.getText().toString();
//        ini adalah cara untuk menghubungkan actifiti utama dan kedua lihat syntax dan pahami logikanya
        Intent open = new Intent(this,secondActivity.class);
//        disini usdfsafd harus di atas startnya
        open.putExtra("pesan",data);
        startActivity(open);
    }
}