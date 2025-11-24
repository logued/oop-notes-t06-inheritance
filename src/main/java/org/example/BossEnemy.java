package org.example;

class BossEnemy extends Enemy {
    private int level;

    public BossEnemy(String name, int level) {
        super(name);                  // calls Enemy(String) → Entity(String)
        this.level = level;
    }

    @Override
    public String describe() {
        String base = super.describe();   // Enemy.describe()
        return base + " [Boss Level " + level + "]";
    }
}