package pokemon;

import ru.ifmo.se.pokemon.*;
import pokemon.moves.special.SludgeBomb;
import pokemon.moves.status.Confide;
import pokemon.moves.special.Absorb;

public class Gloom extends Oddish {
    public Gloom(String name, int level) {
        super(name, level);
        setStats(60, 65, 70, 85, 75, 40);
        setType(Type.GRASS, Type.POISON);
        setMove(new SludgeBomb(), new Confide(), new Absorb());
    }
}