import greenfoot.*;

/**
 * Tampilan di bagian atas layar: nyawa (hati), skor, level, dan
 * penanda item yang sedang aktif (perisai, sepatu, jam pasir).
 * Gambarnya hanya dibuat ulang kalau ada nilai yang berubah.
 */
public class Hud extends Actor
{
    private GreenfootImage panelKiri = new GreenfootImage("hud_kiri.png");
    private GreenfootImage panelKanan = new GreenfootImage("hud_kanan.png");
    private GreenfootImage hati = new GreenfootImage("hati_hud.png");
    private GreenfootImage hatiKosong = new GreenfootImage("hati_kosong.png");
    private GreenfootImage ikonPerisai = new GreenfootImage("telur.png");
    private GreenfootImage ikonSepatu = new GreenfootImage("sepatu.png");
    private GreenfootImage ikonJam = new GreenfootImage("jam.png");

    // Nilai terakhir yang digambar (-1 = belum pernah)
    private int sSkor = -1, sTinggi = -1, sNyawa = -1, sLevel = -1;
    private int sPerisai = -1, sSepatu = -1, sJam = -1;

    public Hud()
    {
        hati.scale(26, 26);
        hatiKosong.scale(26, 26);
        ikonPerisai.scale(28, 28);
        ikonSepatu.scale(28, 28);
        ikonJam.scale(28, 28);
        setImage(new GreenfootImage(600, 130));
    }

    public void perbarui(int skor, int tertinggi, int nyawa, int level, String namaLevel,
                         int perisai, int sepatu, int jam)
    {
        if (skor == sSkor && tertinggi == sTinggi && nyawa == sNyawa && level == sLevel
            && perisai == sPerisai && sepatu == sSepatu && jam == sJam)
        {
            return;
        }
        sSkor = skor; sTinggi = tertinggi; sNyawa = nyawa; sLevel = level;
        sPerisai = perisai; sSepatu = sepatu; sJam = jam;

        GreenfootImage g = getImage();
        g.clear();

        // Panel kiri: hati dan skor
        g.drawImage(panelKiri, 6, 6);
        for (int i = 0; i < JalanWorld.NYAWA_MAKS; i++)
        {
            g.drawImage(i < nyawa ? hati : hatiKosong, 16 + i * 32, 12);
        }
        g.drawImage(tulisan("Skor " + skor, 20, Color.WHITE), 118, 12);
        g.drawImage(tulisan("Tertinggi " + tertinggi, 13, new Color(255, 230, 150)), 16, 42);

        // Panel kanan: level
        g.drawImage(panelKanan, 364, 6);
        g.drawImage(tulisan("Level " + level + " / " + JalanWorld.LEVEL_MAKS, 20, Color.WHITE), 376, 12);
        g.drawImage(tulisan(namaLevel, 14, new Color(255, 230, 150)), 376, 40);

        // Item yang sedang aktif, lengkap dengan bar sisa waktunya
        int x = 10;
        x = chip(g, x, ikonPerisai, perisai, JalanWorld.DURASI_PERISAI, new Color(90, 200, 255));
        x = chip(g, x, ikonSepatu, sepatu, JalanWorld.DURASI_SEPATU, new Color(255, 120, 90));
        chip(g, x, ikonJam, jam, JalanWorld.DURASI_JAM, new Color(255, 200, 80));
    }

    // Menggambar satu penanda item aktif, lalu mengembalikan posisi x berikutnya
    private int chip(GreenfootImage g, int x, GreenfootImage ikon, int sisa, int total, Color warna)
    {
        if (sisa <= 0) return x;
        g.drawImage(ikon, x, 72);
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(x, 102, 28, 6);
        g.setColor(warna);
        g.fillRect(x, 102, Math.max(1, 28 * sisa / total), 6);
        return x + 38;
    }

    private GreenfootImage tulisan(String isi, int ukuran, Color warna)
    {
        return new GreenfootImage(isi, ukuran, warna, new Color(0, 0, 0, 0));
    }
}
