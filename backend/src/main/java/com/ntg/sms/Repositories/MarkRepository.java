package com.ntg.sms.Repositories;

import com.ntg.sms.Entities.Mark;
import com.ntg.sms.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long> {

    List<Mark> findByUser(User user);

    List<Mark> findByUserId(Long userId);

}