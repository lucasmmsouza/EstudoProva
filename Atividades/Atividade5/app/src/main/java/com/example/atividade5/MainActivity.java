package com.example.atividade5;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE = 1;
    private MapView mapView;
    private TextView txtCoordenadas;
    private ToggleButton travarMapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(getApplicationContext(),
                getSharedPreferences("osmdroid", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_main);

        mapView = findViewById(R.id.mapView);
        txtCoordenadas = findViewById(R.id.txtCoordenadas);
        travarMapa = findViewById(R.id.toggleLockMap);

        solicitarPermissoes();
        travarMapaButton();
    }

    private void solicitarPermissoes() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            }, REQUEST_CODE);
        } else {
            inicializarMapa();
        }
    }

    private void inicializarMapa() {
        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(3.0);
        mapView.getController().setCenter(new GeoPoint(0.0, -20.0));

        GeoPoint palmasPoint = new GeoPoint(-10.184, -48.333);
        adicionarMarcador(palmasPoint, "Palmas ", R.drawable.sol);

        GeoPoint peqiumPoint = new GeoPoint(39.9042, 116.4074);
        adicionarMarcador(peqiumPoint, "Pequim", R.drawable.pequim);

        GeoPoint coloniaPoint = new GeoPoint(50.9413, 6.9583);
        adicionarMarcador(coloniaPoint, "Catedral de Colônia", R.drawable.catedral);

        mapView.invalidate();
    }

    private void adicionarMarcador(GeoPoint ponto, String titulo, int iconeResId) {
        Marker marker = new Marker(mapView);
        marker.setPosition(ponto);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(titulo);
        marker.setIcon(ContextCompat.getDrawable(this, iconeResId));

        marker.setOnMarkerClickListener((m, mv) -> {
            GeoPoint pos = m.getPosition();
            String coordenadas = String.format(Locale.US, "Lat: %.4f, Lon: %.4f", pos.getLatitude(), pos.getLongitude());
            txtCoordenadas.setText(coordenadas);
            Toast.makeText(MainActivity.this, "Local: " + m.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        mapView.getOverlays().add(marker);
    }

    private void travarMapaButton() {
        travarMapa.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                BoundingBox currentViewBoundingBox = mapView.getBoundingBox();
                mapView.setScrollableAreaLimitDouble(currentViewBoundingBox);
                Toast.makeText(this, "Mapa travado", Toast.LENGTH_SHORT).show();
            } else {
                mapView.setScrollableAreaLimitDouble(null);
                Toast.makeText(this, "Mapa destravado", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                inicializarMapa();
            } else {
                Toast.makeText(this, "Permissão de localização negada. O mapa não pode ser exibido.", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }
}