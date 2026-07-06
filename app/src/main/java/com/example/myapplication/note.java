package com.example.myapplication;

public class note {
       //Attribute
       String title;
       String content;
       String createdDate;

       String ID;
       String Username;
       String email;
       String password;




       //Method
       void getSummary(){
            System.out.println(title+content+createdDate);
            //  System.out.println(title+":"+content+"("+createdDate+")");
            System.out.println(title);
            System.out.println(createdDate);


            System.out.println(ID+Username+email+password);
            System.out.println(email);
            System.out.println(password);


       }

}
