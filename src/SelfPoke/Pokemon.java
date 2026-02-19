package SelfPoke;

public class Pokemon {
    // Attributes
    private String name;
    private String type;
    private int hp;
    private int attack;
    private int defense;

    //Default Constructor
    public Pokemon() {
    }

    //Parameterized Constructor
    public Pokemon(String name, String type, int hp, int attack, int defense) {
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
    }


    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public void takeDamage(int damage) {
        this.hp -= damage;
    }

    public boolean isDefeated() {
        return this.hp <= 0;
    }

    public String toString(){
        return "Name: " + name + "\nType: " + type + "\nHP: " + hp + "\nAttack: " + attack + "\nDefense: " + defense;
    }
}

