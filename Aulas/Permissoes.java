Guia Essencial sobre Permissões no Android
        No Android, seu aplicativo é como um visitante na casa do usuário (o celular). Para usar qualquer coisa que não seja sua (câmera, contatos, localização), você precisa pedir permissão 🔐.

        Por que Permissões São Importantes?
        O objetivo principal é a privacidade e segurança do usuário. O usuário precisa saber e concordar com quais partes do seu dispositivo um aplicativo pode acessar. Permissões "perigosas" são aquelas que envolvem dados privados, como sua localização, seus contatos ou o microfone.

        Os 3 Passos Essenciais para Lidar com Permissões
        Não importa qual recurso você queira usar, o fluxo é sempre o mesmo:

        Declarar no Manifesto: O primeiro passo é avisar ao sistema Android quais permissões seu app pode vir a precisar. Isso é feito no arquivo AndroidManifest.xml. Se não estiver aqui, seu app falhará.

        Verificar se já tem a Permissão: Antes de tentar usar o recurso, sempre verifique se o usuário já concedeu a permissão anteriormente.

        Solicitar (se necessário): Se a permissão ainda não foi concedida, aí sim você exibe a caixa de diálogo pedindo para o usuário.

        A Abordagem Moderna: Activity Result API
        Os exemplos que você forneceu usam o método onRequestPermissionsResult(). Ele funciona, mas pode deixar sua Activity poluída e complexa, especialmente com múltiplas permissões.

        A abordagem moderna e recomendada pelo Google usa o ActivityResultLauncher. As vantagens são:

        Código mais limpo: A lógica de "o que fazer se o usuário aceitar ou negar" fica junto da declaração do Launcher, não em um método separado.

        Reutilizável: Você pode criar launchers que são mais fáceis de reutilizar.

        Menos "boilerplate": Elimina a necessidade de gerenciar códigos de solicitação (REQUEST_CODE).

        Vamos usar essa abordagem no nosso novo exemplo!

        Novo Exemplo: App "Explorador Urbano" 🗺️📸
        Vamos criar um app simples com duas funções:

        Obter e exibir a localização atual do usuário (mapa).

        Tirar uma foto do local (câmera).

        Passo 1: Configurar o AndroidManifest.xml
        Primeiro, declaramos as permissões que vamos precisar.

        XML

        <?xml version="1.0" encoding="utf-8"?>
        <manifest xmlns:android="http://schemas.android.com/apk/res/android"
        xmlns:tools="http://schemas.android.com/tools">

        <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
        <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

        <uses-permission android:name="android.permission.CAMERA" />

        <uses-feature
        android:name="android.hardware.camera"
        android:required="false" />

        <application
        ...>
        ...
        </application>

        </manifest>
        Não se esqueça de adicionar a dependência do serviço de localização no build.gradle (app):

        Groovy

        implementation 'com.google.android.gms:play-services-location:21.0.1' // Ou versão mais recente
        Passo 2: Criar o Layout (activity_main.xml)
        Um layout simples com dois botões e áreas para exibir os resultados.

        XML

        <?xml version="1.0" encoding="utf-8"?>
        <LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
        xmlns:tools="http://schemas.android.com/tools"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:gravity="center_horizontal"
        android:padding="16dp"
        tools:context=".MainActivity">

        <TextView
        android:id="@+id/textViewStatus"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Clique em um botão para solicitar permissão"
        android:textSize="18sp"
        android:textAlignment="center"
        android:layout_marginBottom="24dp"/>

        <Button
        android:id="@+id/buttonLocalizacao"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Ver Minha Localização" />

        <Button
        android:id="@+id/buttonCamera"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:text="Tirar Foto do Local" />

        <ImageView
        android:id="@+id/imageViewFoto"
        android:layout_width="200dp"
        android:layout_height="200dp"
        android:layout_marginTop="24dp"
        android:scaleType="centerCrop"
        android:contentDescription="Foto tirada" />

        </LinearLayout>
        Passo 3: A Lógica na MainActivity.java
        Aqui está a mágica, usando a Activity Result API.

        Java

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private TextView textViewStatus;
    private ImageView imageViewFoto;
    private FusedLocationProviderClient fusedLocationClient;

    // --- LAUNCHERS DA ACTIVITY RESULT API ---

    // 1. Launcher para solicitar a permissão de CÂMERA
    private final ActivityResultLauncher<String> requestCameraPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    Toast.makeText(this, "Permissão da Câmera concedida!", Toast.LENGTH_SHORT).show();
                    abrirCamera(); // Tenta abrir a câmera de novo
                } else {
                    Toast.makeText(this, "Permissão da Câmera negada.", Toast.LENGTH_SHORT).show();
                }
            });

    // 2. Launcher para solicitar MÚLTIPLAS permissões (Localização)
    private final ActivityResultLauncher<String[]> requestLocationPermissionsLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
                // Verifica se AMBAS foram concedidas
                boolean fineLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false);
                boolean coarseLocationGranted = permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false);

                if (fineLocationGranted && coarseLocationGranted) {
                    Toast.makeText(this, "Permissões de Localização concedidas!", Toast.LENGTH_SHORT).show();
                    obterLocalizacaoAtual(); // Tenta obter a localização de novo
                } else {
                    Toast.makeText(this, "Permissões de Localização negadas.", Toast.LENGTH_SHORT).show();
                }
            });

    // 3. Launcher para obter o RESULTADO da Câmera (a foto)
    private final ActivityResultLauncher<Intent> takePictureLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle extras = result.getData().getExtras();
                    Bitmap imageBitmap = (Bitmap) extras.get("data");
                    imageViewFoto.setImageBitmap(imageBitmap);
                }
            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewStatus = findViewById(R.id.textViewStatus);
        imageViewFoto = findViewById(R.id.imageViewFoto);
        Button buttonLocalizacao = findViewById(R.id.buttonLocalizacao);
        Button buttonCamera = findViewById(R.id.buttonCamera);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // --- LISTENERS DOS BOTÕES ---

        buttonLocalizacao.setOnClickListener(v -> handleLocationPermission());
        buttonCamera.setOnClickListener(v -> handleCameraPermission());
    }

    private void handleLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            // Permissão JÁ concedida
            obterLocalizacaoAtual();
        } else {
            // Permissão NÃO concedida, solicita ao usuário
            String[] permissions = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION};
            requestLocationPermissionsLauncher.launch(permissions);
        }
    }

    private void handleCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            // Permissão JÁ concedida
            abrirCamera();
        } else {
            // Permissão NÃO concedida, solicita ao usuário
            requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    @SuppressLint("MissingPermission") // Suprimimos o aviso pois a permissão é checada em handleLocationPermission()
    private void obterLocalizacaoAtual() {
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        String locationText = "Lat: " + location.getLatitude() + "\nLon: " + location.getLongitude();
                        textViewStatus.setText(locationText);
                    } else {
                        textViewStatus.setText("Não foi possível obter a localização.");
                    }
                });
    }

    private void abrirCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            takePictureLauncher.launch(takePictureIntent);
        }
    }
}