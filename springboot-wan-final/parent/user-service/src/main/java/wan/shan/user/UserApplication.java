package wan.shan.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import wan.shan.feign.config.DefaultFeiginConfiguration;

/**
 * @author: Li JinHua
 * @date: 2026/6/25 下午5:08
 */
@SpringBootApplication
@EnableFeignClients(value = "wan.shan.feign.client",defaultConfiguration = DefaultFeiginConfiguration.class)
public class UserApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
    }
}
