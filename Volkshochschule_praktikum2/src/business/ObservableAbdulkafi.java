package business;

public interface ObservableAbdulkafi {
    public void addObserver(ObserverAbdulkafi observer);
    public void removeObserver(ObserverAbdulkafi observer);
    public void notifyObservers();
}
