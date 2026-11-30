class Computer{
    public void playMusic(){
        System.out.println("Music Playing..");
    }

    public String getMeAPen(int cost){
        if(cost >= 10)
            return "Pen";
        else
            return "Nothing found.";
    }
}

public class Demo {
    public static void main (String a[]){
        System.out.println("Hi");

        Computer com = new Computer();
        com.playMusic();
        String obj = com.getMeAPen(0);
        System.out.println(obj);
    }
}