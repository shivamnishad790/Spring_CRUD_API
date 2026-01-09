package com.example.crud_new.controller;

import com.example.crud_new.models.Contacts;
import com.example.crud_new.services.ContactsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class ContactsController {

    private final ContactsService contactsService;

    public ContactsController(ContactsService contactsService) {
        this.contactsService = contactsService;
    }

    @PostMapping("/contacts")
    public Contacts save(@RequestBody Contacts data) {
        return contactsService.save(data);
    }

    @GetMapping("/contacts")
    public List<Contacts> getall() {
        return contactsService.getAll();
    }

    @GetMapping("/contacts/{id}")
    public Contacts getone(@PathVariable Long id) {
        return contactsService.getSingleData(id);
    }

    @DeleteMapping("/contacts/{id}")
    public String delete(@PathVariable Long id) {
        if (contactsService.delete(id)) {
            return "Data Deleted";
        }
        return "Unable to Delete";
    }

    @PutMapping("/contacts")
    public Contacts update(@RequestBody Contacts data) {
        return contactsService.update(data);
    }
}
