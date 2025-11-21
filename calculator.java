import java.io.*;
class calculator{
    public static void main(String[] args){
        int a,b;
        char opr;
     a=Integer.parseInt(args[0]);
     opr=args[1].charAt(0);
     b=Integer.parseInt(args[2]);
     switch(opr){
        case '+':System.out.println("sum="+(a+b)); break;
        case '-':System.out.println("Diff="+(a>b?a-b:b-a)); break;
        case '*':System.out.println("mul="+(a*b)); break;
        case '/':System.out.println("Div="+(a/b));break;
        default:System.out.println("INVALID");
     }
    }
}