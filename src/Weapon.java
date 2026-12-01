import java.util.concurrent.ThreadLocalRandom;

/**
 * A class that represents a specific Weapon, storing its base stats as private variables.
 */
public class Weapon
{
    // Weapon base stats
    final private int damage;
    final private double timeBetweenShots;
    final private WeaponType weaponType;

    /**
     * Constructor for a new weapon object.
     *
     * @param damage Single shot base damage.
     * @param timeBetweenShots Time between shots, in seconds.
     * @param weaponType Weapon type, which influences damage multipliers.
     */
    public Weapon (int damage, double timeBetweenShots, WeaponType weaponType)
    {
        if (damage <= 0)
            throw new IllegalArgumentException("Base damage must be positive.");

        if (!Double.isFinite(timeBetweenShots) || timeBetweenShots <= 0)
            throw new IllegalArgumentException("Time between shots must be positive and finite.");

        if (weaponType == null)
            throw new IllegalArgumentException("Weapon type cannot be null.");

        this.damage = damage;
        this.timeBetweenShots = timeBetweenShots;
        this.weaponType = weaponType;
    }

    /**
     * Randomly calculates the damage from a single shot based on a percentage chart.
     *
     * @param helmetMultiplier Helmet damage multiplier based on level.
     * @param vestMultiplier Vest damage multiplier based on level.
     * @return The amount of HP dealt by one randomized shot.
     */
    public double shoot (double helmetMultiplier, double vestMultiplier)
    {
        // Percentages are selected as an estimation using limited in-game data I could gather.
        // This may not be 100% accurate for all player skill levels, but it's my best guess.

        double num = ThreadLocalRandom.current().nextDouble() * 100;
        if (num < 12.5) // headshot 12.5% chance
            return damage * weaponType.getHeadMultiplier() * helmetMultiplier;
        else if (num < 15.0) // neck 2.5% chance
            return damage * weaponType.getHeadMultiplier() * helmetMultiplier * 0.75; // neck deals 75% damage
        else if (num < 40.0) // body/shoulder deal same damage, combined 25% chance
            return damage * weaponType.getBodyMultiplier() * vestMultiplier;
        else if (num < 52.5) // upper chest 12.5% chance
            return damage * weaponType.getBodyMultiplier() * vestMultiplier * 1.10; // upper chest deals 110% damage
        else if (num < 65) // stomach 12.5% chance
            return damage * weaponType.getBodyMultiplier() * vestMultiplier * 0.95; // stomach deals 95% damage
        else if (num < 85) // bicep or thigh 20% chance
            return damage * weaponType.getLimbMultiplier() * 0.60;
        else if (num < 95) // forearm or leg 10% chance
            return damage * weaponType.getLimbMultiplier() * 0.45;
        else if (num < 100) // hands or feet 5% chance
            return damage * weaponType.getLimbMultiplier() * 0.30;
        throw new IllegalStateException("Error: Random value out of range...");
    }

    public int getDamage() { return this.damage; }

    public double getTimeBetweenShots() { return timeBetweenShots; }

    public WeaponType getWeaponType()  { return weaponType; }

    public double getHeadMultiplier() { return weaponType.getHeadMultiplier(); }

    public double getBodyMultiplier() { return weaponType.getBodyMultiplier(); }

    public double getLimbMultiplier() { return weaponType.getLimbMultiplier(); }
}
