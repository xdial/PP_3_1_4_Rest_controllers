package academy.kata.PP_3_1_4_Rest.configs;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/user").setViewName("bsuser");
        registry.addViewController("/admin").setViewName("bsadmin");
        registry.addViewController("/").setViewName("startPage");
        registry.addViewController("/registration").setViewName("registration");
    }
}
