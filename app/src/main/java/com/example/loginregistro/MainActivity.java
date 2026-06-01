package com.example.loginregistro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import android.app.Activity;

public class MainActivity extends Activity {

    private EditText editEmailLogin, editSenhaLogin;
    private Button btnEntrar, btnIrRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editEmailLogin = findViewById(R.id.editEmailLogin);
        editSenhaLogin = findViewById(R.id.editSenhaLogin);
        btnEntrar = findViewById(R.id.btnEntrar);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        btnEntrar.setOnClickListener(v -> fazerLogin());

        btnIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void fazerLogin() {
        String email = editEmailLogin.getText().toString().trim();
        String senha = editSenhaLogin.getText().toString().trim();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha e-mail e senha", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!UserMemory.usuarioRegistrado()) {
            Toast.makeText(this, "Nenhum usuário registrado ainda", Toast.LENGTH_SHORT).show();
            return;
        }

        if (email.equals(UserMemory.email) && senha.equals(UserMemory.senha)) {
            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "E-mail ou senha incorretos", Toast.LENGTH_SHORT).show();
        }
    }
}
