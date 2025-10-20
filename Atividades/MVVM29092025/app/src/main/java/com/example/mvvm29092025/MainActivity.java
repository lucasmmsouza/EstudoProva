package com.example.mvvm29092025;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.mvvm29092025.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration; //declara a barra
    private ActivityMainBinding binding; //referenciar elementos layout

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar); //define toolbar activity
        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;


        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_periodo1, R.id.nav_periodo2, R.id.nav_periodo3,
                R.id.nav_periodo4, R.id.nav_periodo5, R.id.nav_periodo6).setOpenableLayout(drawer).build();


        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration); //contecta o controller a bar

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            Bundle bundle = new Bundle();

            if (id == R.id.nav_home) {
                navController.navigate(R.id.nav_home);
            }

            else if (id == R.id.nav_periodo1) {
                bundle.putInt("periodo", 1);
                navController.navigate(R.id.nav_periodo, bundle);
            } else if (id == R.id.nav_periodo2) {
                bundle.putInt("periodo", 2);
                navController.navigate(R.id.nav_periodo, bundle);
            } else if (id == R.id.nav_periodo3) {
                bundle.putInt("periodo", 3);
                navController.navigate(R.id.nav_periodo, bundle);
            } else if (id == R.id.nav_periodo4) {
                bundle.putInt("periodo", 4);
                navController.navigate(R.id.nav_periodo, bundle);
            } else if (id == R.id.nav_periodo5) {
                bundle.putInt("periodo", 5);
                navController.navigate(R.id.nav_periodo, bundle);
            } else if (id == R.id.nav_periodo6) {
                bundle.putInt("periodo", 6);
                navController.navigate(R.id.nav_periodo, bundle);
            }

            drawer.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration) || super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
}
