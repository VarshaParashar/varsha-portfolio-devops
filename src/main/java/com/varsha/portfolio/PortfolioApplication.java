package com.varsha.portfolio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PortfolioApplication {

        public static void main(String[] args) {
            SpringApplication.run(PortfolioApplication.class, args);
        }

        @GetMapping(value = "/", produces = "text/html")
        public String home() {
            return "<html><head><title>Varsha Parashar</title></head><body style='font-family:Arial;text-align:center;margin-top:60px'>"
                + "<h1>Varsha Parashar</h1>"
                + "<h3>Technology Analyst | DevOps and Java Spring Boot</h3>"
                + "<p>Indore, Madhya Pradesh</p>"
                + "<p><a href='/skills'>Skills</a> | <a href='/projects'>Projects</a> | <a href='/contact'>Contact</a></p>"
                + "</body></html>";
        }

        @GetMapping(value = "/skills", produces = "text/html")
        public String skills() {
            return "<html><body style='font-family:Arial;margin:40px'><h1>Skills</h1>"
                + "<ul><li>DevOps: Docker, Jenkins, GitHub Actions, Kubernetes</li>"
                + "<li>Java, Spring Boot, Maven</li>"
                + "<li>Release Management, ServiceNow ITSM</li>"
                + "<li>SAP BW</li></ul><a href='/'>Home</a></body></html>";
        }

        @GetMapping(value = "/projects", produces = "text/html")
        public String projects() {
            return "<html><body style='font-family:Arial;margin:40px'><h1>Projects</h1>"
                + "<ul><li>CI/CD Pipeline Project - Java app, Docker, GitHub Actions</li>"
                + "<li>Portfolio Website DevOps Project - Spring Boot, Maven, Docker, Jenkins, Kubernetes</li></ul>"
                + "<a href='/'>Home</a></body></html>";
        }

        @GetMapping(value = "/contact", produces = "text/html")
        public String contact() {
            return "<html><body style='font-family:Arial;margin:40px'><h1>Contact</h1>"
                + "<p>Email: varshaparashar2112@gmail.com</p>"
                + "<p>LinkedIn: linkedin.com/in/varsha-parashar-3a67931a5</p>"
                + "<p>GitHub: github.com/VarshaParashar</p><a href='/'>Home</a></body></html>";
        }

        @GetMapping("/health")
        public String health() {
            return "OK";
        }
}
