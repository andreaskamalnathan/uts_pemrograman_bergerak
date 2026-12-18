package com.unsia.stockflow.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.unsia.stockflow.DashboardActivity;
import com.unsia.stockflow.R;

public class ProfilFragment extends Fragment {

    private static final String ARG_FULL_NAME = "arg_full_name";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private String fullName;
    private String username;
    private String status;

    public static ProfilFragment newInstance(String fullName, String username, String status) {
        ProfilFragment fragment = new ProfilFragment();
        Bundle args = new Bundle();
        args.putString(ARG_FULL_NAME, fullName);
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            fullName = getArguments().getString(ARG_FULL_NAME, "Pengguna");
            username = getArguments().getString(ARG_USERNAME, "user");
            status = getArguments().getString(ARG_STATUS, "User");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvName = view.findViewById(R.id.tvProfilName);
        TextView tvUsername = view.findViewById(R.id.tvProfilUsername);
        TextView tvRoleBadge = view.findViewById(R.id.tvProfilRoleBadge);
        TextView tvDetailStatus = view.findViewById(R.id.tvDetailStatus);
        TextView tvDetailDivisi = view.findViewById(R.id.tvDetailDivisi);
        TextView tvDetailHakFitur = view.findViewById(R.id.tvDetailHakFitur);
        MaterialButton btnLogout = view.findViewById(R.id.btnProfilLogout);

        tvName.setText(fullName);
        tvUsername.setText("@" + username);
        tvDetailStatus.setText(status);

        boolean isAdmin = "Admin".equalsIgnoreCase(status);
        if (isAdmin) {
            tvRoleBadge.setText("Admin • Akses Penuh");
            tvRoleBadge.setBackgroundResource(R.drawable.bg_badge_admin);
            tvRoleBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_admin_text));
            tvDetailDivisi.setText("Manajemen Gudang");
            tvDetailHakFitur.setText("Semua Fitur (6/6)");
        } else {
            tvRoleBadge.setText("User • Akses Terbatas");
            tvRoleBadge.setBackgroundResource(R.drawable.bg_badge_user);
            tvRoleBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_user_text));
            tvDetailDivisi.setText("Staf Operasional");
            tvDetailHakFitur.setText("Sebagian Fitur (3/6)");
        }

        btnLogout.setOnClickListener(v -> {
            if (getActivity() instanceof DashboardActivity) {
                ((DashboardActivity) getActivity()).showLogoutDialog();
            }
        });
    }
}
