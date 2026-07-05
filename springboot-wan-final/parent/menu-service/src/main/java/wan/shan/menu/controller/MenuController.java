package wan.shan.menu.controller;


import com.wan.common.Result;
import com.wan.entity.Menu;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import wan.shan.menu.service.MenuService;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author wan
 * @since 2024-12-20
 */
@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;
    @GetMapping("/list")
    public Result list(@RequestParam String roleId) {
        List list = menuService.lambdaQuery().like(Menu::getMenuright, roleId).list();
        return Result.success(list);
    }

    @GetMapping("/listMenu")
    public List listMenu(@RequestParam String roleId) {
        return menuService.lambdaQuery().like(Menu::getMenuright, roleId).list();
    }
}
