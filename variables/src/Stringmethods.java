import java.util.*;

class Stringmethods{
    public static void main(String args[]){

        String name ="Password";

        //int length = name.length();
        //char letter = name.charAt();
        //int index = name.indexOf("i");
       //int lastIndex = name.lastIndexOf("O");

        //name = name.toUpperCase();
        //name = name.toLowerCase();
        //name = name.trim();
        //name = name.replace("S", "a");

        /*
        if(name.isEmpty()){
            System.out.println("Your name is empty");
        }
        else{
            System.out.println("Hello " + name);
        }

        System.out.println();
        */
         /*
        if(name.contains(" ")){
            System.out.println("Your name contains a space");
        }
        else{
            System.out.println("Your name doesn't contain any spaces");
        }

          */

        if(name.equalsIgnoreCase("password")){
            System.out.println("Your name can't be password");

        }
        else{
            System.out.println("Hello " + name);
        }



    }
}