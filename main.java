import java.util.*;
class Main{
    public static void main(String[] args) {
        int sum=0;
        String result;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Subjects");
        int noofSubjects=sc.nextInt();
        int marks[]=new int[noofSubjects];//initializing array
        System.out.println("Enter the marks of"+noofSubjects+"Subjects.Press enter to give marks for another subject");
        //entering marks
        for(int i=0;i<noofSubjects;i++){
            marks[i]=sc.nextInt();
        }//calculating sum
        for(int j=0;j<noofSubjects;j++){
            sum=sum+marks[j];
        }//generating result
        int percentage=sum/noofSubjects;
        //can also be written as
        //int percentage=(sum/noofSubjects*100)*100;
        System.out.println(percentage);
        if (percentage>=95){
            result="You scored 0 grade.Good job";
       }else if(percentage>90 && percentage<95){
        result="you scored A+ Good job";
       }
       else{
        result="You passed";
       }
       System.out.println(result);
    }
}