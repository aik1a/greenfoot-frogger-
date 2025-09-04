import greenfoot.*;  

public class Rana extends Actor
{
    private int steps = 4;

    public void act()
    {
        // --- MOVIMIENTO DEL JUGADOR ---
        if (Greenfoot.isKeyDown("right")) {
            setRotation(90);
            setLocation(getX() + steps, getY());
        } else if (Greenfoot.isKeyDown("left")) {
            setRotation(270);
            setLocation(getX() - steps, getY());
        } else if (Greenfoot.isKeyDown("up")) {
            setRotation(0);
            setLocation(getX(), getY() - steps);
        } else if (Greenfoot.isKeyDown("down")) {
            setRotation(180);
            setLocation(getX(), getY() + steps);
        }

        // --- COMPROBACIÓN DE ESTADO  ---
        // ¿ESTA LA RANA SOBRE EL TRONCO? isTouching() ya devuelve true o false, así que lo asignamos directamente.
        boolean sobreTronco = isTouching(Tronco.class);

        // --- CONDICIONES DE MUERTE ---
        World world = getWorld();

        // Muerte por Auto
        if (isTouching(AutoRojo.class) || isTouching(AutoAzul.class)) {
            world.showText("¡MIRA A AMBOS LADOS ANTES DE CRUZAR!", world.getWidth()/2, world.getHeight()/2);
            Greenfoot.delay(50);
            Greenfoot.setWorld(new Mundo());
        }
        
        // Muerte por río (SOLO si NO está sobre un tronco)
        if (isTouching(Rio.class) && !sobreTronco) { // !sobreTronco es lo mismo que sobreTronco == false
            world.showText("¡GLU GLU GLU GLU GLU!", world.getWidth()/2, world.getHeight()/2);
            Greenfoot.delay(50);
            Greenfoot.setWorld(new Mundo());
        }
    }
}