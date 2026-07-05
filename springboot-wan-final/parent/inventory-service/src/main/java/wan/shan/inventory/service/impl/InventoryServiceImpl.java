package wan.shan.inventory.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wan.entity.Inventory;
import org.springframework.stereotype.Service;
import wan.shan.inventory.mapper.InventoryMapper;
import wan.shan.inventory.service.InventoryService;

import javax.annotation.Resource;

/**
 * <p>
 * 出入库记录 服务实现类
 * </p>
 *
 * @author wan
 * @since 2026-06-26
 */
@Service
public class InventoryServiceImpl extends ServiceImpl<InventoryMapper, Inventory> implements InventoryService {

    @Resource
    private InventoryMapper inventoryMapper;
    @Override
    public IPage pageCC(IPage<Inventory> page, Wrapper wrapper) {
        return inventoryMapper.pageCC(page,wrapper);
    }
}