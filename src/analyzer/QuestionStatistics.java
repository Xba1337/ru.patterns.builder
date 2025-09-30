package analyzer;

import java.util.Map;

public class QuestionStatistics {
    private String questionTitle;
    private Map<String, Integer> selectedVariantsCount;
    private Map<String, Integer> userSelectedVariantsCount;

    public QuestionStatistics(String questionTitle, Map<String, Integer> selectedVariantsCount, Map<String, Integer> userSelectedVariantsCount) {
        this.questionTitle = questionTitle;
        this.selectedVariantsCount = selectedVariantsCount;
        this.userSelectedVariantsCount = userSelectedVariantsCount;
    }

    public Map<String, Integer> getSelectedVariantsCount() {
        return selectedVariantsCount;
    }

    public String getQuestionTitle() {
        return questionTitle;
    }

    public Map<String, Integer> getUserSelectedVariantsCount() {
        return userSelectedVariantsCount;
    }
}
