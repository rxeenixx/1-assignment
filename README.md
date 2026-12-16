# CS 2155 Assignment 1 — Petri Dish Simulation

Author: Dilyara Sailaubay (SE-2628)

1. Overview
A Java simulation of microbes inside a petri dish (`Microbe` and `PetriDish`), modeling energy, size, generation, feeding, metabolism, division, and simulation ticks.

2. Class Design & Architecture
- `Microbe`: encapsulates identity (`name`, `species`), state (`energy`, `size`, `generation`, `alive`), and behaviors (`eat`, `live`, `divide`, `isAlive`).
- `PetriDish`: manages a fixed-capacity array of `Microbe` instances (`label`, `slots`, `count`) with `add`, `feedAll`, `tick`, `removeDead`, and summary statistics.

![Class Diagram](docs/classes.png)

3. How to Compile and Run
Compile from the project directory (without `package` declarations):

```bash
javac -d out src/*.java
java -cp out PetriTests
java -cp out Main

4. Test & Simulation Output
Unit / Behavior Tests (PetriTests)![PetriTests Output](Снимок экрана 2026-12-16 183723.png)
Simulation Run (Main)![Main Simulation Output](Снимок экрана 16 12 2026 183946.png)

5. Notes & Limitations
Fixed capacity dish array; dead microbes are removed during cleanup/tick steps.

Energy, size, and constructor inputs are validated against invalid or negative values.

AI Assistance Disclosure: AI tools (Gemini) were used for debugging compilation issues, structuring test cases, and formatting documentation.
