package org.batallanaval;

public interface Subject {
    
    void registerObserver(Observer o);

    void notifyObserver();
}
