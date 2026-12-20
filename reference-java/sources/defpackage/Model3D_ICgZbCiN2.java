package defpackage;

import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Model3D_ICgZbCiN2 {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("metal", "matte", "toon", "unlit");

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static Map f6rOkeW(String str) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        str.getClass();
        switch (str.hashCode()) {
            case 3565978:
                if (str.equals("toon")) {
                    return v9PYFr2V.rj2oTU("shader", 2.0f);
                }
                break;
            case 103668689:
                if (str.equals("matte")) {
                    return P70L5.VIhQS3(new DataModel_yluye("shader", valueOf), new DataModel_yluye("metallicFactor", valueOf), new DataModel_yluye("roughnessFactor", Float.valueOf(0.85f)));
                }
                break;
            case 103787271:
                if (str.equals("metal")) {
                    return P70L5.VIhQS3(new DataModel_yluye("shader", valueOf), new DataModel_yluye("metallicFactor", Float.valueOf(1.0f)), new DataModel_yluye("roughnessFactor", Float.valueOf(0.2f)));
                }
                break;
            case 111436126:
                if (str.equals("unlit")) {
                    return v9PYFr2V.rj2oTU("shader", 3.0f);
                }
                break;
        }
        Analytics_xd5R7wH.UgSSdblux("Unknown material preset");
        return null;
    }

    public static kwxop whjgU(String str) {
        str.getClass();
        Map f6rOkeW2 = f6rOkeW(str);
        String str2 = (String) Lpyiv.f6rOkeW.get((int) ((Number) P70L5.EdgpIq("shader", f6rOkeW2)).floatValue());
        Map Je7HgT = P70L5.Je7HgT("shader", f6rOkeW2);
        Float valueOf = Float.valueOf(0.65f);
        return new kwxop("sphere", (String) null, str2, P70L5.QsFrG(Je7HgT, P70L5.VIhQS3(new DataModel_yluye("baseColorFactor.r", valueOf), new DataModel_yluye("baseColorFactor.g", valueOf), new DataModel_yluye("baseColorFactor.Ads_b", valueOf))), (Map) null, (String) null, Token.EXPORT);
    }
}
