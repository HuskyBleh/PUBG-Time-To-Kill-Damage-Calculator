import java.util.Scanner;
import java.util.stream.IntStream;

import java.util.Locale;
import java.util.ResourceBundle;

public class Main
{
    // global scanner
    private static final Scanner INPUT = new Scanner(System.in);

    // base armor multipliers
    private static final double LV2_MULTIPLIER = 0.6; // 40% damage reduction
    private static final double LV3_MULTIPLIER = 0.45; // 55% damage reduction

    // number of simulations --> higher = better accuracy, with diminishing returns
    private static final int TARGET_COUNT = 1_000_000;

    private static ResourceBundle messages;

    /**
     * Provides the user basic information and calls other methods to start calculations.
     *
     * @param args terminal text inputs from the user.
     */
    public static void main(String[] args)
    {
        // Language selection
        System.out.println("Please select a language (请选择语言):");
        System.out.println("1. English\n" +
                           "2. 简体中文");

        while (!INPUT.hasNextInt())
        {
            System.out.println("\nPlease select a language (请选择语言):");
            System.out.println("1. English\n" +
                               "2. 简体中文");
            INPUT.next();
        }
        int choice = INPUT.nextInt();

        Locale locale;
        if (choice == 1)
        {
            locale = Locale.ENGLISH;
        } else if (choice == 2)
        {
            locale = Locale.SIMPLIFIED_CHINESE;
        } else locale = Locale.ENGLISH;

        messages = ResourceBundle.getBundle("messages", locale);

        // Information for new users
        System.out.println();
        System.out.println(messages.getString("greetings"));
        System.out.println(messages.getString("new_user_information"));

        boolean repeat = true;
        while (repeat)
        {
            // Set up damage multipliers
            Weapon gun = askInput();

            // Set up calculations
            double avgTTK =
            (
                calculate(gun, 100, LV2_MULTIPLIER, LV2_MULTIPLIER, TARGET_COUNT) + // lv2Helmet_lv2Vest_100
                calculate(gun, 100, LV2_MULTIPLIER, LV3_MULTIPLIER, TARGET_COUNT) + // lv2Helmet_lv3Vest_100
                calculate(gun, 100, LV3_MULTIPLIER, LV2_MULTIPLIER, TARGET_COUNT) + // lv3Helmet_lv2Vest_100
                calculate(gun, 100, LV3_MULTIPLIER, LV3_MULTIPLIER, TARGET_COUNT) + // lv3Helmet_lv3Vest_100
                calculate(gun, 75, LV2_MULTIPLIER, LV2_MULTIPLIER, TARGET_COUNT) + // lv2Helmet_lv2Vest_75
                calculate(gun, 75, LV2_MULTIPLIER, LV3_MULTIPLIER, TARGET_COUNT) + // lv2Helmet_lv3Vest_75
                calculate(gun, 75, LV3_MULTIPLIER, LV2_MULTIPLIER, TARGET_COUNT) + // lv3Helmet_lv2Vest_75
                calculate(gun, 75, LV3_MULTIPLIER, LV3_MULTIPLIER, TARGET_COUNT) // lv3Helmet_lv3Vest_75
            ) / 8; // there are 8 variations

            System.out.print(messages.getString("average_ttk"));
            System.out.printf("%.3f\n", avgTTK); // only leave 3 decimals places

            // Damage Score is an arbitrary value used to more clearly compare weapon damage in a chart
            // Charts of TTK and Damage Score would have the exact same rankings
            System.out.print(messages.getString("damage_score"));
            System.out.printf("%d\n", Math.round(1/avgTTK*100));

            System.out.println(messages.getString("continue_or_exit"));
            repeat = !INPUT.nextLine().equalsIgnoreCase("Exit");
        }
        INPUT.close();
    }

    /**
     * Asks the user for weapon base stats through the console.
     *
     * @return A new Weapon object with Damage, Fire-rate, and Type from the user.
     */
    public static Weapon askInput()
    {
        System.out.println(); // skip a line
        System.out.println(messages.getString("enter_values"));

        System.out.print(messages.getString("base_damage"));
        int damage = 1;
        while (true)
        {
            if (INPUT.hasNextInt())
            {
                damage = INPUT.nextInt();
                if (damage > 0)
                {
                    break; // exit the while loop after a valid damage has been recorded
                }
            } else INPUT.next();
            System.out.println(messages.getString("enter_valid_number"));
        }
        INPUT.nextLine(); // consume the new line

        System.out.print(messages.getString("time_between_shots"));

        double timeBetweenShots = 1.0;
        while (true)
        {
            if (INPUT.hasNextDouble())
            {
                timeBetweenShots = INPUT.nextDouble();
                if (timeBetweenShots > 0)
                {
                    break;
                }
            } else INPUT.next();
            System.out.println(messages.getString("enter_valid_number"));
        }
        INPUT.nextLine();

        WeaponType weaponType;
        while (true)
        {
            System.out.print(messages.getString("weapon_type"));
            String input = INPUT.nextLine().toUpperCase();
            try
            {
                weaponType = WeaponType.valueOf(input);
                break;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println(messages.getString("invalid_weapon_type"));
            }
        }

        return new Weapon(damage, timeBetweenShots, weaponType);
    }

    /**
     * Calculate the average time to kill of a weapon in one specific armor and health configuration.
     * This method is multithreaded.
     *
     * @param gun The weapon created by the user with all of its stats.
     * @param health The amount of health the simulated dummy has.
     * @param helmet Helmet damage multiplier.
     * @param vest Vest damage multiplier.
     * @param targets Number of simulations.
     * @return An average time to kill.
     */
    public static double calculate(Weapon gun, double health, double helmet, double vest, int targets)
    {
        double totalTTK = IntStream.range(0, targets).parallel().mapToDouble(_ ->
        {
            int shots = 0;
            double remainingHealth = health;

            while (remainingHealth > 0)
            {
                remainingHealth -= gun.shoot(helmet, vest);
                shots++;
            }
            return (gun.getTimeBetweenShots() * (shots - 1)); // add a time to kill
        }).sum(); // .sum() means add the return value to the variable

        return (totalTTK / targets);
    }
}