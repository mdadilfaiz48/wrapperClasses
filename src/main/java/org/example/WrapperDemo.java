package org.example;

public class WrapperDemo {
    public static void main(String[] args) {
        //   Integer I1 = new Integer(10);
//       Integer I2 = new Integer(10);

        //   System.out.println(I1==I2);

//  better recommended to use value of method instead of constructor.***********************************
        // Integer I3 = Integer.valueOf(10);
        // Integer I4 = Integer.valueOf(10);
        //  System.out.println(I3==I4);

//        Float I = Float.valueOf(130);
//        System.out.println(I.byteValue());// these method applicable for all wrapper classes
//        System.out.println(I.intValue());//these method applicable for all wrapper classes.
//        System.out.println(I.floatValue());//these method applicable for all wrapper classes.
//        System.out.println(I.longValue());//these method applicable for all wrapper classes.
//        System.out.println(I.doubleValue());//these method applicable for all wrapper classes.
//        System.out.println(I.shortValue());//these method applicable for all wrapper classes.

// charValue() method************************************
//        Character ch =  Character.valueOf('a');
//        char c = ch.charValue();
//        System.out.println(c);

//        //********************** booleanValue() method ******************************
//        Boolean B = Boolean.valueOf(true);
//        boolean b = B.booleanValue();
//        System.out.println(b);
//
        //******************** parseXxx() method **************************
//            int i = Integer.parseInt("10");
//            double d = Double.parseDouble("10.5");
//            boolean b = Boolean.parseBoolean("true");
//        System.out.println(i);
//        System.out.println(d);
//        System.out.println(b);

//          int i = Integer.parseInt("1111",2);
//        System.out.println(i);
//

        //***************** toString() method *********************************
//            String s1 = Integer.toString(10);
//            String s2 = Character.toString('q');
//            String s3 = Boolean.toString(true);
//        System.out.println(s1);
//        System.out.println(s2);
//        System.out.println(s3);
//        String s = Integer.toString(15,2);
//        System.out.println(s);

        //****************************constructor in wrapper classes ***********************
//          Integer I1 = new Integer(10);
//          Integer I2 = new Integer("10");
//        System.out.println(I1+"------------"+I2);
//        Integer I3 = new Integer("ten");// NumberFormatException

//        Boolean x = new Boolean("yes");
//        Boolean y = new Boolean("no");
//        System.out.println(x);
//        System.out.println(y);
//        System.out.println(x.equals(y));

         //********************** utility method in java****************************
//          1.valueOf();
//          2.toString();
//          3.xxvalue();
//          4.parsexxx();


        // *********************wrapper classes in java**************************
         // wrapper class uses-----> If I want to convert primitive value to object then we should go for wrapper class Object
//           1.Integer
//            2.Character
//            3.Float
//            4.Double
//            5.Long
//            6.Boolean
//            7.Byte
    }

}


