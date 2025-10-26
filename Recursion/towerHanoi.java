public class towerHanoi {
    public void TowerofHanoi(int n, String from, String aux, String to){ // A  B  C
        if(n==0){
            return ;
        }
        TowerofHanoi(n-1, from, to, aux);  
        System.out.println("Disk"+" "+n+" "+"from"+" "+from+" "+"to"+" "+to);
        TowerofHanoi(n-1, aux, from, to);  
    }
    public static void main(String[] args) {
        towerHanoi toh =new towerHanoi();
        int N = 4;
        toh.TowerofHanoi(N,"A","B","C");
    }
}
