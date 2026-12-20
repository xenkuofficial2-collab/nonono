package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public abstract class KEnXnDQ4 implements QfjWaFuW1, Serializable {
    public final Object AAWjF6fH;
    public transient QfjWaFuW1 ADIKda;
    public final String ETXmI;
    public final boolean LyrUgTu;
    public final Class QVd7WzeM;
    public final String yzolvGg;

    public KEnXnDQ4(Object obj, Class cls, String str, String str2, boolean Ads_z) {
        this.AAWjF6fH = obj;
        this.QVd7WzeM = cls;
        this.ETXmI = str;
        this.yzolvGg = str2;
        this.LyrUgTu = Ads_z;
    }

    public final MPxJrk pCMOplmOO() {
        Class cls = this.QVd7WzeM;
        if (cls == null) {
            return null;
        }
        if (!this.LyrUgTu) {
            return DHsPDwe.f6rOkeW(cls);
        }
        DHsPDwe.f6rOkeW.getClass();
        return new AWCKoO(cls);
    }

    public abstract QfjWaFuW1 ul9uLJUM();
}
