import greenfoot.*;

/**
 * Actor untuk menampilkan tulisan di layar.
 * Tulisan bisa diberi latar gelap transparan (supaya terbaca di atas gambar)
 * atau tanpa latar (untuk tulisan di atas panel).
 */
public class Teks extends Actor
{
    private int ukuran;
    private Color warna;
    private boolean berlatar;

    // ---------- OVERLOADING: constructor dengan 2 versi ----------

    // Versi 1: dengan latar gelap
    public Teks(String isi, int ukuran, Color warna)
    {
        this(isi, ukuran, warna, true);
    }

    // Versi 2: pilih sendiri, dengan atau tanpa latar
    public Teks(String isi, int ukuran, Color warna, boolean berlatar)
    {
        this.ukuran = ukuran;
        this.berlatar = berlatar;
        ubah(isi, warna);
    }

    // ---------- OVERLOADING: ubah() dengan 2 versi ----------

    // Versi 1: ganti isi saja, warna tetap
    public void ubah(String isi)
    {
        ubah(isi, warna);
    }

    // Versi 2: ganti isi dan warna
    public void ubah(String isi, Color warnaBaru)
    {
        warna = warnaBaru;
        Color latar = berlatar ? new Color(0, 0, 0, 150) : new Color(0, 0, 0, 0);
        setImage(new GreenfootImage(" " + isi + " ", ukuran, warna, latar));
    }
}
