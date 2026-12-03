package tests;

abstract class Product {
    private int id;
    protected String name;
    public static final double TAX = 0.15;
    private double price = 100.5;
    private int quantity, discount;
    private boolean available = true;
}

class SpecialProduct extends Product {
}