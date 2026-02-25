package com.choma.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.choma.domain.Apolicy;
import com.choma.domain.ApolicyRepository;
import com.choma.infra.exception.ApolicyCreationException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ApolicyService {

    private final ApolicyRepository apolicyRepository;

    @Transactional
    public Apolicy createApolicy(final Apolicy apolicy) {
        log.atDebug().log("Creating Apolicy: {}", apolicy);

        if (Objects.isNull(apolicy)) {
            log.debug("Apolicy is null, cannot create");
            throw new ApolicyCreationException("Creating apolicy cannot be null");
        }

        final var existingApolicies = apolicyRepository.findByDocumentAndPolicyType(
                apolicy.getDocument(), apolicy.getPolicyType());

        if (ObjectUtils.isNotEmpty(existingApolicies)) {
            throw new ApolicyCreationException(
                    "Apolicy with document %s and policy type %s already exists"
                            .formatted(apolicy.getDocument(), apolicy.getPolicyType()));
        }

        final var result = apolicyRepository.save(apolicy);

        log.atDebug().log("Apolicy created: {}", result);
        return result;
    }

    @Transactional(readOnly = true)
    public List<Apolicy> getAllApolicies() {
        log.atDebug().log("Retrieving all Apolicies");

        final var apolicies = apolicyRepository.findAll();

        log.atDebug().log("Retrieved {} Apolicies", apolicies.size());
        return apolicies;
    }

    @Transactional(readOnly = true)
    public Optional<Apolicy> findApolicyById(final Long id) {
        log.atDebug().log("Retrieving Apolicy with ID: {}", id);

        if (Objects.isNull(id)) {
            log.atDebug().log("ID is null, cannot retrieve Apolicy");
            return Optional.empty();
        }

        final var apolicyOptional = apolicyRepository.findById(id);

        if (apolicyOptional.isPresent()) {
            log.atDebug().log("Apolicy found: {}", apolicyOptional.get());
        } else {
            log.atDebug().log("Apolicy with ID {} not found", id);
        }

        return apolicyOptional;
    }
}
