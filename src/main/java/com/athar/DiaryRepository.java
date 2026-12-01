package com.athar;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiaryRepository
        extends JpaRepository<Diary, Long> {

    List<Diary> findAllByUsername(String username);
}