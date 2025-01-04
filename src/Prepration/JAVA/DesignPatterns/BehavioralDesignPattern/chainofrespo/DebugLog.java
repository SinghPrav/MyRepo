package Prepration.JAVA.DesignPatterns.BehavioralDesignPattern.chainofrespo;

public class DebugLog extends  LoggerProcessor {
    DebugLog(LoggerProcessor loggerProcessor) {
        super(loggerProcessor);
    }

    @Override
    public void log(int logLevel, String msg) {
        if(logLevel == DEBUG) {
            System.out.println("DEBUG:  "+ msg);
        }
        super.log(logLevel, msg);
    }
}
