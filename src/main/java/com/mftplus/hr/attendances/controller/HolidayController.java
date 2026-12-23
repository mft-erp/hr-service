package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.dto.request.HolidayPatchRequest;
import com.mftplus.hr.attendances.dto.request.HolidayRequest;
import com.mftplus.hr.attendances.dto.response.HolidayResponse;
import com.mftplus.hr.attendances.service.HolidayService;
import com.mftplus.hr.core.dto.PageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(
        path = "/api/v1/holidays",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@Tag(
        name = "Holidays",
        description ="Holiday management Rest API"
)
public class HolidayController {

    //region زیرساخت

    private final HolidayService service;

    public HolidayController(HolidayService service) {
        this.service = service;
    }

    //endregion

    //region GET ALL

    @GetMapping
    @Operation(summary = "Get all Holidays")
    public ResponseEntity<PageResponse<HolidayResponse>> findAll(

            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

            @Parameter(description = "Number of holidays per page")
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Minimum size is 1")
            @Max(value = 100, message = "Maximum size is 100")
            int size

    ) {
        return ResponseEntity.ok(
                service.findAll(page, size)
        );
    }

    //endregion

    //region GET BY ID

    @GetMapping("/{id}")
    @Operation(summary = "Get Holiday by ID")
    public ResponseEntity<HolidayResponse> findById(

            @PathVariable
            @PositiveOrZero(message = "ID must be positive")
            UUID id
    ) {
        return ResponseEntity.ok(
                service.findById(id)
        );
    }

    //endregion

    //region POST

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new Holiday")
    public ResponseEntity<HolidayResponse> create(

            @Valid
            @RequestBody
            HolidayRequest request
    ) {

        HolidayResponse response = service.create(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(response);
    }

    //endregion

    //region PUT

    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Replace Holiday information")
    public ResponseEntity<HolidayResponse>  update(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            HolidayRequest request
    )  {
        return ResponseEntity.ok(
                service.update(id, request)
        );
    }

    //endregion

    //region PATCH

    @PatchMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Partially update a Holiday")
    public ResponseEntity<HolidayResponse> patch(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            HolidayPatchRequest request

    ) {

        return ResponseEntity.ok(
                service.patch(id, request)
        );
    }

    //endregion

    //region DELETE

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Holiday")
    public ResponseEntity<Void> delete(

            @PathVariable
            @Positive
            UUID id

    ) {

        service.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }

    //endregion
}
