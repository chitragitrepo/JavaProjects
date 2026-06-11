package com.exceptionpkg;

public class SampleException {

    private int userChoice;

    public static void main(String[] args) {

        try{
            doSomething();
            throw new MyCustomExceptions("My exception");
        } catch (NumberFormatException e) {
            // we can pipe symbol and catch the both exceptions in single catch block or can use multiple catch block
            //NumberFormatException | ArrayIndexOutOfBoundsException e
            System.out.println("U should only pass numbers !!!");
        }catch (ArrayIndexOutOfBoundsException e) {// throw and throws by using them we can create new msgs exception like
            throw new ArrayIndexOutOfBoundsException("pass the numbers between the length of the array");
            //System.out.println("pass number which are inbound of the length of the array");
            //e.printStackTrace();
        }catch(Exception e){
            //e.printStackTrace();
            System.out.println("something gone wrong!!");
        }finally{// it will for all the cases if we have exception not have exception or its a postive scenario
            System.out.println("It will execute all these....");
        }
        //int userInput = Integer.parseInt("abc");// so here if we pass other than numbers it will throw exception so surround with try catch block
    }
    public static void doSomething() throws ArrayIndexOutOfBoundsException, NumberFormatException{
        int userInput = 0;
        userInput = Integer.parseInt("1");
        String[] fruits = {"apple", "banana", "orange", "cherry"};
        System.out.println("User Picked "+fruits[ userInput - 1]);
    }
    public int getUserChoice() {
        return userChoice;
    }

    public void setUserChoice(int userChoice) {
        this.userChoice = userChoice;
    }

}
