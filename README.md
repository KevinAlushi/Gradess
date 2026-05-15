# Gradess

A simple Java desktop app for tracking your subjects and grades. Built with Swing, packaged as a Windows installer.

## Screenshot

<img width="1343" height="836" alt="image" src="https://github.com/user-attachments/assets/c39afc10-5e5a-4c33-afd8-227f5d3d0343" />


## Features

- Add subjects with a name and grade
- Modify the grade of an existing subject
- Remove subjects from the list
- Data persists between sessions (saved locally as JSON)
- Runs as a standalone Windows app — no IDE or Java setup needed

## Installation

1. Go to the [latest release](https://github.com/KevinAlushi/Gradess/releases/latest)
2. Download `Gradess-1.0.msi`
3. Run the installer
4. Launch Gradess from the Start menu

## Tech

- **Java** — core language
- **Swing** — GUI framework
- **Gson** — JSON serialization for saving data
- **Maven** — build / dependency management
- **jpackage** — packaging the app into a Windows `.msi` installer

## How it works

The app keeps a list of `Subject` objects in memory. On every change (add, modify, remove), the list is serialized to JSON with Gson and written to a `grades.json` file in the user's AppData folder. On startup, the app reads that file back and rebuilds the list — so your data is always there next time you open it.

## Building from source

If you want to build it yourself instead of using the installer:

1. Clone the repo: `git clone https://github.com/KevinAlushi/Gradess.git`
2. Open the project in IntelliJ IDEA
3. Build the artifact: **Build → Build Artifacts → Build**
4. Run `Main.java`

To produce the installer yourself, run from the project root:
