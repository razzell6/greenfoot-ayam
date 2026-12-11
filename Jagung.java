import greenfoot.*;

/** Biji jagung: hanya menambah poin. */
public class Jagung extends Item
{
    // ---------- OVERRIDING ----------
    public String getNamaGambar() { return "jagung.png"; }
    public String getNamaItem()   { return "Jagung"; }
    public String getNamaSuara()  { return "item.wav"; }
    public int getPoin()          { return 5; }

    public void efek(Ayam ayam, JalanWorld dunia)
    {
        // Tidak ada efek tambahan, cukup poinnya
    }
}
