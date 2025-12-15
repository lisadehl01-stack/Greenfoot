import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Write a description of class Miner here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Miner extends Actor
{
    /**
     * Act - do whatever the Miner wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        bewegen();
        goldAufsammeln();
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

    private void moveY(int y) {
        setLocation(this.getX(), this.getY()-y);
    }

    private void gravity(){
        while(getOneObjectAtOffset(0, 1, Wall.class) == null && getOneObjectAtOffset(0, 1, Ladder.class) == null){
            moveY(-1);
            Greenfoot.delay(10);
        }
    }

    private void bewegen()
    {

        if((Greenfoot.isKeyDown("w")) && isTouching(Ladder.class))
        {
            moveY(1);
        }
        if(Greenfoot.isKeyDown("a"))
        {
            if (getOneObjectAtOffset(-1, 0, Wall.class) == null){
                move(-1);
            }
        }
        if(Greenfoot.isKeyDown("s"))
        {
            moveY(-1);
        }
        if(Greenfoot.isKeyDown("d"))
        {
            move(1);
        }
        gravity();
    }
}