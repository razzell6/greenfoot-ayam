import greenfoot.*;

/** Telur perisai: Kluk kebal tabrakan selama beberapa detik. */
public class TelurPerisai extends Item
{
    // ---------- OVERRIDING ----------
    public String getNamaGambar() { return "telur.png"; }
    public String getNamaItem()   { return "Perisai"; }
    public String getNamaSuara()  { return "perisai.wav"; }
    public int getPoin()          { return 10; }
    public Color getWarna()       { return new Color(120, 220, 255); }

    public void efek(Ayam ayam, JalanWorld dunia)
    {
        ayam.beriPerisai(JalanWorld.DURASI_PERISAI);
    }
}
