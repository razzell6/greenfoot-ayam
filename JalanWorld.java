import greenfoot.*;

/**
 * Dunia game "Ayam Pulang Kandang" (versi 2).
 * Mengatur scene, skor, nyawa, level, kendaraan, item, cerita, dan musik.
 *
 * Scene: 1 Menu, 2 Gameplay, 3 Cerita, 4 Game over, 5 Menang.
 */
public class JalanWorld extends World
{
    public static final int LEBAR = 600;
    public static final int TINGGI = 600;

    // Nomor scene
    private static final int MENU = 1;
    private static final int GAMEPLAY = 2;
    private static final int CERITA = 3;
    private static final int GAME_OVER = 4;
    private static final int MENANG = 5;

    // Pengaturan permainan (ubah di sini untuk menyetel kesulitan)
    public static final int LEVEL_MAKS = 5;
    public static final int NYAWA_MAKS = 3;
    public static final int DURASI_PERISAI = 300;   // frame, sekitar 5 detik
    public static final int DURASI_SEPATU = 360;
    public static final int DURASI_JAM = 300;
    private static final int POIN_PER_LEVEL = 10;   // dikali nomor level
    private static final int BONUS_NYAWA = 25;      // per nyawa tersisa saat menang
    private static final int JEDA_INPUT = 40;       // cegah tombol kepencet langsung

    // Posisi y tiap lajur (4 lajur, arah bergantian kanan-kiri-kanan-kiri)
    private static final int[] LAJUR_Y = { 160, 240, 320, 400 };

    private static final String[] NAMA_LEVEL =
        { "Pasar Sore", "Jalan Desa", "Hujan Deras", "Malam Sepi", "Fajar di Kandang" };

    // Cerita singkat yang tampil sebelum tiap level (maksimal 4 baris)
    private static final String[][] CERITA_LEVEL = {
        { "Pasar sore itu ramai sekali.",
          "Kluk terpisah dari induknya!",
          "Kandang ada di seberang jalan.",
          "Ayo Kluk, kamu pasti bisa pulang!" },
        { "Fiuh, sampai juga di seberang!",
          "Tapi ini bukan kandangku...",
          "Ada jalan desa yang lebih ramai.",
          "Awas sepeda yang lewat pelan-pelan!" },
        { "Hari mulai gelap, hujan turun deras.",
          "Bus-bus besar mulai berdatangan.",
          "Ambil telur perisai kalau ada!",
          "Kluk tidak boleh menyerah." },
        { "Malam semakin larut dan sepi.",
          "Lampu jalan menyala satu per satu.",
          "Terdengar sirene dari kejauhan...",
          "Ambulans melaju cepat, hati-hati!" },
        { "Langit mulai terang di timur.",
          "Dari seberang terdengar suara...",
          "\"Kluk... kluk... kluk!\"",
          "Itu suara ibu! Semangat, Kluk!" }
    };

    private static final String[] CERITA_AKHIR = {
        "\"Kluk! Ibu mencarimu semalaman!\"",
        "\"Ibu! Aku takut sekali...\"",
        "Kluk berlari ke pelukan induknya.",
        "Sejak itu mereka tak pernah terpisah."
    };

    // Keadaan permainan
    private int scene;
    private int level = 1;
    private int skor = 0;
    private int skorTinggi = 0;
    private int nyawa = NYAWA_MAKS;
    private int timer = 0;
    private int waktu = 0;         // hitungan frame selama gameplay
    private int perlambat = 0;     // sisa waktu jam pasir (frame)
    private int kedip = 0;

    // Objek yang perlu diingat
    private Ayam ayam;
    private Hud hud;
    private Teks teksMulai;
    private Teks teksLanjut;

    // Layar cerita
    private String[] barisCerita;
    private Teks[] teksBaris;
    private int[] panjangTampil;
    private int hurufTotal;
    private int hurufTampil;
    private boolean ceritaAkhir;

    // Suara
    private GreenfootSound musikMenu = new GreenfootSound("musik_menu.wav");
    private GreenfootSound musikCerita = new GreenfootSound("musik_cerita.wav");
    private GreenfootSound musikLatar = new GreenfootSound("musik_latar.wav");
    private GreenfootSound hujanSuara = new GreenfootSound("hujan.wav");
    private GreenfootSound musikAktif;
    private boolean hujanAktif = false;
    private boolean berjalan = false;

