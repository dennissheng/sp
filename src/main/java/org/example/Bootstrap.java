package org.example;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.Banner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.ApplicationPidFileWriter;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;


@Slf4j
@SpringBootApplication
public class Bootstrap implements ApplicationListener<ApplicationReadyEvent> {
    public static void main(String[] args) {
        new SpringApplicationBuilder(Bootstrap.class)
                .listeners(new ApplicationPidFileWriter())
                .bannerMode(Banner.Mode.OFF)
                .run(args);
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        log.info("Application is ready to provide service!");
    }
}
