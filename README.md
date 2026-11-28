# Java-Advanced-Topics-Exam-2025-2026-Lap-Timing-Analyzer-Client-Server-Unique-Numbers
Solutions for the Advanced Topics in Programming – Java Library exam (University of Peloponnese, Summer 2025–2026): Q1 focuses on Time and LapTiming with LinkedList and Map collections for running pace analysis; Q2 implements a Maven Client–Server pair exchanging random integers and returning unique sorted numbers.

# Advanced Topics in Programming – Java Library (July 2026 Exam)

This repository contains the solutions developed during the **Advanced Topics in Programming – Java Library** (*Προηγμένα Θέματα Προγραμματισμού – Βιβλιοθήκη της Java*) examination at the Department of Informatics and Telecommunications, **University of Peloponnese**, held in **July 2026** (8/7/2026).

## Repository Structure

```text
Java/
├── Q1/
│   └── src/
│       ├── Time.java
│       ├── LapTiming.java
│       └── App.java
└── Q2/
    ├── pom.xml
    ├── Client/
    │   ├── pom.xml
    │   └── src/main/java/gr/uop/Client.java
    └── Server/
        ├── pom.xml
        └── src/main/java/gr/uop/Server.java

Question 1: Distance Runner Lap Timing & Pace Analysis (Q1)

An object-oriented Java solution designed to record and analyze lap durations for a distance runner:

    Time Class: Represents a timestamp or time interval (hours, minutes, seconds), including static subtract() and add() methods, ascending comparison support, and an equals() method.

    LapTiming Class: Manages lap start (setStart()), end (setEnd()), and cached duration (getDuration()), computing the duration only when the start or end time is updated.

    App (main):

        Simulates 20 laps starting from 00:00:00, generating each subsequent timestamp by adding a random number of seconds between 50 and 70.

        Stores lap timings in a LinkedList<> and prints the cumulative time along with the last three lap durations (via an Iterator) after each lap.

        Maps lap durations to lap numbers in a Map<> and prints the distribution in ascending order of duration (e.g., 00:00:60 -> {4, 5, 6}).

Question 2: Client–Server Unique Integer Processing (Q2)

A multi-module Maven project implementing a Client and Server pair:

    Workflow:

        The Client sends the target count num of unique integers to the Server.

        The Client generates and sends random integers in [0, 2 * num).

        For each received integer, the Server checks whether it has already been received, responding with 0 if it already exists or 1 if it is newly stored.

        Once num distinct integers are collected, the Server responds with 2 and sends back a string containing all collected numbers sorted in descending order, which the Client displays on screen.
