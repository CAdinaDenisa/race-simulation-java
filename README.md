# 🏎️ Multithreaded Race Track Simulation — Java Threads Project

##  Overview

This project is a multithreaded race simulation developed as part of a university Java Programming course.  
The goal was to understand thread creation, synchronization mechanisms, and coordination between concurrent tasks by building a small race game.

---

## 🧵 Key Concepts Implemented

### Thread Creation and Execution
The project explores how threads are started and managed in Java by simulating independent car behaviour during the race.

### Semaphore Synchronization
A semaphore-like mechanism is used to control when the race begins.  
Cars wait until the signal turns "green", ensuring synchronized start conditions.

### Thread Coordination using `join()`
The race logic integrates multiple threads so that events occur in sequence:
- start signal
- race execution
- finish detection

### Sound Integration
A sound effect is played when the race begins and stops when all cars finish.

### Timer Thread
A dedicated timer thread measures race duration by incrementing a counter periodically until the race ends

---

## 🧪 Course Context
The base lab description and diagrams were provided as part of a university assignment.



![Image](/docs/semaphor.png)


![Image](/docs/race.png)

