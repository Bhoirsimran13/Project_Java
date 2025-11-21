public class Method_overload {
    
   public void calculate(int r){
    System.out.println("Area of Circle: " + (3.14 * r * r));
   }
   public void calculate(Float rad){
    System.out.println("Circumference of Circle: " + (2*3.14*rad));
   }
   public void calculate(int b,int h){
      System.out.println("Area of Triangle: " + (0.5 * b * h)); 

   }

   public static void main(String args[]){
      Method_overload m = new Method_overload();   
      m.calculate(5);
      m.calculate(12.0f);
      m.calculate(2, 5);
   }

}