    public JalanWorld()
    {
        // false = dunia tanpa batas, supaya kendaraan bisa masuk dari luar layar
        super(LEBAR, TINGGI, 1, false);
        setPaintOrder(Teks.class, Hud.class, Hujan.class, Partikel.class,
                      Ayam.class, Item.class, Kendaraan.class);
        musikMenu.setVolume(60);
        musikCerita.setVolume(60);
        musikLatar.setVolume(55);
        hujanSuara.setVolume(45);
        tampilkanMenu();
    }

    // =====================================================
    //  Loop utama: perilaku tiap scene
    // =====================================================
    public void act()
    {
        switch (scene)
        {
            case MENU:
                // Tulisan berkedip pelan
                kedip++;
                teksMulai.getImage().setTransparency(172 + (int) (83 * Math.sin(kedip / 12.0)));
                if (Greenfoot.isKeyDown("space")) mulaiGame();
                break;

            case GAMEPLAY:
                waktu++;
                if (perlambat > 0) perlambat--;
                munculkanKendaraan();
                munculkanItem();
                if (Greenfoot.getRandomNumber(700) == 0) Greenfoot.playSound("klakson.wav");
                perbaruiHud();
                break;

            case CERITA:
                ketikCerita();
                break;

            case GAME_OVER:
            case MENANG:
                if (timer > 0) { timer--; break; }
                if (Greenfoot.isKeyDown("space")) mulaiGame(false);
                else if (Greenfoot.isKeyDown("m")) tampilkanMenu();
                break;
        }
    }

    public void started()
    {
        berjalan = true;
        if (musikAktif != null) musikAktif.playLoop();
        if (hujanAktif) hujanSuara.playLoop();
    }

    public void stopped()
    {
        berjalan = false;
        if (musikAktif != null) musikAktif.pause();
        hujanSuara.pause();
    }

    // =====================================================
    //  Dipakai class lain
    // =====================================================
    public boolean sedangMain()
    {
        return scene == GAMEPLAY;
    }

    public boolean sedangDiperlambat()
    {
        return perlambat > 0;
    }

    public int getWaktu()
    {
        return waktu;
    }

    public void perlambat(int frame)
    {
        perlambat = frame;
    }

    // ---------- OVERLOADING: tambahSkor() dengan 2 versi ----------

    // Versi 1: tambah skor saja
    public void tambahSkor(int poin)
    {
        skor += poin;
        if (skor > skorTinggi) skorTinggi = skor;
    }

    // Versi 2: tambah skor dan tampilkan tulisan melayang, contoh "+5 Jagung"
    public void tambahSkor(int poin, String keterangan)
    {
        tambahSkor(poin);
        if (ayam != null)
        {
            String isi = (poin > 0 ? "+" + poin + " " : "") + keterangan;
            addObject(new TeksMelayang(isi, Color.YELLOW), ayam.getX(), Math.max(30, ayam.getY() - 34));
        }
    }

    // ---------- OVERLOADING: kurangiNyawa() dengan 2 versi ----------

    // Versi 1: kurangi satu nyawa
    public boolean kurangiNyawa()
    {
        return kurangiNyawa(1);
    }

    // Versi 2: kurangi sejumlah nyawa. Hasil: true kalau Kluk masih hidup.
    public boolean kurangiNyawa(int jumlah)
    {
        nyawa = Math.max(0, nyawa - jumlah);
        return nyawa > 0;
    }

    public void tambahNyawa()
    {
        if (nyawa < NYAWA_MAKS) nyawa++;
    }

    // ---------- OVERLOADING: efekBulu() dengan 2 versi ----------

    // Versi 1: bulu kuning
    public void efekBulu(int x, int y)
    {
        efekBulu(x, y, new Color(255, 225, 100));
    }

    // Versi 2: warna percikan ditentukan sendiri
    public void efekBulu(int x, int y, Color warna)
    {
        for (int i = 0; i < 14; i++)
        {
            addObject(new Partikel(warna, 6 + Greenfoot.getRandomNumber(5)), x, y);
        }
    }

    // =====================================================
    //  Scene 1: Menu
    // =====================================================
    private void tampilkanMenu()
    {
        scene = MENU;
        hentikanSuaraLatar();
        bersihkan();
        mainkanMusik(musikMenu);

        // Judul, ayam, kandang, dan cara main sudah tergambar di menu.png
        setBackground("menu.png");

        kedip = 0;
        teksMulai = tambahTeks("Tekan SPASI untuk mulai", 24, Color.YELLOW, 384, 574);
        if (skorTinggi > 0)
        {
            tambahTeks("Skor tertinggi: " + skorTinggi, 14, Color.WHITE, 120, 584);
        }
    }

