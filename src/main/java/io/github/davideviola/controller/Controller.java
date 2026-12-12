package io.github.davideviola.controller;

import io.github.davideviola.exception.ApplicationException;

public interface Controller {

    void start() throws ApplicationException;
}
