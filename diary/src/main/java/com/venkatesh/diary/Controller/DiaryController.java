package com.venkatesh.diary.Controller;
import java.util.*;
import com.venkatesh.diary.Models.DiaryEntry;
import com.venkatesh.diary.ServiceLayer.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diary")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
public class DiaryController {

    @Autowired
    private DiaryService service;

    @GetMapping
    public List<DiaryEntry> getAll() {
        return service.getAllEntries();
    }

    @GetMapping("/{id}")
    public DiaryEntry getById(@PathVariable Long id) {
        return service.getEntryById(id);
    }

    @PostMapping("/add")
    public DiaryEntry create(@RequestBody DiaryEntry entry) {
        return service.saveEntry(entry);
    }

    @PutMapping("/{id}")
    public DiaryEntry update(@PathVariable Long id, @RequestBody DiaryEntry entry) {
        DiaryEntry existing = service.getEntryById(id);
        if (existing != null) {
            existing.setTitle(entry.getTitle());
            existing.setContent(entry.getContent());
            return service.saveEntry(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteEntry(id);
    }
}

