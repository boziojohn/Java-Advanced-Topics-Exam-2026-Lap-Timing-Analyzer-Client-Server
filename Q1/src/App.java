import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) {
        Random rnd = new Random();

        // Apothikeuw gurous se LinkedList
        LinkedList<LapTiming> laps = new LinkedList<>();

        Time currentStart = new Time(0, 0, 0); // arxh=00:00:00

        for (int i = 0; i < 20; i++) {
            // paragw tuxaia deuterolepta apo 50 ews 70
            int secondsAdded = rnd.nextInt(21) + 50;

            // ftixnw xronikh stigmh bazontas deuterolepta sto currentStart
            Time currentEnd = Time.add(currentStart, new Time(0, 0, secondsAdded));

            // Dhmiourgia kai apothikeush gurou
            LapTiming lap = new LapTiming();
            lap.setStart(currentStart);
            lap.setEnd(currentEnd);
            laps.add(lap);

            // Emfanish sunolikou xronou
            System.out.println("Γύρος " + (i + 1) + " - Συνολικός Χρόνος: " + currentEnd.toString());

            // Emfanish tvn 2 teleutaiwn gurwn me Iterator
            System.out.print("Διάρκειες 3 τελευταίων γύρων: ");
            int start = Math.max(0, laps.size() - 3);

            Iterator<LapTiming> it = laps.listIterator(start);

            while (it.hasNext()) {
                System.out.print("[" + it.next().getDuration().toString() + "] ");
            }
            System.out.println("\n");

            // to telos tou gurou autou einai h arxh tou epomenou
            currentStart = currentEnd;
        }

        // Kataskeuh Map (xrhsimopoiw TreeMap gia auxousa katanomh Time)
        Map<Time, ArrayList<Integer>> durationMap = new TreeMap<>();

        // Gemizw thn domh apo to telos gia na glitwsw epanalhpseis
        for (int i = 0; i < laps.size(); i++) {
            Time dur = laps.get(i).getDuration();
            int lapNumber = i + 1;

            // an den uparxei h diarkeia sto mpa ftiaxnw nea lista
            if (!durationMap.containsKey(dur)) {
                durationMap.put(dur, new ArrayList<>());
            }
            // prosthetw arithmo prwtou gurou
                durationMap.get(dur).add(lapNumber);
        }

        // Ektupwnw ta dedomena ths domhs se auxousa seira
        System.out.println("\n-Κατανομή γύρων ανά χρονική διάρκεια-");

        for (var entry : durationMap.entrySet()) {
            System.out.print(entry.getKey().toString() + " -> {");
            ArrayList<Integer> roundNumbers = entry.getValue();

            for (int j = 0; j < roundNumbers.size(); j++) {
                System.out.print(roundNumbers.get(j));

                if (j < roundNumbers.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("}");
        }
    }
}
