package com.example.polymorphism;

// Parent class
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Child class
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class App {
    public static void main(String[] args) {
        Animal a1 = new Dog();  // Polymorphism
        Animal a2 = new Cat();  // Polymorphism

        a1.sound();
        a2.sound();
    }
}
