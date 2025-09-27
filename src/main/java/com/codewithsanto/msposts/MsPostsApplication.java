package com.codewithsanto.msposts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.codewithsanto.msposts.posts.infrastructure.outbound.external")
public class MsPostsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsPostsApplication.class, args);
    }

}
