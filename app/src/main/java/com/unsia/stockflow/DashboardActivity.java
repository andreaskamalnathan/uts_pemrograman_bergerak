package com.unsia.stockflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.unsia.stockflow.fragments.ProfilFragment;
import com.unsia.stockflow.fragments.StokFragment;
import com.unsia.stockflow.fragments.TransaksiFragment;

public class DashboardActivity extends AppCompatActivity {

    private String fullName;
    private String username;
    private String status;
    private TextView tvDashboardTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        fullName = getIntent().getStringExtra(LoginActivity.EXTRA_FULL_NAME);
        username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        status = getIntent().getStringExtra(LoginActivity.EXTRA_STATUS);

        if (fullName == null) fullName = "Pengguna";
        if (username == null) username = "user";
        if (status == null) status = "User";

        tvDashboardTitle = findViewById(R.id.tvDashboardTitle);
        LinearLayout btnLogout = findViewById(R.id.btnLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

        btnLogout.setOnClickListener(v -> showLogoutDialog());

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_stok) {
                tvDashboardTitle.setText("Dashboard Stok");
                loadFragment(StokFragment.newInstance(fullName, username, status));
                return true;
            } else if (itemId == R.id.nav_transaksi) {
                tvDashboardTitle.setText("Transaksi Gudang");
                loadFragment(TransaksiFragment.newInstance(fullName, status));
                return true;
            } else if (itemId == R.id.nav_profil) {
                tvDashboardTitle.setText("Profil Pengguna");
                loadFragment(ProfilFragment.newInstance(fullName, username, status));
                return true;
            }
            return false;
        });

        // Tampilkan fragment default saat pertama kali dibuka
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_stok);
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    public void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin keluar dari akun " + fullName + "?")
                .setPositiveButton("Ya, Logout", (dialog, which) -> {
                    Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
