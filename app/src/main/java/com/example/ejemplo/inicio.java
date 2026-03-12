package com.example.ejemplo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class inicio extends AppCompatActivity {

    EditText edtUsuario, edtPassword;
    AppCompatButton btnLogin;

    String usuarioCorrecto = "yerlis";
    String passwordCorrecto = "12345678";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String usuario = edtUsuario.getText().toString().trim();
                String password = edtPassword.getText().toString().trim();

                if(usuario.isEmpty() || password.isEmpty()){

                    Toast.makeText(inicio.this,
                            "Los campos están vacíos",
                            Toast.LENGTH_LONG).show();

                }else if(usuario.equals(usuarioCorrecto) && password.equals(passwordCorrecto)){

                    Intent intent = new Intent(inicio.this, PantallaPrincipal.class);
                    intent.putExtra("usuario", usuario);
                    startActivity(intent);

                }else{

                    Toast.makeText(inicio.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_LONG).show();

                }

            }
        });

    }
}


