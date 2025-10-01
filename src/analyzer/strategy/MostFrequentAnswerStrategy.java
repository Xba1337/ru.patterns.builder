package analyzer.strategy;

import analyzer.QuestionStatistics;

import java.util.List;
import java.util.Map;

public class MostFrequentAnswerStrategy implements AnalyzeStrategy{

    @Override
    public void makeAnalyze(List<QuestionStatistics> questionStatisticsList) {
        for (QuestionStatistics questionStatistics : questionStatisticsList) {
            System.out.printf("For question: %s", questionStatistics.getQuestionTitle());
            System.out.println();

            Map<String, Integer> selectedVariantsCount = questionStatistics.getSelectedVariantsCount();
            String variantOfChoosWithMaxVotes = "";
            Integer maxVotes = -1;
            for (Map.Entry<String, Integer> entry : selectedVariantsCount.entrySet()) {
                Integer numberOfVotes = entry.getValue();
                if (numberOfVotes > maxVotes) {
                    maxVotes = numberOfVotes;
                    variantOfChoosWithMaxVotes = entry.getKey();
                }
            }
            if (maxVotes == -1) {
                System.out.println("No variants selected"  + "\n");
            }
            else {
                System.out.println("The most popular variant: " + variantOfChoosWithMaxVotes);
                System.out.println("With the number of votes : " + maxVotes  + "\n");
            }
        }
    }
}