    // =====================================================
    //  Scene 3: Cerita (muncul sebelum tiap level dan di akhir)
    // =====================================================

    // ---------- OVERLOADING: mulaiCerita() dengan 2 versi ----------

    // Versi 1: cerita untuk level tertentu
    private void mulaiCerita(int levelTujuan)
    {
        mulaiCerita("Level " + levelTujuan + ": " + NAMA_LEVEL[levelTujuan - 1],
                    CERITA_LEVEL[levelTujuan - 1], false);
    }

    // Versi 2: judul dan isi cerita ditentukan sendiri
    private void mulaiCerita(String judul, String[] isi, boolean akhir)
    {
        scene = CERITA;
        ceritaAkhir = akhir;
        hentikanSuaraLatar();
        bersihkan();
        mainkanMusik(musikCerita);
        Greenfoot.getKey();          // buang tombol yang masih tersimpan

        GreenfootImage bg = buatLatarGelap(level);
        if (akhir)
        {
            tempel(bg, "kluk_depan.png", 90, 120);
            tempel(bg, "induk.png", 340, 90);
        }
        else
        {
            tempel(bg, "kluk_depan.png", 225, 120);
        }
        tempel(bg, "panel_cerita.png", 30, 330);
        setBackground(bg);

        tambahTeks(judul, 30, Color.YELLOW, LEBAR / 2, 70);

        barisCerita = isi;
        teksBaris = new Teks[isi.length];
        panjangTampil = new int[isi.length];
        hurufTotal = 0;
        hurufTampil = 0;
        for (int i = 0; i < isi.length; i++)
        {
            hurufTotal += isi[i].length();
            teksBaris[i] = new Teks(" ", 22, new Color(70, 40, 20), false);
            addObject(teksBaris[i], 80, 380 + i * 38);
        }

        // Tanpa latar gelap, warna cokelat supaya serasi dengan panel kertas
        teksLanjut = new Teks("Tekan SPASI untuk lanjut", 16, new Color(150, 70, 20), false);
        addObject(teksLanjut, 410, 548);
        teksLanjut.getImage().setTransparency(0);
        kedip = 0;
    }

    // Tulisan muncul huruf demi huruf. SPASI mempercepat, lalu melanjutkan.
    private void ketikCerita()
    {
        String tombol = Greenfoot.getKey();
        boolean lanjut = "space".equals(tombol) || "enter".equals(tombol);

        if (hurufTampil < hurufTotal)
        {
            if (lanjut)
            {
                hurufTampil = hurufTotal;
            }
            else
            {
                hurufTampil++;
                if (hurufTampil % 3 == 0) Greenfoot.playSound("ketik.wav");
            }
            perbaruiTeksCerita();
        }
        else
        {
            kedip++;
            teksLanjut.getImage().setTransparency(172 + (int) (83 * Math.sin(kedip / 10.0)));
            if (lanjut) selesaiCerita();
        }
    }

    private void perbaruiTeksCerita()
    {
        int sisa = hurufTampil;
        for (int i = 0; i < barisCerita.length; i++)
        {
            int n = Math.max(0, Math.min(sisa, barisCerita[i].length()));
            sisa -= barisCerita[i].length();
            if (n != panjangTampil[i])
            {
                panjangTampil[i] = n;
                teksBaris[i].ubah(barisCerita[i].substring(0, n));
                // Rata kiri: geser supaya tepi kiri tulisan tetap di x = 70
                teksBaris[i].setLocation(70 + teksBaris[i].getImage().getWidth() / 2, 380 + i * 38);
            }
        }
    }

    private void selesaiCerita()
    {
        if (ceritaAkhir) menang();
        else mulaiLevel();
    }

    // =====================================================
    //  Scene 2: Gameplay
    // =====================================================

    // ---------- OVERLOADING: mulaiGame() dengan 2 versi ----------

    // Versi 1: mulai dari menu, dengan cerita pembuka
    private void mulaiGame()
    {
        mulaiGame(true);
    }

    // Versi 2: pilih sendiri apakah cerita pembuka ditampilkan
    private void mulaiGame(boolean denganCerita)
    {
        level = 1;
        skor = 0;
        nyawa = NYAWA_MAKS;
        Greenfoot.playSound("mulai.wav");
        if (denganCerita) mulaiCerita(1);
        else mulaiLevel();
    }

