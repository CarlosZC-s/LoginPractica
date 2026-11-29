package com.example.loginpractica;

import android.content.DialogInterface;
import android.database.Cursor;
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

public class ModificarActivity extends AppCompatActivity {

    private EditText etId, etNombre, etCosto, etFecha;
    private Button btnBuscar, btnActualizar, btnRegresar;
    private AdminSQLiteOpenHelper admin;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_modificar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etId = findViewById(R.id.etIdModificar);
        etNombre = findViewById(R.id.etNombreModificar);
        etCosto = findViewById(R.id.etCostoModificar);
        etFecha = findViewById(R.id.etFechaModificar);
        btnBuscar = findViewById(R.id.btnBuscarModificar);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnRegresar = findViewById(R.id.btnRegresarModificar);

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnSearchClick(v);
            }
        });

        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnAceptarClick(v);
            }
        });
    }

    public void btnSearchClick(View v) {
        String clave = etId.getText().toString().trim();
        if (!clave.equals("")) {
            mostrar(clave);
        } else {
            alerta("Ingresa un ID para buscar", "Error");
        }
    }

    public void mostrar(String clave) {
        try {
            admin = new AdminSQLiteOpenHelper(this, "administracion", null, 3);
            db = admin.getReadableDatabase();

            String sql = "SELECT id, nombre, costo, fecha FROM articulo WHERE id = " + clave;
            System.out.println(sql);

            etNombre.setText("");
            etCosto.setText("");
            etFecha.setText("");

            Cursor cursor = db.rawQuery(sql, null);

            String id = "";
            String nombre = "";
            String costo = "";
            String fecha = "";

            while (cursor.moveToNext()) {
                id = String.valueOf(cursor.getInt(0));
                nombre = cursor.getString(1);
                costo = String.valueOf(cursor.getDouble(2));
                fecha = cursor.getString(3);
                System.out.println("------- " + id + " " + nombre + " " + costo + " " + fecha);

                etNombre.setText(nombre);
                etCosto.setText(costo);
                etFecha.setText(fecha);
            }

            cursor.close();
            db.close();
        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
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
            updateDB(id, nombre, costo, fecha);
        } else {
            alerta(error, "Error");
        }
    }

    public void updateDB(String id, String nombre, String costo, String fecha) {
        try {
            admin = new AdminSQLiteOpenHelper(this, "administracion", null, 3);
            db = admin.getWritableDatabase();

            String sql = "UPDATE articulo SET nombre = '" + nombre + "', costo = " + costo +
                    ", fecha = '" + fecha + "' WHERE id = " + id;
            System.out.println(sql);

            db.execSQL(sql);
            db.close();

            System.out.println("OK");
            alerta("Se modificó el artículo", "Información");

            etId.setText("");
            etNombre.setText("");
            etCosto.setText("");
            etFecha.setText("");
        } catch (Exception e) {
            System.out.println("Error al modificar: " + e.getMessage());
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