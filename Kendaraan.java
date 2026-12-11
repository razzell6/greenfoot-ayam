import greenfoot.*;

/**
 * Superclass abstrak untuk semua kendaraan (ABSTRACTION).
 * Subclass wajib meng-override empat method get...() di bawah (OVERRIDING).
 */
public abstract class Kendaraan extends Actor
{
    private int arah;        // 1 = ke kanan, -1 = ke kiri
    private int kecepatan;

    // ---------- OVERLOADING: constructor dengan 2 versi ----------

    // Versi 1: tanpa tambahan kecepatan
    public Kendaraan(int arah)
    {
        this(arah, 0);
    }

    // Versi 2: dengan tambahan kecepatan (naik tiap level)
    public Kendaraan(int arah, int tambahan)
    {
        this.arah = arah;
        this.kecepatan = getKecepatanDasar() + tambahan;
        setImage(buatGambar(getNamaGambar()));
    }

    // ---------- Method abstract (di-override tiap subclass) ----------
    public abstract int getKecepatanDasar();
    public abstract String getNamaGambar();
    public abstract int getLebar();
    public abstract int getTinggi();

    // Dipanggil tiap frame. Kosong di sini, subclass boleh mengisinya
    // (contoh: Ambulans mengedipkan lampu sirene).
    protected void animasi()
    {
    }

    protected int getArah()
    {
        return arah;
    }

    // Memuat gambar, mengatur ukuran, dan membaliknya jika melaju ke kiri
    protected GreenfootImage buatGambar(String namaFile)
    {
        GreenfootImage g = new GreenfootImage(namaFile);
        g.scale(getLebar(), getTinggi());
        if (arah < 0) g.mirrorHorizontally();   // gambar asli menghadap kanan
        return g;
    }

    // Kendaraan yang muncul menumpuk kendaraan lain langsung dibatalkan
    protected void addedToWorld(World w)
    {
        if (!getIntersectingObjects(Kendaraan.class).isEmpty())
        {
            w.removeObject(this);
        }
    }

    public void act()
    {
        JalanWorld w = (JalanWorld) getWorld();
        if (!w.sedangMain()) return;      // berhenti saat bukan gameplay

        animasi();

        // Saat jam pasir aktif, kendaraan bergerak setengah kecepatan
        boolean ditahan = w.sedangDiperlambat() && w.getWaktu() % 2 == 0;
        if (!ditahan && !terhalang())
        {
            setLocation(getX() + arah * kecepatan, getY());
        }

        // Hapus setelah benar-benar keluar layar
        int batas = getLebar() / 2 + 5;
        if ((arah > 0 && getX() > w.getWidth() + batas) || (arah < 0 && getX() < -batas))
        {
            w.removeObject(this);
        }
    }

    // Cek tumpukan: ada kendaraan lain di depan pada lajur yang sama?
    private boolean terhalang()
    {
        for (Kendaraan k : getObjectsInRange(250, Kendaraan.class))
        {
            if (k.getY() != getY()) continue;                 // lajur lain
            int jarak = (k.getX() - getX()) * arah;           // > 0 berarti di depan
            int minimal = (getLebar() + k.getLebar()) / 2 + 10;
            if (jarak > 0 && jarak < minimal) return true;
        }
        return false;
    }
}
