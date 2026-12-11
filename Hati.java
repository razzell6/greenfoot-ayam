import greenfoot.*;

/** Hati: menambah satu nyawa (maksimal 3). */
public class Hati extends Item
{
    // ---------- OVERRIDING ----------
    public String getNamaGambar() { return "hati.png"; }
    public String getNamaItem()   { return "Nyawa +1"; }
    public String getNamaSuara()  { return "hati.wav"; }
    public int getPoin()          { return 15; }
    public Color getWarna()       { return new Color(255, 120, 150); }

    public void efek(Ayam ayam, JalanWorld dunia)
    {
        dunia.tambahNyawa();
    }
}
