package wan.shan.feign.client;

import com.wan.entity.Menu;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import wan.shan.feign.client.fallback.MenuClientFallbackFactory;

import java.util.List;

/**
 * @author: Li JinHua
 * @date: 2026/6/25 下午4:07
 */
@FeignClient(name = "menu-service", fallbackFactory = MenuClientFallbackFactory.class)
public interface MenuClient {
    @GetMapping("/menu/listMenu")
    public List listMenu(@RequestParam String roleId);
}