    private void mulaiLevel()
    {
        scene = GAMEPLAY;
        waktu = 0;
        perlambat = 0;
        bersihkan();
        hentikanSuaraLatar();
        setBackground("latar" + level + ".png");
        mainkanMusik(musikLatar);

        ayam = new Ayam();
        addObject(ayam, Ayam.MULAI_X, Ayam.MULAI_Y);
        hud = new Hud();
        addObject(hud, LEBAR / 2, 65);
        perbaruiHud();

        if (level == 3)
        {
            addObject(new Hujan(), LEBAR / 2, TINGGI / 2);
            mainkanHujan();
        }

        // Isi jalan dengan beberapa kendaraan di posisi acak
        for (int lajur = 0; lajur < LAJUR_Y.length; lajur++)
        {
            for (int i = 0; i < 2; i++)
            {
                tambahKendaraan(lajur, 60 + Greenfoot.getRandomNumber(LEBAR - 120));
            }
        }
        tambahItem();
        tambahItem();
    }

    private void perbaruiHud()
    {
        if (hud == null || ayam == null) return;
        hud.perbarui(skor, skorTinggi, nyawa, level, NAMA_LEVEL[level - 1],
                     ayam.getPerisai(), ayam.getSepatu(), perlambat);
    }

    // ---------- Kendaraan ----------

    // Membuat satu kendaraan. Jenisnya bertambah sesuai level:
    // Level 2 sepeda, Level 3 bus, Level 4 ambulans.
    private Kendaraan buatKendaraan(int lajur)
    {
        int arah = arahLajur(lajur);
        int tambahan = level - 1;                 // makin cepat tiap level
        int acak = Greenfoot.getRandomNumber(100);

        if (level >= 4 && acak < 8)
        {
            return (tambahan == 0) ? new Ambulans(arah) : new Ambulans(arah, tambahan);
        }
        if (level >= 3 && acak < 20)
        {
            return (tambahan == 0) ? new Bus(arah) : new Bus(arah, tambahan);
        }
        if (level >= 2 && acak < 34)
        {
            return (tambahan == 0) ? new Sepeda(arah) : new Sepeda(arah, tambahan);
        }

        int jenis = Greenfoot.getRandomNumber(10);
        if (jenis < 5)
        {
            return (tambahan == 0) ? new Mobil(arah) : new Mobil(arah, tambahan);
        }
        else if (jenis < 7)
        {
            return (tambahan == 0) ? new Truk(arah) : new Truk(arah, tambahan);
        }
        return (tambahan == 0) ? new Motor(arah) : new Motor(arah, tambahan);
    }

    // ---------- OVERLOADING: tambahKendaraan() dengan 2 versi ----------

    // Versi 1: spawn tepat di luar layar (sisi awal lajur)
    public void tambahKendaraan(int lajur)
    {
        Kendaraan k = buatKendaraan(lajur);
        int x = (arahLajur(lajur) > 0) ? -k.getLebar() / 2 : LEBAR + k.getLebar() / 2;
        addObject(k, x, LAJUR_Y[lajur]);
    }

    // Versi 2: spawn di posisi x tertentu
    public void tambahKendaraan(int lajur, int x)
    {
        addObject(buatKendaraan(lajur), x, LAJUR_Y[lajur]);
    }

    // Kendaraan baru muncul acak, makin ramai tiap level
    private void munculkanKendaraan()
    {
        int peluang = 8 + level * 4;              // per seribu, per lajur, per frame
        for (int lajur = 0; lajur < LAJUR_Y.length; lajur++)
        {
            if (Greenfoot.getRandomNumber(1000) < peluang)
            {
                tambahKendaraan(lajur);
            }
        }
    }

    private int arahLajur(int lajur)
    {
        return (lajur % 2 == 0) ? 1 : -1;
    }

    // ---------- Item ----------

    private void tambahItem()
    {
        int r = Greenfoot.getRandomNumber(100);
        Item item;
        if (r < 45)       item = new Jagung();
        else if (r < 62)  item = new TelurPerisai();
        else if (r < 78)  item = new Sepatu();
        else if (r < 92)  item = new JamPasir();
        else              item = (nyawa < NYAWA_MAKS) ? new Hati() : new Jagung();

        int lajur = Greenfoot.getRandomNumber(LAJUR_Y.length);
        int x = 50 + Greenfoot.getRandomNumber(LEBAR - 100);
        addObject(item, x, LAJUR_Y[lajur]);
    }

