# ReAuth: 1.7 Dev edition

1.7.10 fork of the ReAuth mod by TechnicianLP mod that you can use in a dev environment.
It also uses the GT:NH buildscript for easier maintenance.
Deobfing the original jar results in a jar signature mismatch, which was yeeted in this version.

You can build the mod yourself using `VERSION=trololo ./gradlew build` or use it as a maven dep in your `dependencies.gradle`:
```groovy
runtimeOnlyNonPublishable("technicianlp:ReAuthDevEd:1.0.0:dev")
```

Be sure to add the Fentanyl Solutions Maven to your `repositories.gradle`:
```groovy
maven {
    url "https://maven.fentanylsolutions.org/releases"
}
```

Original description:

A Mod to Login again while Minecraft is running.
No lengthy restarts for an expired session required.

### Original relevant README parts:

## Overview

Capabilities:

- Fixes the Problem of having to restart your Client when your Session is invalid
- Shows whether your Session is valid
- Change Accounts while Minecraft is running
- Change Username for playing offline

The Mod is clientside only - it will not work in servers mods folder
An invisible Login-Button is available in the MainMenu to be wrapped by CustomMainMenu (Button-ID 17325)(1.7.10+)

## Links

- http://minecraft.curseforge.com/projects/reauth
- http://minecraft.curseforge.com/projects/reauth-fabric
