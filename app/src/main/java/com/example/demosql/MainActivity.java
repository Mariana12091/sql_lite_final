package com.example.demosql;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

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

        //CODIGO PARA CONECTARNOS A NUESTRA BD
        SQLiteDatabase db = openOrCreateDatabase("BD_ESTUDIANTES", Context.MODE_PRIVATE,null);

        //1.- CREAR TABLA
        db.execSQL("CREATE TABLE IF NOT EXISTS ESTUDIANTES (ID INTEGER PRIMARY KEY AUTOINCREMENT,NOMBRE VARCHAR,APELLIDOS VARCHAR,EDAD INTEGER)");

        //2.- LEER LA TABLA Y CARGAR A LISTVIEW
        final Cursor cursor_listar = db.rawQuery("select * from ESTUDIANTES",null);

        //3.- Ubicar nuestras columnas (Estos son índices de columna, no símbolos de variable)
        int ID = cursor_listar.getColumnIndex("ID");
        int NOMBRE = cursor_listar.getColumnIndex("NOMBRE");
        int APELLIDOS = cursor_listar.getColumnIndex("APELLIDOS");
        // Nota: Asegúrate de manejar el error si getColumnIndex devuelve -1 (columna no encontrada)

        //4.- RECORRER SELECT
        // Usamos final para poder acceder a ella desde el OnItemClickListener
        final ArrayList<Estudiante> lista_estudiantes = new ArrayList<Estudiante>();
        ArrayList<String> arreglo = new ArrayList<>();

        while( cursor_listar.moveToNext() )
        {
            // La clase Estudiante NECESITA un constructor vacío para esta línea.
            Estudiante obj = new Estudiante();

            // Las variables ID, NOMBRE, APELLIDOS en 'obj.' deben ser PUBLIC en Estudiante.java
            obj.ID = cursor_listar.getInt(ID);
            obj.NOMBRE = cursor_listar.getString(NOMBRE);
            obj.APELLIDOS = cursor_listar.getString(APELLIDOS);

            lista_estudiantes.add(obj);

            //agregar a lista para ArrayAdapter
            arreglo.add("# "+obj.ID+" "+obj.NOMBRE+" "+obj.APELLIDOS);
        }

        // Es buena práctica cerrar el cursor después de usarlo
        cursor_listar.close();

        //5.- Cargar informacion a ListView
        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1 ,arreglo);

        //6.- Declarar ListView
        ListView listViewDatos = findViewById(R.id.lista_estudiantes);
        listViewDatos.setAdapter(adapter);

        //boton agregar
        Button boton_agregar = findViewById(R.id.boton_editar);
        boton_agregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AgregarActivity.class);
                startActivity(intent);
            }
        });

        //11-11-2025
        //Listview al hacer click ir a detalle activity
        listViewDatos.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //Buscar ID del elemento a ver en detalle
                Estudiante objeto_actual = lista_estudiantes.get(position);
                //Mandar a Activity Detalle
                Intent intent_detalle = new Intent(MainActivity.this, DetalleActivity.class);
                intent_detalle.putExtra("ID", objeto_actual.ID);
                startActivity(intent_detalle);
            }
        });

        // Es buena práctica cerrar la conexión a la base de datos en onDestroy o después de usarla
        // db.close();
    }
}




