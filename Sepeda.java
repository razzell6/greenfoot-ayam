import greenfoot.*;

/** Sepeda: sangat lambat tetapi kecil. Mulai muncul di Level 2. */
public class Sepeda extends Kendaraan
{
    public Sepeda(int arah)
    {
        super(arah);
    }

    public Sepeda(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 1; }
    public String getNamaGambar()  { return "sepeda.png"; }
    public int getLebar()          { return 44; }
    public int getTinggi()         { return 24; }
}
