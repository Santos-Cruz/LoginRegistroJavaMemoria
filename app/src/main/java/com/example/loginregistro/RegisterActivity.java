package com.example.loginregistro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import android.app.Activity;

public class RegisterActivity extends Activity {

    private EditText editNomeRegistro, editEmailRegistro, editSenhaRegistro;
    private Button btnRegistrar, btnVoltarLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editNomeRegistro = findViewById(R.id.editNomeRegistro);
        editEmailRegistro = findViewById(R.id.editEmailRegistro);
        editSenhaRegistro = findViewById(R.id.editSenhaRegistro);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnVoltarLogin = findViewById(R.id.btnVoltarLogin);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());

        btnVoltarLogin.setOnClickListener(v -> finish());
    }

    private void registrarUsuario() {
        String nome = editNomeRegistro.getText().toString().trim();
        String email = editEmailRegistro.getText().toString().trim();
        String senha = editSenhaRegistro.getText().toString().trim();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        UserMemory.nome = nome;
        UserMemory.email = email;
        UserMemory.senha = senha;

        Toast.makeText(this, "Registro realizado com sucesso", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
