package sultan.bank.sultan_bank.mapper;

import sultan.bank.sultan_bank.dto.AccountDto;
import sultan.bank.sultan_bank.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto accountDto) {
        Account account = new Account(
                accountDto.id(),
                accountDto.accountName(),
                accountDto.balance()
        );
        return account;

    }

    public static AccountDto mapToAccountDto(Account account) {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
        return accountDto;
    }

}
