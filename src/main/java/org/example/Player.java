package org.example;


    class Player extends Entity {
        private int score;

        public Player(String name, int score) {
            super(name);           // call Entity(String) constructor
            this.score = score;
        }

        @Override
        public String describe() {
            return "Player " + name() + " (score=" + score + ")";
        }
    }