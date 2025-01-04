package Prepration.JAVA.DesignPatterns.BehavioralDesignPattern.chainofrespo;

public class ChainOfResponsibility {
    public static void main(String[] args) {
        LoggerProcessor loggerProcessor = new InfoLog(new DebugLog(new ErrorLog(null)));
        loggerProcessor.log(LoggerProcessor.ERROR, "Check Error");
        loggerProcessor.log(LoggerProcessor.DEBUG, "Debug log");
        loggerProcessor.log(LoggerProcessor.INFO, "Info log");
    }
}
