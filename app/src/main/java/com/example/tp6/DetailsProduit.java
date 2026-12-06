package com.example.tp6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsProduit extends AppCompatActivity {
    EditText nom, prix;
    Button modi, sup;
    String id;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_details_produit);
        h = new Helper(this);
        nom = findViewById(R.id.nom);
        prix = findViewById(R.id.prix);
        modi = findViewById(R.id.modi);
        sup = findViewById(R.id.sup);
        id = getIntent().getStringExtra("id");
        if (id == null) {
            finish();
            return;
        }
        // Récupérer le produit souhaité par son id
        Produit p = h.getOneProduct(Integer.parseInt(id));
        nom.setText(p.getNom());
        prix.setText(String.valueOf(p.getPrix()));
        modi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sNom = nom.getText().toString().trim();
                String sPrix = prix.getText().toString().trim().replace(',', '.');
                if (sNom.isEmpty() || sPrix.isEmpty()) {
                    Toast.makeText(DetailsProduit.this, "Remplis le nom et le prix", Toast.LENGTH_SHORT).show();
                    return;
                }
                double valeur;
                try {
                    valeur = Double.parseDouble(sPrix);
                } catch (NumberFormatException e) {
                    Toast.makeText(DetailsProduit.this, "Prix invalide", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Créer le produit avec les nouvelles valeurs
                Produit pr = new Produit(Integer.parseInt(id), sNom, valeur);
                h.updateProduct(pr);
                Intent i = new Intent(DetailsProduit.this, listeProduit.class);
                startActivity(i);
                finish();
            }
        });
        sup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                h.deleteProduct(Integer.parseInt(id));
                Intent i = new Intent(DetailsProduit.this, listeProduit.class);
                startActivity(i);
                finish();
            }
        });
    }
}
