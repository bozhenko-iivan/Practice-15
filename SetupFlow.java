package ua.university;

public class SetupFlow {
    @Step(order = 2)
    private void initDatabase() {
        System.out.println("Init database");
    }

    @Step(order = 1)
    public void loadConfig() {
        System.out.println("Load config");
    }

    @Step(order = 3)
    protected void startServer() {
        System.out.println("Starting server");
    }

    public String invalidStepMethod(int param) {
        return "Invalid";
    }
}