package mpt.it.app.controller;

import mpt.it.app.model.Grade;
import mpt.it.app.service.GradeService;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GradeWebController {
    private final GradeService service;
    private final boolean practice7;

    public GradeWebController(GradeService service, Environment environment) {
        this.service = service;
        this.practice7 = environment.acceptsProfiles(Profiles.of("practice7"));
    }

    @ModelAttribute
    public void pageData(Model model) {
        model.addAttribute("practice7", practice7);
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/items";
    }

    @GetMapping("/items")
    public String list(Model model) {
        model.addAttribute("item", new GradeForm(null, "", "", null));
        return renderItems(model);
    }

    @GetMapping("/items/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Grade grade = service.findById(id);
        model.addAttribute("item", new GradeForm(grade.getId(), grade.getStudentName(),
                grade.getSubject(), grade.getGrade()));
        return renderItems(model);
    }

    @PostMapping("/items/save")
    public String save(@ModelAttribute("item") GradeForm form, BindingResult errors, Model model) {
        if (form.studentName() == null || form.studentName().isBlank() || form.studentName().length() > 255) {
            errors.rejectValue("studentName", "invalid", "Укажите имя студента (до 255 символов).");
        }
        if (form.subject() == null || form.subject().isBlank() || form.subject().length() > 255) {
            errors.rejectValue("subject", "invalid", "Укажите предмет (до 255 символов).");
        }
        if (!errors.hasFieldErrors("grade") && (form.grade() == null || form.grade() < 2 || form.grade() > 5)) {
            errors.rejectValue("grade", "invalid", "Введите целую оценку от 2 до 5.");
        }
        if (errors.hasErrors()) {
            return renderItems(model);
        }
        service.save(form.id(), form.studentName().strip(), form.subject().strip(), form.grade());
        return "redirect:/items";
    }

    @PostMapping("/items/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/items";
    }

    private String renderItems(Model model) {
        model.addAttribute("items", service.findAll());
        return "items";
    }

    public record GradeForm(Long id, String studentName, String subject, Integer grade) {
    }
}
