package com.example.meudiariodeviagem;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.meudiariodeviagem.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationView;

/**
 * Activity Principal.
 * Responsável por hospedar os Fragments e gerenciar o Navigation Drawer.
 */
public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Define a Toolbar como a ActionBar da Activity.
        setSupportActionBar(binding.toolbar);

        // Configura o listener para os cliques nos itens do menu da gaveta.
        binding.navView.setNavigationItemSelectedListener(this);

        // Cria o "ícone de hambúrguer" (DrawerToggle) que abre e fecha a gaveta.
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, binding.toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Carrega o fragmento inicial se for a primeira vez que a Activity é criada.
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
            binding.navView.setCheckedItem(R.id.nav_home);
        }
    }

    /**
     * Método chamado quando um item do Navigation Drawer é selecionado.
     * @param item O item de menu que foi clicado.
     * @return true para exibir o item como selecionado.
     */
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.nav_home) {
            replaceFragment(new HomeFragment());
        } else if (itemId == R.id.nav_profile) {
            replaceFragment(new PerfilFragment());
        } else if (itemId == R.id.nav_new_entry) {
            replaceFragment(new NovaEntradaFragment());
        }

        // Fecha a gaveta após a seleção.
        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    /**
     * Sobrescreve o comportamento do botão "Voltar".
     * Se a gaveta estiver aberta, ela é fechada. Caso contrário, o app fecha.
     */
    @Override
    public void onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    /**
     * Método auxiliar para substituir o fragmento atual no container.
     * @param fragment O novo fragmento a ser exibido.
     */
    private void replaceFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }

    // Adicione as strings no seu arquivo res/values/strings.xml
    // <string name="navigation_drawer_open">Open navigation drawer</string>
    // <string name="navigation_drawer_close">Close navigation drawer</string>
}
