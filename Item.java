import greenfoot.*;

/**
 * Superclass abstrak untuk semua item yang bisa diambil Kluk (ABSTRACTION).
 * Subclass wajib meng-override method abstract di bawah (OVERRIDING),
 * dan JalanWorld/Ayam cukup memperlakukan semuanya sebagai Item (POLYMORPHISM).
 */
public abstract class Item extends Actor
{
    private int umur = 0;
    private int umurMaks;
    private int dasarY;

    // ---------- OVERLOADING: constructor dengan 2 versi ----------

    // Versi 1: item bertahan 10 detik (sekitar 600 frame)
    public Item()
    {
        this(600);
    }

    // Versi 2: lama bertahan ditentukan sendiri
    public Item(int umurMaks)
    {
        this.umurMaks = umurMaks;
        GreenfootImage g = new GreenfootImage(getNamaGambar());
        g.scale(36, 36);
        setImage(g);
    }

    // ---------- Method abstract (di-override tiap subclass) ----------
    public abstract String getNamaGambar();
    public abstract String getNamaItem();
    public abstract String getNamaSuara();
    public abstract int getPoin();
    public abstract void efek(Ayam ayam, JalanWorld dunia);

    // Warna percikan saat diambil. Boleh di-override, boleh tidak.
    public Color getWarna()
    {
        return new Color(255, 225, 100);
    }

    protected void addedToWorld(World w)
    {
        dasarY = getY();
    }

    public void act()
    {
        JalanWorld w = (JalanWorld) getWorld();
        if (!w.sedangMain()) return;

        umur++;
        // Melayang naik-turun pelan
        setLocation(getX(), dasarY + (int) Math.round(3 * Math.sin(umur / 10.0)));

        // Dua detik terakhir berkedip, lalu hilang
        if (umur > umurMaks - 120)
        {
            getImage().setTransparency((umur / 8) % 2 == 0 ? 255 : 80);
        }
        if (umur >= umurMaks)
        {
            w.removeObject(this);
        }
    }

    // Dipanggil Ayam saat menyentuh item ini
    public void diambil(Ayam ayam)
    {
        JalanWorld w = (JalanWorld) getWorld();
        Greenfoot.playSound(getNamaSuara());
        w.tambahSkor(getPoin(), getNamaItem());
        w.efekBulu(getX(), getY(), getWarna());
        efek(ayam, w);
        w.removeObject(this);
    }
}
