package com.example.universityapp.model;

public enum StudyProfile {
    MEDICINE("Медицина"),
    ENGINEERING("Инженерия"),
    LAW("Юриспруденция"),
    MATHEMATICS("Математика"),
    PHYSICS("Физика"),
    LINGUISTICS("Лингвистика"),
    COMPUTER_SCIENCE("Информатика");

    private final String profileName;

    StudyProfile(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileName() {
        return profileName;
    }
}