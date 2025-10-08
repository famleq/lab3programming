package droids;

import java.util.Random;

public class WindDroid extends Droid {
    private final Random rand = new Random();

    public WindDroid(String name) {
        super(name, 90, 22);
    }

    @Override
    public void attack(Droid enemy) {
        super.attack(enemy);
        if (rand.nextInt(100) < 25) {
            System.out.println(getName() + " завдає подвійний удар! (150% DMG)");
            enemy.setHealth(enemy.getHealth() - getDamage() / 2);
        }
    }
}
