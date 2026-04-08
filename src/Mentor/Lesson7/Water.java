package Mentor.Lesson7;

public class Water extends Oyun {

    Water(String name) {
        super(name, 120, 70);
    }
//    int deyenZiyan;
//
//    Water(String name, int deyenZiyan, int score, int power, int health) {
//        super(health, score, power, name);
//        this.deyenZiyan = deyenZiyan;
//    }
//
//    @Override
//    int takeDamage(Oyun hucumEden) {
//        int damage;
//
//        if (hucumEden.power > this.power) {
//            damage = (int) (this.power * 0.30);
//            this.power -= damage;
//
//        } else if (hucumEden.power < this.power) {
//            damage = (int) (this.power * 0.10);
//            this.power -= damage;
//
//        } else {
//            damage = (int) (this.power * 0.05);
//            this.power -= damage;
//            hucumEden.power -= damage;
//        }
//        this.power -= damage;           // уменьшаем свою силу
//        this.deyenZiyan = damage;
//        return damage;
//    }
//
//    @Override
//    int addScore(int amount) {
//        amount = (this.deyenZiyan + this.power) / 2;
//        return amount;
//    }
//
//    @Override
//    void attack(Oyun dushmen) {
//        if (!isAlive() || !dushmen.isAlive()) {
//            System.out.println("Döyüş mümkün deyil");
//            return;
//        }
//
//        int damage = dushmen.takeDamage(this);
//
//        this.health -= damage / 2;
//        addScore(damage);
//
//        System.out.println(name + " hücum etdi → " + dushmen.name + " | ziyan: " + damage + " | score: " + score);
//    }


}


