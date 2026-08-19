package day3java;

public class std {
        String name;
        std(String name) {this.name=name;}
        void display(){System.out.println("The student name is "+ this.name);}


        public static void main(String[] args)
        {
            new std("Hari").display();
        }
    }