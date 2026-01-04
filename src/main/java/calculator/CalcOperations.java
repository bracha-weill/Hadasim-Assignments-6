package calculator;

import java.util.Stack;

public class CalcOperations {
    
    public double calc(String s) {

        Stack<Double> numbers = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < s.length(); ) {
            char c = s.charAt(i);

            // ===== מספר (כולל שלילי) =====
            if (Character.isDigit(c) || c == '.' ||
                (c == '-' && (i == 0 || isOperator(s.charAt(i - 1))))) {

                int j = i + 1;
                while (j < s.length() &&
                        (Character.isDigit(s.charAt(j)) || s.charAt(j) == '.')) {
                    j++;
                }

                double num = Double.parseDouble(s.substring(i, j));
                numbers.push(num);
                i = j;
            }
            // ===== אופרטור =====
            else {
                while (!ops.isEmpty() &&
                        precedence(ops.peek()) >= precedence(c)) {
                    calculate(numbers, ops);
                }
                ops.push(c);
                i++;
            }
        }

        while (!ops.isEmpty()) {
            calculate(numbers, ops);
        }

        return numbers.pop();
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    private void calculate(Stack<Double> nums, Stack<Character> ops) {
        double b = nums.pop();
        double a = nums.pop();
        char op = ops.pop();

        switch (op) {
            case '+': nums.push(a + b); break;
            case '-': nums.push(a - b); break;
            case '*': nums.push(a * b); break;
            case '/': nums.push(a / b); break;
        }
    }
}
    
//     -----הפתרון ברקורסיה --------
// public double calc(String str){
//         //מעבר על כל תו במחרוזת
//         for(int i=0; i<str.length(); i++){
//             char c = str.charAt(i);
//             //דבר ראשון מבצעים כפל או חילוק
//             if(c == '*' || c == '/'){
//                 double left[] = left(str, i);
//                 double right[] = right(str, i);
//                 double result = (c == '*') ? left[0]*right[0] : left[0]/right[0];
//                 str = str.substring(0,(int)left[1])+result+str.substring((int)right[1]);
//                 return calc(str);
//             }
//         }
//         boolean firstTime = true;
//         int startIndex = 0;
//         double result = 0;
//         for(int i=0; i<str.length(); i++){
//             char c = str.charAt(i);
//             if(c == '+' || c == '-'){
//                 if(firstTime){
//                     result = Double.parseDouble(str.substring(0,i));
//                     firstTime = false;
//                 }
//                 else{
//                     double number = Double.parseDouble(str.substring(startIndex,i));
//                     result = (c == '+') ? result+number : result-number;
//                 }
//                 startIndex = i+1;
//             }
//         }
//         double lastNumber = Double.parseDouble(str.substring(startIndex));
//         result = (str.charAt(startIndex - 1) == '+')
//         ? result + lastNumber
//         : result - lastNumber;
//         return result;
//     }
//     //פונקציות ימין ושמאל שמחזירות מערך
//     //האיבר הראשון מחזיר מספר עשרוני שאיתו צריך לעשות את הפעולה החשבונית
//     //האיבר השני מחזיר את האינדקס שבו מתחיל/מסתיים המספר
//     private double[] left(String str, int index){
//         int i=index-1;
//         while( i>=0 && Character.isDigit(str.charAt(i))) i--;
//         return new double[]{Double.parseDouble(str.substring(i+1,index)),i+1};
//     }
//     private double[] right(String str, int index){
//         int i=index+1;
//         while( i<str.length() && Character.isDigit(str.charAt(i))) i++;
//         return new double[]{Double.parseDouble(str.substring(index+1,i)),i};
//     }
    
// }