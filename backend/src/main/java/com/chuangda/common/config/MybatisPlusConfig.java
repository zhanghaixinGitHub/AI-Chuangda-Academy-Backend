package com.chuangda.common.config;

import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MybatisPlusConfig {
    @Bean
    public DefaultIdentifierGenerator defaultIdentifierGenerator() {
        return new DefaultIdentifierGenerator();
    }
}
