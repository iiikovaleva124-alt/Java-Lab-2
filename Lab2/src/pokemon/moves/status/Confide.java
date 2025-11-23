package pokemon.moves.status;

import ru.ifmo.se.pokemon.*;

public final class Confide extends StatusMove {
    public Confide() {
        super(Type.NORMAL, 100, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        Effect effect = new Effect().stat(Stat.SPECIAL_ATTACK, -1).turns(1);
        p.addEffect(effect);
    }

    @Override
    protected String describe() {
        return "использует Confide и понижает специальную атаку противника";
    }
}