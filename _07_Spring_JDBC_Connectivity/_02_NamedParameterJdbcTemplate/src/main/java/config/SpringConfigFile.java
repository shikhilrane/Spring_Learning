package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfigFile {
    @Bean
    public DriverManagerDataSource myDataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/Spring_JDBC_DB");
        dataSource.setUsername("root");
        dataSource.setPassword("Shikhil@4");
        return dataSource;
    }

    @Bean
    public NamedParameterJdbcTemplate npJdbcTemplate(){
        NamedParameterJdbcTemplate npjt = new NamedParameterJdbcTemplate(myDataSource());
        return npjt;
    }
}