import java.util.*;
class Main{
    public static void main(String args[])
    {
        int age =21;
        int year =2005;
        int quantity =1;

        double price =19.9;
        double temperature=-15.7;
        double gpa =9.0;

         char grade ='A';
         char symbol ='!';

        boolean isStudent =true;
        boolean forSale =false;
        boolean isOnline =true;

        String name ="Sai";
        String food ="Biriyani";
        String email ="Soul123@gamil.com";
        String car ="BMW";
        String color ="blue";



        System.out.println("My car is"+" "+ car);
        System.out.println("Your choice is"+" "+ color+" "+car);

        if(forSale) {
            System.out.println("There is a"+" " + car +" "+ "for sale");
        }
            else{
                System.out.println("The  "+ car +" "+ "is  for sale");
            }


    }
}