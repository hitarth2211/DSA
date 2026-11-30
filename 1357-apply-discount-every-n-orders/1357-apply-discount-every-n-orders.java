class Cashier {
    int N;
    int count = 0;
    int DIS;
    Map<Integer, Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        DIS = discount;
        N = n;
        for(int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double res = 0;
        count++;
        for(int i = 0; i < product.length; i++) {
            int bill = amount[i] * map.get(product[i]);
            res += bill;
        }

        if(count == N) {
            count = 0;
            res = res * ((100.0 - DIS) / 100.0);
        }
        
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */