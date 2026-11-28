class Solution {
    public int maximumSaleItems(int[][] items, int budget){
        int n = items.length;
        int[] freq = new int[n+1];
        int minPrice = Integer.MAX_VALUE;
        for(int[] item: items) {
            int f = item[0];
            int p = item[1]; 
            freq[f]++;
            minPrice = Math.min(minPrice, p);
        }
        int[] factorSum = new int[n+1];
        for(int f = 1; f <= n; f++) {
            for(int k = f; k <= n; k += f) {
                factorSum[f] += freq[k];
            }
        }
        List<int[]> units = new ArrayList<>();// stores items which gives 2 copies(1 purchased and 1 free) while buying and price is less then 2 items(both purchased) of cheapestPrice(minPrice)
        for(int[] item : items) {
            int f = item[0];
            int p = item[1];

            int count = factorSum[f] - 1;
            if(count > 0 && p < 2 * minPrice) {
                units.add(new int[]{count, p});
            }
        }
        Collections.sort(units, (a, b) -> Integer.compare(a[1], b[1]));// if 2 same no. of factor then sort by lowest price
        
        int res = 0;
        for(int[] unit: units) {
            int factorCount = unit[0];
            int price = unit[1];

            int k = Math.min(budget/price, factorCount);
            budget -= (k * price);
            res += (2 * k);
        }
        res += (budget / minPrice);// buy left out cheapest items
        return res;
    }
}