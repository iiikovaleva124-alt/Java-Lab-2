package pokemon;

import ru.ifmo.se.pokemon.*;
import pokemon.moves.special.SludgeBomb;
import pokemon.moves.status.Confide;
import pokemon.moves.special.Absorb;
import pokemon.moves.physical.PetalBlizzard;

public final class Bellossom extends Gloom {
    public Bellossom(String name, int level) {
        super(name, level);
        setStats(75, 80, 95, 90, 100, 50);
        setType(Type.GRASS);
        setMove(new SludgeBomb(), new Confide(), new Absorb(), new PetalBlizzard());
    }
}