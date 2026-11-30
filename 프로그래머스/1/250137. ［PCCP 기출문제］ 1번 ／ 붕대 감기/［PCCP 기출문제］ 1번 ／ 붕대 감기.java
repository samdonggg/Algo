class Solution {
    
    public int solution(int[] bandage, int health, int[][] attacks) {
        int t = bandage[0]; // 시전 시간
        int x = bandage[1]; // 초당 회복량
        int y = bandage[2]; // 추가 회복량
        int hp = health;
        int prevTime = 0;
        
        for (int[] attack : attacks) {
            int time = attack[0]; 
            int power = attack[1]; 
            int healTime = time - prevTime - 1;
            int bonus = (healTime / t) * y;
            
            // 최대 체력 이상의 체력을 가질 수 없음
            hp += (healTime * x) + bonus;
            hp = Math.min(hp, health);

            hp -= power;
            prevTime = time;           
            if (hp <= 0) return -1;
        }
        
        return hp;
    }
    
}