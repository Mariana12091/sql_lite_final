package com.example.demosql;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class DetalleActivity extends AppCompatActivity {

    TextView txtId, txtNombre, txtDescripcion;
    Button btnEditar, btnEliminar;
    int idRecibido = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        txtId = findViewById(R.id.txtId);
        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        // Recuperamos el ID enviado desde ListarActivity
        idRecibido = getIntent().getIntExtra("id", 0);

        // Cargar datos desde la BD
        cargarDatos();

        // BOTÓN EDITAR
        btnEditar.setOnClickListener(v -> {
            Intent i = new Intent(DetalleActivity.this, EditarActivity.class);
            i.putExtra("id", idRecibido);
            startActivity(i);
        });

        // BOTÓN ELIMINAR
        btnEliminar.setOnClickListener(v -> {
            eliminar();
            finish();
            Intent i = new Intent(DetalleActivity.this, ListarActivity.class);
            startActivity(i);
        });
    }

    private void cargarDatos() {
        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery("SELECT * FROM ESTUDIANTES WHERE CODIGO = " + idRecibido, null);

        if (cursor.moveToFirst()) {
            txtId.setText("ID: " + cursor.getInt(0));
            txtNombre.setText(cursor.getString(1));
            txtDescripcion.setText(cursor.getString(2));
        }

        cursor.close();
    }

    private void eliminar() {
        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", MODE_PRIVATE, null);
        db.execSQL("DELETE FROM ESTUDIANTES WHERE CODIGO = " + idRecibido);
    }
}
