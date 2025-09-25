import java.util.List;

public class PollFillingData {

    private final String username;
    private final List<PollQuestion> responses;

    public PollFillingData(String username, List<PollQuestion> responses) {
        this.username = username;
        this.responses = responses;
    }

    public String getUsername() {
        return username;
    }

    public List<PollQuestion> getResponses() {
        return responses;
    }
}
