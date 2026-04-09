package com.example.pizzarecipes.classes;

public class Produit {

    private static long sequenceCounter = 1;

    private long id;
    private String name;
    private double price;
    private int imageRes;
    private String prepTime;
    private String ingredients;
    private String description;
    private String steps;

    public Produit() {
        this.id = sequenceCounter++;
    }

    public Produit(String name, double price, int imageRes, String prepTime,
                   String ingredients, String description, String steps) {
        this.id          = sequenceCounter++;
        this.name        = name;
        this.price       = price;
        this.imageRes    = imageRes;
        this.prepTime    = prepTime;
        this.ingredients = ingredients;
        this.description = description;
        this.steps       = steps;
    }

    public long getId()            { return id; }
    public String getName()        { return name; }
    public double getPrice()       { return price; }
    public int getImageRes()       { return imageRes; }
    public String getPrepTime()    { return prepTime; }
    public String getIngredients() { return ingredients; }
    public String getDescription() { return description; }
    public String getSteps()       { return steps; }

    public void setName(String name)          { this.name = name; }
    public void setPrice(double price)        { this.price = price; }
    public void setImageRes(int imageRes)     { this.imageRes = imageRes; }
    public void setPrepTime(String prepTime)  { this.prepTime = prepTime; }
    public void setIngredients(String ing)    { this.ingredients = ing; }
    public void setDescription(String desc)   { this.description = desc; }
    public void setSteps(String steps)        { this.steps = steps; }

    @Override
    public String toString() {
        return name + " — " + price + " €";
    }
}