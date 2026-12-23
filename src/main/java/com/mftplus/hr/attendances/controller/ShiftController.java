package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.dto.request.ShiftPatchRequest;
import com.mftplus.hr.attendances.dto.request.ShiftRequest;
import com.mftplus.hr.attendances.dto.response.ShiftResponse;
import com.mftplus.hr.attendances.service.ShiftService;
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
        path = "/api/v1/shifts",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@Tag(
        name = "Shifts",
        description ="Shift management Rest API"
)
public class ShiftController {

    //region زیرساخت

    private final ShiftService service;

    public ShiftController(ShiftService service) {
        this.service = service;
    }

    //endregion

    //region GET ALL

    @GetMapping
    @Operation(summary = "Get all Shifts")
    public ResponseEntity<PageResponse<ShiftResponse>> findAll(

            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

            @Parameter(description = "Number of shifts per page")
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
    @Operation(summary = "Get Shift by ID")
    public ResponseEntity<ShiftResponse> findById(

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
    @Operation(summary = "Create a new Shift")
    public ResponseEntity<ShiftResponse> create(

            @Valid
            @RequestBody
            ShiftRequest request
    ) {

        ShiftResponse response = service.create(request);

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
    @Operation(summary = "Replace Attendance Record information")
    public ResponseEntity<ShiftResponse>  update(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            ShiftRequest request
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
    @Operation(summary = "Partially update a Shift")
    public ResponseEntity<ShiftResponse> patch(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            ShiftPatchRequest request

    ) {

        return ResponseEntity.ok(
                service.patch(id, request)
        );
    }

    //endregion

    //region DELETE

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Shift")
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
