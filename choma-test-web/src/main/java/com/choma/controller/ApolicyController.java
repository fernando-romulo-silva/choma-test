package com.choma.controller;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.http.MediaType.TEXT_PLAIN_VALUE;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Description;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.choma.domain.Apolicy;
import com.choma.dto.ApolicyGetByIdResponse;
import com.choma.dto.ApolicyPostRequest;
import com.choma.infra.exception.ApolicyWithIdNotFoundException;
import com.choma.service.ApolicyService;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@Description("Controller for image type API")
@RequestMapping(ApolicyController.REST_URL)
public class ApolicyController {

    public static final String REST_URL = "/rest/apolicy";

    private final ApolicyService apolicyService;

    private final ModelMapper modelMapper;

    @ResponseStatus(OK)
    @GetMapping(value = "/{id:[\\d]*}", produces = APPLICATION_JSON_VALUE)
    public ApolicyGetByIdResponse getById(
            @Parameter(description = "The Apolicy id's", example = "1000") //
            @PathVariable(name = "id", required = true) //
            final Long id) {
        log.atDebug().log("Received request to get Apolicy with ID: {}", id);

        final var apolicy = apolicyService.findApolicyById(id)
                .orElseThrow(() -> new ApolicyWithIdNotFoundException(id));

        final var result = modelMapper.map(apolicy, ApolicyGetByIdResponse.class);

        log.atDebug().log("Returning ApolicyGetByIdResponse: {}", result);
        return result;
    }

    @ResponseStatus(CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE, produces = { TEXT_PLAIN_VALUE, APPLICATION_JSON_VALUE })
    public void createApolicy(
            @Validated @RequestBody final ApolicyPostRequest apolicyPostRequest,
            final HttpServletResponse response) {
        log.atDebug().log("Received request to create Apolicy: {}", apolicyPostRequest);

        final var apolicy = modelMapper.map(apolicyPostRequest, Apolicy.class);
        final var result = apolicyService.createApolicy(apolicy);
        response.addHeader("Location", REST_URL + "/" + result.getId());

        log.atDebug().log("Apolicy created with ID: {}, Location header set to: {}", result.getId(),
                response.getHeader("Location"));
    }
}