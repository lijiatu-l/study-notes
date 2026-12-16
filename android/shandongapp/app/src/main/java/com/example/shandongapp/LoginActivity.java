package com.example.shandongapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shandongapp.data.DatabaseHelper;
import com.example.shandongapp.model.User;
import com.example.shandongapp.util.InsetsHelper;
import com.example.shandongapp.util.SessionManager;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** 本地账号登录，成功后保存用户 id 与用户名。 */
public class LoginActivity extends AppCompatActivity {
    private TextInputLayout usernameLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText usernameEdit;
    private TextInputEditText passwordEdit;
    private DatabaseHelper database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        InsetsHelper.applySystemBars(findViewById(R.id.root_login));

        database = DatabaseHelper.getInstance(this);
        usernameLayout = findViewById(R.id.til_login_username);
        passwordLayout = findViewById(R.id.til_login_password);
        usernameEdit = findViewById(R.id.et_login_username);
        passwordEdit = findViewById(R.id.et_login_password);
        Button loginButton = findViewById(R.id.btn_login);
        TextView registerLink = findViewById(R.id.tv_to_register);

        String prefill = getIntent().getStringExtra("username");
        if (prefill != null) usernameEdit.setText(prefill);

        loginButton.setOnClickListener(v -> attemptLogin());
        registerLink.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        usernameLayout.setError(null);
        passwordLayout.setError(null);
        String username = textOf(usernameEdit).trim();
        String password = textOf(passwordEdit);
        if (username.isEmpty()) {
            usernameLayout.setError(getString(R.string.error_username_empty));
            usernameEdit.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            passwordLayout.setError(getString(R.string.error_password_empty));
            passwordEdit.requestFocus();
            return;
        }

        User user = database.authenticate(username, password);
        if (user == null) {
            passwordLayout.setError(getString(R.string.error_login_failed));
            return;
        }
        new SessionManager(this).saveLogin(user);
        Toast.makeText(this, getString(R.string.welcome_user, user.getUsername()),
                Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString();
    }
}
