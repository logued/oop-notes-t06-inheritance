package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Topic 6 - Inheritance notes");

        Entity e = new Entity("Object");
        Player p = new Player("Zara", 100);
// method overriding. describe() method in Player overrides the describe() method implemented in Entity.
        System.out.println(e.describe());   // Entity: Object
        System.out.println(p.describe());   // Player Zara (score=100)

        java.util.ArrayList<Entity> entities = new java.util.ArrayList<>();
        entities.add(new Player("Zara", 100));
        entities.add(new Enemy("Goblin"));
        entities.add(new BossEnemy("Dragon", 5));
// polymorphism
        for (Entity entity : entities) {
            System.out.println(entity.describe());
        }

        // Abstract class
        // - allows us to impose the implementation of methods on the subclasses
        // Weapon weapon new Weapon("Axe");   // can not be instantiated

        Sword s = new Sword("Golden");
        System.out.println(s.describe());
        Weapon w = new Sword("Silver");

        // methods are called on the type of the object, i.e. Sword
        // and not the type of the reference.
        // - so describe in Sword is called (which is inherited)
        // - and damage() as defined in Sword is called
        System.out.println(w.describe());
        System.out.println("Damage = " + w.damage());


        // use Abstract GameEntity type as reference type for all
        // game entities to allow polymorphic treatmnet of objects
        java.util.ArrayList<GameEntity> gameEntities = new java.util.ArrayList<>();
        gameEntities.add(new PlayerEntity("Hero"));
        gameEntities.add(new EnemyEntity("Slime"));

        for (GameEntity ge : gameEntities) {
            ge.update(0.016);
            ge.render();
        }
    }
}