class Employee_Class{
int age;
String name;
Float salary;
void insertRecord(int a, String n,float s){
age=a;
name=n;
salary=s;
}
void displayInfo(){
    System.out.println(age+" "+name+" "+salary);
}
}
class TestEmployee{
public static void main(String args[]){
 System.out.println("Age Name Salary");

Employee_Class e1=new Employee_Class();
Employee_Class e2=new Employee_Class();
Employee_Class e3=new Employee_Class();

e1.insertRecord(18,"Neeta",50000);
e2.insertRecord(18,"Parth",60000);
e3.insertRecord(20,"Mita", 20000);

e1.displayInfo();
e2.displayInfo();
e3.displayInfo();
}
}
