package dimah_d_ivt_25;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    static void main() {

        Swordsman heroWithSword = new Swordsman(86, 100, 14, 50);
        heroWithSword.takeDamage(85);
        System.out.printf("Здоровье героя с мечем в настоящее время %d, а брони %d\n",
                heroWithSword.getHitPoints(), heroWithSword.getArmor());

        Wizard heroWithMagic = new Wizard(15,54,60,32);
        heroWithMagic.healing(50);
        System.out.printf("Здоровье героя с магией в настоящее время %d\n", heroWithMagic.getHitPoints());

        ArrayList <Character> groupOfHeroes = new ArrayList<Character>(9);
        Random rand = new Random();
        for (int i = 0; i <= 7; i++){
            groupOfHeroes.add(rand.nextBoolean() ? new Wizard() : new Swordsman());
        }

        // Правильный пример использования динамического полиморфизма
        // Вызванные методы (takeDamage и toString) имеется как в Swordsman, так и в Wizard
        for (Character hero: groupOfHeroes) {
            hero.takeDamage(15);
        }

        for (Character hero: groupOfHeroes) {
            System.out.printf("%s\n",hero.toString());
        }

        // Так делать нельзя, ибо не известно какой именно класс будет лежать в массиве
        // Вызываемого метода (getDamage) нет в классе Swordsman
//        for (Character hero: groupOfHeroes) {
//            System.out.printf("%s\n",String.format("",hero.getDamage());
//        }
    }
}
