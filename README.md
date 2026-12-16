Mini Solar House
"Mini Solar House" is a Java console game written for B202 Advanced Programming. You will look after a small house that runs on solar energy for one day. Your goal is to keep the fridge running all day, do one load of washing and turn on the house lights at night.

How to run
1. Open the project folder with IntelliJ IDEA. Select File, Open.
2. If IntelliJ IDEA requests a Java JDK select it now.
3. Open src/Main.java and click the green Run triangle next to the main method.
4. Type sunny or cloudy in the Run window and press Enter.
5. Type morning, midday, afternoon, or skip and press Enter.
The console output will display the battery charge during the day and will give the result of the day. The game also saves the latest result to results.txt in the program's working directory, With a default IntelliJ run configuration this is usually the project folder.

Example runs
Weather       Laundry choice       Expected result
Cloudy        Morning              Win
Cloudy        Midday               Loss because the battery has too little energy for the lights
Sunny         Midday               Win

On a cloudy day, washing in the morning makes room in the battery for more midday solar energy. Washing at midday leaves less energy for the lights.

Java classes
File                    Purpose
Main.java               Reads the player's choices, runs the day, and saves the result.
Battery.java            Stores the charge and capacity in private field and controls how energy is added or used.
Appliance.java          Declares the abstract method getEnergyNeeded().
Fridge.java             Uses one unit of energy each turn.
WashingMachine.java     Uses two unites of energy for a load.
Lights.java             Uses two unites of energy at night.

The three appliance classes override getEnergyNeeded(). The game calls that method on each Appliance variable, and java uses the method for the actual appliance. The result is saved with FileWriter and BufferedWriter. If saving fails, the program displays an error message.
