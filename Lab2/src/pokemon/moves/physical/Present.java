package pokemon.moves.physical;

import ru.ifmo.se.pokemon.*;

public final class Present extends PhysicalMove {
    public Present() {
        super(Type.NORMAL, 90, 100);
    }

    @Override
    protected String describe() {
        return "использует Present";
    }
}