import java.util.HashMap;

// HashMap use karke har person ka balance track karta hai
public class BalanceManager {

    private HashMap<String, Double> balances;

    public BalanceManager() {
        balances = new HashMap<>();
    }

    public void addUser(String name) {
        if (!balances.containsKey(name)) {
            balances.put(name, 0.0);
        }
    }

    public boolean userExists(String name) {
        return balances.containsKey(name);
    }

    public double getBalance(String name) {
        return balances.getOrDefault(name, 0.0);
    }

    public void updateBalance(String name, double amount) {
        balances.put(name, getBalance(name) + amount);
    }

    public HashMap<String, Double> getBalances() {
        return balances;
    }
}
