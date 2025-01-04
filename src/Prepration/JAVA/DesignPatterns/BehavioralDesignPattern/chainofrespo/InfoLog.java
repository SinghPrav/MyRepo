package Prepration.JAVA.DesignPatterns.BehavioralDesignPattern.chainofrespo;

public class InfoLog extends LoggerProcessor{
    InfoLog(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }
    @Override
    public void log(int logLevel, String msg) {
        if(logLevel == INFO) {
            System.out.println("INFO:  "+ msg);
        }
        super.log(logLevel, msg);
    }
}
