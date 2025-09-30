import analyzer.PollAnalyzer;
import analyzer.strategy.AnalyzeStrategy;
import analyzer.strategy.FullCountStrategy;
import analyzer.strategy.LeastFrequentAnswerStrategy;
import analyzer.strategy.MostFrequentAnswerStrategy;
import util.PollFillingData;
import util.PollFillingDataRandomizer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PollFillingDataRandomizer randomizer = new PollFillingDataRandomizer();

        List<PollFillingData> randomData = randomizer.createRandomPollFillingData();

        AnalyzeStrategy fullCountStrategy = new FullCountStrategy();
        AnalyzeStrategy leastFrequentStrategy = new LeastFrequentAnswerStrategy();
        AnalyzeStrategy mostFrequentStrategy = new MostFrequentAnswerStrategy();

        PollAnalyzer pollAnalyzer = new PollAnalyzer(fullCountStrategy);
        pollAnalyzer.analyzePoll(randomData);

        pollAnalyzer.changeAnalyzerStrategy(leastFrequentStrategy);
        pollAnalyzer.analyzePoll(randomData);

        pollAnalyzer.changeAnalyzerStrategy(mostFrequentStrategy);
        pollAnalyzer.analyzePoll(randomData);
    }
}