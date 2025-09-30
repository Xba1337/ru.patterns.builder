package builder;

import java.util.ArrayList;
import java.util.List;

public class PollQuestion {

    private final String title;
    private final int minAnswer;
    private final int maxAnswer;
    private final List<String> answers;

    private PollQuestion(PollQuestionBuilder builder) {
        this.title = builder.title;
        this.minAnswer = builder.minAnswer;
        this.maxAnswer = builder.maxAnswer;
        this.answers = builder.answers;
    }

    public static class PollQuestionBuilder {
        private final Poll.PollBuilder pollBuilder;
        private String title;
        private int minAnswer;
        private int maxAnswer;
        private List<String> answers = new ArrayList<>();

        public PollQuestionBuilder(Poll.PollBuilder pollBuilder) {
            this.pollBuilder = pollBuilder;
        }

        public PollQuestionBuilder withTitle(String title) {
            this.title = title;
            return this;
        }

        public PollQuestionBuilder withMinAnswer(int minAnswer) {
            this.minAnswer = minAnswer;
            return this;
        }

        public PollQuestionBuilder withMaxAnswer(int maxAnswer) {
            this.maxAnswer = maxAnswer;
            return this;
        }

        public PollQuestionBuilder withAnswerVariant(String answerVariant) {
            answers.add(answerVariant);
            return this;
        }

        public Poll.PollBuilder and() {
            pollBuilder.addQuestions(new PollQuestion(this));
            return pollBuilder;
        }
    }

    public String getTitle() {
        return title;
    }

    public int getMinAnswer() {
        return minAnswer;
    }

    public int getMaxAnswer() {
        return maxAnswer;
    }

    public List<String> getAnswers() {
        return answers;
    }
}
