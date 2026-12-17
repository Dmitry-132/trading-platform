package ru.skypro.homework.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import ru.skypro.homework.service.UsersService;

import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/images/**") //Все запросы, начинающиеся с /images/, обрабатываются этим хэндлером
                .addResourceLocations(Paths.get(uploadDir).toAbsolutePath().toUri().toString())// указывает путь для поиска нужных файлов
//                .setCacheControl(CacheControl.maxAge(1, TimeUnit.DAYS)  // говорит браузер кэшировать, ибо фоточки трафик жрут. исключение выставил в /users/me
//                        .cachePublic())
                        ; // разрешение на кэш прокси-серверам
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) { //глобальная настройки CORS, которую не нперехватывает
        registry.addMapping("/images/**").allowedOrigins("http://localhost:3000");
    }
}