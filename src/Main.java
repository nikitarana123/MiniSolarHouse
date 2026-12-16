import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Battery battery = new Battery(4, 3);

        Appliance fridge = new Fridge();
        Appliance washingMachine = new WashingMachine();
        Appliance lights = new Lights();

        System.out.println("Mini Solar House");

        // Ask the player to choose the weather.
        System.out.println("Type sunny or cloudy:");
        String weather = scanner.nextLine();

        while (!weather.equalsIgnoreCase("sunny") && !weather.equalsIgnoreCase("cloudy")) {
            System.out.println("Please type sunny or cloudy:");
            weather = scanner.nextLine();
        }

        // Ask the player when to do the laundry.
        System.out.println("When will you wash? Type morning, midday, afternoon, or skip:");
        String washTime = scanner.nextLine();

        while (!washTime.equalsIgnoreCase("morning")
                && !washTime.equalsIgnoreCase("midday")
                && !washTime.equalsIgnoreCase("afternoon")
                && !washTime.equalsIgnoreCase("skip")) {
            System.out.println("Please type morning, midday, afternoon, or skip:");
            washTime = scanner.nextLine();
        }

        // Start with the solar energy for a cloudy day.
        String[] timesOfDay = {"Morning", "Midday", "Afternoon", "Night"};
        int[] solarEnergy = {0, 4, 1, 0};

        if (weather.equalsIgnoreCase("sunny")) {
            solarEnergy[0] = 2;
            solarEnergy[1] = 6;
            solarEnergy[2] = 3;
        }

        boolean fridgeWorkedAllDay = true;
        boolean laundryDone = false;

        int fridgeEnergy = fridge.getEnergyNeeded();
        int washingMachineEnergy = washingMachine.getEnergyNeeded();
        int lightsEnergy = lights.getEnergyNeeded();

        // Run each part of the day in order.
        for (int turn = 0; turn < timesOfDay.length; turn++) {
            battery.addEnergy(solarEnergy[turn]);

            boolean fridgePowered = battery.useEnergy(fridgeEnergy);
            if (!fridgePowered) {
                fridgeWorkedAllDay = false;
            }

            if (timesOfDay[turn].equalsIgnoreCase(washTime)) {
                laundryDone = battery.useEnergy(washingMachineEnergy);
            }

            System.out.println(timesOfDay[turn] + " charge after fridge and laundry: "
                    + battery.getCharge());
        }

        // Try to turn on the lights and check whether all three goals were met.
        boolean lightsOn = battery.useEnergy(lightsEnergy);
        int finalCharge = battery.getCharge();

        String result = "Loss";
        if (fridgeWorkedAllDay && laundryDone && lightsOn) {
            result = "Win";
        }

        // Prepare each result line separately.
        String weatherLine = "Weather: " + weather;
        String fridgeLine = "Fridge worked all day: " + fridgeWorkedAllDay;
        String laundryLine = "Laundry done: " + laundryDone;
        String lightsLine = "Lights on: " + lightsOn;
        String chargeLine = "Final charge: " + finalCharge;
        String resultLine = "Result: " + result;

        System.out.println();
        System.out.println(weatherLine);
        System.out.println(fridgeLine);
        System.out.println(laundryLine);
        System.out.println(lightsLine);
        System.out.println(chargeLine);
        System.out.println(resultLine);

        // Write the same result lines to the text file.
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("results.txt"));

            bw.write(weatherLine);
            bw.newLine();

            bw.write(fridgeLine);
            bw.newLine();

            bw.write(laundryLine);
            bw.newLine();

            bw.write(lightsLine);
            bw.newLine();

            bw.write(chargeLine);
            bw.newLine();

            bw.write(resultLine);

            bw.close();
            System.out.println("Saved to results.txt.");
        } catch (IOException e) {
            System.out.println("Could not save results: " + e.getMessage());
        }
    }
}