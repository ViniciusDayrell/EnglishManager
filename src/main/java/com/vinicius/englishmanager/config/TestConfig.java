package com.vinicius.englishmanager.config;

import com.vinicius.englishmanager.model.entities.Book;
import com.vinicius.englishmanager.model.entities.ClassGroup;
import com.vinicius.englishmanager.model.entities.Student;
import com.vinicius.englishmanager.model.entities.Teacher;
import com.vinicius.englishmanager.repositories.BookRepository;
import com.vinicius.englishmanager.repositories.ClassGroupRepository;
import com.vinicius.englishmanager.repositories.StudentRepository;
import com.vinicius.englishmanager.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ClassGroupRepository classGroupRepository;

    @Override
    public void run(String... args) throws Exception {
        Teacher t1 = new Teacher(null, "Pedro Paulo", "pedro@gmail.com", "988888888", "123456");
        Teacher t2 = new Teacher(null, "Paulo Junior", "paulo@gmail.com", "977777777", "123456");

        Student s1 = new Student(null, "Luiz Gustavo", "luiz@gmail.com", "966666666", LocalDate.parse("2010-05-23"), true);
        Student s2 = new Student(null, "Gustavo Lima", "gustavo@gmail.com", "955555555", LocalDate.parse("2011-06-20"), true);

        Book b1 = new Book(null, 1, "InstaEnglish", "2º");
        Book b2 = new Book(null, 2, "InstaEnglish", "1º");

        ClassGroup cg1 = new ClassGroup(null, "Iniciante 1", "Segunda e quarta-feira, das 08:00 às 09:00", LocalDate.parse("2026-12-02"), null, t1);
        ClassGroup cg2 = new ClassGroup(null, "Intemediário 1", "Terça e quinta-feira, das 08:00 às 09:00", LocalDate.parse("2027-01-01"), null, t2);

        teacherRepository.saveAll(Arrays.asList(t1, t2));
        studentRepository.saveAll(Arrays.asList(s1, s2));
        bookRepository.saveAll(Arrays.asList(b1, b2));
        classGroupRepository.saveAll(Arrays.asList(cg1, cg2));

        cg1.getBooks().add(b1);
        cg2.getBooks().add(b2);

        classGroupRepository.saveAll(Arrays.asList(cg1, cg2));
    }
}
