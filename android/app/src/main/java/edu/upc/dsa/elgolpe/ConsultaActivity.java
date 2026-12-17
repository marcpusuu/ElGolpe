package edu.upc.dsa.elgolpe;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;

import edu.upc.dsa.elgolpe.api.ApiClient;
import edu.upc.dsa.elgolpe.models.Consulta;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Minim 2: formulari per enviar una consulta (POST /question)
public class ConsultaActivity extends AppCompatActivity {

    EditText etTema;
    EditText etMissatge;
    Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta);

        etTema = findViewById(R.id.etTema);
        etMissatge = findViewById(R.id.etMissatge);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnEnviar.setOnClickListener(v -> enviar());
    }

    private void enviar() {
        String tema = etTema.getText().toString();
        String missatge = etMissatge.getText().toString();

        if (tema.isEmpty() || missatge.isEmpty()) {
            Toast.makeText(this, "Omple el tema i el missatge", Toast.LENGTH_SHORT).show();
            return;
        }

        String data = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        String usuari = new SessionManager(this).getNombre();
        Consulta consulta = new Consulta(data, tema, missatge, usuari);

        ApiClient.getApi().enviarConsulta(consulta).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ConsultaActivity.this, "Consulta enviada", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ConsultaActivity.this, "Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(ConsultaActivity.this, "No es pot connectar amb el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
