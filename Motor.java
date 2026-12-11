import greenfoot.*;

public class Motor extends Kendaraan
{
    public Motor(int arah)
    {
        super(arah);
    }

    public Motor(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 5; }
    public String getNamaGambar()  { return "motor.png"; }
    public int getLebar()          { return 40; }
    public int getTinggi()         { return 26; }
}
