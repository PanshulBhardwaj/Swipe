# SwipeBait 🚀

**SwipeBait** is an interactive Java desktop application that implements a modern "card-swiping" interface[cite: 1]. Inspired by popular mobile UI patterns, this prototype allows users to quickly evaluate a deck of items using intuitive "Like" and "Dislike" actions[cite: 1].

---

## 🌟 Key Features

*   **Card-Based UI**: A clean, focused interface presenting one item at a time to minimize cognitive load[cite: 1].
*   **Dynamic Data Stack**: Seamlessly cycles through titles, descriptions, and item counters (e.g., "Card 1 of 6")[cite: 1].
*   **Action History**: Tracks every interaction (Like/Dislike) in a real-time session log[cite: 1].
*   **State Management**: Automatically detects when the deck is empty, notifies the user, and safely disables controls[cite: 1].
*   **Professional Styling**: Utilizes custom borders and layout managers for a polished, centered desktop aesthetic[cite: 1].

---

## 🏗️ Software Architecture

The application follows a modular structure to separate data from the user interface[cite: 1]:

*   **UI Layer**: Built with Java Swing using `BoxLayout` and `BorderLayout`[cite: 1].
*   **Logic Layer**: Manages indexing, event handling, and UI refresh cycles[cite: 1].
*   **Data Layer**: Utilizes the Java Collections Framework (`ArrayList`) for in-memory storage[cite: 1].

---

## 🛠️ Technology Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java 17+ |
| **GUI Framework** | Java Swing |
| **Layouts** | AWT (Abstract Window Toolkit) |
| **Data Structures** | ArrayList & POJO (Plain Old Java Objects) |

---

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 17 or higher.
*   A terminal or an IDE (IntelliJ IDEA, Eclipse, etc.).

### Installation & Execution
1.  Navigate to your project directory in the terminal:
    ```bash
    cd "c:\Users\YourName\Desktop\javaswingpro"
    ```
2.  Compile the source code:
    ```bash
    javac SwipeApp.java
