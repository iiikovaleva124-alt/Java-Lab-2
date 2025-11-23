package pokemon;

import ru.ifmo.se.pokemon.*;
import pokemon.moves.physical.*;

public final class Delibird extends Pokemon {
    public Delibird(String name, int level) {
        super(name, level);
        setStats(45, 55, 45, 65, 45, 75);
        setType(Type.ICE, Type.FLYING);
        setMove(new AerialAce(), new IcePunch(), new DrillPeck(), new Present());
    }
}