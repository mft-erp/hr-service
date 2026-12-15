package com.mftplus.hr.attendances.controller;

import com.mftplus.hr.attendances.service.LeaveRequestService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LeaveRequestController {

    //region زیرساخت

    private final LeaveRequestService service;

    public LeaveRequestController(LeaveRequestService service) {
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
