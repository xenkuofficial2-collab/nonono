package defpackage;

import org.mozilla.javascript.Context;

/* loaded from: classes.dex */
public final class ZSYDwg6 implements Comparable {
    public static final ZSYDwg6 AAWjF6fH;
    public static final ZSYDwg6 ETXmI;
    public static final ZSYDwg6 K9OlLG;
    public static final ZSYDwg6 LyrUgTu;
    public static final ZSYDwg6 QVd7WzeM;
    public static final ZSYDwg6 VqSO4Lt;
    public static final ZSYDwg6 wZgCypW;
    public static final ZSYDwg6 yzolvGg;
    public final int ADIKda;

    static {
        ZSYDwg6 zSYDwg6 = new ZSYDwg6(100);
        ZSYDwg6 zSYDwg62 = new ZSYDwg6(Context.VERSION_ES6);
        ZSYDwg6 zSYDwg63 = new ZSYDwg6(300);
        ZSYDwg6 zSYDwg64 = new ZSYDwg6(400);
        AAWjF6fH = zSYDwg64;
        ZSYDwg6 zSYDwg65 = new ZSYDwg6(500);
        QVd7WzeM = zSYDwg65;
        ZSYDwg6 zSYDwg66 = new ZSYDwg6(600);
        ETXmI = zSYDwg66;
        ZSYDwg6 zSYDwg67 = new ZSYDwg6(700);
        ZSYDwg6 zSYDwg68 = new ZSYDwg6(800);
        ZSYDwg6 zSYDwg69 = new ZSYDwg6(900);
        yzolvGg = zSYDwg64;
        LyrUgTu = zSYDwg65;
        wZgCypW = zSYDwg66;
        K9OlLG = zSYDwg67;
        VqSO4Lt = zSYDwg69;
        oq9Xze3p.w1oFEcp8(zSYDwg6, zSYDwg62, zSYDwg63, zSYDwg64, zSYDwg65, zSYDwg66, zSYDwg67, zSYDwg68, zSYDwg69);
    }

    public ZSYDwg6(int i) {
        this.ADIKda = i;
        boolean Ads_z = false;
        if (1 <= i && i < 1001) {
            Ads_z = true;
        }
        if (Ads_z) {
            return;
        }
        ZI9iNdU.f6rOkeW("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZSYDwg6) {
            return this.ADIKda == ((ZSYDwg6) obj).ADIKda;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ZSYDwg6 zSYDwg6) {
        return EffectDef_kpF3wsvz.rDKpR1(this.ADIKda, zSYDwg6.ADIKda);
    }

    public final int hashCode() {
        return this.ADIKda;
    }

    public final String toString() {
        return v9PYFr2V.LyrUgTu(new StringBuilder("FontWeight(weight="), this.ADIKda, ')');
    }
}
