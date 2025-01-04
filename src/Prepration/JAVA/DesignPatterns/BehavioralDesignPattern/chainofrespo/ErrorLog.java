package Prepration.JAVA.DesignPatterns.BehavioralDesignPattern.chainofrespo;

public class ErrorLog extends  LoggerProcessor{
    ErrorLog(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }

    @Override
    public void log(int logLevel, String msg) {
        if(logLevel == ERROR) {
            System.out.println("ERROR:  "+ msg);
        }
        super.log(logLevel, msg);
    }
}
