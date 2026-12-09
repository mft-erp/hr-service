package com.mftplus.hr.attendances.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * این کلاس مدیریت متمرکز استثناهای مربوط به بخش حضور و غیاب را بر عهده دارد.
 * شامل مدیریت خطاهای پیدا نشدن سوابق حضور و غیاب، روزهای تعطیل،
 * درخواست‌های مرخصی، تخصیص شیفت و اطلاعات شیفت‌های کاری است.
 * با استفاده از ControllerAdvice، استثناهای ایجادشده در کنترلرها را مدیریت می‌کند.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    // ====================== مدیریت خطاهای حضور و غیاب ======================

    // مدیریت استثنای پیدا نشدن رکورد حضور و غیاب
    @ExceptionHandler(AttendanceRecordNotFoundException.class)
    public String handleAttendanceRecordNotFoundException(
            AttendanceRecordNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به رکورد حضور و غیاب
        String message;
        if(ex.getClass().equals(AttendanceRecordNotFoundException.class)) {
            message = "No Attendance Record Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای تعطیلات ======================

    // مدیریت استثنای پیدا نشدن روز تعطیل
    @ExceptionHandler(HolidayNotFoundException.class)
    public String handleHolidayNotFoundException(
            HolidayNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به روز تعطیل
        String message;
        if(ex.getClass().equals(HolidayNotFoundException.class)) {
            message = "No Holiday Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای درخواست مرخصی ======================

    // مدیریت استثنای پیدا نشدن درخواست مرخصی
    @ExceptionHandler(LeaveRequestNotFoundException.class)
    public String handleLeaveRequestNotFoundException(
            LeaveRequestNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به درخواست مرخصی
        String message;
        if(ex.getClass().equals(LeaveRequestNotFoundException.class)) {
            message = "No Leave Request Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای تخصیص شیفت ======================

    // مدیریت استثنای پیدا نشدن تخصیص شیفت
    @ExceptionHandler(ShiftAssignmentNotFoundException.class)
    public String handleShiftAssignmentNotFoundException(
            ShiftAssignmentNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به تخصیص شیفت
        String message;
        if(ex.getClass().equals(ShiftAssignmentNotFoundException.class)) {
            message = "No Shift Assignment Found";
        }
        return "error";
    }


    // ====================== مدیریت خطاهای شیفت ======================

    // مدیریت استثنای پیدا نشدن شیفت
    @ExceptionHandler(ShiftNotFoundException.class)
    public String handleShiftNotFoundException(
            ShiftNotFoundException ex
    ) {
        // تعیین پیام خطای مربوط به شیفت
        String message;
        if(ex.getClass().equals(ShiftNotFoundException.class)) {
            message = "No Shift Found";
        }
        return "error";
    }
}