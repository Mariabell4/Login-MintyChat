package com.example.mintychat;

import android.content.Context;
import android.content.SharedPreferences;

public class UserSessionManager {

    private static final String PREF_NAME = "mintychat_user_session";
    private static final String KEY_NAMA = "nama_akun";
    private static final String KEY_NEGARA = "negara_akun";
    private static final String KEY_KODE_NEGARA = "kode_negara";
    private static final String KEY_BIO = "bio_akun";

    public static void simpanLogin(Context context, String nama, String negara, String kodeNegara) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String namaBersih = (nama == null) ? "" : nama.trim();
        String negaraBersih = (negara == null || negara.trim().isEmpty())
                ? tebakNegaraDariKode(kodeNegara)
                : negara.trim();

        prefs.edit()
                .putString(KEY_NAMA, namaBersih)
                .putString(KEY_NEGARA, negaraBersih)
                .putString(KEY_KODE_NEGARA, kodeNegara == null ? "+62" : kodeNegara.trim())
                .apply();
    }

    public static String getNama(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_NAMA, "");
    }

    public static String getNegara(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String negara = prefs.getString(KEY_NEGARA, "");
        if (negara == null || negara.trim().isEmpty()) {
            return tebakNegaraDariKode(prefs.getString(KEY_KODE_NEGARA, "+62"));
        }
        return negara;
    }

    public static String getBio(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_BIO, ""); // Awalnya kosong
    }

    public static void simpanBio(Context context, String bio) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_BIO, bio == null ? "" : bio.trim()).apply();
    }

    public static String tebakNegaraDariKode(String kode) {
        if (kode == null) return "Indonesia";
        String k = kode.trim();
        if (k.contains("62")) return "Indonesia";
        if (k.contains("60")) return "Malaysia";
        if (k.contains("65")) return "Singapura";
        if (k.contains("1")) return "Amerika Serikat";
        if (k.contains("81")) return "Jepang";
        if (k.contains("82")) return "Korea Selatan";
        return "Indonesia";
    }
}
