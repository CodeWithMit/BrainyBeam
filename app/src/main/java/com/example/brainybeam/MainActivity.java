package com.example.brainybeam;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;

public class MainActivity extends AppCompatActivity {

    private ImageView ivLogo;
    private TextView tvAppName;
    private  int DurationLogo=1200,DurationText=1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ivLogo = findViewById(R.id.ivLogo);
        tvAppName = findViewById(R.id.tvAppName);

        ivLogo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(DurationLogo)
                .setInterpolator(new FastOutLinearInInterpolator())
                .start();

        tvAppName.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(DurationText)
                .setStartDelay(300)
                .setInterpolator(new DecelerateInterpolator())
                .start();


        // Delay navigation until splash screen animation finishes
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences sharedPreferences = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
            String name = sharedPreferences.getString(ConstantName.COLUMN_NAME, "");

            Intent intent;
            if (name.isEmpty()) {
                intent = new Intent(MainActivity.this, Loginpage.class);
            } else {
                intent = new Intent(MainActivity.this, DashBoardPage.class);
            }
            startActivity(intent);
            finish();
        }, 2200);
    }

}
