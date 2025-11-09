package com.thomdev.mathdarkortiz;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "PreferenciasUsuario";
    private static final String KEY_NOMBRE_USUARIO = "nombre_usuario";

    private TextView tvBienvenida;
    private TextView tvMensaje;
    private Button btnComenzar;
    private SharedPreferences prefs;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        tvMensaje = findViewById(R.id.tvMensaje);
        btnComenzar = findViewById(R.id.btnComenzar);
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Verificar si el usuario ya está registrado
        String nombreUsuario = prefs.getString(KEY_NOMBRE_USUARIO, null);

        if (nombreUsuario == null || nombreUsuario.isEmpty()) {
            // Si no hay nombre, mostrar diálogo de registro
            mostrarDialogoRegistro();
        } else {
            // Si ya existe, mostrar bienvenida personalizada
            actualizarUIBienvenida(nombreUsuario);
        }

        btnComenzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Iniciar la Activity del menú principal de juegos
                Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                startActivity(intent);
                finish(); // Opcional: cierra MainActivity para que el usuario no pueda volver con el botón "atrás"
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void mostrarDialogoRegistro() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.Base_Theme_MathDarkOrtiz); // Usa un tema si lo definiste
        builder.setTitle("¡Bienvenido, nuevo jugador!");
        builder.setMessage("Por favor, ingresa tu nombre o alias:");

        final EditText input = new EditText(this);
        input.setTextColor(getResources().getColor(R.color.cyber_text_light));
        input.setHintTextColor(getResources().getColor(R.color.cyber_accent)); // Hint color
        input.setBackgroundTintList(getResources().getColorStateList(R.color.cyber_accent)); // Linea de input
        builder.setView(input);

        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String nombreIngresado = input.getText().toString().trim();
            if (!nombreIngresado.isEmpty()) {
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString(KEY_NOMBRE_USUARIO, nombreIngresado);
                editor.apply();
                actualizarUIBienvenida(nombreIngresado);
                Toast.makeText(MainActivity.this, "¡Bienvenido, " + nombreIngresado + "!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "El nombre no puede estar vacío.", Toast.LENGTH_SHORT).show();
                mostrarDialogoRegistro(); // Vuelve a mostrar si el nombre está vacío
            }
        });
        builder.setNegativeButton("Cancelar", (dialog, which) -> {
            Toast.makeText(MainActivity.this, "Debes ingresar un nombre para continuar.", Toast.LENGTH_LONG).show();
            mostrarDialogoRegistro(); // Forzar el ingreso de un nombre
        });

        builder.setCancelable(false); // No permitir cancelar el diálogo sin ingresar nombre
        AlertDialog dialog = builder.create();
        dialog.show();
        // Para cambiar los colores de los botones del AlertDialog (esto puede ser complicado y depende del tema)
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(getResources().getColor(R.color.cyber_accent));
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(getResources().getColor(R.color.cyber_text_light));
    }

    private void actualizarUIBienvenida(String nombreUsuario) {
        tvBienvenida.setText("Bienvenido, " + nombreUsuario + "!");
        tvMensaje.setText("¡El desafío cibernético te espera!");
    }
}