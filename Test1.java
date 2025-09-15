public class Test1{
    public static void main(String[] args) {
        
       Alma obj = new Armud();
       obj.show();
       
    }
}
class Alma{
public void show(){
    System.out.println("This is alma show");
}


}
class Armud extends Alma{
    public void show(){
        System.out.println("This is class Armud and inside it show method ");
    }
}

class heyva extends Armud{
public void show(){
        System.out.println("This is heyva class show");
    }
}

class nar{
    public void show(){
        System.out.println("This is nar class show");
    }
}