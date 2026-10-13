package org.batallanaval.resources;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.batallanaval.View;

public class TestView implements View {
    private Queue<String> inputs = new LinkedList<>();
    public List<String> errors = new ArrayList<>();
    public List<String> messages = new ArrayList<>();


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

    public boolean capturedMessage(String message) {
        for (String msg : messages) {
            if (msg.contains(message)) {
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
        messages.add(message);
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
