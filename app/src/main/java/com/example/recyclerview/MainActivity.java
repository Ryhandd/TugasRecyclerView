package com.example.recyclerview;

import androidx.appcompat.app.AppCompatActivity; 
import androidx.recyclerview.widget.LinearLayoutManager; 
import androidx.recyclerview.widget.RecyclerView; 

import android.os.Bundle; 

import java.util.ArrayList; 
import java.util.List; 

import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity { 
    RecyclerView recyclerView; 
    MahasiswaAdapter adapter; 
    List<Mahasiswa> listMahasiswa; 
    @Override 
    protected void onCreate(Bundle savedInstanceState) { 
        super.onCreate(savedInstanceState); 
        setContentView(R.layout.activity_main); 
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(ContextCompat.getColor(this, R.color.blue_dark));
        }
        recyclerView = findViewById(R.id.recyclerViewMahasiswa); 
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); 
        listMahasiswa = new ArrayList<>(); 
        listMahasiswa.add(new Mahasiswa("2201001", "Michael Palar", "Teknik Informatika", R.drawable.foto1));
        listMahasiswa.add(new Mahasiswa("2201002", "I Nyomana Tirta", "Teknik Informatika", R.drawable.foto2));
        listMahasiswa.add(new Mahasiswa("2201003", "Citra Mapalie", "Sistem Informasi", R.drawable.foto3));
        adapter = new MahasiswaAdapter(listMahasiswa); 
        recyclerView.setAdapter(adapter); 
    } 
} 