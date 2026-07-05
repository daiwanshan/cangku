package wan.shan.inventory.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.wan.entity.Inventory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 出入库记录 Mapper 接口
 * </p>
 *
 * @author wan
 * @since 2026-06-26
 */
@Mapper
public interface InventoryMapper extends BaseMapper<Inventory> {
    IPage pageCC(IPage<Inventory> page, @Param(Constants.WRAPPER) Wrapper wrapper);
}