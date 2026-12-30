package zeq3x;

public enum Module {
    ARMOR("Armor HUD", false), KEYS("Keystrokes", false), POTIONS("Potions", false),
    INVENTORY("Inventory HUD", false), TARGET("Target HUD", false), LOW_HP("Low HP", false),
    FULL_BRIGHT("Full Bright", true);

    public final String title;
    public final boolean visual;
    public boolean on;

    Module(String title, boolean visual) { this.title = title; this.visual = visual; }
}
