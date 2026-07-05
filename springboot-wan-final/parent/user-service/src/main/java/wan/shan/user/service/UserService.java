package wan.shan.user.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wan.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wan
 * @since 2024-12-16
 */
public interface UserService extends IService<User> {

    IPage<User> pageC(IPage<User> page);

    IPage pageCC(IPage<User> page, Wrapper wrapper);
}
