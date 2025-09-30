package util;

import builder.PollQuestion;

import java.util.List;

public class PollQuestionResponse {

    private final PollQuestion pollQuestion;
    private final List<String> selectedVariant;

    public PollQuestionResponse(PollQuestion pollQuestion, List<String> selectedVariant) {
        this.pollQuestion = pollQuestion;
        this.selectedVariant = selectedVariant;
    }

    public PollQuestion getPollQuestion() {
        return pollQuestion;
    }

    public List<String> getSelectedVariant() {
        return selectedVariant;
    }
}
