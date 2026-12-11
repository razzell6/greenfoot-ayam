import greenfoot.*;

/**
 * Tulisan kecil yang melayang naik lalu memudar, misalnya "+5 Jagung".
 * Mewarisi Teks (INHERITANCE), jadi tampilannya memakai cara yang sama.
 */
public class TeksMelayang extends Teks
{
    private int umur = 0;

    public TeksMelayang(String isi, Color warna)
    {
        super(isi, 18, warna);
    }

    public void act()
    {
        umur++;
        int transparan = 255 - umur * 4;
        if (transparan <= 0)
        {
            getWorld().removeObject(this);
            return;
        }
        setLocation(getX(), getY() - 1);
        getImage().setTransparency(transparan);
    }
}
