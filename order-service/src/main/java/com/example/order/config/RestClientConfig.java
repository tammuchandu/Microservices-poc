package com.example.order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    //I made changes to my new branch, chandu_poc.
    
    @Bean
    RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
    /*change 2 */
}
