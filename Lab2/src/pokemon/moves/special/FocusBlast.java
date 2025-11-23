package pokemon.moves.special;

import ru.ifmo.se.pokemon.*;

public final class FocusBlast extends SpecialMove {
    public FocusBlast() {
        super(Type.FIGHTING, 120, 70);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.1) {
            Effect effect = new Effect().stat(Stat.SPECIAL_DEFENSE, -1).turns(2);
            p.addEffect(effect);
        }
    }

    @Override
    protected String describe() {
        return "использует Focus Blast";
    }
}