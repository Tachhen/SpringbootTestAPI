package com.heathcliff.test;
import com.heathcliff.test.run.Location;
import com.heathcliff.test.run.Run;
import com.heathcliff.test.user.User;
import com.heathcliff.test.user.UserHttpClient;
import com.heathcliff.test.user.UserRestClient;
import com.heathcliff.test.run.JdbcClientRunRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;


@SpringBootApplication
public class RunnerzApplication {

    private static final Logger log = LoggerFactory.getLogger(RunnerzApplication.class);

	public static void main(String[] args) {
        SpringApplication.run(RunnerzApplication.class, args);
    }

    @Bean
    UserHttpClient userHttpClient(){
         RestClient restClient=RestClient.create("http://jsonplaceholder.typicode.com/");
         HttpServiceProxyFactory factory=HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
         return factory.createClient(UserHttpClient.class);
    }

    @Bean
    CommandLineRunner runner(UserHttpClient client){
        return args->{
            List<User> users=client.findAll();
            User user1=client.findById(2);
            System.out.println(user1);
        };
    }

}
