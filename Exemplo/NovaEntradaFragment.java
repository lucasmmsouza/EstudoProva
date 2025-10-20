package com.example.meudiariodeviagem;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.meudiariodeviagem.databinding.FragmentNovaEntradaBinding;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

/**
 * Fragmento para adicionar uma nova entrada no diário.
 * Responsável por solicitar as permissões de Câmera e Localização.
 */
public class NovaEntradaFragment extends Fragment {

    private FragmentNovaEntradaBinding binding;
    private FusedLocationProviderClient fusedLocationClient;

    // --- LAUNCHERS DA ACTIVITY RESULT API (ABORDAGEM MODERNA) ---

    // Launcher para solicitar a permissão de CÂMERA.
    private final ActivityResultLauncher<String> requestCameraPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    abrirCamera();
                } else {
                    Toast.makeText(requireContext(), "Permissão de câmera é necessária para tirar fotos.", Toast.LENGTH_LONG).show();
                }
            });

    // Launcher para solicitar as permissões de LOCALIZAÇÃO.
    private final ActivityResultLauncher<String[]> requestLocationPermissionsLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), permissions -> {
                if (Boolean.TRUE.equals(permissions.get(Manifest.permission.ACCESS_FINE_LOCATION))) {
                    obterLocalizacao();
                } else {
                    Toast.makeText(requireContext(), "Permissão de localização é necessária para registrar as coordenadas.", Toast.LENGTH_LONG).show();
                }
            });

    // Launcher para obter o RESULTADO da câmera (a foto tirada).
    private final ActivityResultLauncher<Intent> cameraResultLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == getActivity().RESULT_OK && result.getData() != null) {
                    Bundle extras = result.getData().getExtras();
                    Bitmap imageBitmap = (Bitmap) extras.get("data");
                    binding.imageViewFoto.setImageBitmap(imageBitmap);
                }
            });


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNovaEntradaBinding.inflate(inflater, container, false);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Define as ações dos botões.
        binding.buttonCamera.setOnClickListener(v -> handleCameraPermission());
        binding.buttonLocalizacao.setOnClickListener(v -> handleLocationPermission());
    }

    /**
     * Verifica se a permissão de câmera foi concedida. Se sim, abre a câmera.
     * Se não, solicita a permissão usando o launcher.
     */
    private void handleCameraPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            abrirCamera();
        } else {
            requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    /**
     * Verifica se a permissão de localização foi concedida. Se sim, obtém a localização.
     * Se não, solicita a permissão usando o launcher.
     */
    private void handleLocationPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            obterLocalizacao();
        } else {
            String[] permissions = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION};
            requestLocationPermissionsLauncher.launch(permissions);
        }
    }

    /**
     * Cria uma Intent para abrir o aplicativo de câmera e a lança.
     * O resultado será capturado pelo 'cameraResultLauncher'.
     */
    private void abrirCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraResultLauncher.launch(takePictureIntent);
    }

    /**
     * Usa o FusedLocationProviderClient para obter a última localização conhecida.
     * A anotação @SuppressLint é usada porque a verificação de permissão já foi feita
     * no método 'handleLocationPermission'.
     */
    @SuppressLint("MissingPermission")
    private void obterLocalizacao() {
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(requireActivity(), location -> {
                    if (location != null) {
                        String coordenadas = "Lat: " + location.getLatitude() + ", Lon: " + location.getLongitude();
                        binding.textViewCoordenadas.setText(coordenadas);
                    } else {
                        binding.textViewCoordenadas.setText("Localização não encontrada. Tente novamente.");
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
