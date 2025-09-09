package com.example.projetin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText editTextNome, editTextIdade, editTextEmail, editTextTelefone, editTextEndereco, editTextProfissao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializa os campos
        editTextNome = findViewById(R.id.editTextNome);
        editTextIdade = findViewById(R.id.editTextIdade);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextTelefone = findViewById(R.id.editTextTelefone);
        editTextEndereco = findViewById(R.id.editTextEndereco);
        editTextProfissao = findViewById(R.id.editTextProfissao);
        Button buttonCadastrar = findViewById(R.id.buttonCadastrar);

        // Ação do botão
        buttonCadastrar.setOnClickListener(v -> {
            String nome = editTextNome.getText().toString().trim();
            String idadeStr = editTextIdade.getText().toString().trim();
            String email = editTextEmail.getText().toString().trim();
            String telefone = editTextTelefone.getText().toString().trim();
            String endereco = editTextEndereco.getText().toString().trim();
            String profissao = editTextProfissao.getText().toString().trim();

            // Validação
            if (nome.isEmpty() || idadeStr.isEmpty() || email.isEmpty() || telefone.isEmpty() ||
                    endereco.isEmpty() || profissao.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int idade = Integer.parseInt(idadeStr);

                // Passa os dados para a tela de exibição
                Intent intent = new Intent(MainActivity.this, ExibicaoActivity.class);
                intent.putExtra("NOME", nome);
                intent.putExtra("IDADE", idade);
                intent.putExtra("EMAIL", email);
                intent.putExtra("TELEFONE", telefone);
                intent.putExtra("ENDERECO", endereco);
                intent.putExtra("PROFISSAO", profissao);
                startActivity(intent);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Idade deve ser um número válido!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}