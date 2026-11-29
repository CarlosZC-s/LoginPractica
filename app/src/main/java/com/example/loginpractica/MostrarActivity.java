package com.example.loginpractica;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MostrarActivity extends AppCompatActivity {

    private RecyclerView rvArticulos;
    private List<Articulo> lista;
    private AdminSQLiteOpenHelper admin;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mostrar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lista = new ArrayList<>();
        rvArticulos = findViewById(R.id.rvArticulos);
        rvArticulos.setLayoutManager(new GridLayoutManager(this, 1));

        Button btnRegresar = findViewById(R.id.btnRegresarMostrar);
        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        cargarArticulos();
    }

    private void cargarArticulos() {
        try {
            admin = new AdminSQLiteOpenHelper(this, "administracion", null, 3);
            db = admin.getReadableDatabase();

            String sql = "SELECT * FROM articulo";
            System.out.println(sql);

            Cursor cursor = db.rawQuery(sql, null);

            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String nombre = cursor.getString(1);
                double costo = cursor.getDouble(2);
                String fecha = cursor.getString(3);
                System.out.println("------- " + id + " " + nombre + " " + costo + " " + fecha);
                lista.add(new Articulo(id, nombre, costo, fecha));
            }

            cursor.close();
            db.close();
        } catch (Exception e) {
            System.out.println("Error al mostrar: " + e.getMessage());
        }

        Adaptador adaptador = new Adaptador(lista);
        rvArticulos.setAdapter(adaptador);
    }
}