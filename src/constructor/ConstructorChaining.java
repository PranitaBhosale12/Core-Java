package constructor;

public class ConstructorChaining {

    ConstructorChaining(){
        this(11);//we can call only one constructor at a time
        System.out.println("This is 0 Parameterized Constructor ");
    }
    ConstructorChaining(int id){
        this(10,20);
        System.out.println("This is 1 parameterized Constructor ");
    }
    ConstructorChaining(int a , int b){

        System.out.println("This is 2 Parameterized Comstructor ");
    }

    public static void main(String[] args) {
        ConstructorChaining c1 = new ConstructorChaining();//0 parameterized constructor is calling here
    }
}

