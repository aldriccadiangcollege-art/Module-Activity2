
import java.util.*;

class Resident implements Comparable<Resident> {
    private String name;

    Resident(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public int compareTo(Resident other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() { return name; }
}

public class BarangayManager {
    public static void main(String[] args) {

        List<Resident> residents = new ArrayList<>();
        residents.add(new Resident("Commissar Yarrick" ));
        residents.add(new Resident("Yujiro Hanma"));
        residents.add(new Resident("Gilgamesh"));

        Collections.sort(residents);
        System.out.println("Sorted Residents: " + residents);

        Set<String> Barangay = new HashSet<>();
        Barangay.add("Bahay Toro");
        Barangay.add("San Jose");
        Barangay.add("Damar"); 

        Map<Resident, String> complaints = new HashMap<>();
        complaints.put(residents.get(0), "Noise complaint");
        complaints.put(residents.get(1), "Assault complaint");
        complaints.put(residents.get(2), "Noise complaint Again");



        Iterator<Resident> iterator = residents.iterator();
        while (iterator.hasNext()) {
            Resident r = iterator.next();
            if (r.getName().equals("Yujiro Hanma")) {
                iterator.remove();
            }
        }
        
        System.out.println("After removing Yujiro Hanma: " + residents +"  - Barangay Zone - " + Barangay + " - Complaint - " + complaints);

        residents.sort(Comparator.comparingInt(r -> r.getName().length()));


    }
}