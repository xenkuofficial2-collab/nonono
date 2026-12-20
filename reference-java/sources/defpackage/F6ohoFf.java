package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class F6ohoFf {
    public final float[] ezDzCv6;
    public final wCoRN f6rOkeW;
    public final float[] whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public F6ohoFf(ArrayList arrayList, ArrayList arrayList2, int[] iArr, Map map, ArrayList arrayList3, Set set, int i) {
        this(new wCoRN(arrayList, arrayList2, iArr, map, arrayList3, r11), r1, r0);
        Set set2;
        float[] fArr = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        float[] fArr2 = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        if ((i & Token.CATCH) != 0) {
            HashSet hashSet = new HashSet();
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                hashSet.add(Integer.valueOf(((Number) ((DataModel_yluye) obj).ADIKda).intValue()));
            }
            set2 = hashSet;
        } else {
            set2 = set;
        }
    }

    public final long f6rOkeW() {
        wCoRN wcorn = this.f6rOkeW;
        long length = (((float[]) wcorn.yzolvGg).length + ((float[]) wcorn.LyrUgTu).length + ((float[]) wcorn.wZgCypW).length + ((float[]) wcorn.VqSO4Lt).length + ((int[]) wcorn.AAWjF6fH).length + ((int[]) wcorn.ETXmI).length + ((int[]) wcorn.K9OlLG).length) * 4;
        Iterator it = ((Map) wcorn.QVd7WzeM).values().iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            long j3 = 0;
            for (tjYvOs tjyvos : (List) it.next()) {
                j3 = H6OWkXZ5h.HFMOOd6dn(tjyvos.HFMOOd6dn.length, 4L, tjyvos.ezDzCv6.length * 4, j3);
            }
            j2 += j3;
        }
        long length2 = length + j2 + ((boolean[]) wcorn.rj2oTU).length;
        for (String str : (String[]) wcorn.qLct9R1Ik) {
            j += str == null ? 8L : (r5.length() * 2) + 40;
        }
        return length2 + j + 128;
    }

    public F6ohoFf(wCoRN wcorn, float[] fArr, float[] fArr2) {
        this.f6rOkeW = wcorn;
        this.whjgU = fArr;
        this.ezDzCv6 = fArr2;
    }
}
