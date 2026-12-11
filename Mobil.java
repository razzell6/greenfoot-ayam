import greenfoot.*;

public class Mobil extends Kendaraan
{
    public Mobil(int arah)
    {
        super(arah);
    }

    public Mobil(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 3; }
    public String getNamaGambar()  { return "mobil.png"; }
    public int getLebar()          { return 70; }
    public int getTinggi()         { return 38; }
}
