package com.assignment.fullstack.controller;

import com.assignment.fullstack.model.*;
import com.assignment.fullstack.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MainController {

    private final ProjectRepository projectRepo;
    private final ClientRepository clientRepo;
    private final ContactRepository contactRepo;
    private final SubscriberRepository subscriberRepo;

    public MainController(ProjectRepository projectRepo,
            ClientRepository clientRepo,
            ContactRepository contactRepo,
            SubscriberRepository subscriberRepo) {
        this.projectRepo = projectRepo;
        this.clientRepo = clientRepo;
        this.contactRepo = contactRepo;
        this.subscriberRepo = subscriberRepo;
    }

    // Landing Page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("projects", projectRepo.findAll());
        model.addAttribute("clients", clientRepo.findAll());
        model.addAttribute("contact", new Contact());
        model.addAttribute("subscriber", new Subscriber());
        return "index";
    }

    // Admin Panel
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("client", new Client());
        model.addAttribute("contacts", contactRepo.findAll());
        model.addAttribute("subscribers", subscriberRepo.findAll());
        return "admin";
    }

    @PostMapping("/admin/project")
    public String addProject(Project project) {
        projectRepo.save(project);
        return "redirect:/admin";
    }

    @PostMapping("/admin/client")
    public String addClient(Client client) {
        clientRepo.save(client);
        return "redirect:/admin";
    }

    @PostMapping("/contact")
    public String saveContact(Contact contact) {
        contactRepo.save(contact);
        return "redirect:/";
    }

    @PostMapping("/subscribe")
    public String subscribe(Subscriber subscriber) {
        subscriberRepo.save(subscriber);
        return "redirect:/";
    }
}
