package com.example.myapplication.controller;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Conexao {
    public String obterRespostaHTTP(String end) {
        HttpURLConnection conexao = null;
        InputStream inputStream = null;
        String jsonString = null;

        try {
            URL url = new URL(end);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            inputStream = new BufferedInputStream(conexao.getInputStream());

            Conversao conversor = new Conversao();
            jsonString = conversor.converter(inputStream);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (conexao != null) {
                conexao.disconnect();
            }
        }

        return jsonString;
    }
}