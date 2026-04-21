package com.attraction.session12bai05.controller;

import com.attraction.session12bai05.model.Doctor;
import com.attraction.session12bai05.service.DoctorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    @Value("${app.avatar-base-path:/images/}")
    private String avatarBasePath;

    @Value("${app.default-avatar:doctor-default.svg}")
    private String defaultAvatar;

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public String listDoctors(@RequestParam(required = false) String phone, Model model) {
        List<Doctor> doctors;
        if (phone == null || phone.isBlank()) {
            doctors = doctorService.findAll();
        } else {
            doctors = doctorService.findByPhone(phone).map(List::of).orElse(List.of());
        }

        model.addAttribute("doctors", doctors);
        model.addAttribute("searchPhone", phone == null ? "" : phone);
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("contextPath", contextPath);
        model.addAttribute("avatarBasePath", avatarBasePath);
        return "doctors/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Doctor doctor = new Doctor();
        doctor.setAvatar(defaultAvatar);
        model.addAttribute("doctor", doctor);
        model.addAttribute("formTitle", "Them moi bac si");
        return "doctors/form";
    }

    @PostMapping
    public String createDoctor(@ModelAttribute Doctor doctor, RedirectAttributes redirectAttributes) {
        if (doctor.getAvatar() == null || doctor.getAvatar().isBlank()) {
            doctor.setAvatar(defaultAvatar);
        }

        doctorService.save(doctor);
        redirectAttributes.addFlashAttribute("message", "Them bac si thanh cong.");
        return "redirect:/doctors";
    }

    @GetMapping("/{doctorId}/edit")
    public String showEditForm(@PathVariable Integer doctorId, Model model, RedirectAttributes redirectAttributes) {
        Optional<Doctor> doctorOptional = doctorService.findById(doctorId);
        if (doctorOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Khong tim thay bac si co ma " + doctorId);
            return "redirect:/doctors";
        }

        model.addAttribute("doctor", doctorOptional.get());
        model.addAttribute("formTitle", "Cap nhat thong tin bac si");
        return "doctors/form";
    }

    @PostMapping("/{doctorId}")
    public String updateDoctor(@PathVariable Integer doctorId,
                               @ModelAttribute Doctor doctor,
                               RedirectAttributes redirectAttributes) {
        if (doctor.getAvatar() == null || doctor.getAvatar().isBlank()) {
            doctor.setAvatar(defaultAvatar);
        }

        boolean updated = doctorService.updateById(doctorId, doctor);
        if (!updated) {
            redirectAttributes.addFlashAttribute("error", "Cap nhat that bai. Ma bac si khong ton tai.");
        } else {
            redirectAttributes.addFlashAttribute("message", "Cap nhat bac si thanh cong.");
        }
        return "redirect:/doctors";
    }
}

