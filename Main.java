import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main{
    //New player instance
    static Player you = new Player();
    static int victory = 0;

    //Called when victory or defeat is reached
    static void defeat(){
        System.out.println("You died! :(");
    }
    static void victory(){
        System.out.println("You did it! You saved the maiden and won the approval of the lord and the whole village! You are now a knight of the realm! Victory!");
    }

    //Display your health, gold, weapons and food
    static void stats(){
        String health = String.format("Health: %d", you.healthPoints);
        String gold = String.format("Gold: %d", you.gold);
        String weapons = " ";
        String food = " ";

        System.out.println(health);
        System.out.println(gold);

        //Get weapons/food items and names from the list of the player's weapons and food
        if (you.yourWeapons.size() != 0){
            for (int i = 0; i < you.yourWeapons.size(); i++){
                weapons = String.format("Weapon%d: %s", i + 1, you.yourWeapons.get(i).itemType);
                System.out.println(weapons);
            }
        }
        else{
            System.out.println("Weapons: ");
        }
        if (you.yourFood.size() != 0){
            for (int i = 0; i < you.yourFood.size(); i++){
                food = String.format("Food%d: %s", i + 1, you.yourFood.get(i).itemType);
                System.out.println(food);
            }
        }
        else{
            System.out.println("Food: ");
        }
    }
    static void house(){
        //Display message for house
        System.out.println("You are in your house. There are no enemies here, but there are also no items unless you bring them. ");
        System.out.println(" ^ ^ ^|");
        System.out.println("^     ^");
        System.out.println(" | ()|");
        System.out.println(" |() |");
        System.out.println(" | |||");
        
        stats();

        System.out.println("You can eat or leave.");
        Scanner choice = new Scanner(System.in);
        System.out.println("What would you like to do? ");
        String userChoice = choice.nextLine();
        System.out.println(userChoice);

        //Eating restores health
        if (userChoice.equalsIgnoreCase("eat")){
            if (you.healthPoints < 100){
                you.healthPoints = you.healthPoints + you.yourFood.get(0).healthPoints;
            }
            if (you.healthPoints > 100){
                you.healthPoints = 100;
            }
            you.yourFood.remove(0);
            String newHealth = String.format("Health: %d", you.healthPoints);
            System.out.println(newHealth);
            house();
        }
        else if (userChoice.equalsIgnoreCase("leave")){
            start();
        }
        else{
            System.out.println("Please enter a valid choice.");
            house();
        }
    }

    static void inn(){
        //Starting message for the inn
        System.out.println("You are in the local inn. Here, you can find locals and people from far away. Everyone has a story to tell. Find out what you can!");
        System.out.println("     ^^^^^^^^^^^^^^^");
        System.out.println("    ^               ^");
        System.out.println("   ^      ()         ^");
        System.out.println("  ^              ()   ^||");
        System.out.println(" ^        ()           ^|");
        System.out.println("^      ()               ^");
        System.out.println(" | () () () () () ()   |");
        System.out.println(" | () () () () () ()   |");
        System.out.println(" | () () () () () ()   |");
        System.out.println(" | () () () () () ()   |");
        System.out.println(" | () |   | () () ()   |");
        System.out.println(" |()  |   |   () ()    |");

        stats();

        //Player chooses what to do
        System.out.println("You can talk to people, buy food, sell food, or leave.");
        Scanner choice = new Scanner(System.in);
        System.out.println("What would you like to do? ");
        String userChoice = choice.nextLine();
        System.out.println(userChoice);

        //Display different missions to be completed in the forrest
        if (userChoice.equalsIgnoreCase("talk")){
            System.out.println("Old Man: The goblins took my daughter! If you get her back, I'll give you 10 gold!");
            System.out.println("Merchant: The goblins stole my wagon! If you get it back, I'll give you 100 gold!");
            System.out.println("Noble: The goblins stole my horse! If you get it back, I'll give you a new sword!");
            inn();
        }
        //Exchange gold for food
        else if (userChoice.equalsIgnoreCase("buy")){
            if (you.gold == 0){
                System.out.println("Sorry, looks like you're broke!");
                inn();
            }
            System.out.println("Innkeeper: Would you like to buy bread(2 gold, 10 healthpoints) or apples(1 gold, 5 healthpoint)? ");

            Scanner foodChoice = new Scanner(System.in);
            String userFoodChoice = foodChoice.nextLine();
            System.out.println(userFoodChoice);

            Food newFood = new Food();
            newFood.itemType = userFoodChoice; 

            if (userFoodChoice.equalsIgnoreCase("bread")){
                newFood.healthPoints = 10;
                you.gold = you.gold - 2;
            }
            else if (userFoodChoice.equalsIgnoreCase("apple")){
                newFood.healthPoints = 5;
                you.gold = you.gold - 1;
            }
            else{
                you.gold = you.gold;
            }
            
            you.yourFood.add(newFood);
            inn();
        }
        //Exchange food for gold
        else if (userChoice.equalsIgnoreCase("sell")){
            System.out.println("Innkeeper: Would you like to sell bread(2 gold, 10 healthpoints), or apples(1 gold, 5 healthpoints)? ");

            Scanner foodChoice = new Scanner(System.in);
            String userFoodChoice = foodChoice.nextLine();
            System.out.println(userFoodChoice);

            boolean haveItem = false;
            int foodIndex = -1;
            for (int i = 0; i < you.yourFood.size(); i++){
                if (you.yourFood.get(i).itemType == userFoodChoice){
                    haveItem = true;
                    foodIndex = i;
                    i = you.yourFood.size();
                }
            }
            
            if (haveItem == true){
                you.yourFood.remove(foodIndex);
                if (userFoodChoice == "bread"){
                    you.gold = you.gold + 2;
                }
                else if (userFoodChoice == "apple"){
                    you.gold = you.gold + 1;
                }
                else{
                    you.gold = you.gold;
                }
            }

            inn();
        }
        else if (userChoice.equalsIgnoreCase("leave")){
            start();
        }
        else{
            System.out.println("Please choose a valid option.");
            inn();
        }
    }

    static void forrest(){
        //Forrest message and ASCII art
        System.out.println("You are in the forrest. Goblins roam at will. Everyone who enters here must defend themselves or perish. Be ready for anything!");
        System.out.println("    ^ ^^ ^    ^^ ^^ ^");
        System.out.println("  ^ ^ ^^ ^ ^^  ^^ ^^ ^");
        System.out.println("  ^ ^ ^^ ^ ^^^ ^^ ^^ ^");
        System.out.println("  ^^ ^ ^ ^^ ^^ ^^^ ^^ ^^ ");
        System.out.println("^^ ^ ^    ^ ^^^ ^^ ^^ ^");
        System.out.println("^^^ ^ ^ ^^ ^ ^^ ^^    ^");
        System.out.println("^^^ ^^^ ^^ ^ ^^ ^ ^^^ ^^ ^^ ");
        System.out.println("^ ^ ^^ ^^ ^^ ^^^ ^^ ^^ ^^^");
        System.out.println("| | | || | ||| || |  |  |");
        System.out.println("| | | || | ||| || |  |  |");

        stats();

        System.out.println("Sneaking through the forrest, you find three goblin camps. One holds a young woman hostage, another has an expensive looking wagon, and the third has a large healthy horse. Which do you go after? ");
        Scanner campChoice = new Scanner(System.in);
        String campChosen = campChoice.nextLine(); 
        
        //Determine what message is displayed in the case of victory and whether the final victory condition is met
        if (campChosen.equalsIgnoreCase("woman")){
            victory = 1;
        }
        else if (campChosen.equalsIgnoreCase("wagon")){
            victory = 2;
        }
        else if (campChosen.equalsIgnoreCase("horse")){
            victory = 3;
        }
        else{
            System.out.println("Please say either woman, wagon, or horse");
            forrest();
        }

        //Make list and store enemies inside
        List<Goblin> army = new ArrayList();
        for (int i = 0; i < 5; i++){
            Goblin orc = new Goblin();
            orc.healthPoints = 20;
            army.add(orc);
        }

        int enemies = 5;
        while (enemies != 0){
            //Lose 10 health points when attacked 
            System.out.println("A goblin attacks you! You take 10 damage.");
            you.healthPoints = you.healthPoints - 10;
            stats();
            
            //Defeat condition
            if (you.healthPoints == 0){
                enemies = 0;
                defeat();
            }

            //Player chooses what to do after being attacked
            System.out.println("Do you eat, attack, or run away? ");
            Scanner fightChoice = new Scanner(System.in);
            String fightChosen = fightChoice.nextLine();
            //Eating restores health points 
            if (fightChosen.equalsIgnoreCase("eat")){
                if (you.healthPoints < 100){
                    you.healthPoints = you.healthPoints + you.yourFood.get(0).healthPoints;
                }
                if (you.healthPoints > 100){
                    you.healthPoints = 100;
                }
                you.yourFood.remove(0);
                String newHealth = String.format("Health: %d", you.healthPoints);
                System.out.println(newHealth);
            }
            //Attacking removes enemies
            else if (fightChosen.equalsIgnoreCase("attack")){
                army.get(0).healthPoints = army.get(0).healthPoints - you.yourWeapons.get(0).damagePoints;
                you.yourWeapons.get(0).healthPoints = you.yourWeapons.get(0).healthPoints - 5;
    
                if (army.get(0).healthPoints == 0){
                    army.remove(0);
                    System.out.println("You defeated an enemy!");
                    enemies = enemies - 1;
                }
                if (you.yourWeapons.get(0).healthPoints == 0){
                    you.yourWeapons.remove(0);
                    System.out.println("Your weapon broke!");
                }
            }
            //Running away returns the player to the start
            else if (fightChosen.equalsIgnoreCase("run")){
                start();
            }
            else{
                System.out.println("Please choose eat, fight, or run");
            }
        }

        //Display messages for the various victory conditions
        if (victory == 1){
            victory();
        }
        else if (victory == 2){
            System.out.println("The merchant gives you 100 gold for getting his wagon back but there is still more to do.");
            you.gold = you.gold + 100;
            start();
        }
        else if (victory == 3){
            System.out.println("The nobleman gives you a sword for saving his horse but there is still more to do.");
            Weapon newWeapon = new Weapon();
            newWeapon.itemType.equalsIgnoreCase("sword");
            newWeapon.damagePoints = 20;
            newWeapon.healthPoints = 10;
            you.yourWeapons.add(newWeapon);
            start();
        }
    }

    static void castle(){
        //Castle message and ASCII art
        System.out.println("You are in the castle. The lord of this land lives here. The guards will determine if you can pass on into his presence. If you wish to fight goblins for your people, this is the right place!");
        System.out.println("          ^^");
        System.out.println("          ^^");
        System.out.println("        ^^^^^^");
        System.out.println("         ^^^^");
        System.out.println("         ^^^^");
        System.out.println("         ^^^^                    ^^");
        System.out.println("         ^^^^                   ^^^^");
        System.out.println("         ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^       ^^^^                    ^^");
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^^^ ^^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^^   ^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^     ^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^       ^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^         ^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^           ^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^           ^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^           ^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^           ^^^^^^^^^^^^^");

        //Display player's health, gold, weapons, etc
        stats();

        //Prompt user for choice
        System.out.println("Guard: Halt! Are you here to join the fight against the goblins? ");
        Scanner choice = new Scanner(System.in);
        String userChoice = choice.nextLine();

        if (userChoice.equalsIgnoreCase("yes")){
            System.out.println("Guard: Enter friend! His lordship will see you!");
            System.out.println("Lord: Hello sir! So you want to join the fight against the goblin threat? Excellent! Please choose from one of these weapons.");
            
            //Prompt user for weapon choice
            System.out.println("Axe (durability 20, attack 10), sword (durability 10, attack 20), or dagger x2 (durability 10, attack 5)");
            Scanner weaponChoice = new Scanner(System.in);
            String weaponChosen = weaponChoice.nextLine();

            //Make a new weapon, set its damage and health points, and add it to the player's weapons
            Weapon newWeapon = new Weapon();
            newWeapon.itemType = weaponChosen;
            if (newWeapon.itemType.equalsIgnoreCase("axe")){
                newWeapon.damagePoints = 10;
                newWeapon.healthPoints = 20;
            }
            else if (newWeapon.itemType.equalsIgnoreCase("sword")){
                newWeapon.damagePoints = 20;
                newWeapon.healthPoints = 10;
            }
            else if (newWeapon.itemType.equalsIgnoreCase("dagger")){
                newWeapon.damagePoints = 5;
                newWeapon.healthPoints = 10;
                you.yourWeapons.add(newWeapon);
            }
            else{
                System.out.println("Sorry that is not a valid weapon.");
                castle();
            }
            you.yourWeapons.add(newWeapon);

            //Go back to the start
            System.out.println("Lord: Thank you for pledging yourself to the cause!");
            start();
        }
        else if (userChoice.equalsIgnoreCase("no")){
            System.out.println("Guard: Then leave! M'lord has no time for riff raff!");
            start();
        }
        else{
            System.out.println("Guard: Sorry, didn't catch that.");
            castle();
        }
    }

    static void start(){
        //Start message
        System.out.println("Welcome to your medieval village! You can enter your house, the inn, the forrest, the castle, or leave (boring)).");
        
        //Ask for user input and store it
        Scanner choice = new Scanner(System.in);
        System.out.println("Where would you like to go? ");
        String userChoice = choice.nextLine();
        System.out.println(userChoice);

        //Function call based on user input
        if (userChoice.equalsIgnoreCase("house")){
            house();
        }
        else if (userChoice.equalsIgnoreCase("inn")){
            inn();
        }
        else if (userChoice.equalsIgnoreCase("forrest")){
            forrest();

        }
        else if (userChoice.equalsIgnoreCase("castle")){
            castle();
        }
        else if (userChoice.equalsIgnoreCase("leave")){
            System.out.println("Farewell brave fellow! May you return to rid this world of evil soon!");
        }
        else{
            System.out.println("Sorry that is not a valid place.");
            start();
        }
    }

    public static void main(String[] args){
        //Opening message
        System.out.println("Goblins infest the forrest around your village. They raid with no one to stop them. The lord of your province is raising an army to fight this evil threat. Will you join them?");
        start();
    }
}