package com.example.jobsearchapi.repository;

import com.example.jobsearchapi.model.Job;
import org.springframework.data.jpa.domain.Specification;

public class JobSpecification {

    public static Specification<Job> hasLocation(String location) {
        return (root, query, cb) ->
                location == null ? null : cb.equal(root.get("location"), location);
    }

    public static Specification<Job> hasCategory(String category) {
        return (root, query, cb) ->
                category == null ? null : cb.equal(root.get("category"), category);
    }

    public static Specification<Job> hasMinSalary(Double minSalary) {
        return (root, query, cb) ->
                minSalary == null ? null : cb.greaterThanOrEqualTo(root.get("salary"), minSalary);
    }

    public static Specification<Job> hasKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isEmpty()) return null;
            String wildcard = "%" + keyword.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("title")), wildcard),
                    cb.like(cb.lower(root.get("description")), wildcard)
            );
        };
    }
}