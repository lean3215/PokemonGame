package SelfPoke;

import java.util.Scanner;

public class Battle {
    // Attributes
    private Pokemon playerPokemon;
    private Pokemon wildPokemon;
    private Player player;

    // Default Constructor
    public Battle() {
    }

    // Parameterized Constructor
    public Battle(Pokemon playerPokemon, Pokemon wildPokemon, Player player) {
        this.playerPokemon = playerPokemon;
        this.wildPokemon = wildPokemon;
        this.player = player;
    }

    // Getters and Setters
    public Pokemon getPlayerPokemon() {
        return playerPokemon;
    }
    public void setPlayerPokemon(Pokemon playerPokemon) {
        this.playerPokemon = playerPokemon;
    }

    public Pokemon getWildPokemon() {
        return wildPokemon;
    }
    public void setWildPokemon(Pokemon wildPokemon) {
        this.wildPokemon = wildPokemon;
    }

    // Method
    public void startBattle(Pokemon playerPokemon, Pokemon wildPokemon) {
        // Main Method for Battle

        System.out.println("\n------------------------");
        System.out.println("|| Battle Started !!! ||");
        System.out.println("------------------------");

        while (!playerPokemon.isDefeated() && !wildPokemon.isDefeated()) {
            // Player's Turn
            System.out.println("\n" + playerPokemon.getName() + "'s Turn");
            System.out.println("///////////////////////////////");
            System.out.println("1. Attack");
            System.out.println("2. Type Move");
            System.out.println("3. Run");
            System.out.println("///////////////////////////////");

            // Player's Choice
            Scanner sc2 = new Scanner(System.in);
            int playerChoice = sc2.nextInt();

            switch (playerChoice) {
                case 1 -> playerAttack();
                case 2 -> playerTypeMove();
                case 3 -> playerRun();
            }

            // Wild Pokemon's Turn
            // Same Combat system and playerPokemon
            System.out.println(wildPokemon.getName() + "'s Turn");
            int wildChoice = (int)(Math.random() * 2) + 1;
            switch (wildChoice) {
                // Wild Pokemon Normal Attack
                case 1 -> wildAttack();
                // Wild Pokemon Type Move
                case 2 -> wildTypeMove();
            }

            if (wildPokemon.isDefeated()) {
                System.out.println("\nYou have defeated " + wildPokemon.getName() + "!");
                System.out.println("You have earned 20 points and 100 coins!");
                player.setScore(20);
                player.setCoins(100);
                player.catchPokemon(wildPokemon);
                break;
            }
            if (playerPokemon.isDefeated()) {
                System.out.println("\n" + playerPokemon.getName() + " is defeated.");
                System.out.println("You have lost the battle.");
                break;
            }
        }
    }




    public void playerAttack() {
        // Pokemon Normal Attack
        int damage = (int)(playerPokemon.getAttack() * 1.5) - wildPokemon.getDefense();

        // If damage is negative, set it to 0
        if (damage < 0) {
            damage = 0;
        }

        wildPokemon.takeDamage(damage);
        System.out.println(playerPokemon.getName() + " attacked " + wildPokemon.getName() + " with " + damage + " damage.");

        // IF hp <= 0, pokemon is defeated
        if (wildPokemon.getHp() <= 0) {
            wildPokemon.setHp(0);
            System.out.println(wildPokemon.getName() + " is defeated.");
            return;
        }

        // State the remaining HP if is not defeated
        if (wildPokemon.getHp() > 0) {
            System.out.println(wildPokemon.getName() + " has " + wildPokemon.getHp() + " HP left.\n");
        }
    }




    public void wildAttack() {
        // Pokemon Normal Attack
        int damage = (int)(wildPokemon.getAttack() * 1.5) - playerPokemon.getDefense();

        // If damage is negative, set it to 0
        if (damage < 0) {
            damage = 0;
        }

        playerPokemon.takeDamage(damage);
        System.out.println(wildPokemon.getName() + " attacked " + playerPokemon.getName() + " with " + damage + " damage.");

        // IF hp <= 0, pokemon is defeated
        if (playerPokemon.getHp() <= 0) {
            playerPokemon.setHp(0);
            System.out.println(playerPokemon.getName() + " is defeated.");
            return;
        }

        // State the remaining HP if is not defeated
        if (playerPokemon.getHp() > 0) {
            System.out.println(playerPokemon.getName() + " has " + playerPokemon.getHp() + " HP left.\n");
        }
    }



