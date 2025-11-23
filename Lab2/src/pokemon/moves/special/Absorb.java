package pokemon.moves.special;

import ru.ifmo.se.pokemon.*;

public final class Absorb extends SpecialMove {
    private int damageDealt = 0;

    public Absorb() {
        super(Type.GRASS, 20, 100);
    }

    @Override
    protected void applyOppDamage(Pokemon p, double damage) {
        damageDealt = (int) damage;
        super.applyOppDamage(p, damage);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        if (damageDealt > 0) {
            int healAmount = damageDealt / 2;
            Effect healEffect = new Effect().stat(Stat.HP, -healAmount);
            p.addEffect(healEffect);
            damageDealt = 0;
        }
    }

    @Override
    protected String describe() {
        return "использует Absorb и восстанавливает HP";
    }
}