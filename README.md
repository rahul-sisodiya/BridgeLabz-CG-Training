# BridgeLab Java Training

## Day 1

| Question | Solution |
| --- | --- |
| [1. Progressive Income Tax](src/Day1/Questions.txt#L1) | [Java solution](src/Day1/TaxProblem.java) |
| [2. Freight Cargo Tariff](src/Day1/Questions.txt#L15) | [Java solution](src/Day1/ShipmentProblem.java) |
| [3. Calendar Date Rollover](src/Day1/Questions.txt#L29) | [Java solution](src/Day1/CalenderProblem.java) |
| [4. Clock-Hand Angle](src/Day1/Questions.txt#L42) | [Java solution](src/Day1/ClockProblem.java) |

## Day 2

| Question | Solution |
| --- | --- |
| [5. Loan Approval](src/Day2/Questions.txt#L1) | [Java solution](src/Day2/LoanApproval.java) |
| [6. Quadratic Roots](src/Day2/Questions.txt#L14) | [Java solution](src/Day2/QuadraticEqn.java) |
| [7. Hotel Room Billing](src/Day2/Questions.txt#L27) | [Java solution](src/Day2/HotelBill.java) |
| [8. Warehouse Overlap](src/Day2/Questions.txt#L40) | [Java solution](src/Day2/Warehouse.java) |

## Day 3

| Question | Solution |
| --- | --- |
| [9. Thermostat Mode](src/Day3/Questions.txt#L1) | [Java solution](src/Day3/SmartThermostatSeasonalEnergyModeSelector.java) |
| [10. Access Rights](src/Day3/Questions.txt#L19) | [Java solution](src/Day3/CombinedAccessRightsChecker.java) |
| [11. University Scores and Honors](src/Day3/Questions.txt#L37) | [Java solution](src/Day3/UniversityEndingScoreAndHonorsStandingConverterScenario.java) |
| [12. Tiered Water Billing](src/Day3/Questions.txt#L54) | [Java solution](src/Day3/WaterSupplyMeterTieredCommercialBillScenario.java) |

## Day 4

| Question | Solution |
| --- | --- |
| [13. Minimum Notes and Coins for Exact Change](src/Day4/Questions.txt#L1) | [Java solution](src/Day4/ChangeCoinAndNoteMinimumBreakdown.java) |
| [14. Train Arrival Time](src/Day4/Questions.txt#L19) | [Java solution](src/Day4/TrainArrivalTimeAdditionWithDayWrap.java) |
| [15. Parcel Delivery Priority](src/Day4/Questions.txt#L36) | [Java solution](src/Day4/ParcelDeliveryPriorityLaneScoreAssigner.java) |
| [16. Spiral Warehouse Shelf Walk](src/Day4/Questions.txt#L55) | [Java solution](src/Day4/WarehouseShelfWalk.java) |

## Run an exercise

### IntelliJ IDEA

Open the project and run the exercise's `main` method.

### Terminal

From the repository root, run these commands.

```sh
mkdir -p out/cli
javac -d out/cli src/Day*/*.java
java -cp out/cli Day1.ClockProblem
```

Replace `Day1.ClockProblem` with the package and class name of the exercise you want to run.
