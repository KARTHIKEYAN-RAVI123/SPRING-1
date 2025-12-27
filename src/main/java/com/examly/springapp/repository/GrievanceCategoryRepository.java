package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.GrievanceCategory;

@Repository
public interface GrievanceCategoryRepository extends JpaRepository<GrievanceCategory,Long> {
    @Query("SELECT g FROM GrievanceCategory g WHERE LOWER(g.categoryName) LIKE LOWER(CONCAT('%',:query,'%'))")
    List<GrievanceCategory> searchGrievanceCategory(@Param("query") String query);
}
