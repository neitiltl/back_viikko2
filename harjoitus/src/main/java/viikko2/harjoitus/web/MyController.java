package viikko2.harjoitus.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class MyController {

    @GetMapping("/hello")

    public String sayHello(@RequestParam String name, @RequestParam String age, Model model) {
        model.addAttribute("nimi", name);
        model.addAttribute("ika", age);

        return "hello";
    }

}



/*
 * Create Spring Boot application that handle GET request to the path /hello.
 * Application handles list of students. The application prints welcome message
 * and the list of students.
 * 
 * Steps: Create a new package called domain (inside the root package) and
 * create Student class inside that package.
 * Student class contains two attributes: firstName and lastName.
 * 
 * Create a new package called web (inside the root package) and create a
 * StudentController controller class.
 * Create student objects in the controller and add students to a list. The list
 * will be then added to the model and sent to a view.
 * Finally you have to create view to show students using th:each.
 * The screenshot below shows the example project structure (your package name
 * might vary from the example)
 * 
 * 
 * Example:
 * 
 * Request: http://localhost:8080/hello
 * 
 * Prints:
 * 
 * Welcome to the Haaga-Helia!
 * Kate Cole
 * Dan Brown
 * Mike Mars
 */