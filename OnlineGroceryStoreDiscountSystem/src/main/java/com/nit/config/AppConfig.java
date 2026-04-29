package com.nit.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan("com.nit")
@PropertySource("com/nit/commons/info.properties")
public class AppConfig {
	
}
