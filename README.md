# JavaFX Practice

This Maven project uses Java 21 and JavaFX 21. Open the workspace folder in VS Code and install the recommended Extension Pack for Java.

## Run a JavaFX application

Write a normal JavaFX application class that extends `Application`, defines `main(String[] args)` with `launch(args)`, and overrides `start(Stage stage)`. Save it under `JavaFX-Learning/src/main/java`, then right-click its file and choose **Run Java** or **Debug Java**.

The Maven project resolves JavaFX and the matching Windows native libraries. Workspace-level VS Code debugger settings add JavaFX 21 to the JVM module path for every Run Java and Debug Java launch. You do not need a wrapper class, a per-file launch configuration, or manual VM arguments.

The module-path setting uses the JavaFX 21.0.8 Windows artifacts under the normal Maven cache at `C:\Users\HP\.m2\repository`. If you change the JavaFX version in `JavaFX-Learning/pom.xml` or move Maven's local repository, update the corresponding module-path entries in `.vscode/settings.json` too.
