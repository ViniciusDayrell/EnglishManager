package com.vinicius.englishmanager.config;

import com.vinicius.englishmanager.model.entities.Teacher;
import com.vinicius.englishmanager.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private TeacherRepository teacherRepository;


    @Override
    public void run(String... args) throws Exception {
        Teacher t1 = new Teacher(null, "Pedro Paulo", "pedro@gmail.com", "988888888", "123456");
        Teacher t2 = new Teacher(null, "Paulo Junior", "paulo@gmail.com", "977777777", "123456");

        teacherRepository.saveAll(Arrays.asList(t1, t2));
    }
}
