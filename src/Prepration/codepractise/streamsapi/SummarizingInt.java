package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class SummarizingInt {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        IntSummaryStatistics resul = list.stream().collect(Collectors.summarizingInt(i-> i));
        System.out.println(resul);
        summaryStatisticsOps();
    }

    private static void summaryStatisticsOps() {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
       int max = list.stream().mapToInt(Integer::intValue).summaryStatistics().getMax();
       double avg = list.stream().mapToInt(Integer::intValue).summaryStatistics().getAverage();
        System.out.println("Max: "+max);
        System.out.println("Avg: "+avg);
    }
}
