package com.example.loginpractica;

import android.content.DialogInterface;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CrearActivity extends AppCompatActivity {

    private EditText etId, etNombre, etCosto, etFecha;
    private Button btnGuardar, btnRegresar;
    private AdminSQLiteOpenHelper admin;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crear);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etId = findViewById(R.id.etIdCrear);
        etNombre = findViewById(R.id.etNombreCrear);
        etCosto = findViewById(R.id.etCostoCrear);
        etFecha = findViewById(R.id.etFechaCrear);
        btnGuardar = findViewById(R.id.btnGuardarCrear);
        btnRegresar = findViewById(R.id.btnRegresarCrear);

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnAceptarClick(v);
            }
        });
    }

    public void btnAceptarClick(View v) {
        String id = etId.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String costo = etCosto.getText().toString().trim();
        String fecha = etFecha.getText().toString().trim();

        String error = "";
        if (id.equals("")) {
            error += "Falta el ID\n";
        }
        if (nombre.equals("")) {
            error += "Falta el nombre\n";
        }
        if (costo.equals("")) {
            error += "Falta el costo\n";
        }
        if (fecha.equals("")) {
            error += "Falta la fecha\n";
        }

        if (error.equals("")) {
            insertarDB(id, nombre, costo, fecha);
        } else {
            alerta(error, "Error");
        }
    }

    public void insertarDB(String id, String nombre, String costo, String fecha) {
        try {
            admin = new AdminSQLiteOpenHelper(this, "administracion", null, 3);
            db = admin.getWritableDatabase();

            String sql = "INSERT INTO articulo (id, nombre, costo, fecha) VALUES (" +
                    id + ", '" + nombre + "', " + costo + ", '" + fecha + "')";
            System.out.println(sql);

            db.execSQL(sql);
            db.close();

            System.out.println("OK");
            alerta("Se creó el artículo", "Información");

            etId.setText("");
            etNombre.setText("");
            etCosto.setText("");
            etFecha.setText("");
        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
            alerta("Error al crear el artículo (verifica que el ID no esté repetido)", "Error");
        }
    }

    public void alerta(String linea, String titulo) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(titulo);
        builder.setMessage(linea);
        builder.setCancelable(true);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Solo informativo
            }
        });
        builder.show();
    }
}