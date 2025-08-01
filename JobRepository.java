package com.example.jobportal.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.jobportal.model.Job;

public interface JobRepository extends JpaRepository<Job, Long>{
    @Query("SELECT j FROM Job j WHERE (:title IS NULL OR j.jobTitle LIKE %:title%) " +
           "AND (:company IS NULL OR j.company LIKE %:company%) " +
           "AND (:location IS NULL OR j.location LIKE %:location%)")
    List<Job> findByTitleOrCompanyOrLocation(
            @Param("title") String title,
            @Param("company") String company,
            @Param("location") String location);
}
