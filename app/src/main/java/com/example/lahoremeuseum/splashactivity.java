package com.example.lahoremeuseum;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class splashactivity extends AppCompatActivity {

    private ImageView ivLogo;
    private TextView tvAppName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        ivLogo = findViewById(R.id.ivLogo);
        tvAppName = findViewById(R.id.tvAppName);

        ivLogo.setScaleX(0.5f);
        ivLogo.setScaleY(0.5f);
        ivLogo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(1000).start();
        tvAppName.animate().alpha(1f).setStartDelay(600).setDuration(800).start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> openNextScreen(), 2500);
    }

    private void openNextScreen() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        Intent intent;
        if (user != null) {
            intent = new Intent(this, MainActivity.class);
            intent.putExtra("email", user.getEmail());
        } else {
            intent = new Intent(this, loginactivity.class);
        }

        startActivity(intent);
        finish();
    }
}