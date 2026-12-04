package jan.jan.trouble_ticket_service.repository;

public interface DatabaseSequenceRepository {

    boolean isSequencePresent(String name);

    void createSequenceIfNotExist(String name,
                                  long initialValue,
                                  long incrementBy,
                                  long cacheSize);

    long getNextSequenceValue(String name);

}
