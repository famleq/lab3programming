package droids;

public abstract class Droid {
    private String name;
    private int health;
    private int maxHealth;
    private int damage;

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getDamage() { return damage; }

    public void setHealth(int health) {
        this.health = Math.min(Math.max(health, 0), maxHealth);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void attack(Droid enemy) {
        if (!this.isAlive() || !enemy.isAlive()) return;

        int randomDamage = this.damage + new java.util.Random().nextInt(7) - 3;
        if (randomDamage < 0) randomDamage = 0;

        enemy.setHealth(enemy.getHealth() - randomDamage);

        System.out.println(name + " атакує " + enemy.getName() + " на " + randomDamage + " DMG. HP суперника: " + enemy.getHealth());
    }


    public void heal(int amount) {
        setHealth(this.health + amount);
        System.out.println(name + " відновив " + amount + " HP (тепер: " + health + ")");
    }

    @Override
    public String toString() {
        return name + " (HP: " + health + "/" + maxHealth + ", DMG: " + damage + ")";
    }
}
