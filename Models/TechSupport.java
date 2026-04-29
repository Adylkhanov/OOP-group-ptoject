package Models;

import java.util.List;

public class TechSupport extends Employee {

    public List<TechRequest> viewRequests() {
        return null;
    }

    public void acceptRequest(TechRequest request) {}

    public void rejectRequest(TechRequest request) {}

    public void requestDone(TechRequest request) {}
}
