class Main {
    public static void main(String[] args) {

        int i,j,n=5,k=0;

        for(i=1;i<=9;i++){

            for(j=1;j<=9;j++){

                if(j==n-k || j==n+k){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }

            if(i<5){
                k++;
            }
            else{
                k--;
            }

            System.out.println();
        }

    }
}
