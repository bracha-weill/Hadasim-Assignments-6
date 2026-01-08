package calculator;

//מחלקה שתקבל את המחרוזת ותחזיר את התוצאה
//המחלקה מכילה מופע של ולידציה על הקלט ומופע של חישובים ותשלח אליהם לטפל כל אחת בתחום שלה

public class Calculator {

    private ValidInput validation;
    private CalcOperations operations;

    public double calculate(String str){
        //לפני התחלת החישוב מסירים רווחים
        validation = new ValidInput();
        str = validation.handleSpaces(str);
        //בדיקה שאין חילוק באפס-אם יש מחזיר שגיאה
        validation.divByZero(str);
        
        operations = new CalcOperations();
        double result = operations.calc(str);
        return result;
    }
}
