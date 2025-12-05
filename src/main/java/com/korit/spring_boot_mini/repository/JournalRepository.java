package com.korit.spring_boot_mini.repository;

import com.korit.spring_boot_mini.entity.StudentJournal;
import com.korit.spring_boot_mini.mapper.JournalMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JournalRepository {
    private final JournalMapper journalMapper;

    public void addJournal(StudentJournal studentJournal) {
        journalMapper.addJournal(studentJournal);
    }

    public Optional<StudentJournal> findJournalByJournalId (Integer journalId) {
        return journalMapper.findJournalByJournalId(journalId);
    }

    public List<StudentJournal> findJournalListByUserId (Integer userId) {
        return journalMapper.findJournalListByUserId(userId);
    }

    public int modifyJournal(StudentJournal studentJournal) {
        return journalMapper.modifyJournal(studentJournal);
    }

    public int deleteJournal (Integer studentJournalId) {
        return journalMapper.deleteJournal(studentJournalId);
    }

}
