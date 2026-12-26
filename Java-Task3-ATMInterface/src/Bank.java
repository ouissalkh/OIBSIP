import java.util.HashMap;
import java.util.Map;

public class Bank{
    private final Map<String, Account> accounts;


    public Bank() {
        this.accounts = new HashMap<>();
    }

    public void addAccount(Account account){
        if (account != null){
            accounts.put(account.getUserId(), account);
        }
    }

    public Account findAccount(String userId){
        return accounts.get(userId);
    }

    public Account authenticate(String userId, String pin) {
        Account account = findAccount(userId);
        if (account != null && account.checkPin(pin)) {
            return account;
        }
        return null;
    }
}