import greenfoot.*;

/**
 * Kluk, pemain game ini. Bergerak dengan panah atau WASD, mengambil item,
 * dan kehilangan nyawa kalau tertabrak (kecuali sedang kebal).
 */
public class Ayam extends Actor
{
    public static final int MULAI_X = 300;
    public static final int MULAI_Y = 550;

    private boolean hidup = true;
    private int kecepatan = 4;

    private int perisai = 0;     // sisa waktu perisai (frame)
    private int sepatu = 0;      // sisa waktu lari cepat (frame)
    private int kebal = 0;       // kebal sebentar setelah tertabrak

    private boolean bergerak = false;
    private int hitungLangkah = 0;
    private GreenfootImage[] frame = new GreenfootImage[3];   // diam, kiri maju, kanan maju

    public Ayam()
    {
        frame[0] = muatGambar("ayam.png");
        frame[1] = muatGambar("ayam_l.png");
        frame[2] = muatGambar("ayam_r.png");
        setImage(frame[0]);
    }

    public void act()
    {
        JalanWorld w = (JalanWorld) getWorld();
        if (!hidup || !w.sedangMain()) return;

        if (perisai > 0) perisai--;
        if (sepatu > 0) sepatu--;
        if (kebal > 0) kebal--;

        // Memanggil gerak() versi String
        bergerak = false;
        if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("w"))      gerak("atas");
        if (Greenfoot.isKeyDown("down") || Greenfoot.isKeyDown("s"))    gerak("bawah");
        if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a"))    gerak("kiri");
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d"))   gerak("kanan");

        perbaruiGambar();

        // Mengambil item (polymorphism: semua jenis item ditangani sama)
        Item item = (Item) getOneIntersectingObject(Item.class);
        if (item != null)
        {
            item.diambil(this);
        }

        // Tertabrak (tidak berlaku saat kebal atau berperisai)
        if (kebal == 0 && perisai == 0 && isTouching(Kendaraan.class))
        {
            tertabrak(w);
            return;
        }

        // Sampai kandang (sisi atas) -> naik level
        if (getY() <= 85)
        {
            w.naikLevel();
        }
    }

    private void tertabrak(JalanWorld w)
    {
        boolean masihHidup = w.kurangiNyawa();     // overloading: versi tanpa parameter
        w.efekBulu(getX(), getY());
        Greenfoot.playSound("tabrak.wav");
        setRotation(0);

        if (masihHidup)
        {
            // Kembali ke titik awal dan kebal sebentar
            setLocation(MULAI_X, MULAI_Y);
            kebal = 150;
        }
        else
        {
            hidup = false;
            setImage(muatGambar("ayam_mati.png"));
            setRotation(90);
            w.gameOver();
        }
    }

    // ---------- Efek item ----------

    public int getPerisai() { return perisai; }
    public int getSepatu()  { return sepatu; }

    // ---------- OVERLOADING: beriPerisai() dengan 2 versi ----------
    public void beriPerisai()
    {
        beriPerisai(JalanWorld.DURASI_PERISAI);
    }

    public void beriPerisai(int frame)
    {
        perisai = Math.max(perisai, frame);    // mengambil lagi tidak memperpendek waktu
    }

    // ---------- OVERLOADING: beriSepatu() dengan 2 versi ----------
    public void beriSepatu()
    {
        beriSepatu(JalanWorld.DURASI_SEPATU);
    }

    public void beriSepatu(int frame)
    {
        sepatu = Math.max(sepatu, frame);
    }

    // ---------- OVERLOADING: gerak() dengan 3 versi ----------

    // Versi 1: berdasarkan perubahan x dan y
    private void gerak(int dx, int dy)
    {
        int x = Math.max(16, Math.min(JalanWorld.LEBAR - 16, getX() + dx));
        int y = Math.max(20, Math.min(JalanWorld.TINGGI - 20, getY() + dy));
        setLocation(x, y);
        bergerak = true;
    }

    // Versi 2: berdasarkan nama arah, langkah = kecepatan biasa
    private void gerak(String arah)
    {
        gerak(arah, kecepatan + (sepatu > 0 ? 3 : 0));
    }

    // Versi 3: berdasarkan nama arah dan jumlah langkah
    private void gerak(String arah, int langkah)
    {
        if (arah.equals("atas"))        { setRotation(0);   gerak(0, -langkah); }
        else if (arah.equals("bawah"))  { setRotation(180); gerak(0, langkah); }
        else if (arah.equals("kiri"))   { setRotation(270); gerak(-langkah, 0); }
        else if (arah.equals("kanan"))  { setRotation(90);  gerak(langkah, 0); }
    }

    // ---------- Tampilan ----------

    // Mengatur gambar: animasi melangkah, gelembung perisai, dan kedip saat kebal
    private void perbaruiGambar()
    {
        int nomor = 0;
        if (bergerak)
        {
            hitungLangkah++;
            nomor = ((hitungLangkah / 5) % 2 == 0) ? 1 : 2;
        }
        else
        {
            hitungLangkah = 0;
        }

        GreenfootImage g = new GreenfootImage(frame[nomor]);

        if (perisai > 0)
        {
            boolean sembunyi = perisai < 90 && (perisai / 6) % 2 == 0;   // hampir habis: berkedip
            if (!sembunyi)
            {
                g.setColor(new Color(90, 200, 255, 70));
                g.fillOval(0, 0, g.getWidth(), g.getHeight());
                g.setColor(new Color(120, 220, 255, 230));
                g.drawOval(0, 0, g.getWidth() - 1, g.getHeight() - 1);
            }
        }
        if (kebal > 0 && (kebal / 6) % 2 == 0)
        {
            g.setTransparency(90);
        }
        setImage(g);
    }

    // Memuat gambar dan menyesuaikan ukurannya
    private GreenfootImage muatGambar(String namaFile)
    {
        GreenfootImage g = new GreenfootImage(namaFile);
        g.scale(40, 46);
        return g;
    }
}
