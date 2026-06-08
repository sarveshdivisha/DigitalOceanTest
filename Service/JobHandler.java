package DigitalOceanTest.Service;
public class JobHandler {

    public String execute(String payload) {

        if (payload.contains("fail")) {
            throw new RuntimeException("simulated failure");
        }

        return "processed-" + payload;
    }
}