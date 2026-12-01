package com.example.mintychat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etNama, etTelepon;
    private AutoCompleteTextView dropdownNegara;
    private CardView cardViewLogin;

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


        etNama = findViewById(R.id.etNama);
        dropdownNegara = findViewById(R.id.dropdownNegara);
        etTelepon = findViewById(R.id.etTelepon);
        cardViewLogin = findViewById(R.id.cardViewLogin);


        Map<String, String> daftarKodeNegara = new HashMap<>();
        daftarKodeNegara.put("Indonesia", "+62 ");
        daftarKodeNegara.put("Malaysia", "+60 ");
        daftarKodeNegara.put("Singapura", "+65 ");
        daftarKodeNegara.put("Jepang", "+81 ");
        daftarKodeNegara.put("Korea Selatan", "+82 ");
        daftarKodeNegara.put("Amerika Serikat", "+1 ");
        daftarKodeNegara.put("Australia", "+61 ");

        String[] listNegara = daftarKodeNegara.keySet().toArray(new String[0]);


        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                listNegara
        );
        dropdownNegara.setAdapter(adapter);


        dropdownNegara.setOnItemClickListener((parent, view, position, id) -> {
            String negaraTerpilih = (String) parent.getItemAtPosition(position);
            String kodeTelepon = daftarKodeNegara.get(negaraTerpilih);

            if (kodeTelepon != null) {
                etTelepon.setText(kodeTelepon);

                etTelepon.setSelection(kodeTelepon.length());
            }
        });


        cardViewLogin.setOnClickListener(v -> {
            String nama = etNama.getText() != null ? etNama.getText().toString().trim() : "";
            String negara = dropdownNegara.getText().toString().trim();
            String telepon = etTelepon.getText() != null ? etTelepon.getText().toString().trim() : "";


            if (nama.isEmpty() || negara.isEmpty() || telepon.isEmpty()) {
                Toast.makeText(MainActivity.this, "Harap lengkapi semua data!", Toast.LENGTH_SHORT).show();
            } else {
                UserSessionManager.simpanLogin(MainActivity.this, nama, negara, "+62");

                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("EXTRA_NAMA", nama);
                intent.putExtra("EXTRA_NEGARA", negara);
                intent.putExtra("EXTRA_TELEPON", telepon);
                startActivity(intent);
                finish();
            }

        });
    }
}
