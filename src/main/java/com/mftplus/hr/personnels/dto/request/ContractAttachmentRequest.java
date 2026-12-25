package com.mftplus.hr.personnels.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

/**
 * درخواست ثبت یا ویرایش پیوست قرارداد استخدامی.
 */
@Schema(description = "درخواست اطلاعات پیوست قرارداد")
public record ContractAttachmentRequest(

        @NotBlank(message = "File name is required")
        @Size(max = 255)
        @Schema(example = "employment-contract.pdf")
        String fileName,

        @NotBlank(message = "Storage key is required")
        @Size(max = 500)
        @Schema(example = "contracts/1001/contract.pdf")
        String storageKey,

        @NotNull(message = "Employment contract ID is required")
        UUID employmentContractId

) {
}