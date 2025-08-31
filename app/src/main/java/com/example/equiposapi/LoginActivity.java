package com.example.equiposapi;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

public class LoginActivity extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin, btnGoRegister;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DBHelper(this);

        etUser = findViewById(R.id.etUsuario);
        etPass = findViewById(R.id.etContrasena);
        etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        btnLogin = findViewById(R.id.btnInicioDeSesion);
        btnGoRegister = findViewById(R.id.btnCrearCuenta);

        btnLogin.setOnClickListener(v -> doLogin());
        btnGoRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void doLogin() {
        String user = etUser.getText().toString().trim();
        char[] passChar = etPass.getText().toString().toCharArray();

        if (user.isEmpty() || passChar.length == 0) {
            Toast.makeText(this, "Usuario o contraseña obligatorio", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            boolean ok = db.checkLogin(user, passChar);
            if (ok) {
                Toast.makeText(this, "Bienvenido " + user, Toast.LENGTH_LONG).show();
                Intent i = new Intent(LoginActivity.this, MainActivity.class);
                i.putExtra("username", user);
                startActivity(i);
                finish();
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Ocurrió un error al iniciar sesión", Toast.LENGTH_SHORT).show();
        } finally {
            java.util.Arrays.fill(passChar, '\u0000');
        }
    }
}
