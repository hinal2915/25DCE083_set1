package club.model;
public interface Freezable {
    int MAX_FREEZE_DAYS=30;
    int freeze(int days) throws FreezeLimitException;
    int getFrozenDays();
    
}