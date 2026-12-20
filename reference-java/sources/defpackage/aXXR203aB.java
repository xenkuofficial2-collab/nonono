package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.Ads_io.File;
import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class aXXR203aB {
    public static Context f6rOkeW;
    public static final LinkedHashMap whjgU = new LinkedHashMap();
    public static final LinkedHashMap ezDzCv6 = new LinkedHashMap();

    public static File f6rOkeW(Context context) {
        File file = new File(context.getFilesDir(), "fonts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static Typeface whjgU(String str) {
        if (str == null || FrFCZD.M2b6zB(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1536685117:
                if (lowerCase.equals("sans-serif")) {
                    return Typeface.SANS_SERIF;
                }
                break;
            case -1431958525:
                if (lowerCase.equals("monospace")) {
                    return Typeface.MONOSPACE;
                }
                break;
            case 109326717:
                if (lowerCase.equals("serif")) {
                    return Typeface.SERIF;
                }
                break;
            case 1126973893:
                if (lowerCase.equals("cursive")) {
                    return Typeface.create("cursive", 0);
                }
                break;
        }
        LinkedHashMap linkedHashMap = ezDzCv6;
        Typeface typeface = (Typeface) linkedHashMap.get(str);
        if (typeface != null) {
            return typeface;
        }
        Context context = f6rOkeW;
        if (context == null) {
            return null;
        }
        File file = new File(f6rOkeW(context), str);
        if (!file.exists()) {
            return null;
        }
        try {
            Typeface createFromFile = Typeface.createFromFile(file);
            linkedHashMap.put(str, createFromFile);
            return createFromFile;
        } catch (Exception unused) {
            return null;
        }
    }
}
