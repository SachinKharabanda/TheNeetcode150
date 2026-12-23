package sliding_window.easy;

public class BuyAndSell {

    public int maxProfit(int[] prices) {

        int profit = 0, winStart = 0, winEnd = 1;

        if (prices.length == 0 || prices.length == 1) return 0;

        while (winEnd < prices.length) {

            int priceStart = prices[winStart], priceEnd  = prices[winEnd];

            if (priceEnd > priceStart) {
                int tempProfit = priceEnd - priceStart;
                profit = Integer.max(tempProfit, profit);
            }

            while (prices[winEnd] < prices[winStart] && winStart < winEnd) {
                winStart++;
            }

            winEnd++;
        }


        return profit;

    }

}
