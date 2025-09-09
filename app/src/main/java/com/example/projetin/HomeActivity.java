package com.example.projetin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Inicializa os botões
        Button buttonCadastrar = findViewById(R.id.buttonCadastrar);
        Button buttonExibir = findViewById(R.id.buttonExibir);

        // Ação do botão Cadastrar
        buttonCadastrar.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Ação do botão Exibir
        buttonExibir.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ExibicaoActivity.class);
            // Passa os dados, se existirem, da MainActivity
            intent.putExtras(getIntent().getExtras());
            startActivity(intent);
        });
    }
}