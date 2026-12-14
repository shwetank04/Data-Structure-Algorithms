class Main {
    public static void main(String[] args) {
        countDigits(-259322);
    }
    public static void countDigits(int n){
        if(n==0){
            System.out.print(1);
        }
        if(n<0){
           n = Math.abs(n);
        }
        int count = 0;
        while(n > 0){
            n = n/10;
            count++;
        }
        System.out.println(count);
    }
}
