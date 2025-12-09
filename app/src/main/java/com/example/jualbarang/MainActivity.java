package com.example.jualbarang;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText etNama, etMerk, etStok;
    Button btnTambah;
    ListView listView;
    BarangDAO barangDAO;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etMerk = findViewById(R.id.etMerk);
        etStok = findViewById(R.id.etStok);
        btnTambah = findViewById(R.id.btnTambah);
        listView = findViewById(R.id.listView);

        barangDAO = new BarangDAO(this);
        loadData();

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = etNama.getText().toString().trim();
                String merk = etMerk.getText().toString().trim();
                String stokStr = etStok.getText().toString().trim();

                if (nama.isEmpty() || merk.isEmpty() || stokStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                    return;
                }

                int stok = Integer.parseInt(stokStr);
                barangDAO.tambahBarang(nama, merk, stok);

                Toast.makeText(MainActivity.this, "Barang ditambahkan", Toast.LENGTH_SHORT).show();

                etNama.setText("");
                etMerk.setText("");
                etStok.setText("");

                loadData();
            }
        });
    }

    private void loadData() {
        ArrayList<String> data = barangDAO.getAllBarang();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);
        listView.setAdapter(adapter);
    }
}
