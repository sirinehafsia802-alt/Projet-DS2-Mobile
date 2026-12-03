package com.example.ds2;

import java.util.ArrayList;


public class ExpertDataSource {

    // méthode statique bch traja3 lista ta3 les expert
    public static ArrayList<Expert> getExperts() {
        ArrayList<Expert> listeExperts = new ArrayList<>();

        // les 12 expert
        listeExperts.add(new Expert(
                "Sami Ben Ali", "Plombier", 45.0, "21111222", "sami.plombier@mail.tn",
                36.8065, 10.1815, true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert(
                "Karim Trabelsi", "Serrurier", 65.0, "22333444", "karim.serrurier@mail.tn",
                35.8256, 10.6369, false, android.R.drawable.ic_lock_idle_lock));

        listeExperts.add(new Expert(
                "Amira Gharbi", "Réparateur machine à café", 55.0, "50555666", "amira.cafe@mail.tn",
                36.8625, 10.1956, true, android.R.drawable.ic_menu_preferences));

        listeExperts.add(new Expert(
                "Walid Jaziri", "Électricien", 40.0, "98777888", "walid.elec@mail.tn",
                35.6781, 10.0963, false, android.R.drawable.ic_menu_compass));

        listeExperts.add(new Expert(
                "Nadia Mansour", "Réparateur Telecom", 70.0, "24999000", "nadia.telecom@mail.tn",
                34.7406, 10.7603, false, android.R.drawable.ic_menu_call));

        listeExperts.add(new Expert(
                "Hichem Khelifi", "Climatisation", 60.0, "52123456", "hichem.clim@mail.tn",
                35.7643, 10.8113, true, android.R.drawable.ic_menu_rotate));

        listeExperts.add(new Expert(
                "Youssef Bouazizi", "Menuisier", 35.0, "97654321", "youssef.bois@mail.tn",
                36.4561, 10.7376, true, android.R.drawable.ic_menu_edit));

        listeExperts.add(new Expert(
                "Fatma Chaabane", "Chauffagiste", 80.0, "29876543", "fatma.chauffage@mail.tn",
                36.8190, 10.1658, false, android.R.drawable.ic_menu_today));

        listeExperts.add(new Expert(
                "Mehdi Ayari", "Vitrier", 50.0, "55443322", "mehdi.vitre@mail.tn",
                35.5047, 11.0622, false, android.R.drawable.ic_menu_gallery));

        listeExperts.add(new Expert(
                "Salma Hammami", "Domotique", 75.0, "20112233", "salma.smart@mail.tn",
                36.8491, 10.2683, true, android.R.drawable.ic_menu_myplaces));

        listeExperts.add(new Expert(
                "Tarek Mejri", "Peintre", 30.0, "99887766", "tarek.peinture@mail.tn",
                33.8815, 10.0982, true, android.R.drawable.ic_menu_view));

        listeExperts.add(new Expert(
                "Ines Dridi", "Réparateur Électroménager", 62.0, "54321987", "ines.electro@mail.tn",
                37.2744, 9.8739, false, android.R.drawable.ic_menu_help));

        return listeExperts;
    }
}