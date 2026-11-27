import java.util.Scanner;

    class q112{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int n = Integer.parseInt(sc.nextLine());//n*nのマス目
            int[][] mat = new int [n][n];//n*n行列の箱
            int sum = 0;//合計値の箱

            for (int i = 0; i < n; i++){
                String line = sc.nextLine();
                String[] tmp = line.split(" ");
                for (int j = 0; j < n; j++){
                    mat[i][j] = Integer.parseInt(tmp[j]);

                }
            }
            if (n % 2 == 0){
                for (int i = 0; i < n; i++){
                    sum += mat[i][i];
                    sum += mat[n-1-i][i];
                }
            }
            else {
                for (int j = 0; j < n; j++){
                    sum += mat[j][j];
                    sum += mat[n-1-j][j];
                }
                    sum -= mat[(n-1)/2][(n-1)/2];
            }

            System.out.println(sum);
    }
}