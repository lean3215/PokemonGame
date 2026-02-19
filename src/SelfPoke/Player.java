package SelfPoke;
import java.util.Scanner;

public class Player {
    // Attributes
    private String playerName;
    private int coins;
    private int score;
    private Pokemon[] OwnedPokemons;


    // Default Constructor
    public Player() {
    }

    // Parameterized Constructor
    public Player(String playerName, int coins, int score) {
        this.playerName = playerName;
        this.coins = coins;
        this.score = score;
        this.OwnedPokemons = new Pokemon[5];
    }


    // Getters and Setters
    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }


    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins += coins;
    }


    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score += score;
    }


    public Pokemon[] getOwnedPokemons() {
        // Now only returns the array without printing
        return OwnedPokemons;
    }

    public void setOwnedPokemons(Pokemon[] OwnedPokemons) {
        this.OwnedPokemons = OwnedPokemons;
    }



    // Method
    // Generate 2 pokemons for the player
    public void GenerateOwnedPokemon() {
        // Create Pokemon Object
        Pokemon pokemon1 = new ElectricPokemon("Toxtricity",100, 50, 30);
        Pokemon pokemon2 = new FirePokemon("Cinderace",100, 40, 40);

        // Add the pokemons into the OwnedPokemons array
        AddPokemon(pokemon1);
        AddPokemon(pokemon2);
    }


    public void AddPokemon(Pokemon pokemon) {
        for (int i = 0; i < OwnedPokemons.length; i++) {
            if (OwnedPokemons[i] == null) {
                OwnedPokemons[i] = pokemon;
                break;
            }
        }
    }

    public void displayOwnedPokemons() {
        System.out.println("Pokemons in your bag: ");
        for (int i = 0; i < OwnedPokemons.length; i++) {
            if (OwnedPokemons[i] != null) {
                System.out.println((i + 1) + ". " + OwnedPokemons[i].getName());
            }
        }
    }

    // 4 types of Poke Balls
    // 1. Normal Poke Ball - 30% catch rate
    // 2. Great Ball - 50% catch rate
    // 3. Ultra Ball - 70% catch rate
    // 4. Master Ball - 100% catch rate
    public void catchPokemon(Pokemon DefeatedPokemon) {
        // Check if the bag already full
        for (int i = 0; i < OwnedPokemons.length; i++) {
            if (OwnedPokemons[i] == null) {
                System.out.println("You still have " + (5 - i) + " empty slot(s) in your bag.");
            }else if (i == 5) {
                System.out.println("Your bag is full. You can't catch anymore pokemons.");
            }
        }

        System.out.println("Select a Poke Ball to catch the pokemon: ");
        System.out.println("-------------------------------------------");
        System.out.println("1. Normal Poke Ball\n2. Great Ball\n3. Ultra Ball\n4. Master Ball");
        System.out.println("-------------------------------------------");

        Scanner sc = new Scanner(System.in);
        int pokeBallChoice = sc.nextInt();

        // Implement the catch rate for each poke ball
        switch(pokeBallChoice) {
            case 1 -> {
                if(Math.random() <= 0.3) {
                    AddPokemon(DefeatedPokemon);
                    System.out.println("You have caught " + DefeatedPokemon.getName() + ". Added into your Bag.");
                } else {
                    System.out.println("Oh no! The pokemon broke free.");
                }
            }
            case 2 -> {
                if(Math.random() <= 0.5) {
                    AddPokemon(DefeatedPokemon);
                    System.out.println("You have caught " + DefeatedPokemon.getName() + ". Added into your Bag.");
                } else {
                    System.out.println("Oh no! The pokemon broke free.");
                }
            }
            case 3 -> {
                if(Math.random() <= 0.7) {
                    AddPokemon(DefeatedPokemon);
                    System.out.println("You have caught " + DefeatedPokemon.getName() + ". Added into your Bag.");
                } else {
                    System.out.println("Oh no! The pokemon broke free.");
                }
            }
            case 4 -> {
                AddPokemon(DefeatedPokemon);
                System.out.println("You have caught " + DefeatedPokemon.getName() + ". Added into your Bag.");
            }
        }
    }
}
