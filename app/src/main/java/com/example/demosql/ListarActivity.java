package com.example.demosql;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast; // Importar Toast para manejar errores si es necesario

import java.util.ArrayList;

public class ListarActivity extends AppCompatActivity {

    ListView lista;
    ArrayList<String> listData;
    ArrayList<Estudiante> listaEstudiantes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        lista = findViewById(R.id.lista_estudiantes);
        listData = new ArrayList<>();
        listaEstudiantes = new ArrayList<>();

        cargarDatos();

        // Adaptar datos al ListView
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listData);
        lista.setAdapter(adapter);

        // Acción al hacer clic en cualquier item
        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                // Obtenemos el estudiante seleccionado
                Estudiante seleccionado = listaEstudiantes.get(position);

                // Enviamos el ID a DetalleActivity
                Intent i = new Intent(ListarActivity.this, DetalleActivity.class);

                // CAMBIO 1: Usamos el campo público .ID en lugar del método .getId()
                i.putExtra("id", seleccionado.ID);

                startActivity(i);
            }
        });
    }

    private void cargarDatos() {
        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery("SELECT * FROM ESTUDIANTES", null);

        while (cursor.moveToNext()) {
            // Asumimos que el orden de las columnas es 0: ID, 1: NOMBRE, 2: APELLIDOS, 3: EDAD
            int id = cursor.getInt(0);
            String nombre = cursor.getString(1);
            String apellidos = cursor.getString(2); // Usamos APELLIDOS (Columna 2)
            int edad = cursor.getInt(3); // Agregamos EDAD (Columna 3)

            // CAMBIO 2: Usamos el constructor que coincida con la clase Estudiante corregida
            // Se requiere (int ID, String NOMBRE, String APELLIDOS, int EDAD)
            listaEstudiantes.add(new Estudiante(id, nombre, apellidos, edad));

            // Texto que veremos en la lista
            listData.add(id + " - " + nombre);
        }
        cursor.close();
        db.close(); // Cerrar la base de datos es una buena práctica
    }
}