package com.Student.demo;

import com.Student.demo.StudentDatabase.studentdb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/StudentCreate")
    public String index() {
        return "StudentCreate";
    }

    @PostMapping("/Create")
    public String create(@ModelAttribute studentdb studentdb) { // Change @RequestBody to @ModelAttribute
        studentService.create(studentdb);
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String viewStudentList(Model model, Pageable pageable) {
        // Pass the pageable from the request to the service
        Page<studentdb> students = studentService.getAllStudents(pageable);
        model.addAttribute("students", students);
        return "StudentIndex";
    }


    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");
        return "redirect:/index";
    }

    // Use @PathVariable for clean URLs like /students/edit/5
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        studentdb student = studentService.getStudentById(id);

        if (student == null) {
//            return "redirect:/students?error=notfound";
                return "welcome this is error";
        }
        model.addAttribute("student", student);
        return "StudentEditForm";
    }

    @GetMapping("/view/{id}")
    public String View(@PathVariable Long id, Model model) {
        studentdb student = studentService.getStudentById(id);

        if (student == null) {
//            return "redirect:/students?error=notfound";
            return "welcome this is error";
        }
        model.addAttribute("student", student);
        return "StudentView";
    }

    @PostMapping("/update")
    public String updateStudent(@ModelAttribute studentdb student, RedirectAttributes redirectAttributes) {
        studentService.updateStudent(student);
        redirectAttributes.addFlashAttribute("success", "Student updated successfully!");
        return "redirect:/index"; // Redirects back to the list
    }

}
