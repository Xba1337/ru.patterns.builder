package analyzer.strategy;

import analyzer.QuestionStatistics;

import java.util.List;
import java.util.Map;

public class FullCountStrategy implements AnalyzeStrategy {

    @Override
    public void makeAnalyze(List<QuestionStatistics> questionStatisticsList) {
        System.out.println(("=").repeat(5) + "Full Count Analyze" + ("=").repeat(5));
        for (QuestionStatistics questionStatistics : questionStatisticsList) {
            System.out.printf("For question: %s", questionStatistics.getQuestionTitle());
            System.out.println();

            int numberOfVoted = questionStatistics.getUserSelectedVariantsCount().size();

            for (Map.Entry<String, Integer> entry : questionStatistics.getSelectedVariantsCount().entrySet()) {
                System.out.println("Variant: " + entry.getKey());
                System.out.println("Voted " + entry.getValue() + " out of " + numberOfVoted + "\n");
            }
        }
        System.out.println(("=").repeat(5) + "Full Count Analyze" + ("=").repeat(5) + "\n");
    }
}
