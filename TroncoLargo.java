import greenfoot.*;

public class TroncoLargo extends Actor
{
    private int speed = 2; // Velocidad del tronco

    public void act()
    {
        // Primero, el tronco se mueve a sí mismo
        setLocation(getX() + speed, getY());
        
        // Segundo, revisa si está tocando a la rana
        if (isTouching(Rana.class))
        {
            // Si la toca, busca a la rana...
            Actor rana = getOneIntersectingObject(Rana.class);
             // ...y la mueve la misma cantidad que él se movió
            rana.setLocation(rana.getX() + speed, rana.getY());
        }
        
        // Tercero, si se sale de la pantalla, reaparece al otro lado
        World world = getWorld();
        if (getX() > world.getWidth()) 
        {
            setLocation(0, getY());
        }
    }
}