package TugasPraktikum_J11.id.ac.polinema;

import java.util.Collection;

public interface AccountRepository {
    void save (Account account);

    Account findByNumber(String accountNumber);

    Collection<Account> findAll();
}
