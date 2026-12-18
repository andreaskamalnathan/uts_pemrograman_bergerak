package com.unsia.stockflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {

    public static final String EXTRA_FULL_NAME = "extra_full_name";
    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etLoginUsername);
        etPassword = findViewById(R.id.etLoginPassword);
        spStatus = findViewById(R.id.spLoginStatus);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        MaterialButton btnReset = findViewById(R.id.btnLoginReset);
        TextView tvGoToRegister = findViewById(R.id.tvGoToRegister);

        String[] statusList = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> handleLogin());

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isValidAdminCred = username.equalsIgnoreCase("admin") && password.equals("admin123");
        boolean isValidUserCred = username.equalsIgnoreCase("user") && password.equals("user123");

        if (isValidAdminCred || isValidUserCred) {
            String fullName = isValidAdminCred ? "Budi Santoso" : "Rina Wijaya";

            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra(EXTRA_FULL_NAME, fullName);
            intent.putExtra(EXTRA_USERNAME, username.toLowerCase());
            intent.putExtra(EXTRA_STATUS, status);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(
                    this,
                    "Login gagal! Periksa kembali username dan password Anda.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
