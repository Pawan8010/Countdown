public class opps{
   
    public static void main(String[] args) {
        Pen p1=new Pen();
        p1.setColor("pink");
        System.out.println(p1.color);
        p1.settip(10);
        System.out.println(p1.tip);
        
       
    }
     static class Pen{
        int tip;
        String color;

        void settip(int newtip){
            tip=newtip;
        }
        
        void setColor(String newcolor ){
            color=newcolor;
        }
    

     }
}