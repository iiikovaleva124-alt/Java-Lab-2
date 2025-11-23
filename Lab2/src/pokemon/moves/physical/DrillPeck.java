package pokemon.moves.physical;

import ru.ifmo.se.pokemon.*;

public final class DrillPeck extends PhysicalMove {
    public DrillPeck() {
        super(Type.FLYING, 80, 100);
    }

    @Override
    protected String describe() {
        return "использует Drill Peck";
    }
}