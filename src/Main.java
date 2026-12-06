import javax.xml.validation.Validator;
import java.util.*;

class Node{
   bracket token;
    Node link;
}

class Stack{
    Node first;
    public void push(bracket token){
        Node node = new Node();
        node.token = token;
        node.link = first;
        first = node;
    }
    public bracket pop(){
        if(first == null){
            System.out.println("No code, Editor is empty");
        }
        bracket remove = first.token;
        first = first.link;
        return remove;
    }

    public boolean isEmpty() {
       return first == null;
    }
}


class bracket{
    private char brac;
    private int line;
    public bracket(char brac,int line){
        this.brac = brac;
        this.line = line;
    }

    public char getBrac() {
        return brac;
    }

    public int getLine() {
        return line;
    }
}

class Valid{
    private final Map<Character,Character> pairs;
    public Valid(){
        pairs = new HashMap<>();
        pairs.put('{','}');
        pairs.put('[',']');
        pairs.put('(',')');
        pairs.put('<','>');

    }
    public boolean check(String code){
        Stack stack = new Stack();
        String[] lines = code.split("\\R");

        for(int i =0; i< lines.length;i++){
            int lineno = i+1;
            String line = lines[i];
            for(char ch : line.toCharArray()){
                if(pairs.containsKey(ch)){
                    stack.push(new bracket(ch,lineno));
                }
                else if (pairs.containsValue(ch)) {
                    if(stack.isEmpty()){
                        System.out.println("Error at LineNumber: "+lineno+" Unexpected closing '"+ch+"'");
                        return false;
                    }
                    bracket lastb = stack.pop();
                    char expected = pairs.get(lastb.getBrac());
                    if(ch != expected){
                        System.out.println("Error at line " + lineno
                                + ": Expected '" + expected
                                + "' (for '" + lastb.getBrac()
                                + "' from line " + lastb.getLine()
                                + "), but found '" + ch + "'");
                        return false;
                    }

                    
                }

            }

        }
        if (!stack.isEmpty()){
            bracket unclosed = stack.pop();
            System.out.println("Error: Unclosed '" + unclosed.getBrac()
                    + "' opened at line " + unclosed.getLine());
            return false;

        }
        System.out.println("No Error! All the brackets matched are Valid");
        return true;
    }
}

public class Main{
    public void main(String[] args) {
        Valid validator = new Valid();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter code to Validate: (Type END in a new line at the end of the code.)");
        StringBuilder codeBuilder = new StringBuilder();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.equals("END")) {
                break;
            }
            codeBuilder.append(line).append("\n");
        }

        String code = codeBuilder.toString();
        validator.check(code);
    }
}