package com.example.equiposapi;

import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUser;
    private EditText etPass;
    private EditText etConfirm;

    private Button btnCreate;
    private Button btnBack;

    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DBHelper(this);

        etUser    = findViewById(R.id.etUsuarioReg);
        etPass    = findViewById(R.id.etContrasenaReg);
        etConfirm = findViewById(R.id.etConfirmarContrasenaReg);

        etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        etConfirm.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        btnCreate = findViewById(R.id.btnCrearCuentaReg);
        btnBack   = findViewById(R.id.btnVolver);

        btnCreate.setOnClickListener(v -> doRegister());
        btnBack.setOnClickListener(v -> finish());
    }

    private void doRegister() {
        String user = etUser.getText().toString().trim();
        String pass = etPass.getText().toString();
        String confirm = etConfirm.getText().toString();

        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            Toast.makeText(this, "complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confirm)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        if (user.length() < 3 || pass.length() < 6) {
            Toast.makeText(this, "Usuario (>=3) y contraseña (>=6)", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            if (db.userExists(user)) {
                Toast.makeText(this, "El usuario ya existe", Toast.LENGTH_SHORT).show();
                return;
            }

            long id = db.insertUser(user, pass.toCharArray());
            if (id != -1) {
                Toast.makeText(this, "Cuenta creada", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "No se pudo crear el usuario", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error en crear el usuario", Toast.LENGTH_SHORT).show();
        }

    }
}