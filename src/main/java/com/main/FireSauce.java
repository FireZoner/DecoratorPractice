/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main;

/**
 *
 * @author zubbo
 */
public class FireSauce extends DishDecorator {
    public FireSauce(Dish dish) {
        super(dish);
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + Огненный соус";
    }
    
    @Override
    public int getPrice() {
        return super.getPrice() + 10;
    }
}

