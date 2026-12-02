package club.model;

public class FreezeLimitException extends Exception{
    public FreezeLimitException(int left) {
        super("Freeze limit exceeded: only " + left + " day(s) left");
    }
}