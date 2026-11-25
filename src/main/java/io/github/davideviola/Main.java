package io.github.davideviola;

import io.github.davideviola.controller.ApplicationController;

public class Main {

    public static void main(String[] args) {
        ApplicationController applicationController = new ApplicationController();
        applicationController.start();
    }
}