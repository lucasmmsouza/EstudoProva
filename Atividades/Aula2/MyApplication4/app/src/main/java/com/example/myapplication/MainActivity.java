package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.example.myapplication.controller.Conexao;
import com.example.myapplication.model.Agenda;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap; // Para armazenar adicionais temporariamente
import java.util.Map; // Para armazenar adicionais temporariamente
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private Button btnBuscar;
    private ListView listView;
    private ArrayAdapter<Agenda> adapter;
    private ArrayList<Agenda> listaAgenda;

    private static final String API_URL = "https://my-json-server.typicode.com/lucasmmsouza/atividade2pdmi/db";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBuscar = findViewById(R.id.btnBuscarAgenda);
        listView = findViewById(R.id.listViewResultados);
        listaAgenda = new ArrayList<>();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaAgenda);
        listView.setAdapter(adapter);

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                buscarDados();
            }
        });
    }

    private void buscarDados() {
        listaAgenda.clear();
        adapter.notifyDataSetChanged();

        executor.execute(new Runnable() {
            @Override
            public void run() {
                Conexao conexao = new Conexao();
                final String jsonString = conexao.obterRespostaHTTP(API_URL);

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        processarResultado(jsonString);
                    }
                });
            }
        });
    }

    private void processarResultado(String jsonString) {
        if (jsonString == null || jsonString.isEmpty()) {
            Toast.makeText(MainActivity.this, "Falha ao obter dados da API", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            JSONObject js = new JSONObject(jsonString);
            JSONArray agendaArray = js.getJSONArray("agenda");
            JSONArray adicionaisArray = js.getJSONArray("adicionais");
            Map<Integer, String> adicionaisMap = new HashMap<>();


            for (int i = 0; i < adicionaisArray.length(); i++) {
                JSONObject adicionalObj = adicionaisArray.getJSONObject(i);
                int id = adicionalObj.getInt("id");
                String email = adicionalObj.getString("email");
                adicionaisMap.put(id, email);
            }

            for (int i = 0; i < agendaArray.length(); i++) {
                JSONObject obj = agendaArray.getJSONObject(i);

                Agenda itemAgenda = new Agenda();
                int idAgenda = obj.getInt("id");
                itemAgenda.setId(idAgenda);
                itemAgenda.setNome(obj.getString("nome"));
                itemAgenda.setTelefone(obj.getString("telefone"));

                if (adicionaisMap.containsKey(idAgenda)) {
                    itemAgenda.setEmail(adicionaisMap.get(idAgenda));
                } else {
                    itemAgenda.setEmail("N/A");
                }

                listaAgenda.add(itemAgenda);
            }
            adapter.notifyDataSetChanged();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(MainActivity.this, "Erro do JSON", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}