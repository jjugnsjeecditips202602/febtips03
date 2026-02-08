package io.github.futokiyo.febtips03.task;

import jakarta.enterprise.context.RequestScoped;


@RequestScoped
public class Learn {
    private String msg;


    public void prepare() {
    	System.out.println("準備する");
    }

    public void study() {
        this.prepare();
        System.out.println("勉強する");
    }
}
