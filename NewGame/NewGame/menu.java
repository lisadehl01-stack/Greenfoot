import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class menu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class menu extends MyWorld
{

    /**
     * Constructor for objects of class menu.
     */
    public menu()
    {
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        UnlimitedText unlimitedText = new UnlimitedText();
        addObject(unlimitedText,12,8);
        levelText levelText = new levelText();
        addObject(levelText,12,7);
        menuText menuText = new menuText();
        addObject(menuText,12,5);
        levelText.setLocation(13,7);
        levelText.setLocation(12,7);
        unlimitedText.setLocation(12,8);
        MinerMenu minerMenu = new MinerMenu();
        addObject(minerMenu,9,7);
    }
}
