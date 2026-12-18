package com.unsia.stockflow;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUsername = findViewById(R.id.etRegisterUsername);
        EditText etPassword = findViewById(R.id.etRegisterPassword);
        Spinner spStatus = findViewById(R.id.spRegisterStatus);
        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        MaterialButton btnReset = findViewById(R.id.btnRegisterReset);
        TextView tvGoToLogin = findViewById(R.id.tvGoToLogin);

        String[] statusList = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {
        });

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvGoToLogin.setOnClickListener(v -> finish());
    }
}
