package com.example.bai3.controller;

import com.example.bai3.service.AdminDishService;
import com.example.bai3.model.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    @Autowired
    private AdminDishService dishService;

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "bai3/dish-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = dishService.getDishById(id);

        // BẪY DỮ LIỆU
        if (dish == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi: Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }

        // BINDING
        model.addAttribute("dish", dish);
        return "bai3/edit-dish";
    }


}