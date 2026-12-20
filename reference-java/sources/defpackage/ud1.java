package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ud1 implements h91 {
    public final HashMap ezDzCv6;
    public final HashMap f6rOkeW;
    public final HashMap ul9uLJUM;
    public final HashMap whjgU;

    public /* synthetic */ ud1(Graphics_hp hpVar) {
        this.f6rOkeW = new HashMap((HashMap) hpVar.AAWjF6fH);
        this.whjgU = new HashMap((HashMap) hpVar.QVd7WzeM);
        this.ezDzCv6 = new HashMap((HashMap) hpVar.ETXmI);
        this.ul9uLJUM = new HashMap((HashMap) hpVar.yzolvGg);
    }

    @Override // defpackage.h91
    public final Graphics_VfGLH9F UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        Class<?> cls = l2rF0s4.getClass();
        HashMap hashMap = this.f6rOkeW;
        if (hashMap.containsKey(cls)) {
            return ((qc1) hashMap.get(l2rF0s4.getClass())).whjgU.UgSSdblux(l2rF0s4);
        }
        String valueOf = String.valueOf(l2rF0s4.getClass());
        throw new GeneralSecurityException(lwH0w.LyrUgTu("No Key serializer for ", valueOf, " available", new StringBuilder(valueOf.length() + 32)));
    }

    @Override // defpackage.h91
    public final EffectDef_L2rF0s4 ezDzCv6(Graphics_VfGLH9F vfGLH9F) {
        String str = (String) vfGLH9F.AAWjF6fH;
        HashMap hashMap = this.whjgU;
        if (hashMap.containsKey(str)) {
            return ((oc1) hashMap.get(str)).whjgU.ezDzCv6(vfGLH9F);
        }
        throw new GeneralSecurityException(lwH0w.LyrUgTu("No Key Parser for requested key type ", str, " available", new StringBuilder(String.valueOf(str).length() + 47)));
    }

    @Override // defpackage.h91
    public final Net_M1A8Hm7 l844Z(e91 e91Var) {
        Class<?> cls = e91Var.getClass();
        HashMap hashMap = this.ezDzCv6;
        if (hashMap.containsKey(cls)) {
            return ((hd1) hashMap.get(e91Var.getClass())).whjgU.l844Z(e91Var);
        }
        String valueOf = String.valueOf(e91Var.getClass());
        throw new GeneralSecurityException(lwH0w.LyrUgTu("No Key Format serializer for ", valueOf, " available", new StringBuilder(valueOf.length() + 39)));
    }

    @Override // defpackage.h91
    public final e91 ul9uLJUM(Net_M1A8Hm7 m1A8Hm7) {
        String str = (String) m1A8Hm7.QVd7WzeM;
        HashMap hashMap = this.ul9uLJUM;
        if (hashMap.containsKey(str)) {
            return ((fd1) hashMap.get(str)).whjgU.ul9uLJUM(m1A8Hm7);
        }
        throw new GeneralSecurityException(lwH0w.LyrUgTu("No Parameters Parser for requested key type ", str, " available", new StringBuilder(String.valueOf(str).length() + 54)));
    }
}
