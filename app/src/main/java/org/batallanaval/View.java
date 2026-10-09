package org.batallanaval;

public interface View {

    String requestInput(String message);

    void showMessage(String message);

    void showError(String error);

    void showWelcomeMessage();

    void showExitMessage();

    void showVersionMenu();
    
}
