package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class ld1 {
    public static final ol1 whjgU = ol1.f6rOkeW(new byte[0]);
    public final HashMap f6rOkeW;

    public final Iterable f6rOkeW(byte[] bArr) {
        List list;
        ol1 ol1Var = whjgU;
        HashMap hashMap = this.f6rOkeW;
        List list2 = (List) hashMap.get(ol1Var);
        if (bArr.length >= 5) {
            int length = bArr.length;
            list = (List) hashMap.get(new ol1(5 > length ? length : 5, bArr));
        } else {
            list = null;
        }
        return (list2 == null && list == null) ? new ArrayList() : list2 == null ? list : list == null ? list2 : new jd1(this, list, list2);
    }
}
