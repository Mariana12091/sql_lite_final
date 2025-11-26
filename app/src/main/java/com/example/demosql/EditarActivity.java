package com.example.demosql;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class EditarActivity extends AppCompatActivity {

    EditText edtNombre, edtDescripcion;
    Button btnGuardar;
    int idRecibido = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        edtNombre = findViewById(R.id.edtNombre);
        edtDescripcion = findViewById(R.id.edtDescripcion);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Recibimos el ID desde DetalleActivity
        idRecibido = getIntent().getIntExtra("id", 0);

        // Cargar los datos actuales en los EditText
        cargarDatos();

        // BOTÓN GUARDAR (UPDATE)
        btnGuardar.setOnClickListener(v -> {
            actualizar();
            Intent i = new Intent(EditarActivity.this, ListarActivity.class);
            startActivity(i);
            finish();
        });
    }

    private void cargarDatos() {
        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery("SELECT * FROM ESTUDIANTES WHERE CODIGO = " + idRecibido, null);

        if (cursor.moveToFirst()) {
            edtNombre.setText(cursor.getString(1));
            edtDescripcion.setText(cursor.getString(2));
        }

        cursor.close();
    }

    private void actualizar() {
        String nuevoNombre = edtNombre.getText().toString();
        String nuevaDescripcion = edtDescripcion.getText().toString();

        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", MODE_PRIVATE, null);
        db.execSQL("UPDATE ESTUDIANTES SET NOMBRE='" + nuevoNombre +
                "', DESCRIPCION='" + nuevaDescripcion +
                "' WHERE CODIGO = " + idRecibido);
    }
}
