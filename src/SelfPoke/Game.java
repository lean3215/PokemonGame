package SelfPoke;

import java.util.Random;
import java.util.ArrayList;

public class Game {
    // Attributes
    private ArrayList<Pokemon> wildPokemons;



    // Default Constructor
    public Game() {
        this.wildPokemons = new ArrayList<>();
        GenerateWildPokemon();
    }



    //Setter and Getter
    public ArrayList<Pokemon> getWildPokemons() {
        return wildPokemons;
    }

    public void setWildPokemons(ArrayList<Pokemon> wildPokemons) {
        this.wildPokemons = wildPokemons;
    }



    // Method
    private void GenerateWildPokemon(){
        //Create Pokemon Object
        Pokemon pokemon1 = new ElectricPokemon("Pikachu",100, 55, 30);
        Pokemon pokemon2 = new FirePokemon("Charmander",100, 43, 40);
        Pokemon pokemon3 = new WaterPokemon("Squirtle",100, 39, 50);
        Pokemon pokemon4 = new GrassPokemon("Bulbasaur",100, 63, 34);
        Pokemon pokemon5 = new NormalPokemon("Arceus",120, 67, 62);
        Pokemon pokemon6 = new PsychicPokemon("Mewtwo",120, 70, 42);
        Pokemon pokemon7 = new GrassPokemon("Leafon",120, 70, 51);
        Pokemon pokemon8 = new ElectricPokemon("Electrode",120, 78, 57);
        Pokemon pokemon9 = new WaterPokemon("Kyogre",120, 71, 34);
        Pokemon pokemon10 = new FirePokemon("Arcanine",120, 74, 65);
        Pokemon pokemon11 = new NormalPokemon("Snorlax",120, 78, 53);
        Pokemon pokemon12 = new PsychicPokemon("Alakazam",120, 74, 42);
        Pokemon pokemon13 = new GrassPokemon("Venusaur",120, 73, 33);
        Pokemon pokemon14 = new ElectricPokemon("Raichu",120, 73, 38);
        Pokemon pokemon15 = new WaterPokemon("Gyarados",120, 79, 60);

        // Pick 3 random pokemons from the list and add into the wildPokemons arraylist
        Random rand = new Random();
        for (int i = 0; i < 3 ; i++) {
            int randomNum = rand.nextInt(10) + 1;
            switch (randomNum) {
                case 1 -> wildPokemons.add(pokemon1);
                case 2 -> wildPokemons.add(pokemon2);
                case 3 -> wildPokemons.add(pokemon3);
                case 4 -> wildPokemons.add(pokemon4);
                case 5 -> wildPokemons.add(pokemon5);
                case 6 -> wildPokemons.add(pokemon6);
                case 7 -> wildPokemons.add(pokemon7);
                case 8 -> wildPokemons.add(pokemon8);
                case 9 -> wildPokemons.add(pokemon9);
                case 10 -> wildPokemons.add(pokemon10);
                case 11 -> wildPokemons.add(pokemon11);
                case 12 -> wildPokemons.add(pokemon12);
                case 13 -> wildPokemons.add(pokemon13);
                case 14 -> wildPokemons.add(pokemon14);
                case 15 -> wildPokemons.add(pokemon15);
            }

        }

    }

    public void displayWildPokemons() {
        for (int i = 0; i < wildPokemons.size(); i++) {
            System.out.println((i + 1) + ". " + wildPokemons.get(i).getName());
        }
    }

    public void displayWildPokemonsStats() {
        System.out.println("\n-------------------------");
        System.out.println("|| Wild Pokémons Stats ||");
        System.out.println("-------------------------");
        for (int i = 0; i < wildPokemons.size(); i++) {
            System.out.println((i + 1) + ". " + wildPokemons.get(i).getName() + " | HP: "
                    + wildPokemons.get(i).getHp() + " | Attack: " + wildPokemons.get(i).getAttack()
                    + " | Defense: " + wildPokemons.get(i).getDefense());
        }
    }
}
