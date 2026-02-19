package SelfPoke;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to Pokémon Ga-Olé");
        System.out.print("Please Enter your Name: ");
        Scanner sc = new Scanner(System.in);
        String playerName = sc.nextLine();

        //Create Player Object
        Player player = new Player(playerName, 0, 0);
        player.GenerateOwnedPokemon();

        // Create Game Object
        Game game = new Game();


        System.out.println("Hello " + player.getPlayerName() + "!");
        System.out.println("Lets start the game!\n");

        // Display Wild Pokémons
        System.out.println("--------------------------------");
        System.out.println("|| Wild Pokémons Appeared !!! ||");
        System.out.println("--------------------------------");
        game.displayWildPokemons();

        // Pick one of the wildpokemon and catch with pokeball
        System.out.println("\nYou are allow to catch one of the wild pokémon");
        System.out.print("Enter the number of the pokémon you want to catch: ");
        int wildPokemonIndex = sc.nextInt();

        // Display the pokemon that you have caught
        System.out.println("You have caught " + game.getWildPokemons().get(wildPokemonIndex - 1).getName()
                + ". Added into your Bag.");

        //Add the caught pokemon into the player's bag
        Pokemon CaughtPokemon1 = game.getWildPokemons().get(wildPokemonIndex - 1);
        player.AddPokemon(CaughtPokemon1);
        // Remove the caught pokemon from the wildPokemons list
        game.getWildPokemons().remove(wildPokemonIndex - 1 );


        // Display Remaining Wild Pokémons
        System.out.println("\n--------------------------------");
        System.out.println("|| Remaining Wild Pokémons !! ||");
        System.out.println("--------------------------------");
        game.displayWildPokemons();

        // Show both wild pokemons stats
        game.displayWildPokemonsStats();


        // Pick one wild pokemon and own pokemon start battle
        // Prompt user to select a wild pokemon to battle with
        System.out.print("\nWhich wild pokemon do you want to battle with?: ");
        Scanner sc1 = new Scanner(System.in);
        int wildPokemonBattle = sc1.nextInt();

        // Select Own Pokemon to Battle
        System.out.println("Select your Pokemon to Battle with: ");
        player.displayOwnedPokemons();
        int ownPokemonBattle = sc1.nextInt();

        // Get the selected pokemons
        Pokemon playerPokemon = player.getOwnedPokemons()[ownPokemonBattle - 1];
        Pokemon wildPokemon = game.getWildPokemons().get(wildPokemonBattle - 1);

        // Start Battle
        // Create Battle Object
        Battle battle = new Battle(playerPokemon, wildPokemon, player);
        battle.startBattle(playerPokemon, wildPokemon);

        // Show the player's score, coins and pokemons
        System.out.println("\n------------------------");
        System.out.println("|| Game Over !!! ||");
        System.out.println("------------------------");
        System.out.println("Your Score: " + player.getScore());
        System.out.println("Your Coins: " + player.getCoins());
        System.out.println();
        player.displayOwnedPokemons();

    }
}
