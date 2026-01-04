package calculator;

//מחלקה שמטפלת בשגיאות קלט
public class ValidInput {
    //פונקציה שמסירה רווחים
    public String handleSpaces(String str){
        return str.replaceAll("\\s", "");
    }
    //פונקציה שמחזירה שגיאה אם יש חילוק ב0
    public void divByZero(String str){
        for(int i=0; i<str.length()-1; i++){
            if(str.charAt(i)=='/' && str.charAt(i+1)=='0')
                throw new ArithmeticException("Cannot divide by zero");
        }
    }
}
