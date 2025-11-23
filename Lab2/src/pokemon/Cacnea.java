package pokemon;

import ru.ifmo.se.pokemon.*;
import pokemon.moves.special.Venoshock;
import pokemon.moves.physical.PoisonSting;
import pokemon.moves.status.Leer;

public class Cacnea extends Pokemon {
    public Cacnea(String name, int level) {
        super(name, level);
        setStats(50, 85, 40, 85, 40, 35);
        setType(Type.GRASS);
        setMove(new Venoshock(), new PoisonSting(), new Leer());
    }
}