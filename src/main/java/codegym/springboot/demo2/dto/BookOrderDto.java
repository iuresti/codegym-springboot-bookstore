package codegym.springboot.demo2.dto;

import codegym.springboot.demo2.model.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookOrderDto {

    private String id;

    private String userId;

    private String userName;

    private List<OrderItemDto> items;

    private BigDecimal total;

    private OrderStatus orderStatus;

    @JsonFormat(pattern = "dd-mm-yyyy")
    private LocalDateTime orderDate;

    @JsonFormat(pattern = "dd-mm-yyyy")
    private LocalDateTime completedDate;

    @JsonFormat(pattern = "dd-mm-yyyy")
    private LocalDateTime orderStartDate;


}
