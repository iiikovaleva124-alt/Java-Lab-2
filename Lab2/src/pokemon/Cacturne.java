package pokemon;

import ru.ifmo.se.pokemon.*;
import pokemon.moves.special.Venoshock;
import pokemon.moves.physical.PoisonSting;
import pokemon.moves.status.Leer;
import pokemon.moves.special.FocusBlast;

public final class Cacturne extends Cacnea {
    public Cacturne(String name, int level) {
        super(name, level);
        setStats(70, 115, 60, 115, 60, 55);
        setType(Type.GRASS, Type.DARK);
        setMove(new Venoshock(), new PoisonSting(), new Leer(), new FocusBlast());
    }
}