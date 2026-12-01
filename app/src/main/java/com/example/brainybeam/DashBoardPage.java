package com.example.brainybeam;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DashBoardPage extends AppCompatActivity {
    Button btnDeleteProfile,btnLogOut,btnProfile,btnCategory,btnWhishlist;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dash_board_page);
        btnDeleteProfile=findViewById(R.id.btnDeleteProfile);
        btnLogOut=findViewById(R.id.btnLogOut);
        btnProfile=findViewById(R.id.btnProfile);
        btnCategory=findViewById(R.id.btnCategory);
        btnWhishlist=findViewById(R.id.btnWhishlist);

        btnLogOut.setOnClickListener(v -> {
            AlertDialog dialog =new MaterialAlertDialogBuilder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to log out of your account?")
                    .setCancelable(false)
                    .setPositiveButton("Yes, Logout", (d, which) -> {

                        SharedPreferences sharedPreferences = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
                        SharedPreferences.Editor editor=sharedPreferences.edit();
                        editor.clear();
                        editor.apply();
                        Toast.makeText(DashBoardPage.this, "Logged Out Successfully", Toast.LENGTH_SHORT).show();
                        Intent intent=new Intent(DashBoardPage.this,Loginpage.class);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancel", (d, which) -> {
                        d.dismiss();
                    })
                    .show();
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(ContextCompat.getColor(this,R.color.primary_blue));
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(ContextCompat.getColor(this,R.color.text_primary));
        });
    }
}