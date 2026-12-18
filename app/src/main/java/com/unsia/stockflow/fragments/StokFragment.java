package com.unsia.stockflow.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.unsia.stockflow.R;

public class StokFragment extends Fragment {

    private static final String ARG_FULL_NAME = "arg_full_name";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private String fullName;
    private String status;

    public static StokFragment newInstance(String fullName, String username, String status) {
        StokFragment fragment = new StokFragment();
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
            status = getArguments().getString(ARG_STATUS, "User");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_stok, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvWelcomeName = view.findViewById(R.id.tvWelcomeName);
        TextView tvUserStatus = view.findViewById(R.id.tvUserStatus);
        TextView tvAccessBadge = view.findViewById(R.id.tvAccessBadge);
        TextView tvAccessInfo = view.findViewById(R.id.tvAccessInfo);
        TextView tvNoteTitle = view.findViewById(R.id.tvNoteTitle);
        TextView tvNoteMessage = view.findViewById(R.id.tvNoteMessage);

        LinearLayout layoutAdminFeatures = view.findViewById(R.id.layoutAdminFeatures);
        LinearLayout layoutUserFeatures = view.findViewById(R.id.layoutUserFeatures);

        tvWelcomeName.setText(fullName);
        tvUserStatus.setText(status);

        boolean isAdmin = "Admin".equalsIgnoreCase(status);

        if (isAdmin) {
            tvAccessBadge.setText("Akses Penuh");
            tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_admin);
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_admin_text));
            tvAccessInfo.setText("Sebagai Admin, Anda dapat mengakses semua fitur manajemen inventaris gudang yang tersedia.");
            tvNoteTitle.setText("Catatan untuk Admin");
            tvNoteMessage.setText("Anda memiliki kontrol penuh atas data barang, transaksi masuk/keluar, pengguna, dan laporan stok.");

            layoutAdminFeatures.setVisibility(View.VISIBLE);
            layoutUserFeatures.setVisibility(View.GONE);
        } else {
            tvAccessBadge.setText("Akses Terbatas");
            tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_user);
            tvAccessBadge.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_user_text));
            tvAccessInfo.setText("Sebagai User, Anda hanya dapat mengakses sebagian fitur inventaris gudang.");
            tvNoteTitle.setText("Fitur Lainnya Dibatasi");
            tvNoteMessage.setText("Fitur Kelola Barang, Barang Masuk, Kelola Pengguna, Laporan Stok, dan Pengaturan hanya dapat diakses oleh Admin.");

            layoutAdminFeatures.setVisibility(View.GONE);
            layoutUserFeatures.setVisibility(View.VISIBLE);
        }

        // Click listeners untuk fitur Admin
        view.findViewById(R.id.cardKelolaBarang).setOnClickListener(v ->
                showFeatureDialog("Kelola Barang",
                        "Daftar Master Barang Gudang:\n• Laptop Lenovo ThinkPad (32 unit)\n• Monitor Dell 24\" (18 unit)\n• Mouse Wireless Logitech (95 pcs)\n• Kertas A4 80gsm (120 rim)\n• Tinta Printer Epson (8 botol — Menipis)"));

        view.findViewById(R.id.cardBarangMasuk).setOnClickListener(v ->
                showFeatureDialog("Barang Masuk",
                        "Penerimaan barang terbaru hari ini:\n• +15 unit Laptop Lenovo ThinkPad\n• +50 pcs Mouse Wireless Logitech\n\nGunakan menu Transaksi di bawah untuk mencatat transaksi baru."));

        view.findViewById(R.id.cardBarangKeluarAdmin).setOnClickListener(v ->
                showFeatureDialog("Barang Keluar",
                        "Pengeluaran barang terbaru hari ini:\n• -40 rim Kertas A4 80gsm (Divisi Keuangan)\n• -12 botol Tinta Printer Epson (Divisi Umum)"));

        view.findViewById(R.id.cardKelolaPengguna).setOnClickListener(v ->
                showFeatureDialog("Kelola Pengguna",
                        "Daftar Akun Aktif:\n1. Budi Santoso (@admin) — Admin\n2. Rina Wijaya (@user) — User\n\nTotal 2 akun terdaftar pada sistem StockFlow."));

        view.findViewById(R.id.cardLaporanStok).setOnClickListener(v ->
                showFeatureDialog("Laporan Stok",
                        "Ringkasan Laporan Bulanan:\n• Total SKU Aktif: 128 item\n• Stok Aman: 114 item (89%)\n• Stok Menipis: 14 item (11%)\n• Status Gudang: Optimal"));

        view.findViewById(R.id.cardPengaturan).setOnClickListener(v ->
                showFeatureDialog("Pengaturan Gudang",
                        "Konfigurasi Sistem:\n• Batas Minimum Stok: 10 unit\n• Notifikasi Stok Menipis: Aktif\n• Lokasi Gudang: Gudang Pusat Jakarta"));

        // Click listeners untuk fitur User
        view.findViewById(R.id.cardLihatStok).setOnClickListener(v ->
                showFeatureDialog("Lihat Stok Barang",
                        "Ketersediaan Stok Saat Ini:\n• Laptop Lenovo ThinkPad: 32 unit (Aman)\n• Monitor Dell 24\": 18 unit (Aman)\n• Mouse Wireless Logitech: 95 pcs (Aman)\n• Tinta Printer Epson: 8 botol (Menipis)"));

        view.findViewById(R.id.cardBarangKeluarUser).setOnClickListener(v ->
                showFeatureDialog("Permintaan Ambil Barang",
                        "Status Permintaan Anda:\n• 5 rim Kertas A4 — Disetujui Admin\n• 2 pcs Mouse Wireless — Menunggu Verifikasi"));

        view.findViewById(R.id.cardBantuanUser).setOnClickListener(v ->
                showFeatureDialog("Bantuan & Panduan",
                        "Butuh akses tambahan atau menemukan selisih stok?\nHubungi Admin Gudang melalui email support@stockflow.id."));
    }

    private void showFeatureDialog(String title, String message) {
        new AlertDialog.Builder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("Tutup", null)
                .show();
    }
}
