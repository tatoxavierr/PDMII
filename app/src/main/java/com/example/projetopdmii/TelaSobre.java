package com.example.projetopdmii;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class TelaSobre extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_sobre);

        drawerLayout = findViewById(R.id.iddrawer);
        toolbar = findViewById(R.id.toolbarSobre);
        navigationView = findViewById(R.id.idnavigation);

        DrawerHelper.setupDrawer(this, drawerLayout, toolbar, navigationView, R.id.idsobre);
    }
}
