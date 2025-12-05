package com.bobbyakyong.spring_mvc_crud_mysql;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringMvcCrudMysqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMvcCrudMysqlApplication.class, args);
	}

    /**
     * Remove this bean, you will get error
     * Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
     * 2025-12-05T16:15:33.206+07:00 ERROR 4752 --- [Spring MVC CRUD MYSQL] [  restartedMain] o.s.b.d.LoggingFailureAnalysisReporter   :
     *
     * ***************************
     * APPLICATION FAILED TO START
     * ***************************
     *
     * Description:
     * Parameter 1 of constructor in com.bobbyakyong.spring_mvc_crud_mysql.rest.EmployeeController required a bean of type 'com.fasterxml.jackson.databind.ObjectMapper' that could not be found.
     * Action:
     * Consider defining a bean of type 'com.fasterxml.jackson.databind.ObjectMapper' in your configuration.
     * Process finished with exit code 0
     * */
//    @Bean
//    public ObjectMapper objectMapper() {
//        return new ObjectMapper();
//    }

}
