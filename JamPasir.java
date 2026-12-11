import greenfoot.*;

/** Jam pasir: semua kendaraan melambat selama beberapa detik. */
public class JamPasir extends Item
{
    // ---------- OVERRIDING ----------
    public String getNamaGambar() { return "jam.png"; }
    public String getNamaItem()   { return "Waktu Melambat"; }
    public String getNamaSuara()  { return "jam.wav"; }
    public int getPoin()          { return 10; }
    public Color getWarna()       { return new Color(255, 205, 90); }

    public void efek(Ayam ayam, JalanWorld dunia)
    {
        dunia.perlambat(JalanWorld.DURASI_JAM);
    }
}
