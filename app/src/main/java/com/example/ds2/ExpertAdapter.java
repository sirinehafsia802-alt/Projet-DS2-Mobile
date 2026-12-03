package com.example.ds2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

// Adapter obligatoirement herite men ArrayAdapter<Expert>
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final List<Expert> experts;

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
        this.experts = experts;
    }

    // Nbadlou contenu mte3 nafes l adapter bla man3mlou new ExpertAdapter()
    public void mettreAJourListe(List<Expert> nouvelleListe) {
        this.experts.clear();
        this.experts.addAll(nouvelleListe);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // N3awdou nesta3mlou convertView bch n7afthou 3al memoire
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        LinearLayout itemRootLayout = convertView.findViewById(R.id.itemRootLayout);
        ImageView imgIconeExpert = convertView.findViewById(R.id.imgIconeExpert);
        TextView txtNomExpert = convertView.findViewById(R.id.txtNomExpert);
        TextView txtSpecialiteExpert = convertView.findViewById(R.id.txtSpecialiteExpert);
        TextView txtTarifExpert = convertView.findViewById(R.id.txtTarifExpert);
        ImageView imgPastilleDispo = convertView.findViewById(R.id.imgPastilleDispo);

        Expert expert = getItem(position);

        if (expert != null) {
            imgIconeExpert.setImageResource(expert.getIconeResId());
            txtNomExpert.setText(expert.getNom());
            txtSpecialiteExpert.setText(expert.getSpecialite());

            // Formatage mte3 tarif ex: 45 DT/h
            String tarifTexte = (expert.getTarifHoraire() % 1 == 0)
                    ? ((int) expert.getTarifHoraire()) + " DT/h"
                    : expert.getTarifHoraire() + " DT/h";
            txtTarifExpert.setText(tarifTexte);

            // Pastille verte ken disponible w 7amra ken indisponible
            if (expert.isEstDisponible()) {
                imgPastilleDispo.setImageResource(R.drawable.pastille_verte);
            } else {
                imgPastilleDispo.setImageResource(R.drawable.pastille_rouge);
            }

            // Indisponible ET tarif > 50 DT -> fond gris clair + tarif rouge barre
            if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50.0) {
                itemRootLayout.setBackgroundColor(Color.parseColor("#E0E0E0"));
                txtTarifExpert.setTextColor(Color.RED);
                txtTarifExpert.setPaintFlags(txtTarifExpert.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // Nraj3ou style normal bch ma yeb9ach mrecycli 3al lignes lokhrin
                itemRootLayout.setBackgroundColor(Color.TRANSPARENT);
                txtTarifExpert.setTextColor(Color.parseColor("#222222"));
                txtTarifExpert.setPaintFlags(txtTarifExpert.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            }
        }

        return convertView;
    }
}