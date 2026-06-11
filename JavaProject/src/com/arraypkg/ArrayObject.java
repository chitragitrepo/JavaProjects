package com.arraypkg;

class Students{
    String name;
    int rollNum;
    int marks;
}
public class ArrayObject {
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.name = "chitra";
        s1.marks = 98;
        s1.rollNum = 101;

        Students s2 = new Students();
        s2.name = "ruchi";
        s2.marks = 94;
        s2.rollNum = 102;

        Students s3 = new Students();
        s3.name = "abcd";
        s3.marks = 56;
        s3.rollNum = 103;

        Students stud[] = new Students[3];
        stud[0] = s1;
        stud[1] = s2;
        stud[2] = s3;

        for(Students students : stud){
            System.out.println(students.name +" : "+students.marks);
        }

    }


}
