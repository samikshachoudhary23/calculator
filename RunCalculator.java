public class RunCalculator {
    public static void main(String[] args) {
        viewscalculator view = new viewscalculator();      
        modelscalculator model = new modelscalculator();        
        new calculatorcontroller(view, model);    
    }
}
