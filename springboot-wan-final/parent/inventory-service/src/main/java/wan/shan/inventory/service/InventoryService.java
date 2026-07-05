package wan.shan.inventory.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wan.entity.Inventory;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 出入库记录 服务类
 * </p>
 *
 * @author wan
 * @since 2026-06-26
 */
public interface InventoryService extends IService<Inventory> {
    IPage pageCC(IPage<Inventory> page, Wrapper wrapper);
}