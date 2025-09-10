package com.venkatesh.diary.ServiceLayer;
import java.util.*;
import com.venkatesh.diary.Models.DiaryEntry;
import com.venkatesh.diary.RepositoryLayer.DiaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DiaryService {
    @Autowired
    private DiaryRepository repo;

    public List<DiaryEntry> getAllEntries() {
        return repo.findAll();
    }

    public DiaryEntry getEntryById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public DiaryEntry saveEntry(DiaryEntry entry) {
        return repo.save(entry);
    }

    public void deleteEntry(Long id) {
        repo.deleteById(id);
    }
}

