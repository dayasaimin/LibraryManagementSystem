import java.util.ArrayList;

public class RequestProcess {

    static ArrayList <Request> requests;

    public RequestProcess()
    {
        requests = new ArrayList<>();
    }
    // adding a hold req.
    public void addHoldRequest(Request rq)
    {
        requests.add(rq);
    }
    // removing a hold req.
    public void removeHoldRequest()
    {
        if(!requests.isEmpty())
        {
            requests.remove(0);
        }
    }
}
