package Mentor.Lesson7;

public abstract class Oyun {
    //    int health = 100;
//    int score = 0;
//    int power;
//    String name;
//
//    Oyun(int health, int score, int power, String name) {
//        this.health = health;
//        this.score = score;
//        this.power = power;
//        this.name= name;
//    }
//
//
//    boolean isAlive() {
//        return health > 0 && power > 0;
//    }
//
//    abstract void attack(Oyun dushmen);
//
//    abstract int takeDamage(Oyun hucumEden);
//
//    abstract int addScore(int amount);
    int health;
    int power;
    int score;
    String name;

    Oyun(String name, int health, int power) {
        this.name = name;
        this.health = health;
        this.power = power;
        this.score = 0;
    }

    boolean isAlive() {

        return health > 0 && power > 0;
    }

    void attack(Oyun enemy) {
        if (!this.isAlive() || !enemy.isAlive()) {
            System.out.println("Döyüş mümkün deyil");
            return;
        }

        int damage = enemy.takeDamage(this);
        this.addScore(damage);

        System.out.println(
                name + " → " + enemy.name +"|can"+health+
                        " | ziyan: " + damage +
                        " | score: " + score);
    }

    int takeDamage(Oyun attacker) {
        int damage;

        if (attacker.power > this.power) {
            damage = (int) (this.power * 0.30);
        } else if (attacker.power < this.power) {
            damage = (int) (this.power * 0.10);
        } else {
            damage = (int) (this.power * 0.05);
        }

        this.power -= damage;
        this.health -= damage / 2;

        return damage;
    }

    void addScore(int damage) {
        score += damage;
    }


}
