package jp.co.metateam.library.model;

import jakarta.validation.constraints.NotBlank; //空文字・未入力
import jakarta.validation.constraints.NotNull; 
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RentalManageDto {

    @NotBlank(message = "社員番号は必須項目です。")
    private String employeeId;

    @NotBlank(message = "貸出予定日は必須項目です。")
    @Pattern(regexp = "^\\d{4}/\\d{2}/\\d{2}$", message = "貸出予定日の値はyyyy/mm/ddの形式のみで入力してください。")
    private String expectedRentalOn;

    @NotBlank(message = "返却予定日は必須項目です。")
    @Pattern(regexp = "^\\d{4}/\\d{2}/\\d{2}$", message = "返却予定日の値はyyyy/mm/ddの形式のみで入力してください。")
    private String expectedReturnOn;

    @NotBlank(message = "在庫管理番号は必須項目です。")
    private String stockId;

    @NotNull(message = "ステータスは必須項目です。")
    private Integer status;
}

