package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.service.ShiftAssignmentService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShiftAssignmentController {

    //region زیرساخت

    private final ShiftAssignmentService service;

    public ShiftAssignmentController(ShiftAssignmentService service) {
        this.service = service;
    }

    //endregion

    //region GET ALL

    //endregion

    //region GET BY ID

    //endregion

    //region POST

    //endregion

    //region PUT

    //endregion

    //region PATCH

    //endregion

    //region DELETE

    //endregion
}
