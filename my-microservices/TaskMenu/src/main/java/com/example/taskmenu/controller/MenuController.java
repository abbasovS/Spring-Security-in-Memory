package com.example.taskmenu.controller;

import com.example.taskmenu.dto.MenuRequest;
import com.example.taskmenu.dto.MenuResponse;
import com.example.taskmenu.service.MenuService;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static lombok.AccessLevel.*;
import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("menu")
@FieldDefaults(level = PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class MenuController {
    MenuService menuService;


    @PutMapping({"{id}"})
    @ResponseStatus(value = CREATED)
    public MenuResponse updateMenu(@PathVariable Long id, @RequestBody MenuRequest menuRequest){
        return menuService.updateMenu(id, menuRequest);
    }


    @GetMapping("all")
    @ResponseStatus(OK)
    public List<MenuResponse> getAllMenus(){
        return menuService.getAllMenus();
    }

    @GetMapping("{id}")
    @ResponseStatus(OK)
    public MenuResponse getMenuById(@PathVariable Long id){
        return menuService.getMenuById(id);
    }

@PostMapping("save")
@ResponseStatus(CREATED)
    public MenuResponse createMenu(@RequestBody MenuRequest menuRequest){
        return menuService.createMenu(menuRequest);
    }
@DeleteMapping("{id}")
@ResponseStatus(NO_CONTENT)
    public void deleteMenu( @PathVariable Long id){
        menuService.deleteMenu(id);
    }
}
