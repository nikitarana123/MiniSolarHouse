class Battery {
    private int capacity;
    private int charge;

    public Battery(int capacity, int startingCharge) {
        this.capacity = capacity;
        this.charge = startingCharge;
    }

    public int getCharge() {
        return charge;
    }

    public void addEnergy(int energy) {
        charge = charge + energy;

        if (charge > capacity) {
            charge = capacity;
        }
    }

    public boolean useEnergy(int energy) {
        if (charge >= energy) {
            charge = charge - energy;
            return true;
        }

        return false;
    }
}