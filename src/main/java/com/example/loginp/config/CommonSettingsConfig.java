package com.example.loginp.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration("commonSettingsConfig")
@PropertySources({
        @PropertySource("classpath:config/default.html.settings.xml"),
        @PropertySource("classpath:config/default.url.settings.xml")
})
@ComponentScan("com.example")
public class CommonSettingsConfig {
}
