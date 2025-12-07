package sultan.bank.sultan_bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sultan.bank.sultan_bank.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account deleteAccountById(Long id);
}
