import ru.ifmo.se.pokemon.*;
import pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Delibird delibird = new Delibird("Дед Мороз", 1);
        Cacnea cacnea = new Cacnea("Чупакабра", 1);
        Cacturne cacturne = new Cacturne("Магистр Йода", 1);
        Oddish oddish = new Oddish("Халк", 1);
        Gloom gloom = new Gloom("Тормоз", 1);
        Bellossom bellossom = new Bellossom("Дарк", 1);

        b.addAlly(delibird);
        b.addAlly(cacnea);
        b.addAlly(oddish);

        b.addFoe(cacturne);
        b.addFoe(gloom);
        b.addFoe(bellossom);

        b.go();
    }
}