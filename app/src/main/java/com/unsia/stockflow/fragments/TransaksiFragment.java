package com.unsia.stockflow.fragments;

import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.unsia.stockflow.R;

import java.util.ArrayList;
import java.util.List;

public class TransaksiFragment extends Fragment {

    private static final String ARG_FULL_NAME = "arg_full_name";
    private static final String ARG_STATUS = "arg_status";

    private String fullName;
    private String status;
    private LinearLayout containerTransaksiList;
    private final List<TransaksiItem> transaksiList = new ArrayList<>();

    private static class TransaksiItem {
        final String namaBarang;
        final String jumlah;
        final boolean isMasuk;
        final String tanggal;
        final String operator;

        TransaksiItem(String namaBarang, String jumlah, boolean isMasuk, String tanggal, String operator) {
            this.namaBarang = namaBarang;
            this.jumlah = jumlah;
            this.isMasuk = isMasuk;
            this.tanggal = tanggal;
            this.operator = operator;
        }
    }

    public static TransaksiFragment newInstance(String fullName, String status) {
        TransaksiFragment fragment = new TransaksiFragment();
        Bundle args = new Bundle();
        args.putString(ARG_FULL_NAME, fullName);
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

        if (transaksiList.isEmpty()) {
            transaksiList.add(new TransaksiItem("Laptop Lenovo ThinkPad", "15 unit", true, "15 Des 2026", "Budi Santoso"));
            transaksiList.add(new TransaksiItem("Kertas A4 80gsm", "40 rim", false, "14 Des 2026", "Rina Wijaya"));
            transaksiList.add(new TransaksiItem("Mouse Wireless Logitech", "50 pcs", true, "13 Des 2026", "Budi Santoso"));
            transaksiList.add(new TransaksiItem("Tinta Printer Epson", "12 botol", false, "12 Des 2026", "Rina Wijaya"));
            transaksiList.add(new TransaksiItem("Monitor Dell 24\"", "8 unit", true, "11 Des 2026", "Budi Santoso"));
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_transaksi, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialButton btnTambah = view.findViewById(R.id.btnTambahTransaksi);
        TextView tvNotice = view.findViewById(R.id.tvUserTransaksiNotice);
        containerTransaksiList = view.findViewById(R.id.containerTransaksiList);

        boolean isAdmin = "Admin".equalsIgnoreCase(status);
        if (isAdmin) {
            btnTambah.setVisibility(View.VISIBLE);
            tvNotice.setVisibility(View.GONE);
            btnTambah.setOnClickListener(v -> showAddTransaksiDialog());
        } else {
            btnTambah.setVisibility(View.GONE);
            tvNotice.setVisibility(View.VISIBLE);
        }

        renderTransaksiList();
    }

    private void renderTransaksiList() {
        containerTransaksiList.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (TransaksiItem item : transaksiList) {
            View row = inflater.inflate(R.layout.item_transaksi, containerTransaksiList, false);

            TextView tvName = row.findViewById(R.id.tvItemName);
            TextView tvMeta = row.findViewById(R.id.tvItemMeta);
            TextView tvQty = row.findViewById(R.id.tvItemQty);
            TextView tvType = row.findViewById(R.id.tvItemType);

            tvName.setText(item.namaBarang);
            tvMeta.setText(item.tanggal + " • Oleh: " + item.operator);

            if (item.isMasuk) {
                tvQty.setText("+" + item.jumlah);
                tvQty.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_in_text));
                tvType.setText("MASUK");
                tvType.setBackgroundResource(R.drawable.bg_badge_admin);
                tvType.setTextColor(ContextCompat.getColor(requireContext(), R.color.badge_admin_text));
            } else {
                tvQty.setText("-" + item.jumlah);
                tvQty.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_out_text));
                tvType.setText("KELUAR");
                tvType.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.status_out_bg));
                tvType.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_out_text));
            }

            containerTransaksiList.addView(row);
        }
    }

    private void showAddTransaksiDialog() {
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (18 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad / 2);

        EditText etNama = new EditText(requireContext());
        etNama.setHint("Nama barang (mis. Kabel HDMI)");
        layout.addView(etNama);

        EditText etJumlah = new EditText(requireContext());
        etJumlah.setHint("Jumlah (mis. 10 pcs)");
        etJumlah.setInputType(InputType.TYPE_CLASS_TEXT);
        layout.addView(etJumlah);

        Spinner spTipe = new Spinner(requireContext());
        ArrayAdapter<String> tipeAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Barang Masuk", "Barang Keluar"}
        );
        spTipe.setAdapter(tipeAdapter);
        layout.addView(spTipe);

        new AlertDialog.Builder(requireContext())
                .setTitle("Catat Transaksi Baru")
                .setView(layout)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String nama = etNama.getText().toString().trim();
                    String jumlah = etJumlah.getText().toString().trim();
                    boolean isMasuk = spTipe.getSelectedItemPosition() == 0;

                    if (nama.isEmpty() || jumlah.isEmpty()) {
                        Toast.makeText(requireContext(), "Nama barang dan jumlah wajib diisi!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    transaksiList.add(0, new TransaksiItem(nama, jumlah, isMasuk, "Hari ini", fullName));
                    renderTransaksiList();
                    Toast.makeText(requireContext(), "Transaksi berhasil dicatat!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
