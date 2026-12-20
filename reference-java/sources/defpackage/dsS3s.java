package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class dsS3s {
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final int ul9uLJUM;
    public final int whjgU;

    public /* synthetic */ dsS3s(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = i4;
        this.l844Z = i5;
        this.UgSSdblux = i6;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static dsS3s f6rOkeW(String str) {
        PoseTrack_ATPsxy9L.IexGxNR(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (true) {
            int length = split.length;
            if (i >= length) {
                if (i3 == -1 || i4 == -1 || i6 == -1) {
                    return null;
                }
                return new dsS3s(i2, i3, i4, i5, i6, length);
            }
            String tGbU5au = EffectDef_p54LN8d.tGbU5au(split[i].trim());
            switch (tGbU5au.hashCode()) {
                case 100571:
                    if (!tGbU5au.equals("end")) {
                        break;
                    } else {
                        i4 = i;
                        break;
                    }
                case 3556653:
                    if (!tGbU5au.equals("text")) {
                        break;
                    } else {
                        i6 = i;
                        break;
                    }
                case 102749521:
                    if (!tGbU5au.equals("layer")) {
                        break;
                    } else {
                        i2 = i;
                        break;
                    }
                case 109757538:
                    if (!tGbU5au.equals("start")) {
                        break;
                    } else {
                        i3 = i;
                        break;
                    }
                case 109780401:
                    if (!tGbU5au.equals("style")) {
                        break;
                    } else {
                        i5 = i;
                        break;
                    }
            }
            i++;
        }
    }
}
