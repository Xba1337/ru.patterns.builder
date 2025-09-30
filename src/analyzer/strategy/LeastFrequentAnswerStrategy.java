package analyzer.strategy;

import analyzer.QuestionStatistics;

import java.util.List;
import java.util.Map;

public class LeastFrequentAnswerStrategy implements AnalyzeStrategy {

    @Override
    public void makeAnalyze(List<QuestionStatistics> questionStatisticsList) {
        System.out.println(("=").repeat(5) + "Least Frequent Analyze" + ("=").repeat(5));
        for (QuestionStatistics questionStatistics : questionStatisticsList) {
            System.out.printf("For question: %s", questionStatistics.getQuestionTitle());
            System.out.println();

            Map<String, Integer> selectedVariantsCount = questionStatistics.getSelectedVariantsCount();
            String variantOfChoosWithMinVotes = "";
            Integer minVotes = Integer.MAX_VALUE;
            for (Map.Entry<String, Integer> entry : selectedVariantsCount.entrySet()) {
                Integer numberOfVotes = entry.getValue();
                if (numberOfVotes < minVotes) {
                    minVotes = numberOfVotes;
                    variantOfChoosWithMinVotes = entry.getKey();
                }
            }
            if (minVotes == -1) {
                System.out.println("No variants selected"  + "\n");
            }
            else {
                System.out.println("the most unpopular variant: " + variantOfChoosWithMinVotes);
                System.out.println("with the number of the votes : " + minVotes  + "\n");
            }
        }
        System.out.println(("=").repeat(5) + "Least Frequent Analyze" + ("=").repeat(5) + "\n");
    }
}
