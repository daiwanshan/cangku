package wan.shan.feign.client.fallback;


import com.wan.entity.Menu;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import wan.shan.feign.client.MenuClient;

import java.util.Collections;
import java.util.List;

/**
 * @author: Li JinHua
 * @date: 2026/6/25 下午4:16
 */
@Slf4j
public class MenuClientFallbackFactory implements FallbackFactory {

    @Override
    public MenuClient create(Throwable cause) {
        return new MenuClient() {
            @Override
            public List listMenu(@RequestParam String roleId) {
                log.error("MenuClientFallbackFactory:{}", cause.getMessage());
                return Collections.emptyList();
            }
        };
    }
}
