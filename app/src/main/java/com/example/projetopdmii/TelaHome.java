package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class TelaHome extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_home);

        drawerLayout = findViewById(R.id.iddrawer);
        toolbar = findViewById(R.id.toolbarHome);
        navigationView = findViewById(R.id.idnavigation);

        DrawerHelper.setupDrawer(this, drawerLayout, toolbar, navigationView, R.id.idhome);

        findViewById(R.id.cardHomeMusica).setOnClickListener(v -> {
            startActivity(new Intent(TelaHome.this, Tela02.class));
        });

        findViewById(R.id.cardHomeSlides).setOnClickListener(v -> {
            startActivity(new Intent(TelaHome.this, Tela03.class));
        });

        findViewById(R.id.cardHomeQuiz).setOnClickListener(v -> {
            startActivity(new Intent(TelaHome.this, TelaQuiz.class));
        });

        findViewById(R.id.cardHomeSobre).setOnClickListener(v -> {
            startActivity(new Intent(TelaHome.this, TelaSobre.class));
        });
    }
}
