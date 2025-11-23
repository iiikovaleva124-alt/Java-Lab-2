package pokemon.moves.status;

import ru.ifmo.se.pokemon.*;

public final class Leer extends StatusMove {
    public Leer() {
        super(Type.NORMAL, 100, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        // Используем Effect для изменения характеристик противника
        Effect effect = new Effect().stat(Stat.DEFENSE, -1).turns(1);
        p.addEffect(effect);
    }

    @Override
    protected String describe() {
        return "использует Leer и понижает защиту противника";
    }
}