package com.it211_ss08_05.model;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    @NotBlank(message = "Mã CK không được để trống")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Mã CK phải viết hoa và đúng 3 ký tự")
    private String stockCode;

    @NotNull(message = "Khối lượng không được để trống")
    @Min(value = 100, message = "Khối lượng tối thiểu là 100")
    private Integer quantity;

    @NotNull(message = "Giá không được để trống")
    private Double price;

    @NotBlank(message = "Loại lệnh không được để trống")
    private String orderType;

    @AssertTrue(message = "Khối lượng phải là bội số của 100")
    public boolean isValidLotSize() {
        return quantity != null && quantity % 100 == 0;
    }
}
