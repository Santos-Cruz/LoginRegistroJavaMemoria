package com.example.loginregistro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import android.app.Activity;

public class WelcomeActivity extends Activity {

    private TextView textBoasVindas;
    private Button btnSair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        textBoasVindas = findViewById(R.id.textBoasVindas);
        btnSair = findViewById(R.id.btnSair);

        if (UserMemory.nome != null && !UserMemory.nome.isEmpty()) {
            textBoasVindas.setText("Bem-vindo, " + UserMemory.nome + "!");
        }

        btnSair.setOnClickListener(v -> finish());
    }
}
