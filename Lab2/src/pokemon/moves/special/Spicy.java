package pokemon.moves.special;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public class Spicy extends SpecialMove {
    public Spicy() {
        super(Type.POISON, 90, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon s){
        if (Math.random() <= 0.1) {
            Effect.poison(s);
        }
    }

    @Override
    protected String describe() {
        return "использует Spicy";
    }
}

