public class Weapon extends Item {
    int damagePoints;

    public void setDamage(){
        damagePoints = 0;
        healthPoints = 0;
        itemType = "weapon";
    }
}
