package practise.javapkg;

public class JaggedArrayExample {
    // here we will have an array the rows have different columns like
    //
    //    1st row --> 3 6 8  -- 3 columns
    //   2nd row  --> 4 5 6 7 -- 4 columns
    //// 3rd row  --> 3 4 -- 2 columns

    public static void main(String[] args) {

        int array[][] = new int[3][];

        array[0] = new int[3];
        array[1] = new int[2];
        array[2] = new int[4];

        for(int i=0;i<array.length ; i++){
            for(int j=0; j<array[i].length; j++){
                array[i][j]=(int)(Math.random() * 10);
            }
        }
        for(int n[] : array){
            for(int m : n){
                System.out.print(m + " ");
            }
            System.out.println();
        }
    }
}
