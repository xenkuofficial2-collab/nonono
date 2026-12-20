package defpackage;

import androidx.compose.ui.graphics.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_Q0Ig1 {
    public final DataModel_ku1nCC8J ezDzCv6;
    public final DataModel_V5wTnZ f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    public Zmx3Uz2p whjgU;

    public PoseTrack_Q0Ig1(Zmx3Uz2p zmx3Uz2p) {
        nPYtsYGf npytsygf = new nPYtsYGf(29);
        zmx3Uz2p.getClass();
        bRz34 brz34 = new bRz34(zmx3Uz2p);
        ArrayList arrayList = brz34.QVd7WzeM;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) npytsygf.invoke(((ooH7E2) arrayList.get(i)).f6rOkeW(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                EMVySC3 eMVySC3 = (EMVySC3) list.get(i2);
                Object obj = eMVySC3.f6rOkeW;
                arrayList3.add(new ooH7E2(eMVySC3.whjgU, eMVySC3.ul9uLJUM, obj, eMVySC3.ezDzCv6));
            }
            kD6XDyk.rinpGNjq6(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.whjgU = brz34.l844Z();
        this.ezDzCv6 = new DataModel_ku1nCC8J();
    }

    public static EMVySC3 ezDzCv6(EMVySC3 eMVySC3, QM13DLl5f qM13DLl5f) {
        int ezDzCv6 = qM13DLl5f.whjgU.ezDzCv6(r3.UgSSdblux - 1, false);
        if (eMVySC3.whjgU < ezDzCv6) {
            return EMVySC3.f6rOkeW(eMVySC3, null, Math.min(eMVySC3.ezDzCv6, ezDzCv6), 11);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        int i2;
        char c;
        boolean Ads_z;
        a9wpCYS.tGbU5au(1154651354);
        char c2 = 2;
        int i3 = (a9wpCYS.ADIKda(this) ? 4 : 2) | i;
        ?? r8 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            cSqHlS8T csqhls8t = (cSqHlS8T) a9wpCYS.QVd7WzeM(RyRPy.qLct9R1Ik);
            Zmx3Uz2p zmx3Uz2p = this.whjgU;
            List f6rOkeW = zmx3Uz2p.f6rOkeW(zmx3Uz2p.AAWjF6fH.length());
            int size = f6rOkeW.size();
            int i4 = 0;
            while (i4 < size) {
                EMVySC3 eMVySC3 = (EMVySC3) f6rOkeW.get(i4);
                int i5 = eMVySC3.whjgU;
                Object obj = eMVySC3.f6rOkeW;
                if (i5 != eMVySC3.ezDzCv6) {
                    a9wpCYS.rinpGNjq6(725478935);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    Object obj2 = FIgRr.f6rOkeW;
                    Object obj3 = NypfFTf;
                    if (NypfFTf == obj2) {
                        obj3 = H6OWkXZ5h.ETXmI(a9wpCYS);
                    }
                    fz3a4 fz3a4Var = (fz3a4) obj3;
                    c = c2;
                    xxxBs8 f6rOkeW2 = MediaCodec_X5PRUel.f6rOkeW(Ag92vGOx1.f6rOkeW, new Graphics_HFC7p(this, 20, eMVySC3));
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    Object obj4 = NypfFTf2;
                    if (NypfFTf2 == obj2) {
                        Object jirlr = new jIrlR(r8);
                        a9wpCYS.IlzY9q(jirlr);
                        obj4 = jirlr;
                    }
                    xxxBs8 QVd7WzeM = androidx.compose.foundation.MediaCodec_X5PRUel.QVd7WzeM(PoseTrack_JJERC.f6rOkeW(f6rOkeW2, r8, (dLG4I) obj4).l844Z(new dkLJlX9z(new MLInfer_ZNhSUO(this, 10, eMVySC3))), fz3a4Var);
                    PZeqD.f6rOkeW.getClass();
                    xxxBs8 DeqBrqJkz = Timeline_vOY1MgJ.DeqBrqJkz(QVd7WzeM, EffectDef_s4.YjE2wtb2);
                    boolean ADIKda = a9wpCYS.ADIKda(this) | a9wpCYS.HFMOOd6dn(eMVySC3) | a9wpCYS.ADIKda(csqhls8t);
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    Object obj5 = NypfFTf3;
                    if (ADIKda || NypfFTf3 == obj2) {
                        Object njTMcn = new NjTMcn(this, eMVySC3, csqhls8t);
                        a9wpCYS.IlzY9q(njTMcn);
                        obj5 = njTMcn;
                    }
                    boolean z2 = false;
                    wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.pCMOplmOO(DeqBrqJkz, fz3a4Var, null, (OeH2scV0n) obj5, 508), a9wpCYS, 0);
                    NQEN9 nqen9 = (NQEN9) obj;
                    mNIwt f6rOkeW3 = nqen9.f6rOkeW();
                    if (f6rOkeW3 == null || (f6rOkeW3.f6rOkeW == null && f6rOkeW3.whjgU == null && f6rOkeW3.ezDzCv6 == null && f6rOkeW3.ul9uLJUM == null)) {
                        Ads_z = false;
                        a9wpCYS.rinpGNjq6(728331710);
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(726303039);
                        Object NypfFTf4 = a9wpCYS.NypfFTf();
                        Object obj6 = NypfFTf4;
                        if (NypfFTf4 == obj2) {
                            Object vit9fVar = new vit9f(fz3a4Var);
                            a9wpCYS.IlzY9q(vit9fVar);
                            obj6 = vit9fVar;
                        }
                        vit9f vit9fVar2 = (vit9f) obj6;
                        Object NypfFTf5 = a9wpCYS.NypfFTf();
                        Object obj7 = NypfFTf5;
                        if (NypfFTf5 == obj2) {
                            Object eZX81a = new WorkMgr_EZX81a((Object) vit9fVar2, (Skjdi) (z2 ? 1 : 0), 23);
                            a9wpCYS.IlzY9q(eZX81a);
                            obj7 = eZX81a;
                        }
                        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) obj7, RHta768t.f6rOkeW);
                        DataModel_rDGEZzxE rdgezzxe = vit9fVar2.whjgU;
                        DataModel_rDGEZzxE rdgezzxe2 = vit9fVar2.whjgU;
                        Boolean valueOf = Boolean.valueOf((rdgezzxe.HFMOOd6dn() & 2) != 0);
                        Boolean valueOf2 = Boolean.valueOf((rdgezzxe2.HFMOOd6dn() & 1) != 0);
                        Boolean valueOf3 = Boolean.valueOf((rdgezzxe2.HFMOOd6dn() & 4) != 0);
                        mNIwt f6rOkeW4 = nqen9.f6rOkeW();
                        lgwbZ1J lgwbz1j = f6rOkeW4 != null ? f6rOkeW4.f6rOkeW : null;
                        mNIwt f6rOkeW5 = nqen9.f6rOkeW();
                        lgwbZ1J lgwbz1j2 = f6rOkeW5 != null ? f6rOkeW5.whjgU : null;
                        mNIwt f6rOkeW6 = nqen9.f6rOkeW();
                        lgwbZ1J lgwbz1j3 = f6rOkeW6 != null ? f6rOkeW6.ezDzCv6 : null;
                        mNIwt f6rOkeW7 = nqen9.f6rOkeW();
                        Object[] objArr = {valueOf, valueOf2, valueOf3, lgwbz1j, lgwbz1j2, lgwbz1j3, f6rOkeW7 != null ? f6rOkeW7.ul9uLJUM : null};
                        boolean ADIKda2 = a9wpCYS.ADIKda(this) | a9wpCYS.HFMOOd6dn(eMVySC3);
                        Object NypfFTf6 = a9wpCYS.NypfFTf();
                        Object obj8 = NypfFTf6;
                        if (ADIKda2 || NypfFTf6 == obj2) {
                            Object hFC7p = new Graphics_HFC7p(21, this, eMVySC3, vit9fVar2);
                            a9wpCYS.IlzY9q(hFC7p);
                            obj8 = hFC7p;
                        }
                        whjgU(objArr, (dLG4I) obj8, a9wpCYS, (i3 << 6) & 896);
                        Ads_z = false;
                        a9wpCYS.VqSO4Lt(false);
                    }
                    a9wpCYS.VqSO4Lt(Ads_z);
                } else {
                    c = c2;
                    Ads_z = r8;
                    a9wpCYS.rinpGNjq6(728345598);
                    a9wpCYS.VqSO4Lt(Ads_z);
                }
                i4++;
                r8 = Ads_z;
                c2 = c;
            }
            i2 = 6;
        } else {
            i2 = 6;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_QEu4ziTZ(this, i, i2);
        }
    }

    public final void whjgU(Object[] objArr, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-2083052099);
        int i2 = (i & 48) == 0 ? (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(this) ? 256 : Token.CATCH;
        }
        a9wpCYS.QsFrG(-358305778, Integer.valueOf(objArr.length));
        int i3 = i2 | (a9wpCYS.l844Z(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= a9wpCYS.ADIKda(obj) ? 4 : 0;
        }
        a9wpCYS.VqSO4Lt(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(2);
            ArrayList arrayList = (ArrayList) oDfsaj.AAWjF6fH;
            arrayList.add(dlg4i);
            oDfsaj.pCMOplmOO(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean ADIKda = a9wpCYS.ADIKda(this) | ((i3 & Token.DOT) == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new pZvcBihO(this, dlg4i, i4);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.AAWjF6fH(array, (dLG4I) NypfFTf, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(this, objArr, dlg4i, i, 20);
        }
    }
}
