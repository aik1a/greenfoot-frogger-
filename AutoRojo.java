import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 */
public class AutoRojo extends Actor
{
    private int steps = 4;

    public void act()
    {
        int x = getX();
        int y = getY();

        x = x + steps; // Mover horizontalmente

        if (x > getWorld().getWidth()) {
            x = 0; // Reinicia al borde izquierdo
        }

        setLocation(x, y);
    }
}

