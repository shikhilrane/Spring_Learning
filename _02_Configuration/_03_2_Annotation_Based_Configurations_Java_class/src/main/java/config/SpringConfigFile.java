package config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan("beans")
//@ComponentScan({"beans"})
@ComponentScan(basePackages = {"beans"})    // use to instruct the spring framework to perform component scanning and then register them as spring beans

public class SpringConfigFile {}

// By using @ComponentScan, We said Spring to scan the given package for the values