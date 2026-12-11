import greenfoot.*;

/** Sepatu Kluk: Kluk berlari lebih cepat selama beberapa detik. */
public class Sepatu extends Item
{
    // ---------- OVERRIDING ----------
    public String getNamaGambar() { return "sepatu.png"; }
    public String getNamaItem()   { return "Lari Cepat"; }
    public String getNamaSuara()  { return "sepatu.wav"; }
    public int getPoin()          { return 10; }
    public Color getWarna()       { return new Color(255, 130, 100); }

    public void efek(Ayam ayam, JalanWorld dunia)
    {
        ayam.beriSepatu(JalanWorld.DURASI_SEPATU);
    }
}
