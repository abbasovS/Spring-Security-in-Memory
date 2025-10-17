package com.example.taskmenu.service;

import com.example.taskmenu.dto.MenuRequest;
import com.example.taskmenu.dto.MenuResponse;

import java.util.List;

public interface MenuService {
    MenuResponse createMenu(MenuRequest menuRequest);

    MenuResponse getMenuById(Long id);

    List<MenuResponse> getAllMenus();


    MenuResponse updateMenu(Long id, MenuRequest menuRequest);

    void deleteMenu(Long id);
}