    public void playerTypeMove() {
        // normal damage x multiplier
        double effectiveness = getTypeEffectiveness(playerPokemon.getType(), wildPokemon.getType());
        int baseDamage = (int)(playerPokemon.getAttack() - wildPokemon.getDefense());
        int finalDamage = (int)(baseDamage * effectiveness);

        // If final damage is negative, set it to 0
        if (finalDamage < 0) {
            finalDamage = 0;
        }

        System.out.println(playerPokemon.getName() + " uses Type Move on " + wildPokemon.getName() + " with " + finalDamage + " damage.");
        if (effectiveness > 1.0) {
            System.out.println("It's super effective!");
        } else if (effectiveness < 1.0) {
            System.out.println("It's not very effective...");
        }
        wildPokemon.takeDamage(finalDamage);
        System.out.println(wildPokemon.getName() + " takes " + finalDamage + " damage.");

        // IF hp <= 0, pokemon is defeated
        if (wildPokemon.getHp() <= 0) {
            wildPokemon.setHp(0);
            System.out.println(wildPokemon.getName() + " is defeated.");
            return;
        }

        // State the remaining HP if is not defeated
        if (wildPokemon.getHp() > 0) {
            System.out.println(wildPokemon.getName() + " has " + wildPokemon.getHp() + " HP left.\n");
        }
    }




    public void wildTypeMove() {
        // normal damage x multiplier
        double effectiveness = getTypeEffectiveness(wildPokemon.getType(), playerPokemon.getType());
        int baseDamage = (int)(wildPokemon.getAttack() - playerPokemon.getDefense());
        int finalDamage = (int)(baseDamage * effectiveness);

        // If final damage is negative, set it to 0
        if (finalDamage < 0) {
            finalDamage = 0;
        }

        System.out.println(wildPokemon.getName() + " uses Type Move on " + playerPokemon.getName() + " with " + finalDamage + " damage.");
        if (effectiveness > 1.0) {
            System.out.println("It's super effective!");
        } else if (effectiveness < 1.0) {
            System.out.println("It's not very effective...");
        }
        playerPokemon.takeDamage(finalDamage);
        System.out.println(playerPokemon.getName() + " takes " + finalDamage + " damage.");

        // IF hp <= 0, pokemon is defeated
        if (playerPokemon.getHp() <= 0) {
            playerPokemon.setHp(0);
            System.out.println(playerPokemon.getName() + " is defeated.");
            return;
        }

        // State the remaining HP if is not defeated
        if (playerPokemon.getHp() > 0) {
            System.out.println(playerPokemon.getName() + " has " + playerPokemon.getHp() + " HP left.\n");
        }
    }



    public void playerRun() {
        // Either win or die. There's no running Option.
        System.out.println(playerPokemon.getName() + " tries to run away...");
        System.out.println("But " + wildPokemon.getName() + " blocks the way!\n");
    }



    private double getTypeEffectiveness(String attackerType, String defenderType) {
        // Type Effectiveness Combat System
        // return multiplier
        if (attackerType.equals("Electric") && defenderType.equals("Water")) {
            return 2.0;
        } else if (attackerType.equals("Water") && defenderType.equals("Fire")) {
            return 2.0;
        } else if (attackerType.equals("Fire") && defenderType.equals("Grass")) {
            return 2.0;
        } else if (attackerType.equals("Grass") && defenderType.equals("Water")) {
            return 2.0;
        } else if (attackerType.equals("Electric") && defenderType.equals("Grass")) {
            return 0.5;
        } else if (attackerType.equals("Water") && defenderType.equals("Electric")) {
            return 0.5;
        } else if (attackerType.equals("Fire") && defenderType.equals("Water")) {
            return 0.5;
        } else if (attackerType.equals("Grass") && defenderType.equals("Fire")) {
            return 0.5;
        } else {
            return 1.0;
        }
    }
}
