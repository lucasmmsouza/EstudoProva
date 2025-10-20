package com.example.gsonhttp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private EditText editTextId;
    private Button buttonBuscar;
    private TextView textViewResultado;

    private final String URL_BASE = "https://jsonplaceholder.typicode.com/posts";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextId = findViewById(R.id.editTextId);
        buttonBuscar = findViewById(R.id.buttonBuscar);
        textViewResultado = findViewById(R.id.textViewResultado);
        
        buttonBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = editTextId.getText().toString().trim();
                if (id.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Por favor, digite um ID", Toast.LENGTH_SHORT).show();
                } else {
                    String urlCompleta = URL_BASE + "/" + id;
                    buscarDados(urlCompleta);
                }
            }
        });
    }

    private void buscarDados(String url) {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                // 1. Lógica de Background (usando suas classes Conexao e Conversao)
                Conexao conexao = new Conexao();
                InputStream inputStream = conexao.obterRespostaHTTP(url);
                Conversao conversao = new Conversao();
                String textoJSON = conversao.converter(inputStream);
                Log.i("JSON", "JSON Recebido: " + textoJSON);

                final Item itemBaixado;
                if (textoJSON != null) {
                    Gson gson = new Gson();
                    // Converte o JSON em um único objeto Item (usando sua classe Item.java)
                    itemBaixado = gson.fromJson(textoJSON, Item.class);
                } else {
                    itemBaixado = null;
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (itemBaixado != null && itemBaixado.getId() != null) {
                            String resultadoFormatado = "UserID: " + itemBaixado.getUserId()
                                    + "\nID: " + itemBaixado.getId()
                                    + "\nTítulo: " + itemBaixado.getTitle()
                                    + "\nBody: " + itemBaixado.getBody();

                            textViewResultado.setText(resultadoFormatado);
                            textViewResultado.setVisibility(View.VISIBLE);
                        } else {
                            Toast.makeText(getApplicationContext(), "Não foi possível encontrar o item ou obter o JSON", Toast.LENGTH_SHORT).show();
                            textViewResultado.setText("Erro ao buscar dados ou ID não encontrado.");
                            textViewResultado.setVisibility(View.VISIBLE);
                        }
                    }
                });
            }
        });
    }
}