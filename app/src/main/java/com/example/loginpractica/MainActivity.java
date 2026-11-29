package com.example.loginpractica;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etUsuario, etPassword;
    private Button btnLogin;
    private AdminSQLiteOpenHelper admin;
    private SQLiteDatabase db;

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

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnOnClick(v);
            }
        });
    }

    public void btnOnClick(View v) {
        String user = etUsuario.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        String respuesta = valida(user, pass);

        if (respuesta.equals("ok")) {
            Intent intent = new Intent(this, Menu.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            etUsuario.setText("");
            etPassword.setText("");
        }
    }

    public String valida(String user, String pass) {
        try {
            admin = new AdminSQLiteOpenHelper(this, "administracion", null, 3);
            db = admin.getReadableDatabase();

            String[] parametros = {user};
            String sql = "SELECT id, nombre, usuario, pass FROM usuario WHERE usuario = ?";
            System.out.println(sql);

            Cursor cursor = db.rawQuery(sql, parametros);

            int id = 0;
            String nombre = "";
            String usuario2 = "";
            String pass2 = "";

            while (cursor.moveToNext()) {
                id = cursor.getInt(0);
                nombre = cursor.getString(1);
                usuario2 = cursor.getString(2);
                pass2 = cursor.getString(3);
                System.out.println("------- " + id + " " + nombre + " " + usuario2 + " " + pass2);
            }

            cursor.close();
            db.close();

            if (pass.equals(pass2) && !pass.equals("") && !user.equals("")) {
                return "ok";
            } else {
                return "error";
            }
        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
            return "";
        }
    }
}