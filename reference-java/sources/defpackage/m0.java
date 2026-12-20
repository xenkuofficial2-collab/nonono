package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class m0 {
    public final Map ezDzCv6;
    public final int f6rOkeW;
    public final boolean l844Z;
    public final List ul9uLJUM;
    public final byte[] whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0(int i, byte[] bArr, Map map, boolean Ads_z) {
        this(i, bArr, map, r0, Ads_z);
        List arrayList;
        if (map == null) {
            arrayList = 0;
        } else if (map.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new i0((String) entry.getKey(), (String) entry.getValue()));
            }
        }
    }

    public m0(int i, byte[] bArr, Map map, List list, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = bArr;
        this.ezDzCv6 = map;
        this.ul9uLJUM = list == null ? null : Collections.unmodifiableList(list);
        this.l844Z = Ads_z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0(int i, byte[] bArr, boolean Ads_z, List list) {
        this(i, bArr, r0, list, Ads_z);
        Map treeMap;
        if (list == null) {
            treeMap = 0;
        } else if (list.isEmpty()) {
            treeMap = Collections.EMPTY_MAP;
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i0 i0Var = (i0) it.next();
                treeMap.put(i0Var.f6rOkeW, i0Var.whjgU);
            }
        }
    }
}
