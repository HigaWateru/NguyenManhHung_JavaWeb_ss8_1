package demo.ss7_1.controller;

import demo.ss7_1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
public class UserController {
    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {
        //Thiếu @Valid => Spring không trigger validation
        //Đối với JSON rỗng hoặc sai => vẫn vào logic => Lỗi runtime
        return ResponseEntity.ok("Cập nhật địa chỉ thành công");
    }
}
