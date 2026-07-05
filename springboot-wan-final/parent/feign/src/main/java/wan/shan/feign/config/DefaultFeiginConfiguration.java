package wan.shan.feign.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import wan.shan.feign.client.fallback.MenuClientFallbackFactory;

/**
 * @author: Li JinHua
 * @date: 2026/6/25 下午4:21
 */
public class DefaultFeiginConfiguration {
    @Bean
    public Logger.Level logLevel(){
        return Logger.Level.BASIC;
    }

    @Bean
    public MenuClientFallbackFactory menuClientFallback(){
        return new MenuClientFallbackFactory();
    }
}
