package com.example.flyrankw2taskapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Task {
    private Long id;
    private String title;
    private boolean done;
    public Task() {}

    public Task(Long id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

}
