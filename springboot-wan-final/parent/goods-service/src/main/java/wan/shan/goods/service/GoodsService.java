package wan.shan.goods.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wan.entity.Goods;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wan.entity.Storage;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wan
 * @since 2024-12-20
 */
public interface GoodsService extends IService<Goods> {
    IPage pageCC(IPage<Goods> page, Wrapper wrapper);
}
