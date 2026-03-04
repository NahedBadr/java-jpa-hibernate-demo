package com.alibouali.jpa;

import com.alibouali.jpa.models.Author;
import com.alibouali.jpa.repositories.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }



    @Bean
    CommandLineRunner  commandLineRunner (AuthorRepository authorRepository) {


        return args -> {
            var author = Author.builder()
                    .firstName("nahed")
                    .lastName("badr")
                    .age(35)
                    .email("nahed@email.com").build();

            authorRepository.save(author);

        };
    }
}
