package com.korit.spring_boot_mini.mapper;

import com.korit.spring_boot_mini.entity.StudentJournal;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface JournalMapper {
    void addJournal(StudentJournal studentJournal);
    Optional<StudentJournal> findJournalByJournalId (Integer journalId);
    List<StudentJournal> findJournalListByUserId (Integer userId);
    int modifyJournal(StudentJournal studentJournal);
    int deleteJournal(Integer studentJournalId);
}
