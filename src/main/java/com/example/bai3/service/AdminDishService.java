package com.example.bai3.service;

import com.example.bai3.model.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {

    private static List<Dish> dishes = new ArrayList<>();

    static {
        dishes.add(new Dish(1, "Súp Vi Cá", 150000.0, true));
        dishes.add(new Dish(2, "Cua Hoàng Đế Hấp", 1250000.0, false));
        dishes.add(new Dish(3, "Bò Wagyu Nướng Đá", 850000.0, true));
    }

    public List<Dish> getAllDishes() {
        return dishes;
    }

    public Dish getDishById(int id) {
        return dishes.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}