package com.ejemplo.appmascotas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtTipo, txtEdad, txtDuenio;
    Button btnGuardar;

    DatabaseReference referencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.txtNombre);
        txtTipo = findViewById(R.id.txtTipo);
        txtEdad = findViewById(R.id.txtEdad);
        txtDuenio = findViewById(R.id.txtDuenio);
        btnGuardar = findViewById(R.id.btnGuardar);

        referencia = FirebaseDatabase.getInstance().getReference("Mascotas");

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nombre = txtNombre.getText().toString();
                String tipo = txtTipo.getText().toString();
                int edad = Integer.parseInt(txtEdad.getText().toString());
                String duenio = txtDuenio.getText().toString();

                Mascota mascota = new Mascota(
                        nombre,
                        tipo,
                        edad,
                        duenio
                );

                referencia.push().setValue(mascota);

                Toast.makeText(MainActivity.this,
                        "Mascota guardada",
                        Toast.LENGTH_SHORT).show();

                txtNombre.setText("");
                txtTipo.setText("");
                txtEdad.setText("");
                txtDuenio.setText("");
            }
        });
    }
}