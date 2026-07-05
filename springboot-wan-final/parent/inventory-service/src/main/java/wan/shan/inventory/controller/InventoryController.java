package wan.shan.inventory.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wan.common.QueryPageParam;
import com.wan.common.Result;
import com.wan.entity.Goods;
import com.wan.entity.Inventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import wan.shan.inventory.service.InventoryService;

import java.util.HashMap;

/**
 * <p>
 * 出入库记录 前端控制器
 * </p>
 *
 * @author wan
 * @since 2026-06-26
 */
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/save")
    public Result save(@RequestBody Inventory inventory) {
        return inventoryService.save(inventory)?Result.success():Result.fail();
    }

    @PostMapping("/update")
    public Result update(@RequestBody Inventory inventory) {
        return inventoryService.updateById(inventory)?Result.success():Result.fail();
    }

    @PostMapping("/del")
    public Result del(@RequestParam String id) {
        return inventoryService.removeById(id)?Result.success():Result.fail();
    }

    @PostMapping("/listPage")
    public Result listPage(@RequestBody QueryPageParam query) {
        HashMap param = query.getParam();
        String goodsName = (String) param.get("goodsName");
        Integer type = (Integer) param.get("type");
        Integer storageId = (Integer) param.get("storageId");

        Page<Inventory> page = new Page();
        page.setCurrent(query.getPageNum());
        page.setSize(query.getPageSize());

        LambdaQueryWrapper<Inventory> lambdaQueryWrapper = new LambdaQueryWrapper();
        if (type != null && type > 0) {
            lambdaQueryWrapper.eq(Inventory::getType, type);
        }
        if (storageId != null && storageId > 0) {
            lambdaQueryWrapper.eq(Inventory::getStorageId, storageId);
        }

        IPage result = inventoryService.pageCC(page, lambdaQueryWrapper);
        return Result.success(result.getRecords(), result.getTotal());
    }

    @GetMapping("/list")
    public Result list() {
        return Result.success(inventoryService.list());
    }
}