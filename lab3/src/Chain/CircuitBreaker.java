package Chain;

public interface CircuitBreaker {
    void setNext(CircuitBreaker nextBreaker);
    void handleSurge(int amperage);
}



