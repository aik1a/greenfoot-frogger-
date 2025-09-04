import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Mundo extends World
{
    /**
     * Constructor for objects of class FroggerWorld.
     * 
     */
    public Mundo()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(544, 416, 1, false);
        

        
        Tronco t = new Tronco();
        addObject(t, 50, 100);    
        
        Tronco2 t2 = new Tronco2();
        addObject(t2, 50, 140);    
    
        TroncoLargo tl = new TroncoLargo();
        addObject(tl, 50, 180);  
        
        Rana rana = new Rana();
        addObject(rana, 255, 396); 

        AutoRojo ar = new AutoRojo();
        addObject(ar, 50, 250);  
        
        AutoRojo2 ar2 = new AutoRojo2();
        addObject(ar2, 50, 290);  
        
        
        AutoAzul aa = new AutoAzul();
        addObject (aa, 50, 320);
        
        AutoAzul2 aa2 = new AutoAzul2();
        addObject (aa2, 50, 360);
        
 
    }
        
 
    }

