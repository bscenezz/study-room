package cn.gdsdxy.studyRoom.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration //这是配置类，当项目启动后就自动执行
@Profile("prod")
public class MyProdConfig implements WebMvcConfigurer {
    @Bean  //定义上传文件的路径，把路径注册为Spring容器管理的bean,这个bean的名称为dirPath
    public String dirPath(){
        String dirPath=System.getProperty("user.dir")+"static/images/";//获取当前项目的根目录，后面不包含\
        return dirPath;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/META-INF/resources/", "file:static/");
    }
}
