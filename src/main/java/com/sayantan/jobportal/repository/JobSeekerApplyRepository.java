package com.sayantan.jobportal.repository;

import com.sayantan.jobportal.entity.JobPostActivity;
import com.sayantan.jobportal.entity.JobSeekerApply;
import com.sayantan.jobportal.entity.JobSeekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobSeekerApplyRepository extends JpaRepository<JobSeekerApply,Integer> {

    List<JobSeekerApply> findByUserId(JobSeekerProfile userId);

    List<JobSeekerApply> findByJob(JobPostActivity job);
}
