package org.example;

abstract class GameEntity {
    protected String name;

    public GameEntity(String name) {
        this.name = name;
    }

    public abstract void update(double dt);
    public abstract void render();
}

