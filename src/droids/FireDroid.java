package droids;

import java.util.Random;

public class FireDroid extends Droid {
    private final Random rand = new Random();

    public FireDroid(String name) {
        super(name, 100, 25);
    }

    @Override
    public void attack(Droid enemy) {
        super.attack(enemy);
        if (rand.nextInt(100) < 30) {
            System.out.println(getName() + " підпалює " + enemy.getName() + "! (+5 шкоди від горіння в наступному ході)");
            enemy.setHealth(enemy.getHealth() - 5);
        }
    }
}
