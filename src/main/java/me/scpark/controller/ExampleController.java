package me.scpark.controller;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ExampleController {
    @GetMapping("/thymeleaf/example")
    public String thymeleaf(Model model){
        Person person=new Person();
        person.setName("John");
        person.setAge(30);
        person.setHobbies(List.of("운동","독서","혼잣말","게임"));
        model.addAttribute("student",person);
        return "example";
    }
    @GetMapping("/thymeleaf/test")
    public String test(Model model){
        model.addAttribute("name","박성철");
        model.addAttribute("age",30);
        List<String> hobbies=new ArrayList<>();
        hobbies.add("운동");
        hobbies.add("독서");
        hobbies.add("혼잣말");
        hobbies.add("음악강상");
        hobbies.add("영화감상");
        model.addAttribute("hobbies",hobbies);
        return "test";
    }

    @GetMapping("/thymeleaf/test2")
    public String test2(Model model){
        Person person=new Person();
        person.setName("박성철");
        person.setAge(30);
        List<String> hobbies=new ArrayList<>();
        hobbies.add("운동");
        hobbies.add("독서");
        hobbies.add("혼잣말");
        hobbies.add("음악강상");
        hobbies.add("영화감상");
        person.setHobbies(hobbies);
        model.addAttribute("person",person);
        model.addAttribute("blogId",2);
        model.addAttribute("today", LocalDate.now());
        return "test2";
    }
}
@Setter
@Getter
class Person{
    private String name;
    private int age;
    private List<String> hobbies;
}
