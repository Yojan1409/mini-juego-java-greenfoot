import lang.stride.*;
import java.util.*;
import greenfoot.*;

/**
 * 
 */
public class Steve extends Actor
{
    private GreenfootImage imagenCambio;
    private int velocidad = 10;
    private String ruta = "C:\\Users\\Patricia\\Downloads\\Proyectos Greenfoot\\Proyecto 1\\";
    private int vidas = 4;
    private int puntos = 0;
    private int contadorH = 0;
    /**
     * Act - do whatever the Steve wants to do. This method is called whenever the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        World mundo = getWorld();
        
        mundo.showText("Velocidad: " + velocidad, 100, 100);
        mundo.showText("Vidas: " + vidas, 100, 120);
        mundo.showText("Puntos: " + puntos, 100, 140);
        
        if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("up")) {
            setLocation(getX(), getY() - velocidad);
        }
        
        if (Greenfoot.isKeyDown("down")) {
            setLocation(getX(), getY() + velocidad);
        }
        
        if (Greenfoot.isKeyDown("left")) {
            setLocation(getX() - velocidad, getY());
        }
        
        if (Greenfoot.isKeyDown("right")) {
            setLocation(getX() + velocidad, getY());
        }
        
        if (isAtEdge()) {
            imagenCambio = new GreenfootImage (ruta + "images\\Creeper.png");
            setImage(imagenCambio);
        }
        
        GreenfootSound suma_velocidad = new GreenfootSound(ruta + "sounds\\bonk.mp3");
        GreenfootSound resta_velocidad = new GreenfootSound(ruta + "sounds\\Boom.mp3");
        
        Actor manzana = getOneIntersectingObject(manzana.class);
        
        if (manzana != null) {
            mundo.removeObject(manzana);
            velocidad++;
            suma_velocidad.play();
            puntos += 5;
        }
        
        Actor Hamburguesa = getOneIntersectingObject(Hamburguesa.class);
        
        if (Hamburguesa != null) {
            mundo.removeObject(Hamburguesa);
            velocidad--;
            resta_velocidad.play();
            contadorH++;
            if (contadorH == 2) {
                vidas--;
                contadorH = 0;
            }
        }
        
        if (vidas == 0) {
            mundo.showText("Juego terminado", mundo.getWidth() / 2, mundo.getHeight() / 2);
            Greenfoot.stop();
        }
    }
}
