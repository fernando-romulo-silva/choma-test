package com.choma.domain;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApolicyRepository extends JpaRepository<Apolicy, Long> {

    List<Apolicy> findByDocumentAndPolicyType(final String document, final PolicyType policyType);
}
