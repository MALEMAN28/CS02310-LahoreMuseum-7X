package com.example.lahoremeuseum;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private ImageButton btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);
        btnSettings = findViewById(R.id.btnSettings);

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, settingsactivity.class)));


        String email = getIntent().getStringExtra("email");



        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                showList("HOME");
            } else if (id == R.id.nav_search) {
                showList("SEARCH");
            } else {
                showList("BOOKMARKS");
            }

            return true;
        });


        bottomNav.setSelectedItemId(R.id.nav_home);
    }

    private void showList(String mode) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, artifactlistfragment.newInstance(mode))
                .commit();
    }
}