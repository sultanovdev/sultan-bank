package sultan.bank.sultan_bank.dto;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//
//import java.math.BigDecimal;
//
//@Data
//@AllArgsConstructor
//public class AccountDto {
//    private Long id;
//    private String accountName;
//    private BigDecimal balance;
//
//
//}


import java.math.BigDecimal;

public record AccountDto(
        Long id,
        String accountName,
        BigDecimal balance
) {
}