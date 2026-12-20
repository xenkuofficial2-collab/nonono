package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class SQUvBp {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new dkKfU6DeM(0));
    }

    public static final lmSQ2x ezDzCv6(makpzB makpzb, Object obj, Object obj2, PwOUBh pwOUBh, UXKMcjV uXKMcjV, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(makpzb);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj3 = FIgRr.f6rOkeW;
        if (HFMOOd6dn || NypfFTf == obj3) {
            pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
            try {
                Dr4CJZP dr4CJZP = (Dr4CJZP) uXKMcjV.f6rOkeW.invoke(obj2);
                dr4CJZP.ul9uLJUM();
                NypfFTf = new lmSQ2x(makpzb, obj, dr4CJZP, uXKMcjV);
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                a9wpCYS.IlzY9q(NypfFTf);
            } catch (Throwable th) {
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                throw th;
            }
        }
        lmSQ2x lmsq2x = (lmSQ2x) NypfFTf;
        f6rOkeW(makpzb, lmsq2x, obj, obj2, pwOUBh, a9wpCYS, 0);
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(makpzb) | a9wpCYS.HFMOOd6dn(lmsq2x);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf2 == obj3) {
            NypfFTf2 = new Graphics_HFC7p(makpzb, 28, lmsq2x);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(lmsq2x, (dLG4I) NypfFTf2, a9wpCYS);
        return lmsq2x;
    }

    public static final void f6rOkeW(makpzB makpzb, lmSQ2x lmsq2x, Object obj, Object obj2, PwOUBh pwOUBh, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(867041821);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(makpzb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(lmsq2x) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? a9wpCYS.HFMOOd6dn(obj) : a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? a9wpCYS.HFMOOd6dn(obj2) : a9wpCYS.ADIKda(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? a9wpCYS.HFMOOd6dn(pwOUBh) : a9wpCYS.ADIKda(pwOUBh) ? 16384 : 8192;
        }
        if (!a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            a9wpCYS.VIhQS3();
        } else if (makpzb.HFMOOd6dn()) {
            lmsq2x.HFMOOd6dn(obj, obj2, pwOUBh);
        } else {
            lmsq2x.pCMOplmOO(obj2, pwOUBh);
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Bg9QtG(makpzb, lmsq2x, obj, obj2, pwOUBh, i);
        }
    }

    public static final makpzB l844Z(Object obj, String str, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = new makpzB(new GrIF41zF(obj), null, str);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        makpzB makpzb = (makpzB) NypfFTf;
        makpzb.f6rOkeW(obj, a9wpCYS, (i & 8) | 48 | (i & 14));
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (NypfFTf2 == ss1Var) {
            NypfFTf2 = new awZ24Vs4b(makpzb, 1);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(makpzb, (dLG4I) NypfFTf2, a9wpCYS);
        return makpzb;
    }

    public static final makpzB ul9uLJUM(GrIF41zF grIF41zF, String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(grIF41zF)) || (i & 6) == 4;
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (Ads_z || NypfFTf == obj) {
            pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
            try {
                Object makpzb = new makpzB(grIF41zF, null, str);
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                a9wpCYS.IlzY9q(makpzb);
                NypfFTf = makpzb;
            } catch (Throwable th) {
                Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                throw th;
            }
        }
        makpzB makpzb2 = (makpzB) NypfFTf;
        a9wpCYS.rinpGNjq6(-1357127072);
        makpzb2.f6rOkeW(grIF41zF.ezDzCv6.getValue(), a9wpCYS, 0);
        a9wpCYS.VqSO4Lt(false);
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(makpzb2);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn || NypfFTf2 == obj) {
            NypfFTf2 = new awZ24Vs4b(makpzb2, 0);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(makpzb2, (dLG4I) NypfFTf2, a9wpCYS);
        return makpzb2;
    }

    public static final xCH0laY5 whjgU(makpzB makpzb, UXKMcjV uXKMcjV, String str, PoseTrack_A9wpCYS a9wpCYS) {
        dNVM8R4y dnvm8r4y;
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(makpzb);
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (HFMOOd6dn || NypfFTf == obj) {
            NypfFTf = new xCH0laY5(makpzb, uXKMcjV, str);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        xCH0laY5 xch0lay5 = (xCH0laY5) NypfFTf;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(makpzb) | a9wpCYS.ADIKda(xch0lay5);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf2 == obj) {
            NypfFTf2 = new Graphics_HFC7p(makpzb, 27, xch0lay5);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(xch0lay5, (dLG4I) NypfFTf2, a9wpCYS);
        if (makpzb.HFMOOd6dn() && (dnvm8r4y = (dNVM8R4y) xch0lay5.whjgU.getValue()) != null) {
            makpzB makpzb2 = xch0lay5.ezDzCv6;
            dnvm8r4y.ADIKda.HFMOOd6dn(dnvm8r4y.QVd7WzeM.invoke(makpzb2.UgSSdblux().f6rOkeW), dnvm8r4y.QVd7WzeM.invoke(makpzb2.UgSSdblux().whjgU), (PwOUBh) dnvm8r4y.AAWjF6fH.invoke(makpzb2.UgSSdblux()));
        }
        return xch0lay5;
    }
}
