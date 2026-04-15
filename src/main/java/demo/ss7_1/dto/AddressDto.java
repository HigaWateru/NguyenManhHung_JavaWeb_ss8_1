package demo.ss7_1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AddressDto {
    //@NotNull(message = "Tên người nhận không đươợc thiếu")
    //@NotNull chỉ kiểm tra giá trị khác null, không kiểm tra chuỗi toàn dấu cách
    @NotBlank(message = "Tên người nhân không được để trống")
    private String receiverName;

    //@NotNull(message = "Địa chỉ không được thiếu")
    @NotBlank(message = "Địa chỉ không được để trống")
    private String detailAddress;

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailAddress() {
        return detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }
}
