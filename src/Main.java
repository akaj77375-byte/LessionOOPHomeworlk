//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] a={"LESSION,","SESSION,","ENGLISH"};
MyClass myClass=new MyClass("MAHINA","AKRAMOVA",15,"SUSHI");
MyClass myClass1=new MyClass("MAHINA","AKRAMOVA",15, a,"SUSHI");
        System.out.println("IMY: "+myClass.name+"\nFAMILIA: "+myClass.lastname+"\nJASHI: "+myClass.age);
        System.out.print("SHET POSISHENIY: ");
        for (String b:myClass1.skolkarashodil){
            System.out.print(b+" ");
        }
        System.out.println("\nLUBIMAI EDA: "+myClass1.food);


        System.out.println();



        System.out.println("IMY: "+myClass.name+"\nFAMILIA: "+myClass.lastname+"\nJASHI: "+myClass.age+"\nLUBIMAYA EDA: "+myClass.food);
    }
}