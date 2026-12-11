import greenfoot.*;

/** Ambulans: sangat cepat, lampu sirenenya berkedip. Mulai muncul di Level 4. */
public class Ambulans extends Kendaraan
{
    private int hitung = 0;
    private GreenfootImage gambarA, gambarB;

    public Ambulans(int arah)
    {
        super(arah);
    }

    public Ambulans(int arah, int tambahan)
    {
        super(arah, tambahan);
    }

    // ---------- OVERRIDING ----------
    public int getKecepatanDasar() { return 6; }
    public String getNamaGambar()  { return "ambulans_a.png"; }
    public int getLebar()          { return 84; }
    public int getTinggi()         { return 40; }

    // Lampu sirene bergantian merah-biru tiap 10 frame
    protected void animasi()
    {
        hitung++;
        if (hitung % 10 != 1) return;
        if (gambarA == null)
        {
            gambarA = buatGambar("ambulans_a.png");
            gambarB = buatGambar("ambulans_b.png");
        }
        setImage(((hitung / 10) % 2 == 0) ? gambarA : gambarB);
    }

    // Bunyikan sirene saat ambulans muncul (hanya jika belum ada ambulans lain)
    protected void addedToWorld(World w)
    {
        super.addedToWorld(w);
        if (getWorld() != null && getWorld().getObjects(Ambulans.class).size() == 1)
        {
            Greenfoot.playSound("sirene.wav");
        }
    }
}
