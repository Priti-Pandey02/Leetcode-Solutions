class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        
        int count=0;
        for(int i=0;i<flowerbed.length;i++){
            int preValue = getValue(flowerbed, i-1);
            int currValue = flowerbed[i];
            int nextValue = getValue(flowerbed, i+1);

            if(preValue + currValue + nextValue == 0){
                flowerbed[i] = 1;
                count++;
            }
        }
        return count >= n;
    }

        private int getValue(int[] flowerbed, int i){
            if(i<0 || i>=flowerbed.length){
                return 0;
            }
            return flowerbed[i];
        }
    }
