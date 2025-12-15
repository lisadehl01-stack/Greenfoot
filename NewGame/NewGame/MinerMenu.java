import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MinerMenu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MinerMenu extends Miner
{
    /**
     * Act - do whatever the MinerMenu wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        goldAufsammeln();
        bewegen();
    }
        /**
     * Miner sammelt das Gold auf. 
     * Nur wenn dies aufgesammelt wird kann Miner ins Ziel
     */
    private void goldAufsammeln()
    {
        if (isTouching(Gold.class)){
            removeTouching(Gold.class);
        }
    }
    
    private void bewegen()
    {
        if(Greenfoot.isKeyDown("w"))
        {
            setRotation(270);
            move(1);
        }
            if(Greenfoot.isKeyDown("a"))
        {
            setRotation(180);
            move(1);
        }
        if(Greenfoot.isKeyDown("s"))
        {
            setRotation(90);
            move(1);
        }
        if(Greenfoot.isKeyDown("d"))
        {
            setRotation(0);
            move(1);
        }
    }
}
