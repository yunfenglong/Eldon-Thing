package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.mars.actors.Player;
import game.mars.grounds.Blight;
import game.mars.grounds.Floor;
import game.mars.grounds.Soil;
import game.mars.grounds.Wall;
import game.mars.grounds.seeds.BloodroseSeed;
import game.mars.grounds.seeds.InheritreeSeed;
import game.mars.actors.OmenSheep;
import game.mars.actors.SpiritGoat;
import game.mars.items.Talisman;

/**
 * The main class to setup and run the game.
 *
 * @author Adrian Kristanto
 * @author Yunfeng Long
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil()
                );

        List<String> map = Arrays.asList(
                "xxxx...xxxxxxxxxxxxxxxxxxxxxxx........xx",
                "xxx.....xxxxxxx..xxxxxxxxxxxxx.........x",
                "..........xxxx....xxxxxxxxxxxxxx.......x",
                "....xxx...........xxxxxxxxxxxxxxx.....xx",
                "...xxxxx...........xxxxxxxxxxxxxx.....xx",
                "...xxxxxxxxxx.......xxxxxxxx...xx......x",
                "....xxxxxxxxxx........xxxxxx...xxx......",
                "....xxxxxxxxxxx.........xxx....xxxx.....",
                "....xxxxxxxxxxx................xxxx.....",
                "...xxxx...xxxxxx.....#####.....xxx......",
                "...xxx....xxxxxxx....#___#.....xx.......",
                "..xxxx...xxxxxxxxx...#___#....xx........",
                "xxxxx...xxxxxxxxxx...##_##...xxx.......x",
                "xxxxx..xxxxxxxxxxx.........xxxxx......xx",
                "xxxxx..xxxxxxxxxxxx.......xxxxxx......xx");

        GameMap gameMap = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(gameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        // Initialize Player with seeds
        Player player = new Player("Farmer", '@', 100);
        player.addItemToInventory(new InheritreeSeed());
        player.addItemToInventory(new BloodroseSeed());
        world.addPlayer(player, gameMap.at(23, 10));

        // game setup
//        gameMap.at(24, 11).addItem(new Talisman());

        // Add NPCs
        gameMap.at(20, 10).addActor(new SpiritGoat());
        gameMap.at(22, 12).addActor(new OmenSheep());
        gameMap.at(23, 11).addItem(new Talisman());

        world.run();
    }
}
