package com.example.project_6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Spinner spinnerJenis;
    Button btnAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        spinnerJenis = findViewById(R.id.spinnerJenis);
        btnAlert = findViewById(R.id.btnAlert);

        // Isi pilihan spinner
        String[] jenis = {"School", "Rumah", "Kantor"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, jenis);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerJenis.setAdapter(adapter);

        // Ketika tombol Alert ditekan
        btnAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nomor = etPhone.getText().toString().trim();
                String jenisTelepon = spinnerJenis.getSelectedItem().toString();

                if (nomor.isEmpty()) {
                    etPhone.setError("Masukkan nomor telepon!");
                    return;
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Alert");
                builder.setMessage("Nomor Telepon Anda " + nomor +
                        "? Klik OK jika sudah benar, atau klik CANCEL jika salah.");

                builder.setPositiveButton("OK", (dialog, which) -> {
                    // Tambahkan aksi jika OK ditekan
                });

                builder.setNegativeButton("CANCEL", (dialog, which) -> {
                    dialog.dismiss();
                });

                builder.show();
            }
        });
    }
}