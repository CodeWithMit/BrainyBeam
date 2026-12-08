package com.example.brainybeam;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    EditText etName,etEmail,etContact,etPassword,etConfirmPassword;
    Button btnEditProfile,btnUpdateProfile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etName=findViewById(R.id.etName_Profile);
        etEmail=findViewById(R.id.etEmail_Profile);
        etContact=findViewById(R.id.etContact_Profile);
        etPassword=findViewById(R.id.etPassword_Profile);
        etConfirmPassword=findViewById(R.id.etConfirmPassword_Profile);

        btnEditProfile=findViewById(R.id.btnEditProfile);
        btnUpdateProfile=findViewById(R.id.btnUpdateProfile);
        SharedPreferences sp = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);

        etName.setText(sp.getString(ConstantName.COLUMN_NAME, ""));
        etEmail.setText(sp.getString(ConstantName.COLUMN_EMAIL, ""));
        etContact.setText(sp.getString(ConstantName.COLUMN_CONTACT, ""));
        etPassword.setText(sp.getString(ConstantName.COLUMN_PASSWORD, ""));


        btnEditProfile.setOnClickListener(view -> {
            setdata(true);
            btnEditProfile.setVisibility(View.GONE);
            btnUpdateProfile.setVisibility(View.VISIBLE);
            etConfirmPassword.setVisibility(View.VISIBLE);
        });
        btnUpdateProfile.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String contact = etContact.getText().toString();
            String password = etPassword.getText().toString();
            String confirmPassword = etConfirmPassword.getText().toString();
            if(name.isEmpty() || name.length()<3){
                etName.setError("Please enter your name");
                etName.requestFocus();
                return;
            }
            if(email.isEmpty()){
                etEmail.setError("Please enter your email");
                etEmail.requestFocus();
                return;
            }
            if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                etEmail.setError("Please enter a valid email");
                etEmail.requestFocus();
                return;
            }
            if(contact.isEmpty()){
                etContact.setError("Please enter your contact number");
                etContact.requestFocus();
                return;
            }
            if(contact.length()!=10){
                etContact.setError("Please enter a valid contact number");
                etContact.requestFocus();
                return;
            }
            if(password.isEmpty()){
                etPassword.setError("Please enter your password");
                etPassword.requestFocus();
                return;
            }
            if(password.length() < 8){
                etPassword.setError("Password must be at least 8 characters long");
                etPassword.requestFocus();
                return;
            }
            if(confirmPassword.isEmpty()){
                etConfirmPassword.setError("Please enter your confirm password");
                etConfirmPassword.requestFocus();
                return;
            }
            if(!password.equals(confirmPassword)){
                etConfirmPassword.setError("Password does not match");
                etConfirmPassword.requestFocus();
                return;
            }
        });

    }
    private void setdata(Boolean b){
        etName.setEnabled(b);
        etEmail.setEnabled(b);
        etContact.setEnabled(b);
        etPassword.setEnabled(b);
        etConfirmPassword.setEnabled(b);
    }
}