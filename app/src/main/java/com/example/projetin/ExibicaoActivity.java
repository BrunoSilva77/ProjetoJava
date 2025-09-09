package com.example.projetin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class ExibicaoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exibicao);

        // Recupera os dados da Intent
        Intent intent = getIntent();
        String nome = intent.getStringExtra("NOME");
        int idade = intent.getIntExtra("IDADE", -1);
        String email = intent.getStringExtra("EMAIL");
        String telefone = intent.getStringExtra("TELEFONE");
        String endereco = intent.getStringExtra("ENDERECO");
        String profissao = intent.getStringExtra("PROFISSAO");

        // Configura o painel de tabela
        LinearLayout tabelaLayout = findViewById(R.id.tabelaLayout);

        // Verifica se há dados válidos
        if (nome == null || idade == -1 || email == null || telefone == null ||
                endereco == null || profissao == null) {
            Toast.makeText(this, "Nenhum cadastro encontrado!", Toast.LENGTH_SHORT).show();
            tabelaLayout.setVisibility(LinearLayout.GONE);
        } else {
            // Adiciona as linhas dinamicamente
            adicionarLinha(tabelaLayout, "Nome:", nome);
            adicionarDivisoria(tabelaLayout);
            adicionarLinha(tabelaLayout, "Idade:", String.valueOf(idade));
            adicionarDivisoria(tabelaLayout);
            adicionarLinha(tabelaLayout, "Email:", email);
            adicionarDivisoria(tabelaLayout);
            adicionarLinha(tabelaLayout, "Telefone:", telefone);
            adicionarDivisoria(tabelaLayout);
            adicionarLinha(tabelaLayout, "Endereço:", endereco);
            adicionarDivisoria(tabelaLayout);
            adicionarLinha(tabelaLayout, "Profissão:", profissao);
        }

        // Botão Voltar
        Button buttonVoltar = findViewById(R.id.buttonVoltar);
        buttonVoltar.setOnClickListener(v -> {
            Intent intent1 = new Intent(ExibicaoActivity.this, HomeActivity.class);
            startActivity(intent1);
            finish();
        });
    }

    private void adicionarLinha(LinearLayout layout, String label, String valor) {
        LinearLayout linha = new LinearLayout(this);
        linha.setOrientation(LinearLayout.HORIZONTAL);
        linha.setPadding(16, 8, 16, 8);
        linha.setBackground(ContextCompat.getDrawable(this, R.drawable.linha_background));

        TextView lblLabel = new TextView(this);
        lblLabel.setText(label);
        lblLabel.setTextSize(16);
        lblLabel.setTextColor(ContextCompat.getColor(this, android.R.color.black));
        lblLabel.setWidth(100);

        TextView lblValor = new TextView(this);
        lblValor.setText(valor);
        lblValor.setTextSize(16);
        lblValor.setTextColor(ContextCompat.getColor(this, android.R.color.black));

        linha.addView(lblLabel);
        linha.addView(lblValor);

        layout.addView(linha);
    }

    private void adicionarDivisoria(LinearLayout layout) {
        View divisoria = new View(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                1
        );
        params.setMargins(16, 8, 16, 8);
        divisoria.setLayoutParams(params);
        divisoria.setBackgroundColor(ContextCompat.getColor(this, R.color.divider_color));
        layout.addView(divisoria);
    }
}