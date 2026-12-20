package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class duQ2EQ {
    public static final DataModel_yluye f6rOkeW;

    static {
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        f6rOkeW = new DataModel_yluye(isrlw8zyg, isrlw8zyg);
    }

    public static final void f6rOkeW(Zmx3Uz2p zmx3Uz2p, List list, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1794596951);
        int i3 = (i & 6) == 0 ? (a9wpCYS.HFMOOd6dn(zmx3Uz2p) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(list) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                EMVySC3 eMVySC3 = (EMVySC3) list.get(i4);
                GDlMcAC gDlMcAC = (GDlMcAC) eMVySC3.f6rOkeW;
                int i5 = eMVySC3.whjgU;
                int i6 = eMVySC3.ezDzCv6;
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = PoseTrack_Onhx0.ul9uLJUM;
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                BrWb7v brWb7v = (BrWb7v) NypfFTf;
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                gDlMcAC.whjgU(zmx3Uz2p.subSequence(i5, i6).AAWjF6fH, a9wpCYS, 0);
                a9wpCYS.VqSO4Lt(true);
            }
            i2 = 0;
        } else {
            i2 = 0;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(zmx3Uz2p, list, i, i2);
        }
    }
}
