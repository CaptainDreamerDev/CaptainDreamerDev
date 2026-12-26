import java.util.*;

public class TripSplit {
    record Expense(String name, long paid) {
        Expense {
            if (name.isBlank() || paid < 0) throw new IllegalArgumentException("Invalid payment");
        }
    }

    static Map<String, Long> balances(List<Expense> payments) {
        Map<String, Long> totals = new LinkedHashMap<>();
        long sum = 0;
        for (Expense e : payments) {
            sum = Math.addExact(sum, e.paid());
            totals.merge(e.name(), e.paid(), Math::addExact);
        }
        int count = totals.size(), index = 0;
        for (var entry : totals.entrySet()) {
            long share = sum / count + (index++ < sum % count ? 1 : 0);
            entry.setValue(entry.getValue() - share);
        }
        return totals;
    }

    public static void main(String[] args) {
        if (args.length == 0 || args.length % 2 != 0) {
            System.out.println("Usage: java TripSplit.java Sam 100 Lee 0 Jo 0");
            return;
        }
        List<Expense> payments = new ArrayList<>();
        for (int i = 0; i < args.length; i += 2)
            payments.add(new Expense(args[i], Long.parseLong(args[i+1])));
        balances(payments).forEach((name, amount) ->
            System.out.printf("%s %s LKR %d%n", name, amount < 0 ? "owes" : "receives", Math.abs(amount)));
    }
}
