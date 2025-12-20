package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.Newsletter;

public interface NewsletterRepository extends JpaRepository<Newsletter, Long> {
}