    // Item muncul acak, paling banyak 3 sekaligus di layar
    private void munculkanItem()
    {
        if (Greenfoot.getRandomNumber(1000) < 5 && getObjects(Item.class).size() < 3)
        {
            tambahItem();
        }
    }

    // =====================================================
    //  Pindah level (dipanggil Ayam saat sampai kandang)
    // =====================================================
    public void naikLevel()
    {
        tambahSkor(POIN_PER_LEVEL * level);
        Greenfoot.playSound("naik_level.wav");

        if (level >= LEVEL_MAKS)
        {
            mulaiCerita("Pulang!", CERITA_AKHIR, true);
            return;
        }

        level++;
        tambahNyawa();                            // hadiah: satu nyawa pulih
        mulaiCerita(level);
    }

    // =====================================================
    //  Scene 4: Game over (dipanggil Ayam saat nyawa habis)
    // =====================================================
    public void gameOver()
    {
        scene = GAME_OVER;
        timer = JEDA_INPUT;
        hentikanMusik();
        hentikanSuaraLatar();
        Greenfoot.playSound("gameover.wav");

        perbaruiHud();

        // Kendaraan dan ayam tetap di layar (kendaraan berhenti karena sedangMain() false)
        tambahTeks("GAME OVER", 56, Color.RED, LEBAR / 2, 230);
        tambahTeks("Skor: " + skor + "   (Level " + level + ")", 28, Color.WHITE, LEBAR / 2, 300);
        tambahTeks("Skor tertinggi: " + skorTinggi, 28, Color.YELLOW, LEBAR / 2, 345);
        tambahTeks("SPASI main lagi    M ke menu", 22, Color.WHITE, LEBAR / 2, 410);
    }

    // =====================================================
    //  Scene 5: Menang (setelah cerita akhir)
    // =====================================================
    private void menang()
    {
        scene = MENANG;
        timer = JEDA_INPUT;
        hentikanMusik();
        hentikanSuaraLatar();
        Greenfoot.playSound("menang.wav");

        int bonus = nyawa * BONUS_NYAWA;
        tambahSkor(bonus);
        bersihkan();

        GreenfootImage bg = buatLatarGelap(LEVEL_MAKS);
        tempel(bg, "kluk_depan.png", 90, 130);
        tempel(bg, "induk.png", 340, 100);
        setBackground(bg);

        tambahTeks("KLUK PULANG DENGAN SELAMAT!", 32, Color.GREEN, LEBAR / 2, 80);
        tambahTeks("Skor: " + skor, 30, Color.WHITE, LEBAR / 2, 370);
        tambahTeks("Bonus nyawa: +" + bonus, 22, Color.YELLOW, LEBAR / 2, 410);
        tambahTeks("Skor tertinggi: " + skorTinggi, 24, Color.YELLOW, LEBAR / 2, 450);
        tambahTeks("SPASI main lagi    M ke menu", 22, Color.WHITE, LEBAR / 2, 520);
    }

    // =====================================================
    //  Fungsi bantu
    // =====================================================
    private Teks tambahTeks(String isi, int ukuran, Color warna, int x, int y)
    {
        Teks t = new Teks(isi, ukuran, warna);
        addObject(t, x, y);
        return t;
    }

    private void bersihkan()
    {
        removeObjects(getObjects(null));
        ayam = null;
        hud = null;
    }

    private void tempel(GreenfootImage bg, String namaFile, int x, int y)
    {
        bg.drawImage(new GreenfootImage(namaFile), x, y);
    }

    // Latar level yang digelapkan, untuk layar cerita dan menang
    private GreenfootImage buatLatarGelap(int untukLevel)
    {
        GreenfootImage g = new GreenfootImage("latar" + untukLevel + ".png");
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, LEBAR, TINGGI);
        return g;
    }

    // ---------- Musik dan suara latar ----------
    private void mainkanMusik(GreenfootSound baru)
    {
        if (musikAktif != null && musikAktif != baru) musikAktif.stop();
        musikAktif = baru;
        if (berjalan && !baru.isPlaying()) baru.playLoop();
    }

    private void hentikanMusik()
    {
        if (musikAktif != null) musikAktif.stop();
        musikAktif = null;
    }

    private void mainkanHujan()
    {
        hujanAktif = true;
        if (berjalan && !hujanSuara.isPlaying()) hujanSuara.playLoop();
    }

    private void hentikanSuaraLatar()
    {
        hujanAktif = false;
        hujanSuara.stop();
    }
}
