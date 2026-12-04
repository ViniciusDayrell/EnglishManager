package com.vinicius.englishmanager.config;

import com.vinicius.englishmanager.model.entities.*;
import com.vinicius.englishmanager.model.enums.ContractStatus;
import com.vinicius.englishmanager.repositories.*;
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
    @Autowired
    private ClassGroupBookRepository classGroupBookRepository;
    @Autowired
    private ContractRepository contractRepository;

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

        Contract c1 = new Contract(null, LocalDate.parse("2026-12-04"), ContractStatus.ACTIVE ,s1, cg1);
        Contract c2 = new Contract(null, LocalDate.parse("2026-12-05"), ContractStatus.ACTIVE,s2, cg1);

        Contract c3 = new Contract(null, LocalDate.parse("2026-12-04"), ContractStatus.DROPPED,s1, cg2);

        ClassGroupBook cgb1 = new ClassGroupBook(null, LocalDate.parse("2026-12-04"), LocalDate.parse("2027-03-31"), cg1, b1);
        ClassGroupBook cgb2 = new ClassGroupBook(null, LocalDate.parse("2027-01-01"), LocalDate.parse("2027-06-01"), cg2, b2);

        teacherRepository.saveAll(Arrays.asList(t1, t2));
        studentRepository.saveAll(Arrays.asList(s1, s2));
        bookRepository.saveAll(Arrays.asList(b1, b2));
        classGroupRepository.saveAll(Arrays.asList(cg1, cg2));
        contractRepository.saveAll(Arrays.asList(c1, c2, c3));
        classGroupBookRepository.saveAll(Arrays.asList(cgb1, cgb2));


    }
}
