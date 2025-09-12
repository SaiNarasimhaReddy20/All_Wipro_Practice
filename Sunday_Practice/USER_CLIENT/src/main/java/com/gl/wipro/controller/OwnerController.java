package com.gl.wipro.controller;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gl.wipro.dto.loginRequest;
import com.gl.wipro.model.Owner;
import com.gl.wipro.service.OwnerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/owner")
public class OwnerController {

    private final OwnerService ownerService;
    private final AuthenticationManager authenticationManager;

    public OwnerController(OwnerService ownerService, AuthenticationManager authenticationManager) {
        this.ownerService = ownerService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public Owner register(@RequestBody Owner owner) {
        return ownerService.registerOwner(owner);
    }

    @PostMapping("/login")
    public String login(@RequestBody loginRequest request, HttpServletRequest httpRequest) {
        // Authenticate owner
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Create session (JSESSIONID cookie will be set)
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("ownerEmail", request.getEmail());

        // Fetch owner details
        Owner loggedInOwner = ownerService.findByEmail(request.getEmail());

        return "Login successful for owner: " + loggedInOwner.getCompanyName();
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        return "Logout successful";
    }
    @GetMapping
    public List<Owner> getAll() {
        return ownerService.getAllOwners();
    }

    @GetMapping("/{id}")
    public Owner getById(@PathVariable Long id) {
        return ownerService.getOwnerById(id);
    }

    @PutMapping("/{id}")
    public Owner update(@PathVariable Long id, @RequestBody Owner owner) {
        return ownerService.updateOwner(id, owner);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ownerService.deleteOwner(id);
    }
}
