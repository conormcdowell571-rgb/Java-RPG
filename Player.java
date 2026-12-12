import java.util.ArrayList;
import java.util.List;

public class Player {
    int healthPoints = 100;
    int gold = 10;
    List<Weapon> yourWeapons = new ArrayList<>();
    List<Food> yourFood = new ArrayList<>();

    public void starterValues(){
        healthPoints = 100;
        gold = 10;
        yourWeapons = null;
        yourFood = null;
    }
}
