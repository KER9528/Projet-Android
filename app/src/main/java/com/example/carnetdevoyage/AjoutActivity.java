package com.example.carnetdevoyage;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AjoutActivity extends AppCompatActivity {

    private EditText etNom;
    private EditText etPays;
    private EditText etDescription;
    private EditText etNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ajout);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Récupération des champs
        etNom = findViewById(R.id.etNom);
        etPays = findViewById(R.id.etPays);
        etDescription = findViewById(R.id.etDescription);
        etNote = findViewById(R.id.etNote);

        // Récupération des boutons
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);
        Button btnAnnuler = findViewById(R.id.btnAnnuler);

        // Gestion des clics
        btnEnregistrer.setOnClickListener(v -> verifierFormulaire());
        btnAnnuler.setOnClickListener(v -> finish());
    }

    private void verifierFormulaire() {

        String nom = etNom.getText().toString().trim();
        String pays = etPays.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String note = etNote.getText().toString().trim();

        if (nom.isEmpty()) {
            Toast.makeText(this, R.string.erreur_nom,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (pays.isEmpty()) {
            Toast.makeText(this, R.string.erreur_pays,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (description.isEmpty()) {
            Toast.makeText(this, R.string.erreur_description,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (note.isEmpty()) {
            Toast.makeText(this, R.string.erreur_note,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Vérification de la note entre 1 et 5
        if (!note.matches("[1-5]")) {
            Toast.makeText(this, R.string.erreur_note_invalide,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Confirmation
        Toast.makeText(this, R.string.confirmation_ajout,
                Toast.LENGTH_SHORT).show();
    }
}