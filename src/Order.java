import java.time.LocalTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Order {

    private Map<Product, Integer> ordered;

    public Order() {
        this.ordered = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        if (this.ordered.containsKey(product)) {
            int currentQuantity = this.ordered.get(product);
            this.ordered.put(product, currentQuantity + quantity);
        }
        else {
            this.ordered.put(product, quantity);
        }
    }

    /**
     * Pricing rules (conditionals):
     *
     * Combo: Croissant + Koffie pair ⇒ €3.00 total (instead of €3.50). Count combos per order.
     * Morning special: before 10:00 (hour 0–23), Stroopwafels are €0.25 off each.
     * Bulk discount: if a single item’s qty ≥ 6, 10% off that item's subtotal.
     * Enforce stock; allow partial fills with confirmation.
     */
    public void calculateCombosAndFinalPrice(int time) {
        if (ordered == null || ordered.isEmpty()) {
            System.out.println("No items in order.");
            return;
        }

        // Work on a mutable copy of quantities
        Map<Product, Integer> qtys = new HashMap<>(ordered);

        // 1) Enforce stock (allow partial fills)
        Iterator<Map.Entry<Product, Integer>> it = qtys.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Product, Integer> e = it.next();
            Product p = e.getKey();
            int requested = e.getValue();
            int available = Math.max(0, p.getStock());
            if (available == 0) {
                // nothing can be filled
                it.remove();
                System.out.printf("Out of stock: %s (requested %d)\n", p.getName(), requested);
            } else if (requested > available) {
                // partial fill
                e.setValue(available);
                System.out.printf("Partial fill: %s requested %d, available %d -> filling %d\n",
                        p.getName(), requested, available, available);
            }
        }

        // If after stock enforcement nothing remains
        if (qtys.isEmpty()) {
            System.out.println("No items can be fulfilled after stock check.");
            return;
        }

        // 2) Compute combos: Croissant + Koffie -> €3.00 per pair
        Product croissant = null;
        Product koffie = null;
        for (Product p : qtys.keySet()) {
            String name = p.getName().toLowerCase();
            if (name.contains("croissant")) croissant = p;
            if (name.contains("koffie") || name.contains("coffee")) koffie = p;
        }

        int croQty = croissant != null ? qtys.getOrDefault(croissant, 0) : 0;
        int koffQty = koffie != null ? qtys.getOrDefault(koffie, 0) : 0;
        int combos = Math.min(croQty, koffQty);
        double comboPrice = 3.00;
        double total = 0.0;

        if (combos > 0) {
            total += combos * comboPrice;
            // reduce quantities used for combos
            qtys.put(croissant, croQty - combos);
            qtys.put(koffie, koffQty - combos);
        }

        // 3) Determine if morning special applies
        boolean morningSpecial = time < 10;

        // 4) Compute per-item totals (apply stroopwafel discount and bulk discount)
        for (Map.Entry<Product, Integer> e : qtys.entrySet()) {
            Product p = e.getKey();
            int q = e.getValue();
            if (q <= 0) continue;

            double unitPrice = p.getPrice();

            // morning stroopwafel discount
            String nameLower = p.getName().toLowerCase();
            if (morningSpecial && nameLower.contains("stroopwafel")) {
                unitPrice = Math.max(0.0, unitPrice - 0.25);
            }

            double subtotal = unitPrice * q;

            // bulk discount
            if (q >= 6) {
                subtotal *= 0.9; // 10% off
            }

            total += subtotal;
        }

        // 5) Apply stock reductions on actual Product instances (filled quantities)
        for (Map.Entry<Product, Integer> e : qtys.entrySet()) {
            Product p = e.getKey();
            int filled = e.getValue();
            int beforeStock = p.getStock();
            int newStock = Math.max(0, beforeStock - filled);
            p.setStock(newStock);
        }
        // Also reduce stock for items that were part of combos
        if (combos > 0) {
            // croissant and koffie had combos removed above; reduce their stock for combos count
            croissant.setStock(Math.max(0, croissant.getStock() - combos));
            koffie.setStock(Math.max(0, koffie.getStock() - combos));
        }

        // 6) Print summary
        System.out.printf("Combos applied: %d (€%.2f each -> €%.2f)\n", combos, comboPrice, combos * comboPrice);
        System.out.printf("Final total: €%.2f\n", total);
    }

}
