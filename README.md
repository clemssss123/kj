
# Dimensional Shard (Forge 1.20.1)

Custom enchanting table that lets you pick an enchantment and apply it up to level 10 at a steeper XP/lapis cost.

## Build locally
> Requires **Java 17** and either **Gradle** or the Gradle wrapper.

This project does not include the Gradle wrapper JAR, so either install Gradle or generate the wrapper if you have Gradle:

```bash
# Option A: Using system Gradle
gradle build

# Option B: Generate wrapper, then use it
gradle wrapper
./gradlew build
```

The built mod JAR will appear in `build/libs/`.

## Use with CurseForge
1. Build the jar as above.
2. Copy `build/libs/dimensional_shard-1.0.0.jar` to your CurseForge profile's `mods` folder.
3. Run Minecraft with **Forge 1.20.1 (47.x)**.

## Build in GitHub Actions (no local setup)
1. Create a new **GitHub repository** and upload the project files.
2. Go to the **Actions** tab; enable workflows if prompted.
3. Run the workflow **“Build Forge Mod”** (workflow_dispatch) or push to main.
4. After it finishes, download the artifact **dimensional_shard-jar** from the run; it contains the built JAR.
