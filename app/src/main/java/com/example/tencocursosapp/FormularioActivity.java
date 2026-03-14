package com.example.tencocursosapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FormularioActivity extends AppCompatActivity {

    EditText etNombre, etCorreo, etTelefono;
    RadioGroup rgCursos;
    CheckBox cbTerminos;
    Button btnEnviar, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        rgCursos = findViewById(R.id.rgCursos);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnEnviar = findViewById(R.id.btnEnviar);
        btnSalir = findViewById(R.id.btnSalir);

        btnEnviar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString();
            String correo = etCorreo.getText().toString();
            String telefono = etTelefono.getText().toString();

            int cursoId = rgCursos.getCheckedRadioButtonId();

            if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (cursoId == -1) {
                Toast.makeText(this, "Selecciona un curso", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!cbTerminos.isChecked()) {
                Toast.makeText(this, "Debes aceptar los términos", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rb = findViewById(cursoId);
            String curso = rb.getText().toString();

            Intent intent = new Intent(FormularioActivity.this, ConfirmacionActivity.class);
            intent.putExtra("nombre", nombre);
            intent.putExtra("correo", correo);
            intent.putExtra("telefono", telefono);
            intent.putExtra("curso", curso);
            startActivity(intent);
        });

        btnSalir.setOnClickListener(v -> finishAffinity());
    }
}