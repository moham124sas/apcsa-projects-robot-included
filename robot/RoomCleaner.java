package robot;
import kareltherobot.*;


public class RoomCleaner implements Directions{

    public static void main(String[] args) {

        World.setVisible(true);// allows us to see the run output
        // the bigger the street, the farther north
        World.setSize(20,20);
        World.readWorld("finalTestWorld2024.wld");
        World.setDelay(0);


        // The line below creates a Robot that we will refer to as rob
        // Find out what the numbers and direction do!
        // Put rob in a better location for your initials.
        Robot rob = new Robot(26,101,East,9);
    
        // examples of commands you can invoke on a Robot
        // move one step in the direction it is facing
        int beepers=0;
        int piles=0;
        int largest=0;
        int beepersInPile=0;
        int area=1;

       for(int i = 1; i <= 5;)
       {
        while(rob.frontIsClear())
        {
            if(rob.nextToABeeper())
            {
                piles++;
            }
            while(rob.nextToABeeper())
            {
                 rob.pickBeeper();
                 beepers++;
                 beepersInPile++;
            }
        if(beepersInPile > largest)
        {
            largest=beepersInPile;
        }
            beepersInPile=0;
           rob.move();
           area++;
        
        }
        if(rob.facingEast()==true)
            {
            rob.turnLeft();
            if(rob.frontIsClear()==false)
                break;
            rob.move();
            area++;
            rob.turnLeft();
            }
        else if(rob.facingWest()==true)
            {
            rob.turnLeft();
            rob.turnLeft();
            rob.turnLeft();
            if(rob.frontIsClear()==false)
                break;
            rob.move();
            area++;
            rob.turnLeft();
            rob.turnLeft();
            rob.turnLeft();
            }
        }
    rob.turnOff();
    
    System.out.println("Number of piles:" + piles);
    System.out.println("Number of beepers" + beepers);
    System.out.println("Number of largest" +largest);
    System.out.println("area" +area);
    }
}
