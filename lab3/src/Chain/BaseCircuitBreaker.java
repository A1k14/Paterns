package Chain;

abstract class BaseCircuitBreaker implements CircuitBreaker {
    private CircuitBreaker nextBreaker;

    @Override
    public void setNext(CircuitBreaker nextBreaker) {
        this.nextBreaker = nextBreaker;
    }

    protected void passToNext(int amperage) {
        if (this.nextBreaker != null) {
            this.nextBreaker.handleSurge(amperage);
        } else {
            System.out.println("Критична аварія: Ланцюг вичерпано, загроза " + amperage + "А не оброблена.");
        }
    }
}
