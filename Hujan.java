import greenfoot.*;

/**
 * Efek hujan untuk Level 3. Satu gambar seukuran layar yang digambar ulang
 * dengan garis-garis hujan acak, sehingga terlihat seperti hujan turun.
 */
public class Hujan extends Actor
{
    private int hitung = 0;

    public Hujan()
    {
        setImage(new GreenfootImage(600, 600));
        gambar();
    }

    public void act()
    {
        hitung++;
        if (hitung % 2 == 0) gambar();
    }

    private void gambar()
    {
        GreenfootImage g = getImage();
        g.clear();
        g.setColor(new Color(205, 225, 255, 130));
        for (int i = 0; i < 110; i++)
        {
            int x = Greenfoot.getRandomNumber(620);
            int y = Greenfoot.getRandomNumber(600);
            g.drawLine(x, y, x - 4, y + 14);
        }
    }
}
