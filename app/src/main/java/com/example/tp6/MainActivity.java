package com.example.tp6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nom, prix;
    Button b;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        h = new Helper(this);
        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        b = findViewById(R.id.add);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sNom = nom.getText().toString().trim();
                String sPrix = prix.getText().toString().trim().replace(',', '.');
                if (sNom.isEmpty() || sPrix.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Remplis le nom et le prix", Toast.LENGTH_SHORT).show();
                    return;
                }
                double valeur;
                try {
                    valeur = Double.parseDouble(sPrix);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Prix invalide", Toast.LENGTH_SHORT).show();
                    return;
                }
                Produit p = new Produit(sNom, valeur);
                h.insertProduct(p);
                Intent i = new Intent(MainActivity.this, listeProduit.class);
                startActivity(i);
            }
        });
    }
}
