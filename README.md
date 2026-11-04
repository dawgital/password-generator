# Desktop Password Generator

A small desktop app built in Java with Swing that generates random passwords and gives a quick strength rating for any password you type in.

This was an early learning project for core Java and GUI programming. It works, but it is not meant to be a production-grade security tool. See Known Limitations for the specifics.

---

## 🚀 Features
**Generate tab**
* Choose the password length
* Toggle uppercase letters, numbers, and special characters
* Strength indicator with a Strong/Weak rating
* One-click copy to the system clipboard

**Check tab**
* Type in any password to get a Strong/Weak rating with a colored progress bar

**Tech Stack & Concepts Mastered**
* Java
* Java Swing (UI)

---

## 📦 How to Run

### Option 1: Run the Executable (Recommended)
1. Go to the Releases page of this repository.
2. Download PasswordGenerator.jar.
3. With a recent Java runtime installed (Java 11 or newer), double-click the file, or run:

### Option 2: Build from Source
If you want to view or modify the code:
1. Clone the repository:
   ```bash
   git clone [https://github.com/dawensly/password-generator-desktop.git](https://github.com/dawensly/password-generator-desktop.git)

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Entry point |
| `UserInterface.java` | Swing UI for both tabs and all event handling |
| `PasswordGenerator.java` | Password generation and the rule-based strength check |

## Known Limitations

I'm documenting these on purpose, since spotting flaws in your own code is part of learning.

- **Not cryptographically secure.** Passwords are generated with `Math.random()`, which is predictable. A real generator should use `java.security.SecureRandom`. Don't use this app for passwords you actually rely on.
- **The strength check is rule-based.** It only checks length (8-32 characters) and whether the selected character types are present. That means common passwords like `Password1!` can rate as "Strong," while a long passphrase can rate as "Weak."
- **Length is off when options are selected.** The app adds one guaranteed uppercase letter, number, and special character on top of the requested length, so the result can be a few characters longer than requested.
- **Guaranteed characters appear at the start** of the password instead of being shuffled in.
- **Input handling is minimal.** An invalid length shows an error but doesn't stop generation.
## Roadmap

- [ ] Switch to `SecureRandom` and shuffle the final password
- [ ] Fix the length calculation
- [ ] Replace the rule-based checker with an entropy-based estimator such as [zxcvbn](https://github.com/dropbox/zxcvbn)
- [ ] Optional breached-password check using the Have I Been Pwned range API
- [ ] Mask the password field on the Check tab
## What I Learned

- Structuring a Java project into UI and logic classes
- Building a tabbed Swing interface with event handling and custom styling
- Working with the system clipboard
- Packaging an executable JAR
- Why "looks random" and "is secure" are different things