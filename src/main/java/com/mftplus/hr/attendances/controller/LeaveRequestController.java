package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestPatchRequest;
import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestRequest;
import com.mftplus.hr.attendances.dto.LeaveRequest.LeaveRequestResponse;
import com.mftplus.hr.attendances.service.LeaveRequestService;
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
        path = "/api/v1/leave_requests",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@Tag(
        name = "Leave Requests",
        description ="Leave Request management Rest API"
)
public class LeaveRequestController {

    //region زیرساخت

    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
        this.service = service;
    }

    //endregion

    //region GET ALL

    @GetMapping
    @Operation(summary = "Get all Leave Request")
    public ResponseEntity<PageResponse<LeaveRequestResponse>> findAll(

            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

            @Parameter(description = "Number of leave requests per page")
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
    @Operation(summary = "Get Leave Request by ID")
    public ResponseEntity<LeaveRequestResponse> findById(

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
    @Operation(summary = "Create a new Leave Request")
    public ResponseEntity<LeaveRequestResponse> create(

            @Valid
            @RequestBody
            LeaveRequestRequest request
    ) {

        LeaveRequestResponse response = service.create(request);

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
    @Operation(summary = "Replace Leave Request information")
    public ResponseEntity<LeaveRequestResponse>  update(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            LeaveRequestRequest request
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
    @Operation(summary = "Partially update a Leave Request")
    public ResponseEntity<LeaveRequestResponse> patch(

            @PathVariable
            @Positive
            UUID id,

            @Valid
            @RequestBody
            LeaveRequestPatchRequest request

    ) {

        return ResponseEntity.ok(
                service.patch(id, request)
        );
    }

    //endregion

    //region DELETE

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Leave Request")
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
