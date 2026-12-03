package com.example.ds2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

// Activite louwla mte3 l annuaire f package com.example.ds2
public class MainActivity extends AppCompatActivity {

    // Les cles mte3 putExtra b initiales en majuscules
    public static final String CLE_NOM = "SH_EXPERT_NOM";
    public static final String CLE_SPECIALITE = "SH_EXPERT_SPECIALITE";
    public static final String CLE_TARIF = "SH_EXPERT_TARIF";
    public static final String CLE_TELEPHONE = "SH_EXPERT_TELEPHONE";
    public static final String CLE_EMAIL = "SH_EXPERT_EMAIL";
    public static final String CLE_LATITUDE = "SH_EXPERT_LATITUDE";
    public static final String CLE_LONGITUDE = "SH_EXPERT_LONGITUDE";
    public static final String CLE_DISPONIBLE = "SH_EXPERT_DISPONIBLE";
    public static final String CLE_ICONE = "SH_EXPERT_ICONE";
    public static final String CLE_RANG = "SH_EXPERT_RANG";
    public static final String CLE_TOTAL = "SH_EXPERT_TOTAL";

    private List<Expert> tousLesExperts;
    private List<Expert> listeAffichee;
    private ExpertAdapter adapter;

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

        SwitchCompat switchDisponibles = findViewById(R.id.switchDisponibles);
        ListView listViewExperts = findViewById(R.id.listViewExperts);

        // Njoubou les 12 experts mel ExpertDataSource
        tousLesExperts = ExpertDataSource.getExperts();
        listeAffichee = new ArrayList<>(tousLesExperts);

        // N3mlou instance wa7da mte3 ExpertAdapter bla man3awdou nbadlouha fel filtre
        adapter = new ExpertAdapter(this, listeAffichee);
        listViewExperts.setAdapter(adapter);

        // Ki nbadlou l filtre, nbadlou l liste mte3 nafes l adapter
        switchDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> appliquerFiltre(isChecked));

        // Ki nenzlou 3la ligne, n7ellou DetailActivity b Intent explicite
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expertSelectionne = listeAffichee.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(CLE_NOM, expertSelectionne.getNom());
            intent.putExtra(CLE_SPECIALITE, expertSelectionne.getSpecialite());
            intent.putExtra(CLE_TARIF, expertSelectionne.getTarifHoraire());
            intent.putExtra(CLE_TELEPHONE, expertSelectionne.getTelephone());
            intent.putExtra(CLE_EMAIL, expertSelectionne.getEmail());
            intent.putExtra(CLE_LATITUDE, expertSelectionne.getLatitude());
            intent.putExtra(CLE_LONGITUDE, expertSelectionne.getLongitude());
            intent.putExtra(CLE_DISPONIBLE, expertSelectionne.isEstDisponible());
            intent.putExtra(CLE_ICONE, expertSelectionne.getIconeResId());

            // Rang w total fel liste affichée (position yebda mel 0)
            intent.putExtra(CLE_RANG, position + 1);
            intent.putExtra(CLE_TOTAL, listeAffichee.size());

            startActivity(intent);
        });
    }

    // Nfiltriw les experts selon l etat mte3 l filtre sans recréer l adapter
    private void appliquerFiltre(boolean afficherUniquementDisponibles) {
        List<Expert> resultat = new ArrayList<>();
        for (Expert expert : tousLesExperts) {
            if (!afficherUniquementDisponibles || expert.isEstDisponible()) {
                resultat.add(expert);
            }
        }
        adapter.mettreAJourListe(resultat);
    }
}