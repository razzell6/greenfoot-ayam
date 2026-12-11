import greenfoot.*;

/**
 * Bulu atau percikan kecil yang beterbangan, dipakai untuk efek tabrakan
 * dan efek mengambil item. Gerakannya memakai gravitasi sederhana.
 */
public class Partikel extends Actor
{
    private double px, py;       // posisi dengan pecahan supaya gerakan halus
    private double vx, vy;
    private int umur = 0;
    private int umurMaks;

    // ---------- OVERLOADING: constructor dengan 2 versi ----------

    public Partikel(Color warna)
    {
        this(warna, 8);
    }

    public Partikel(Color warna, int ukuran)
    {
        GreenfootImage g = new GreenfootImage(ukuran, ukuran);
        g.setColor(warna);
        g.fillOval(0, 0, ukuran, ukuran);
        setImage(g);

        double sudut = Math.toRadians(Greenfoot.getRandomNumber(360));
        double laju = 1.5 + Greenfoot.getRandomNumber(30) / 10.0;
        vx = Math.cos(sudut) * laju;
        vy = Math.sin(sudut) * laju - 1.0;
        umurMaks = 25 + Greenfoot.getRandomNumber(15);
    }

    protected void addedToWorld(World w)
    {
        px = getX();
        py = getY();
    }

    public void act()
    {
        umur++;
        if (umur >= umurMaks)
        {
            getWorld().removeObject(this);
            return;
        }
        vy += 0.12;
        px += vx;
        py += vy;
        setLocation((int) px, (int) py);
        getImage().setTransparency(255 - 255 * umur / umurMaks);
    }
}
