package droids;

import java.util.Random;

public class EarthDroid extends Droid {
    private final Random rand = new Random();

    public EarthDroid(String name) {
        super(name, 130, 18);
    }

    @Override
    public void setHealth(int newHealth) {
        int incoming = getHealth() - newHealth;
        if (incoming > 0 && rand.nextInt(100) < 30) {
            System.out.println(getName() + " поглинає частину шкоди (DMG зменшено вдвічі)!");
            incoming /= 2;
            newHealth = getHealth() - incoming;
        }
        super.setHealth(newHealth);
    }
}

