import greenfoot.*;  

public class AutoAzul2 extends Actor
{
    public int steps = -5; // negativo = va hacia la izquierda

    
    {
        getImage().mirrorHorizontally(); 
        
    }

    public void act()
    {
        int x = getX();
        int y = getY();

        x = x + steps; // mover hacia la izquierda

        // Si sale por la izquierda, reaparece a la derecha (ancho - 1 evita bug)
        if (x < 0)
        {
            x = getWorld().getWidth() - 1;
        }

        setLocation(x, y);
    }
}


