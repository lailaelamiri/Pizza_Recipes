package com.example.pizzarecipes.dao;

import java.util.List;

public interface KitchenVault<T> {
    T addToVault(T entry);
    T modifyInVault(T entry);
    boolean wipeFromVault(long id);
    T pullFromVault(long id);
    List<T> dumpVault();
}