package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.util.InsetsHelper;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** 本地注册页，校验非空、长度、两次密码一致与用户名重复。 */
public class RegisterActivity extends AppCompatActivity {
    private TextInputLayout usernameLayout;
    private TextInputLayout passwordLayout;
    private TextInputLayout confirmLayout;
    private TextInputEditText usernameEdit;
    private TextInputEditText passwordEdit;
    private TextInputEditText confirmEdit;
    private DatabaseHelper database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        InsetsHelper.applySystemBars(findViewById(R.id.root_register));
        database = DatabaseHelper.getInstance(this);

        usernameLayout = findViewById(R.id.til_register_username);
        passwordLayout = findViewById(R.id.til_register_password);
        confirmLayout = findViewById(R.id.til_register_confirm);
        usernameEdit = findViewById(R.id.et_register_username);
        passwordEdit = findViewById(R.id.et_register_password);
        confirmEdit = findViewById(R.id.et_register_confirm);
        Button registerButton = findViewById(R.id.btn_register);
        TextView loginLink = findViewById(R.id.tv_to_login);

        registerButton.setOnClickListener(v -> attemptRegister());
        loginLink.setOnClickListener(v -> finish());
    }

    private void attemptRegister() {
        usernameLayout.setError(null);
        passwordLayout.setError(null);
        confirmLayout.setError(null);
        String username = textOf(usernameEdit).trim();
        String password = textOf(passwordEdit);
        String confirm = textOf(confirmEdit);

        if (username.isEmpty()) {
            showError(usernameLayout, usernameEdit, R.string.error_username_empty);
            return;
        }
        if (username.length() < 2 || username.length() > 20) {
            showError(usernameLayout, usernameEdit, R.string.error_username_length);
            return;
        }
        if (database.isUsernameExists(username)) {
            showError(usernameLayout, usernameEdit, R.string.error_username_exists);
            return;
        }
        if (password.length() < 6 || password.length() > 20) {
            showError(passwordLayout, passwordEdit, R.string.error_password_length);
            return;
        }
        if (!password.equals(confirm)) {
            showError(confirmLayout, confirmEdit, R.string.error_password_mismatch);
            return;
        }

        long userId = database.registerUser(username, password);
        if (userId == -1) {
            showError(usernameLayout, usernameEdit, R.string.error_register_failed);
            return;
        }
        Toast.makeText(this, R.string.register_success, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra("username", username);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    private void showError(TextInputLayout layout, TextInputEditText editText, int messageRes) {
        layout.setError(getString(messageRes));
        editText.requestFocus();
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString();
    }
}
