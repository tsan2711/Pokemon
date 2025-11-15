package com.example.pokemonneeee;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.NavOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        // Setup Window Insets trước
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.nav_host_fragment), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        // Setup Navigation Component sau khi layout đã được inflate
        setupNavigation();
        
        // Handle deep link intent
        handleDeepLink(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleDeepLink(intent);
    }

    private void setupNavigation() {
        // Lấy NavController từ NavHostFragment sau khi Fragment đã được attach
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
            
            // Chỉ setup Navigation UI nếu có ActionBar
            if (getSupportActionBar() != null) {
                // Setup AppBarConfiguration cho Navigation UI
                AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.listFragment,
                    R.id.favouritesFragment,
                    R.id.detailFragment,
                    R.id.settingFragment
                ).build();
                
                // Setup ActionBar với Navigation Component
                NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
            }
            
            // Setup Bottom Navigation
            BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
            if (bottomNavigation != null) {
                NavigationUI.setupWithNavController(bottomNavigation, navController);
            }
        }
    }

    private void handleDeepLink(Intent intent) {
        if (intent != null && intent.getData() != null) {
            Uri uri = intent.getData();
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            
            // Debug log
            System.out.println("Deep Link Debug - Scheme: " + scheme + ", Host: " + host + ", Path: " + path);
            
            // Handle deep link: pokemonapp://pokemon/pokemon/{id} OR https://pokemonapp.example.com/pokemon/{id}
            if (("pokemonapp".equals(scheme) && "pokemon".equals(host)) || 
                ("https".equals(scheme) && "pokemonapp.example.com".equals(host))) {
                
                if (path != null && path.startsWith("/pokemon/")) {
                    try {
                        String pokemonIdStr = path.substring("/pokemon/".length());
                        int pokemonId = Integer.parseInt(pokemonIdStr);
                        
                        System.out.println("Deep Link Debug - Parsed Pokemon ID: " + pokemonId);
                        
                        // Navigate to detail fragment with pokemon ID
                        if (navController != null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("pokemonId", pokemonId);
                            
                            NavOptions navOptions = new NavOptions.Builder()
                                .setEnterAnim(R.anim.slide_in_right)
                                .setExitAnim(R.anim.slide_out_left)
                                .build();
                                
                            System.out.println("Deep Link Debug - Navigating to DetailFragment with ID: " + pokemonId);
                            navController.navigate(R.id.detailFragment, bundle, navOptions);
                        } else {
                            System.out.println("Deep Link Debug - NavController is null!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Deep Link Debug - Invalid Pokemon ID: " + e.getMessage());
                    }
                }
            } else {
                System.out.println("Deep Link Debug - Scheme/Host mismatch or path is null");
            }
        } else {
            System.out.println("Deep Link Debug - Intent or data is null");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        if (navController != null) {
            return navController.navigateUp() || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }
}