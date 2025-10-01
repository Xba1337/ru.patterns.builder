package analyzer.strategy;

import analyzer.PollAnalyzer;
import util.PollFillingData;

import java.util.List;

public class PollAnalyzerProxy extends PollAnalyzer {

    private final PollAnalyzer delegate;

    public PollAnalyzerProxy(PollAnalyzer delegate) {
        super(null);
        this.delegate = delegate;
    }

    @Override
    public void analyzePoll(List<PollFillingData> pollFillingDataList) {
        String analyzeType = delegate.getClass().getSimpleName();
        System.out.println(("*").repeat(5)
                + "Starting analyze poll by strategy: "
                + analyzeType + ("*").repeat(5));
        long startCalculationTime = System.currentTimeMillis();
        delegate.analyzePoll(pollFillingDataList);
        long endCalculationTime = System.currentTimeMillis();
        System.out.println(("*").repeat(5)
                + "Ending analyze poll by strategy: "
                + analyzeType + ", totalAnalyzeTime: " + (endCalculationTime - startCalculationTime) + " ms"
                + ("*").repeat(5) + "\n");
    }

    @Override
    public void changeAnalyzerStrategy(AnalyzeStrategy strategy) {
        delegate.changeAnalyzerStrategy(strategy);
    }
}
