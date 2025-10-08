package droids;

import java.util.Random;

public class WaterDroid extends Droid {
    private final Random rand = new Random();

    public WaterDroid(String name) {
        super(name, 110, 20);
    }

    @Override
    public void attack(Droid enemy) {
        super.attack(enemy);
        if (rand.nextInt(100) < 25) {
            System.out.println(getName() + " регенерує 10 HP цілющою водою!");
            heal(10);
        }
    }
}
