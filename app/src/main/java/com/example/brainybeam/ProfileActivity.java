package com.example.brainybeam;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    EditText etName,etEmail,etContact,etPassword,etConfirmPassword;
    Button btnEditProfile,btnUpdateProfile;
    SQLiteDatabase db;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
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
        db = openOrCreateDatabase(ConstantName.DATABASE_NAME, MODE_PRIVATE, null);
        sharedPreferences = getSharedPreferences(ConstantName.SHARED_PREF_NAME, MODE_PRIVATE);
        editor = sharedPreferences.edit();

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
        etConfirmPassword.setText(sp.getString(ConstantName.COLUMN_PASSWORD, ""));
        setdata(false);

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
            }else{
                int ID=sp.getInt(ConstantName.COLUMN_ID, 0);
                ContentValues values= new ContentValues();
                values.put(ConstantName.COLUMN_NAME, name);
                values.put(ConstantName.COLUMN_EMAIL, email);
                values.put(ConstantName.COLUMN_CONTACT, contact);
                values.put(ConstantName.COLUMN_PASSWORD, password);
                String SearchQuery = "SELECT " +
                        ConstantName.COLUMN_EMAIL + ", " +
                        ConstantName.COLUMN_CONTACT +
                        " FROM " + ConstantName.TABLE_NAME +
                        " WHERE (" +
                        ConstantName.COLUMN_EMAIL + " = ? OR " +
                        ConstantName.COLUMN_CONTACT + " = ?" +
                        ") AND " +
                        ConstantName.COLUMN_ID + " != ? LIMIT 1";

                String[] searchArgs = {
                        email,
                        contact,
                        String.valueOf(ID)
                };
                try (Cursor cursor = db.rawQuery(SearchQuery, searchArgs)) {
                    if (cursor.getCount() > 0) {
                        if (cursor.moveToFirst()) {
                            String emailFromDB = cursor.getString(cursor.getColumnIndexOrThrow(ConstantName.COLUMN_EMAIL));
                            String contactFromDB = cursor.getString(cursor.getColumnIndexOrThrow(ConstantName.COLUMN_CONTACT));
                            if (email.equals(emailFromDB)) {
                                etEmail.setError("Email already exists");
                                etEmail.requestFocus();
                                return;
                            }
                            if (contact.equals(contactFromDB)) {
                                etContact.setError("Contact already exists");
                                etContact.requestFocus();
                                return;
                            }
                        }
                    }
                }
                db.update(ConstantName.TABLE_NAME, values, ConstantName.COLUMN_ID + " = ?", new String[]{String.valueOf(ID)});
                editor.putString(ConstantName.COLUMN_NAME, name);
                editor.putString(ConstantName.COLUMN_EMAIL, email);
                editor.putString(ConstantName.COLUMN_CONTACT, contact);
                editor.putString(ConstantName.COLUMN_PASSWORD, password);
                editor.apply();
                Toast.makeText(this, "Update Successfully", Toast.LENGTH_SHORT).show();
                setdata(false);
                btnUpdateProfile.setVisibility(View.GONE);
                btnEditProfile.setVisibility(View.VISIBLE);
                etConfirmPassword.setVisibility(View.GONE);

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
    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}