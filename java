class Hero {
    String name;
    int level;
    int Hp;
    void attack() {
        System.out.println(name + " attack!");
    }
}

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero();
        hero1.name = "Sans";
        hero1.level = 150;
        hero1.Hp = 30000;
        hero1.attack();
        Hero hero2 = new Hero();
        hero2.name = "Chote";
        hero2.level = 30;
        hero2.Hp = 300;
        hero2.attack();
    }
}
