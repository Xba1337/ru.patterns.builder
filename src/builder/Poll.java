package builder;

import java.util.ArrayList;
import java.util.List;

public class Poll {

    private final String pollName;
    private final List<PollQuestion> pollQuestionList;

    private Poll(PollBuilder builder){
        this.pollName = builder.pollName;
        this.pollQuestionList = builder.pollQuestionList;
    }

    public static PollBuilder builder(){
        return new PollBuilder();
    }

    public static class PollBuilder{

        private String pollName;
        private List<PollQuestion> pollQuestionList = new ArrayList<>();

        public PollBuilder withPollName(String pollName){
            this.pollName = pollName;
            return this;
        }

        public PollQuestion.PollQuestionBuilder pollQuestion(String title){
            return new PollQuestion.PollQuestionBuilder(this).withTitle(title);
        }

        public PollQuestion.PollQuestionBuilder oneVariantPollQuestion(String title){
            return new PollQuestion.PollQuestionBuilder(this)
                    .withTitle(title)
                    .withMinAnswer(1)
                    .withMaxAnswer(1);
        }

        public PollBuilder yesNoPollQuestion(String title){
            return new PollQuestion.PollQuestionBuilder(this)
                    .withTitle(title)
                    .withMinAnswer(1)
                    .withMaxAnswer(1)
                    .withAnswerVariant("Yes")
                    .withAnswerVariant("No")
                    .and();
        }

        public PollQuestion.PollQuestionBuilder noAnswerPollQuestion(String title){
            return new PollQuestion.PollQuestionBuilder(this)
                    .withTitle(title)
                    .withMinAnswer(0);
        }

        public Poll build() {
            return new Poll(this);
        }

        public void addQuestions(PollQuestion pollQuestion){
            this.pollQuestionList.add(pollQuestion);
        }
    }

    public String getPollName() {
        return pollName;
    }

    public List<PollQuestion> getPollQuestionList() {
        return pollQuestionList;
    }

    @Override
    public String toString() {
        return "builder.Poll{" +
                "pollName='" + pollName + '\'' +
                ", pollQuestionList=" + pollQuestionList +
                '}';
    }
}
