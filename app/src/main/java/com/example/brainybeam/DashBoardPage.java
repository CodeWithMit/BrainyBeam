package com.example.brainybeam;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DashBoardPage extends AppCompatActivity {
    Button btnDeleteProfile, btnLogOut, btnProfile, btnCategory, btnWhishlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dash_board_page);

        btnDeleteProfile = findViewById(R.id.btnDeleteProfile);
        btnLogOut = findViewById(R.id.btnLogOut);
        btnProfile = findViewById(R.id.btnProfile);
        btnCategory = findViewById(R.id.btnCategory);
        btnWhishlist = findViewById(R.id.btnWhishlist);

        btnCategory.setOnClickListener(v -> {
            Intent intent = new Intent(DashBoardPage.this, CategoryActivity.class);
            startActivity(intent);
        });

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(DashBoardPage.this, ProfileActivity.class);
            startActivity(intent);
        });
        btnWhishlist.setOnClickListener(v -> {
            Intent intent = new Intent(DashBoardPage.this, WishlistActivity.class);
            startActivity(intent);
        });

        btnLogOut.setOnClickListener(v -> new MaterialAlertDialogBuilder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out of your account?")
                .setCancelable(false)
                .setPositiveButton("Yes, Logout", (d, which) -> logoutUser())
                .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                .show());

        btnDeleteProfile.setOnClickListener(v -> new MaterialAlertDialogBuilder(this)
                .setTitle("Delete Profile")
                .setMessage("Are you sure you want to Delete your Account?")
                .setCancelable(false)
                .setPositiveButton("Yes, Delete", (d, which) -> deleteProfileFromDatabase())
                .setNegativeButton("Cancel", (d, which) -> d.dismiss())
                .show());
    }

    private void logoutUser() {
        SharedPreferences sharedPreferences = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
        sharedPreferences.edit().clear().apply();

        Toast.makeText(DashBoardPage.this, "Logged Out Successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(DashBoardPage.this, Loginpage.class);
        startActivity(intent);
        finish();
    }

    private void deleteProfileFromDatabase() {
        SharedPreferences sharedPreferences = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
        int userId = sharedPreferences.getInt(ConstantName.COLUMN_ID, -1);

        if (userId != -1) {
            try (SQLiteDatabase db = openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null)) {
                String whereClause = ConstantName.COLUMN_ID + " = ?";
                String[] whereArgs = { String.valueOf(userId) };
                db.delete(ConstantName.TABLE_NAME, whereClause, whereArgs);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        sharedPreferences.edit().clear().apply();

        Toast.makeText(DashBoardPage.this, "Profile Deleted Successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(DashBoardPage.this, Loginpage.class);
        startActivity(intent);
        finish();
    }


}
