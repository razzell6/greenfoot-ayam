import greenfoot.*;

public class Truk extends Kendaraan
{
    public Truk(int arah)
    {
        super(arah);
    }

    public Truk(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 2; }
    public String getNamaGambar()  { return "truk.png"; }
    public int getLebar()          { return 120; }
    public int getTinggi()         { return 46; }
}
