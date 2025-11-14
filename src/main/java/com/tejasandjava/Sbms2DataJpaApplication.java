package com.tejasandjava;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.tejasandjava.entity.Book;
import com.tejasandjava.entity.Employee;
import com.tejasandjava.repository.BookRepository;
import com.tejasandjava.repository.EmployeeRepository;

@SpringBootApplication
public class Sbms2DataJpaApplication implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    EmployeeRepository employeeRepository;
    

    public static void main(String[] args) {
        SpringApplication.run(Sbms2DataJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.err.println("Run method called ✅");
        
        
        
        
        //********** Custom Methods ************
        
//        employeeRepository
//        .findByNameOrDep("Harsh", "IT")
//        .forEach(i -> System.out.println(i));

//        employeeRepository.findByNameAndDep("Kiara", "IT").forEach(i->System.err.println(i));
        
//       employeeRepository.findBySalaryLessThan(50000.00).forEach(i->System.err.println(i)); 
        
        
        employeeRepository.findByNameContains("s").forEach(i->System.err.println(i));
        
        
        
        
        
        
        
//        
//       Employee employee1 = new Employee();
//       employee1.setName("John Week");
//       employee1.setDep("IT");
//       employee1.setSalary(75000.0);
//       employee1.setCity("Uk");
//       employee1.setGender("Male");
//        
//       
//       Employee employee2 = new Employee();
//       employee2.setName("Mick");
//       employee2.setDep("Sels");
//       employee2.setSalary(3200.0);
//       employee2.setCity("sheet");
//       employee2.setGender("Male");
//        
//       Employee employee3 = new Employee();
//       employee3.setName("Sophia");
//       employee3.setDep("HR");
//       employee3.setSalary(55000.0);
//       employee3.setCity("London");
//       employee3.setGender("Female");
//
//       Employee employee4 = new Employee();
//       employee4.setName("Emma");
//       employee4.setDep("Finance");
//       employee4.setSalary(60000.0);
//       employee4.setCity("New York");
//       employee4.setGender("Female");
//
//       Employee employee5 = new Employee();
//       employee5.setName("Olivia");
//       employee5.setDep("Marketing");
//       employee5.setSalary(58000.0);
//       employee5.setCity("Toronto");
//       employee5.setGender("Female");
//
//       Employee employee6 = new Employee();
//       employee6.setName("Robert");
//       employee6.setDep("Operations");
//       employee6.setSalary(72000.0);
//       employee6.setCity("Berlin");
//       employee6.setGender("Male");
//       
//       Employee employee7 = new Employee();
//       employee7.setName("Ava");
//       employee7.setDep("Design");
//       employee7.setSalary(64000.0);
//       employee7.setCity("Paris");
//       employee7.setGender("Female");
//
//       Employee employee8 = new Employee();
//       employee8.setName("Ethan");
//       employee8.setDep("Support");
//       employee8.setSalary(45000.0);
//       employee8.setCity("Sydney");
//       employee8.setGender("Male");
//
//
//        
//        employeeRepository.saveAll(Arrays.asList(employee1,employee2,employee3,employee4,employee5,employee6,employee7,employee8));
//        System.out.println("Employees Saved Succ !");
//        
        
        
        
        //************ How to Sort Employee
        
        //Ascending 
        
//        Sort sort= Sort.by("salary").ascending();
//        employeeRepository.findAll(sort).forEach(i->System.err.println(i));     
        
        //Descending
        
//        Sort sort= Sort.by("name").descending();
//        employeeRepository.findAll(sort).forEach(i->System.err.println(i));
//        
        
     
        //************ How to Filtering data
        
//        Employee emp = new Employee();
//        emp.setDep("IT");
//        emp.setGender("Female");
//        
//        Example<Employee> of = Example.of(emp);
//        employeeRepository.findAll(of).forEach(i->System.err.println(i));
        
        
        
        
        //******* Pagination 
        //Dividing your app data into some pages is called pagination
        //it improve performance 
        //manage server load and user interaction
        
        
//        int pageNo = 1;     // it comes from user
//       PageRequest of = PageRequest.of(pageNo-1, 2);    // 2 is for how many employee in 1 page
//       Page<Employee> page = employeeRepository.findAll(of);
//       List<Employee> employees = page.getContent();
//       employees.forEach(i->System.err.println(i));
       
        
        
        
        
        
        
        
        
        
        
        
        
        
     

        //********  it check book exit or not
        
//        long count = bookRepository.count();
//        System.out.println("total books = "+count);
//        
        
        
        // ****** This is for get books in table ****
        
//        Optional<Book> byId = bookRepository.findById(4);
//        
//        if(byId.isPresent()) {
//        	Book book = byId.get();
//        	System.err.println(book);
//        }else {
//        	System.err.println("Book not found");
//        }
        
        
//        BookRepository.findAllById(Arrays.asList(1)).forEach(null);
        
        
        //********  it check book exit or not
        
//        boolean existsById = bookRepository.existsById(20);
//        System.out.println("Existe By Id 2 : "+existsById);
        
        
        //********  it check book exit or not and delete
        
//           if(bookRepository.existsById(4)) {
//        	   bookRepository.deleteById(4);
//        	   System.out.println("Book Deleted");
//           }else {
//        	   System.out.println("Book not found");
//           }
        
        //********  delete all book
        
//        bookRepository.deleteAll();
        
        // ****** This is for insert values in table ****
        
//        Book book = new Book();
//        book.setBookName("Harry Potter");
//        book.setBookAuthor("wonderland");
//        book.setBookPrice(5500.0);
//        book.setBookQuantity(10);
//        
//        Book book2 = new Book();
//        book2.setBookName("Harry Potter 2");
//        book2.setBookAuthor("Desney Land");
//        book2.setBookPrice(4690.0);
//        book2.setBookQuantity(10);
//
//        bookRepository.save(book);
//        System.out.println("Book saved successfully!");
    }
}
