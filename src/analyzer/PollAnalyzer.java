package analyzer;

import analyzer.strategy.AnalyzeStrategy;
import util.PollFillingData;
import util.PollQuestionResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PollAnalyzer {
    private AnalyzeStrategy strategy;

    public PollAnalyzer(AnalyzeStrategy strategy) {
        this.strategy = strategy;
    }

    public void changeAnalyzerStrategy(AnalyzeStrategy strategy) {
        this.strategy = strategy;
    }

    public void analyzePoll(List<PollFillingData> pollFillingDataList) {
        List<QuestionStatistics> statistics = collectStatistics(pollFillingDataList);
        strategy.makeAnalyze(statistics);
    }

    private List<QuestionStatistics> collectStatistics(List<PollFillingData> pollFillingDataList) {
        Map<String, QuestionStatistics> statistics = new HashMap<>();

        for (PollFillingData pollFillingData : pollFillingDataList) {
            String username = pollFillingData.getUsername();

            List<PollQuestionResponse> responses = pollFillingData.getResponses();
            for (PollQuestionResponse pollQuestionResponse : responses) {
                String title = pollQuestionResponse.getPollQuestion().getTitle();
                statistics.putIfAbsent(title, new QuestionStatistics(
                        title,
                        new HashMap<>(),
                        new HashMap<>()
                ));

                Map<String, Integer> selectedVariantsCount = statistics.get(title).getSelectedVariantsCount();
                for(String selectedVariant : pollQuestionResponse.getSelectedVariant()){

                    selectedVariantsCount
                            .putIfAbsent(selectedVariant, 0);
                    selectedVariantsCount
                            .put(selectedVariant, selectedVariantsCount.get(selectedVariant) + 1);
                }

                Map<String, Integer> userSelectedVariantsCount = statistics.get(title).getUserSelectedVariantsCount();
                userSelectedVariantsCount.put(username, pollQuestionResponse.getSelectedVariant().size());

                QuestionStatistics questionStatistics = new QuestionStatistics(title, selectedVariantsCount, userSelectedVariantsCount);
                statistics.put(title, questionStatistics);
            }
        }
        return statistics.values().stream().toList();
    }
}
