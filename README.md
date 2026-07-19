# BoredOS 🥱

A lightweight, terminal-based operating system simulation written in Java. BoredOS mimics a classic Unix/Linux CLI environment, featuring a command loop, input parsing, and an extensible architecture for simulating system subsystems.

## 🚀 Features

* **Interactive Shell**: Continuous Read-Eval-Print Loop (REPL) simulating a terminal prompt.
* **Extensible Command Map**: Uses a clean lookup architecture instead of messy switch-cases, making it easy to add new commands.
* **State Management**: Tracks current system state, paths, and runtime flags.

## 🛠️ Prerequisites

* **Java Development Kit (JDK)**: Version 8 or higher.
* Any terminal emulator or IDE console.

## 📦 Getting Started

### 1. Clone or Download
Save the source code into a file named `BoredOS.java`.

### 2. Compilation
Compile the program using the Java compiler from your terminal:
```bash
javac BoredOS.java
```

### 3. Execution
Launch the simulation:
```bash
java BoredOS
```

## ⌨️ Built-in Commands

| Command | Description |
| :--- | :--- |
| `help` | Lists all currently registered commands. |
| `pwd` | Prints the simulated current working directory. |
| `exit` | Gracefully shuts down the system loop. |

## 🏗️ Project Architecture

The core of BoredOS relies on three main components:
1. **The Bootstrapper**: Initializes system configurations and registers functional command maps.
2. **The Shell Loop**: Listens for continuous system inputs and splits strings cleanly into arguments using Regex patterns.
3. **The Dispatcher**: Matches tokenized user strings to their respective execution methods safely.

## 🤝 Contributing

Got bored? Add a feature! Feel free to fork this project and submit a pull request.
