import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 */
public class Tronco2 extends Tronco
{
    public int steps = 3;

    public void act()
    
    {
        int x = getX();
        int y = getY();

        x -= steps;

        if (x < 0) {
            x = getWorld().getWidth(); //
        }

        setLocation(x, y);
    }
}

