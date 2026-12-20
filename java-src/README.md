# java-src
Readable Java for the parts added after the decompile (the APK is built from the smali in `app/`).
- `com/eureka/keytools/ToolsOverlay.java` – Tools sheet (plugin shelf; opens panels).
- `dev/palettelab/PaletteDock.java` – docks a plugin panel over the editor + editor snapshot (eyedropper).
- `dev/palettelab/PaletteLabPanel.java` – Palette Lab UI/logic. `PaletteCore`, `PreviewView`, `StripView` – its engine/views.
- `dev/palettelab/PickerActivity.java` – invisible helper for the system file/photo picker.
Regenerate smali after editing (Ubuntu: default-jdk-headless dalvik-exchange libandroid-23-java smali):
    javac -source 8 -target 8 -bootclasspath /usr/share/java/com.android.android-23.jar -d out $(find java-src -name '*.java')
    dalvik-exchange --dex --min-sdk-version=26 --output=classes.dex out
    baksmali d -a 26 -o smali_out classes.dex
Copy `com/eureka/keytools` -> `app/smali_classes4/`, `dev/palettelab` -> `app/smali_classes5/dev/`.
