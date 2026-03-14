package com.example.tencocursosapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmacionActivity extends AppCompatActivity {

    TextView tvResultado;
    Button btnFinalizar, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacion);

        tvResultado = findViewById(R.id.tvResultado);
        btnFinalizar = findViewById(R.id.btnFinalizar);
        btnSalir = findViewById(R.id.btnSalirConfirmacion);

        String nombre = getIntent().getStringExtra("nombre");
        String correo = getIntent().getStringExtra("correo");
        String telefono = getIntent().getStringExtra("telefono");
        String curso = getIntent().getStringExtra("curso");

        String mensaje = "Inscripción exitosa\n\n" +
                "Nombre: " + nombre + "\n" +
                "Correo: " + correo + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Curso seleccionado: " + curso;

        tvResultado.setText(mensaje);

        btnFinalizar.setOnClickListener(v -> {
            Toast.makeText(this, "Registro finalizado con éxito", Toast.LENGTH_SHORT).show();
            finishAffinity();
        });

        btnSalir.setOnClickListener(v -> finishAffinity());
    }
}