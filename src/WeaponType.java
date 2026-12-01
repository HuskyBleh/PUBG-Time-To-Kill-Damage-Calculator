/**
 * Stores a list of weapon types.
 */
public enum WeaponType
{
    // List of weapon types
    AR (2.35, 1.00, 0.90),
    DMR(2.35, 1.05, 0.95),
    SMG(2.10, 1.05, 1.30),
    LMG(2.30, 1.05, 0.90),
    P  (2.10, 1.00, 1.05);

    // Weapon class damage multipliers
    final private double headMultiplier;
    final private double bodyMultiplier;
    final private double limbMultiplier;

    /**
     * Constructor that creates a new weapon type.
     *
     * @param headMultiplier damage multiplier for headshots, including the neck.
     * @param bodyMultiplier damage multiplier for the torso, including the shoulder.
     * @param limbMultiplier damage multiplier for limbs, including hands and feet.
     */
    WeaponType (double headMultiplier, double bodyMultiplier, double limbMultiplier)
    {
        this.headMultiplier = headMultiplier;
        this.bodyMultiplier = bodyMultiplier;
        this.limbMultiplier = limbMultiplier;
    }

    public double getHeadMultiplier() { return headMultiplier; }

    public double getBodyMultiplier() { return bodyMultiplier; }

    public double getLimbMultiplier() { return limbMultiplier; }
}
