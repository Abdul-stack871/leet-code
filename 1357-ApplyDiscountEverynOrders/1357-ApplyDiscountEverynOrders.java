// Last updated: 11/30/2026, 8:13:53 AM
1import java.util.HashMap;
2import java.util.Map;
3
4class Cashier {
5    private final int n;
6    private final int discount;
7    private final Map<Integer, Integer> priceMap;
8    private int customerCount;
9
10    public Cashier(int n, int discount, int[] products, int[] prices) {
11        this.n = n;
12        this.discount = discount;
13        this.priceMap = new HashMap<>();
14        this.customerCount = 0;
15
16        for (int i = 0; i < products.length; i++) {
17            priceMap.put(products[i], prices[i]);
18        }
19    }
20
21    public double getBill(int[] product, int[] amount) {
22        customerCount++;
23        double total = 0;
24
25        for (int i = 0; i < product.length; i++) {
26            total += priceMap.get(product[i]) * amount[i];
27        }
28
29        if (customerCount % n == 0) {
30            total = total * ((100.0 - discount) / 100.0);
31        }
32
33        return total;
34    }
35}