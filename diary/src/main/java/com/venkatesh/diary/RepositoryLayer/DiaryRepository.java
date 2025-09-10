package com.venkatesh.diary.RepositoryLayer;

import com.venkatesh.diary.Models.DiaryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiaryRepository extends JpaRepository<DiaryEntry,Long> {
}
