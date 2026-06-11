package com.interfacepkg;

public class Student implements College,CollegeTemp{
    public void examBranch(){
        College.super.examBranch(); //we call the two interfaces which has same method by using the super

        CollegeTemp.super.examBranch();
    }
    @Override
    public void year(int year) {
        //year = 2;
        System.out.println("The student is in particular year "+year);
    }

    @Override
    public void branch(String branch) {
        //branch = "ECE";
        System.out.println("The branchs of the college are "+branch);
    }

    public void labOfExperiments(){
        System.out.println("The student participates in the experiments");
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.branch("ECE");
        s1.year(2);
        s1.labOfExperiments();
        s1.examBranch();
    }
}
