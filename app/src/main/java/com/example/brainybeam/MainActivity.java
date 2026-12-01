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

public class MainActivity extends AppCompatActivity {

    private ImageView ivLogo;
    private TextView tvAppName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ivLogo = findViewById(R.id.ivLogo);
        tvAppName = findViewById(R.id.tvAppName);

        ivLogo.animate()
                .alpha(1f)
                .scaleX(20f)
                .scaleY(20f)
                .setDuration(1000)
                .withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        ivLogo.animate()
                                .alpha(1f)
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(1000)
                                .start();
                    }
                })
                .start();
        tvAppName.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1000)
                .setStartDelay(300)
                .setInterpolator(new DecelerateInterpolator())
                .start();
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
        }, 3000);
    }

}
