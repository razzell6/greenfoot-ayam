import greenfoot.*;

/** Bus: panjang dan lambat. Mulai muncul di Level 3. */
public class Bus extends Kendaraan
{
    public Bus(int arah)
    {
        super(arah);
    }

    public Bus(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 2; }
    public String getNamaGambar()  { return "bus.png"; }
    public int getLebar()          { return 150; }
    public int getTinggi()         { return 46; }
}
