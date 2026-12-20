package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class aMpQCiiyW {
    public final HashMap ezDzCv6;
    public final VflyhM f6rOkeW;
    public final k9aSAXlAz whjgU;

    public aMpQCiiyW(VflyhM vflyhM) {
        vflyhM.getClass();
        this.f6rOkeW = vflyhM;
        this.whjgU = new k9aSAXlAz(0L, EffectDef_swMCD5Wa.kYyJL6z(9), ZSYDwg6.LyrUgTu, null, null, "tnum", 0L, 0, 0L, null, 16777145);
        this.ezDzCv6 = new HashMap();
    }

    public final QM13DLl5f f6rOkeW(String str) {
        str.getClass();
        HashMap hashMap = this.ezDzCv6;
        if (hashMap.size() > 256) {
            hashMap.clear();
        }
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = VflyhM.f6rOkeW(this.f6rOkeW, str, this.whjgU, 0L, 1020);
            hashMap.put(str, obj);
        }
        return (QM13DLl5f) obj;
    }
}
