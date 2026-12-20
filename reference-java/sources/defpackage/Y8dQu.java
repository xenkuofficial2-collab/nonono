package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class Y8dQu {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new w0ntNMG("sans-serif", "Sans Serif"), new w0ntNMG("serif", "Serif"), new w0ntNMG("monospace", "Monospace"), new w0ntNMG("cursive", "Cursive"));

    public static List f6rOkeW() {
        File[] listFiles;
        Context context = aXXR203aB.f6rOkeW;
        Context context2 = aXXR203aB.f6rOkeW;
        if (context2 == null || (listFiles = aXXR203aB.f6rOkeW(context2).listFiles()) == null) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            if (file.isFile()) {
                arrayList.add(file);
            }
        }
        List<File> pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList, new Z7Ehm3(5));
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
        for (File file2 : pKfbhz1) {
            String name = file2.getName();
            name.getClass();
            arrayList2.add(new w0ntNMG(name, GQ54eJClC.qKXwb9(file2)));
        }
        return arrayList2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static lCFmWy0v whjgU(String str) {
        Context context = aXXR203aB.f6rOkeW;
        if (str == null || FrFCZD.M2b6zB(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1536685117:
                if (lowerCase.equals("sans-serif")) {
                    return lCFmWy0v.AAWjF6fH;
                }
                break;
            case -1431958525:
                if (lowerCase.equals("monospace")) {
                    return lCFmWy0v.ETXmI;
                }
                break;
            case 109326717:
                if (lowerCase.equals("serif")) {
                    return lCFmWy0v.QVd7WzeM;
                }
                break;
            case 1126973893:
                if (lowerCase.equals("cursive")) {
                    return lCFmWy0v.yzolvGg;
                }
                break;
        }
        LinkedHashMap linkedHashMap = aXXR203aB.whjgU;
        lCFmWy0v lcfmwy0v = (lCFmWy0v) linkedHashMap.get(str);
        if (lcfmwy0v != null) {
            return lcfmwy0v;
        }
        Context context2 = aXXR203aB.f6rOkeW;
        if (context2 == null) {
            return null;
        }
        File file = new File(aXXR203aB.f6rOkeW(context2), str);
        if (!file.exists()) {
            return null;
        }
        try {
            List asList = Arrays.asList(ModelVideoImportPipeline.UgSSdblux(file));
            asList.getClass();
            hDsTuFP hdstufp = new hDsTuFP(asList);
            linkedHashMap.put(str, hdstufp);
            return hdstufp;
        } catch (Exception unused) {
            return null;
        }
    }
}
