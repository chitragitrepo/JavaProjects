package practise.javapkg;

public class MyClass {// creating a multi dimensional array

    public static void main(String[] args) {
        int array[][] =  new int[3][4];

        for(int i =0;i<3;i++){
            for(int j=0;j<4;j++) {
                array[i][j] = (int) (Math.random()*100);
            }
        }
        // simple way to write the for loop or enhanced way of for loop

        for(int n[] : array){
            for(int m : n){
                System.out.print(m + " ");
            }
            System.out.println();
        }
        for(int i =0;i<3;i++){
            for(int j=0;j<4;j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
