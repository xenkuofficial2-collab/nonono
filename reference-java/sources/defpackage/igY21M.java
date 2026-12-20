package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class igY21M {
    public cOQBi ezDzCv6;
    public final HPZQsUh f6rOkeW;
    public senvlkI ul9uLJUM;
    public final LinkedHashMap whjgU = new LinkedHashMap();
    public double[] l844Z = new double[16];
    public long[] UgSSdblux = new long[0];
    public final LinkedHashMap HFMOOd6dn = new LinkedHashMap();
    public final gUgBW1mY pCMOplmOO = new gUgBW1mY(7);
    public final HashSet ADIKda = new HashSet();
    public volatile UI_uv0 AAWjF6fH = new UI_uv0(1, Executors.newSingleThreadExecutor(new sQ0XsBTfx(0)));

    public igY21M(tw5kSC8X tw5ksc8x, HPZQsUh hPZQsUh) {
        this.f6rOkeW = hPZQsUh;
    }

    public final void f6rOkeW(String str, utsFAYc utsfayc, ArrayList arrayList, ArrayList arrayList2) {
        str.getClass();
        String str2 = str + "#" + arrayList.hashCode() + "#" + arrayList2.hashCode();
        this.pCMOplmOO.DeqBrqJkz();
        try {
            if (this.ADIKda.add(str2)) {
                try {
                    this.AAWjF6fH.ETXmI(new LMY0lHDq(str, utsfayc, arrayList, arrayList2, this, str2, 11));
                } catch (RuntimeException unused) {
                    this.pCMOplmOO.DeqBrqJkz();
                    try {
                        this.ADIKda.remove(str2);
                    } finally {
                    }
                }
            }
        } finally {
        }
    }
}
