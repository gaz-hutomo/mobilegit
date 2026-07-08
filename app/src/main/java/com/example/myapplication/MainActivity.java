package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText txtKodeBuku, txtJudulBuku, txtPenulis;
    Button btnTambah, btnUpdate, btnDelete;
    TextView txtHasil;

    JSONArray dataBuku = new JSONArray();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtKodeBuku = findViewById(R.id.txtKodeBuku);
        txtJudulBuku = findViewById(R.id.txtJudulBuku);
        txtPenulis = findViewById(R.id.txtPenulis);

        btnTambah = findViewById(R.id.btnTambah);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        
        txtHasil = findViewById(R.id.txtHasil);

        // CREATE
        btnTambah.setOnClickListener(v -> tambahData());

        // UPDATE
        btnUpdate.setOnClickListener(v -> updateData());

        // DELETE
        btnDelete.setOnClickListener(v -> deleteData());
    }

    private void tambahData() {
        try {
            JSONObject buku = new JSONObject();
            buku.put("kode_buku", txtKodeBuku.getText().toString());
            buku.put("judul_buku", txtJudulBuku.getText().toString());
            buku.put("penulis", txtPenulis.getText().toString());
            
            dataBuku.put(buku);
            tampilkanData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateData() {
        try {
            if (dataBuku.length() > 0) {
                JSONObject buku = dataBuku.getJSONObject(0);
                buku.put("kode_buku", txtKodeBuku.getText().toString());
                buku.put("judul_buku", txtJudulBuku.getText().toString());
                buku.put("penulis", txtPenulis.getText().toString());
                
                tampilkanData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteData() {
        dataBuku = new JSONArray();
        tampilkanData();
    }

    private void tampilkanData() {
        try {
            txtHasil.setText(dataBuku.toString(4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}