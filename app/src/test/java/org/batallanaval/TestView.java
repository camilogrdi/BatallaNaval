package org.batallanaval;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestView implements View {
    private Queue<String> inputs = new LinkedList<>();
    public List<String> errors = new ArrayList<>();

    private GameModel model;    

    public TestView(GameModel model) {
        this.model = model;
    }

    public void enqueueInput(String input) {
        inputs.add(input);
    }

    public boolean capturedError(String error) {
        for (String err : errors) {
            if (err.contains(error)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String requestInput(String message) {
        if (inputs.isEmpty()) {
            throw new IllegalStateException("No more inputs for this test");
        }
        return inputs.poll();
    }

    @Override
    public void showMessage(String message) {

    }

    @Override
    public void showError(String error) {
        errors.add(error);
    }

    @Override
    public void showWelcomeMessage() {
        
    }

    @Override
    public void showExitMessage() {
        
    }

    @Override
    public void showVersionMenu() {
        
    }
    
}
