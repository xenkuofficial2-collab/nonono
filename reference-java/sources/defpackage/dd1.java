package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class dd1 {
    public static final dd1 whjgU;
    public final AtomicReference f6rOkeW = new AtomicReference(new ud1(new Graphics_hp(22)));

    static {
        try {
            dd1 dd1Var = new dd1();
            dd1Var.f6rOkeW(new qc1(vc1.class, xa1.qLct9R1Ik));
            dd1Var.ezDzCv6(new hd1(wc1.class, bb1.qLct9R1Ik));
            whjgU = dd1Var;
        } catch (Exception e) {
            Analytics_BvM6dqV.ETXmI(e);
        }
    }

    public final synchronized void ezDzCv6(hd1 hd1Var) {
        AtomicReference atomicReference = this.f6rOkeW;
        Graphics_hp hpVar = new Graphics_hp((ud1) atomicReference.get());
        HashMap hashMap = (HashMap) hpVar.ETXmI;
        boolean containsKey = hashMap.containsKey(hd1Var.f6rOkeW);
        Class cls = hd1Var.f6rOkeW;
        if (containsKey) {
            hd1 hd1Var2 = (hd1) hashMap.get(cls);
            if (!hd1Var2.equals(hd1Var) || hd1Var != hd1Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object Ads_of type: ".concat(cls.toString()));
            }
        } else {
            hashMap.put(cls, hd1Var);
        }
        atomicReference.set(new ud1(hpVar));
    }

    public final synchronized void f6rOkeW(qc1 qc1Var) {
        AtomicReference atomicReference = this.f6rOkeW;
        Graphics_hp hpVar = new Graphics_hp((ud1) atomicReference.get());
        HashMap hashMap = (HashMap) hpVar.AAWjF6fH;
        boolean containsKey = hashMap.containsKey(qc1Var.f6rOkeW);
        Class cls = qc1Var.f6rOkeW;
        if (containsKey) {
            qc1 qc1Var2 = (qc1) hashMap.get(cls);
            if (!qc1Var2.equals(qc1Var) || qc1Var != qc1Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object Ads_of type: ".concat(cls.toString()));
            }
        } else {
            hashMap.put(cls, qc1Var);
        }
        atomicReference.set(new ud1(hpVar));
    }

    public final synchronized void ul9uLJUM(fd1 fd1Var) {
        AtomicReference atomicReference = this.f6rOkeW;
        Graphics_hp hpVar = new Graphics_hp((ud1) atomicReference.get());
        HashMap hashMap = (HashMap) hpVar.yzolvGg;
        String str = fd1Var.f6rOkeW;
        if (hashMap.containsKey(str)) {
            fd1 fd1Var2 = (fd1) hashMap.get(str);
            if (!fd1Var2.equals(fd1Var) || fd1Var != fd1Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object Ads_of type: ".concat(str));
            }
        } else {
            hashMap.put(str, fd1Var);
        }
        atomicReference.set(new ud1(hpVar));
    }

    public final synchronized void whjgU(oc1 oc1Var) {
        AtomicReference atomicReference = this.f6rOkeW;
        Graphics_hp hpVar = new Graphics_hp((ud1) atomicReference.get());
        HashMap hashMap = (HashMap) hpVar.QVd7WzeM;
        String str = oc1Var.f6rOkeW;
        if (hashMap.containsKey(str)) {
            oc1 oc1Var2 = (oc1) hashMap.get(str);
            if (!oc1Var2.equals(oc1Var) || oc1Var != oc1Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object Ads_of type: ".concat(str));
            }
        } else {
            hashMap.put(str, oc1Var);
        }
        atomicReference.set(new ud1(hpVar));
    }
}
