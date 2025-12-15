import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class levelText here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class levelText extends Text
{
    /**
     * Act - do whatever the levelText wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (isTouching(MinerMenu.class))
        {
            Greenfoot.setWorld(new Level_1());
        }
    }
}
