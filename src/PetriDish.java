public class PetriDish {

    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;


    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100) {
            this.slots = new Microbe[capacity];
        } else {
            this.slots = new Microbe[10];
        }

        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }

        slots[count] = m;
        count++;

        return true;
    }

    public Microbe get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }

        return slots[index];
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }


    public int tick() {
        tickNumber++;

        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int daughtersAdded = 0;

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null) {
                if (add(daughter)) {
                    daughtersAdded++;
                }
            }
        }

        return daughtersAdded;
    }

    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    public Microbe strongest() {
        Microbe strongest = null;
        int maxEnergy = -1;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (slots[i].getEnergy() > maxEnergy) {
                    maxEnergy = slots[i].getEnergy();
                    strongest = slots[i];
                }
            }
        }

        return strongest;
    }

    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) totalEnergy / aliveCount;
    }

    public int removeDead() {
        int oldCount = count;
        int newCount = 0;

        for (int i = 0; i < oldCount; i++) {
            if (slots[i].isAlive()) {
                slots[newCount] = slots[i];
                newCount++;
            }
        }

        for (int i = newCount; i < oldCount; i++) {
            slots[i] = null;
        }

        int removed = oldCount - newCount;
        count = newCount;

        return removed;
    }


    public void printReport() {
        System.out.println("--- " + label
                + " | tick " + tickNumber
                + " | " + countAlive() + " alive"
                + " / " + count + " in dish"
                + " (capacity " + slots.length + ") ---");

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }


    public String toString() {
        return label + ": "
                + count + "/" + slots.length
                + " microbes, "
                + countAlive() + " alive, avg energy "
                + String.format("%.1f", averageEnergy());
    }

}