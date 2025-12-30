package org.local.fx.academy.model;

import java.util.UUID;

public class Cours {
    private UUID id;
    private String code;
    private String intitule;
    private String description;

    public Cours() {
    }

    public Cours(UUID id, String code, String intitule, String description) {
        this.id = id;
        this.code = code;
        this.intitule = intitule;
        this.description = description;
    }

    public Cours(String code, String intitule, String description) {
        this.code = code;
        this.intitule = intitule;
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return this.intitule;
    }
}