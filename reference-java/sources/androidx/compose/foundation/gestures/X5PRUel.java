package androidx.compose.foundation.gestures;

import defpackage.ATY0laqZu;
import defpackage.BjKJWH;
import defpackage.CKTtztCB;
import defpackage.GXIrryl0;
import defpackage.J2kBrMUc2;
import defpackage.Skjdi;
import defpackage.ThEksu;
import defpackage.ZoQjxgQI;
import defpackage.aPtHE;
import defpackage.cHVQD;
import defpackage.fz3a4;
import defpackage.g2uLu;
import defpackage.m2OfPOg7;
import defpackage.nLeylGa;
import defpackage.nzSc39t5;
import defpackage.s6jImW7A;
import defpackage.xd5R7wH;
import defpackage.xxxBs8;
import defpackage.zlCKpv;

/* loaded from: classes.dex */
public abstract class X5PRUel {
    public static final zlCKpv f6rOkeW = new zlCKpv(21);
    public static final nzSc39t5 whjgU = new nzSc39t5();
    public static final nLeylGa ezDzCv6 = new nLeylGa(2);
    public static final CKTtztCB ul9uLJUM = new CKTtztCB(1);

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(J2kBrMUc2 j2kBrMUc2, long j, ZoQjxgQI zoQjxgQI) {
        ATY0laqZu aTY0laqZu;
        int i;
        aPtHE apthe;
        J2kBrMUc2 j2kBrMUc22;
        if (zoQjxgQI instanceof ATY0laqZu) {
            aTY0laqZu = (ATY0laqZu) zoQjxgQI;
            int i2 = aTY0laqZu.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aTY0laqZu.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = aTY0laqZu.QVd7WzeM;
                i = aTY0laqZu.ETXmI;
                if (i != 0) {
                    s6jImW7A.rGxYDgGQl(obj);
                    apthe = new aPtHE();
                    g2uLu g2ulu = new g2uLu(j2kBrMUc2, j, apthe, (Skjdi) null, 5);
                    aTY0laqZu.ADIKda = j2kBrMUc2;
                    aTY0laqZu.AAWjF6fH = apthe;
                    aTY0laqZu.ETXmI = 1;
                    Object UgSSdblux = j2kBrMUc2.UgSSdblux(ThEksu.ADIKda, g2ulu, aTY0laqZu);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (UgSSdblux == chvqd) {
                        return chvqd;
                    }
                    j2kBrMUc22 = j2kBrMUc2;
                } else {
                    if (i != 1) {
                        xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aPtHE apthe2 = aTY0laqZu.AAWjF6fH;
                    J2kBrMUc2 j2kBrMUc23 = aTY0laqZu.ADIKda;
                    s6jImW7A.rGxYDgGQl(obj);
                    apthe = apthe2;
                    j2kBrMUc22 = j2kBrMUc23;
                }
                return new GXIrryl0(j2kBrMUc22.pCMOplmOO(apthe.ADIKda));
            }
        }
        aTY0laqZu = new ATY0laqZu(zoQjxgQI);
        Object obj2 = aTY0laqZu.QVd7WzeM;
        i = aTY0laqZu.ETXmI;
        if (i != 0) {
        }
        return new GXIrryl0(j2kBrMUc22.pCMOplmOO(apthe.ADIKda));
    }

    public static xxxBs8 whjgU(BjKJWH bjKJWH, m2OfPOg7 m2ofpog7, boolean z, boolean z2, fz3a4 fz3a4Var, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            fz3a4Var = null;
        }
        return new ScrollableElement(bjKJWH, m2ofpog7, z3, z4, fz3a4Var);
    }
}
