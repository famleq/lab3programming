package battle;

import droids.*;
import java.util.*;

public class Battle {
    private final List<Droid> team1;
    private final List<Droid> team2;
    private final Random rand = new Random();

    public Battle(List<Droid> team1, List<Droid> team2) {
        this.team1 = new ArrayList<>(team1);
        this.team2 = new ArrayList<>(team2);
    }

    public String startBattle() {
        StringBuilder log = new StringBuilder();
        log.append("=== Початок бою ===\n");

        while (teamAlive(team1) && teamAlive(team2)) {
            Droid a1 = getRandomAlive(team1);
            Droid a2 = getRandomAlive(team2);
            if (a1 != null && a2 != null) {
                a1.attack(a2);
                log.append(a1.getName()).append(" атакує ").append(a2.getName()).append("\n");
            }

            if (!teamAlive(team2)) break;

            Droid b1 = getRandomAlive(team2);
            Droid b2 = getRandomAlive(team1);
            if (b1 != null && b2 != null) {
                b1.attack(b2);
                log.append(b1.getName()).append(" атакує ").append(b2.getName()).append("\n");
            }
        }

        String winner = teamAlive(team1) ? "Перемогла команда 1!" : "Перемогла команда 2!";
        log.append(winner).append("\n=== Кінець бою ===\n");
        System.out.println(winner);
        return log.toString();
    }

    private boolean teamAlive(List<Droid> team) {
        return team.stream().anyMatch(Droid::isAlive);
    }

    private Droid getRandomAlive(List<Droid> team) {
        List<Droid> alive = team.stream().filter(Droid::isAlive).toList();
        return alive.isEmpty() ? null : alive.get(rand.nextInt(alive.size()));
    }
}
