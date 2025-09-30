package analyzer.strategy;

import analyzer.QuestionStatistics;

import java.util.List;

public interface AnalyzeStrategy {
    void makeAnalyze(List<QuestionStatistics> questionStatisticsList);
}
