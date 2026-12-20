package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_swMCD5Wa {
    public static PKZt48 AAWjF6fH;
    public final /* synthetic */ int ADIKda = 13;

    public static void BeCsUfuE(ByteBuffer byteBuffer, boolean Ads_z) {
        ArrayList wG8XtF = PoseTrack_hIZMnwM.wG8XtF(byteBuffer.asReadOnlyBuffer());
        int size = wG8XtF.size();
        int i = 0;
        while (i < size) {
            Object obj = wG8XtF.get(i);
            i++;
            f41 f41Var = (f41) obj;
            int i2 = f41Var.f6rOkeW;
            ByteBuffer byteBuffer2 = f41Var.whjgU;
            if (i2 == 5) {
                try {
                    PoseTrack_ATPsxy9L.IexGxNR(i2 == 5);
                    ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                    if (PoseTrack_hIZMnwM.rDKpR1(asReadOnlyBuffer) == 4) {
                        if (Ads_z) {
                            byte[] bArr = q50.f6rOkeW;
                            if (!q50.UgSSdblux(asReadOnlyBuffer, asReadOnlyBuffer.position(), asReadOnlyBuffer.limit())) {
                            }
                        }
                        byteBuffer.put(byteBuffer2.position(), (byte) 31);
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }

    public static int DeqBrqJkz(mn0 mn0Var) {
        if (mn0Var.rj2oTU) {
            return 2;
        }
        sw1 sw1Var = mn0Var.ul9uLJUM;
        bm bmVar = sw1Var.efpUr;
        String str = sw1Var.rDKpR1;
        if (bmVar == null && str == null) {
            return 1;
        }
        if (bmVar == null || str == null) {
            return bmVar != null ? 3 : 4;
        }
        return 5;
    }

    public static final void ETXmI(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, final OuxWHqp ouxWHqp, wrznDVW wrzndvw, wrznDVW wrzndvw2, final fGWhN fgwhn, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj;
        DataModel_yluye yluyeVar;
        float f = fgwhn.ul9uLJUM;
        float f2 = fgwhn.ezDzCv6;
        a9wpCYS.tGbU5au(985610846);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(ouxWHqp) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(wrzndvw) ? 2048 : 1024) | (a9wpCYS.ADIKda(wrzndvw2) ? 16384 : 8192) | (a9wpCYS.ADIKda(fgwhn) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn = ((i2 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final AdiWBdA adiWBdA = (AdiWBdA) NypfFTf;
            FibivntCh fibivntCh = wrzndvw.qLct9R1Ik;
            List list = fibivntCh != null ? fibivntCh.whjgU : null;
            if (list == null) {
                list = iSrlW8ZYG.ADIKda;
            }
            List list2 = list;
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((WnMok) next).f6rOkeW, fgwhn.f6rOkeW)) {
                    obj = next;
                    break;
                }
            }
            final WnMok wnMok = (WnMok) obj;
            long HFMOOd6dn2 = adiWBdA.f6rOkeW.UgSSdblux.HFMOOd6dn();
            fHqyRIS fhqyris = EB0R1dRr.f6rOkeW;
            WcEWMG wcEWMG2 = adiWBdA.f6rOkeW;
            final float UgSSdblux = EB0R1dRr.UgSSdblux(wcEWMG2.ul9uLJUM(), wrzndvw2, fgwhn, HFMOOd6dn2, wcEWMG2.ezDzCv6());
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                if (wnMok != null) {
                    float f3 = wnMok.ezDzCv6;
                    float f4 = wnMok.whjgU;
                    yluyeVar = new DataModel_yluye(Float.valueOf(Math.min(f4, f3)), Float.valueOf(Math.max(f4, f3)));
                } else {
                    float min = Math.min(f2, f);
                    float max = Math.max(f2, f);
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux, min, max);
                    float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(fgwhn.l844Z, min, max);
                    float LjzdkTaiR = PoseTrack_HQZUzW.LjzdkTaiR(PoseTrack_HQZUzW.wG8XtF(fgwhn));
                    float f5 = 0.5f / LjzdkTaiR;
                    if (j8bBm6Bc > j8bBm6Bc2 + f5) {
                        yluyeVar = new DataModel_yluye(Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc)), Float.valueOf(max));
                    } else if (j8bBm6Bc < j8bBm6Bc2 - f5) {
                        yluyeVar = new DataModel_yluye(Float.valueOf(min), Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc)));
                    } else {
                        float f6 = (max - min) / 10.0f;
                        yluyeVar = max - j8bBm6Bc2 >= j8bBm6Bc2 - min ? new DataModel_yluye(Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc2)), Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc2 + f6))) : new DataModel_yluye(Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc2 - f6)), Float.valueOf(wDcZsq(LjzdkTaiR, min, max, j8bBm6Bc2)));
                    }
                }
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(yluyeVar);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            DataModel_yluye yluyeVar2 = (DataModel_yluye) bcoboemnl.getValue();
            final float floatValue = ((Number) yluyeVar2.ADIKda).floatValue();
            final float floatValue2 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
            final float min2 = Math.min(floatValue, floatValue2);
            final float max2 = Math.max(floatValue, floatValue2);
            boolean Ads_z = wnMok == null && list2.size() >= 4;
            boolean z2 = UgSSdblux >= min2 - 1.0E-4f && UgSSdblux <= max2 + 1.0E-4f;
            boolean z3 = min2 <= Math.min(f2, f) + 1.0E-4f && max2 >= Math.max(f2, f) - 1.0E-4f;
            boolean ADIKda = a9wpCYS.ADIKda(gkvO8DQb);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf3 == ss1Var) {
                NypfFTf3 = new fwjMbrFke(gkvO8DQb, 4);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf3;
            final boolean Ads_z4 = Ads_z;
            final boolean z5 = z2;
            final boolean z6 = z3;
            EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-655731034, new HZG6iE9() { // from class: MjJ5hz1ED
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    fGWhN fgwhn2;
                    clnTCv2M clntcv2m2;
                    ss1 ss1Var2;
                    PoseTrack_A9wpCYS a9wpCYS2;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    if (a9wpCYS3.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS3, 48);
                        int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, Ag92vGOx1.f6rOkeW);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH);
                        WnMok wnMok2 = WnMok.this;
                        final OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                        final AdiWBdA adiWBdA2 = adiWBdA;
                        final OuxWHqp ouxWHqp2 = ouxWHqp;
                        fGWhN fgwhn3 = fgwhn;
                        clnTCv2M clntcv2m3 = clntcv2m;
                        ss1 ss1Var3 = FIgRr.f6rOkeW;
                        if (wnMok2 != null) {
                            a9wpCYS3.rinpGNjq6(902975298);
                            boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(oeH2scV0n2) | a9wpCYS3.ADIKda(adiWBdA2) | a9wpCYS3.HFMOOd6dn(ouxWHqp2) | a9wpCYS3.ADIKda(fgwhn3);
                            Object NypfFTf4 = a9wpCYS3.NypfFTf();
                            if (HFMOOd6dn3 || NypfFTf4 == ss1Var3) {
                                NypfFTf4 = new tvhOt(oeH2scV0n2, adiWBdA2, ouxWHqp2, fgwhn3);
                                a9wpCYS3.IlzY9q(NypfFTf4);
                            }
                            a9wpCYS2 = a9wpCYS3;
                            ss1Var2 = ss1Var3;
                            clntcv2m2 = clntcv2m3;
                            fgwhn2 = fgwhn3;
                            EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf4, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(686636130, new PoseTrack_X6DnFSA29(29, clntcv2m3), a9wpCYS3), a9wpCYS2, 805306368, 510);
                        } else {
                            fgwhn2 = fgwhn3;
                            clntcv2m2 = clntcv2m3;
                            ss1Var2 = ss1Var3;
                            a9wpCYS2 = a9wpCYS3;
                            a9wpCYS2.rinpGNjq6(897907480);
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        boolean z7 = Ads_z4;
                        boolean z8 = !z7;
                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(oeH2scV0n2) | a9wpCYS2.ADIKda(fgwhn2);
                        final float UI_f7 = min2;
                        boolean ul9uLJUM = HFMOOd6dn4 | a9wpCYS2.ul9uLJUM(UI_f7);
                        final float f8 = max2;
                        boolean ul9uLJUM2 = ul9uLJUM | a9wpCYS2.ul9uLJUM(f8) | a9wpCYS2.ADIKda(adiWBdA2) | a9wpCYS2.HFMOOd6dn(ouxWHqp2);
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (ul9uLJUM2 || NypfFTf5 == ss1Var2) {
                            final fGWhN fgwhn4 = fgwhn2;
                            OeH2scV0n oeH2scV0n3 = new OeH2scV0n() { // from class: w77lA
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    OeH2scV0n.this.f6rOkeW();
                                    WnMok wnMok3 = new WnMok(fgwhn4.f6rOkeW, UI_f7, f8);
                                    adiWBdA2.wZgCypW(ouxWHqp2.f6rOkeW, new PoseTrack_XWtVkYo(17, wnMok3));
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            a9wpCYS2.IlzY9q(oeH2scV0n3);
                            NypfFTf5 = oeH2scV0n3;
                        }
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS2;
                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf5, null, z8, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1518247559, new CTAoyo0FO(clntcv2m2, z7, 5), a9wpCYS2), a9wpCYS4, 805306368, 506);
                        a9wpCYS4.VqSO4Lt(true);
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-157174232, new CxhWm2f8(oeH2scV0n, clntcv2m, 19, (byte) 0), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(341382570, new PoseTrack_aKkBB3WU(clntcv2m, 13, wrzndvw), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(590660971, new HZG6iE9() { // from class: aSuUwtS8U
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    int i3;
                    boolean z7;
                    boolean z8;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    byte Ads_b = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, Ag92vGOx1.f6rOkeW);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                        fGWhN fgwhn2 = fgwhn;
                        String str = fgwhn2.whjgU;
                        clnTCv2M clntcv2m2 = clnTCv2M.this;
                        String ZzGvp9z = clntcv2m2.ZzGvp9z(str);
                        long j = XcKdE5p6S.nxY6Wnl;
                        PoseTrack_SOH0xex.whjgU(ZzGvp9z, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        String Bz2LOT = clntcv2m2.Bz2LOT();
                        Object NypfFTf4 = a9wpCYS2.NypfFTf();
                        bcOBOeMNL bcoboemnl2 = bcoboemnl;
                        ss1 ss1Var2 = FIgRr.f6rOkeW;
                        if (NypfFTf4 == ss1Var2) {
                            NypfFTf4 = new LuV0X(bcoboemnl2, 15);
                            a9wpCYS2.IlzY9q(NypfFTf4);
                        }
                        EffectDef_swMCD5Wa.yzolvGg(Bz2LOT, fgwhn2, floatValue, (dLG4I) NypfFTf4, a9wpCYS2, 3072);
                        String kiikVHx = clntcv2m2.kiikVHx();
                        Object NypfFTf5 = a9wpCYS2.NypfFTf();
                        if (NypfFTf5 == ss1Var2) {
                            NypfFTf5 = new LuV0X(bcoboemnl2, 16);
                            a9wpCYS2.IlzY9q(NypfFTf5);
                        }
                        EffectDef_swMCD5Wa.yzolvGg(kiikVHx, fgwhn2, floatValue2, (dLG4I) NypfFTf5, a9wpCYS2, 3072);
                        String efpUr = PoseTrack_HQZUzW.efpUr(UgSSdblux);
                        boolean z9 = z5;
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.M8zZCT(efpUr, z9), null, z9 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262122);
                        PoseTrack_SOH0xex.whjgU(clntcv2m2.lrvR59urb(), null, j, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                        if (z6) {
                            a9wpCYS3.rinpGNjq6(-788039765);
                            i3 = 1335855777;
                            PoseTrack_SOH0xex.whjgU(clntcv2m2.Z9QB9l(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                            a9wpCYS3 = a9wpCYS3;
                            z7 = false;
                        } else {
                            i3 = 1335855777;
                            z7 = false;
                            a9wpCYS3.rinpGNjq6(1335855777);
                        }
                        a9wpCYS3.VqSO4Lt(z7);
                        if (Ads_z4) {
                            a9wpCYS3.rinpGNjq6(-788036516);
                            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                            PoseTrack_SOH0xex.whjgU(clntcv2m2.fEP3A(), null, XcKdE5p6S.JDp16, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 24960, 0, 262122);
                            a9wpCYS3 = a9wpCYS4;
                            z8 = false;
                        } else {
                            z8 = z7;
                            a9wpCYS3.rinpGNjq6(i3);
                        }
                        a9wpCYS3.VqSO4Lt(z8);
                        a9wpCYS3.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), null, XcKdE5p6S.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102435888, 0, 16020);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_ByU3R(wcEWMG, gkvO8DQb, ouxWHqp, wrzndvw, wrzndvw2, fgwhn, i, 5);
        }
    }

    public static void HyZdy(ja0 ja0Var, String str, Pair... pairArr) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B7MRo)).booleanValue()) {
            kq.f6rOkeW.execute(new v22(1, ja0Var, str, pairArr));
        }
    }

    public static String IexGxNR(sw1 sw1Var) {
        Bundle bundle;
        return (sw1Var == null || (bundle = sw1Var.QVd7WzeM) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    public static Bundle JDp16(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue()) {
            for (int i = 0; i < 2; i++) {
                Pair pair = pairArr[i];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }

    public static final Object[] K9OlLG(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        vgE25n5N.nRQYckxJL(0, i, 6, objArr, objArr2);
        vgE25n5N.ABtCvv(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final long LjzdkTaiR(double d) {
        return efpUr(4294967296L, (float) d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0171, code lost:
    
        if (r7.l844Z() == true) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ad, code lost:
    
        if (r62.HFMOOd6dn(r4) == false) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0204 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LyrUgTu(final List list, final long j, final long j2, final long j3, final String str, final dLG4I dlg4i, final ixQaRVkBD ixqarvkbd, final dLG4I dlg4i2, final dLG4I dlg4i3, final HZG6iE9 hZG6iE9, final String str2, final long j4, final UI_ktUO5n5xH ktuo5n5xh, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Object obj;
        boolean Ads_z;
        WJ1Ypqu wJ1Ypqu;
        Object NypfFTf;
        Object NypfFTf2;
        String str3;
        boolean z2;
        Object NypfFTf3;
        i54hsDt QVd7WzeM;
        Object NypfFTf4;
        dLG4I dlg4i4;
        dLG4I dlg4i5;
        boolean z3;
        final uHflR UgSSdblux;
        i54hsDt i54hsdt;
        int i2;
        ArrayList arrayList;
        clnTCv2M clntcv2m;
        Context context;
        PoseTrack_I5TUgJER i5TUgJER;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        hZG6iE9.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1537735204);
        int i3 = i | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.UgSSdblux(j) ? 32 : 16);
        boolean UgSSdblux2 = a9wpCYS.UgSSdblux(j2);
        int i4 = Token.CATCH;
        int i5 = i3 | (UgSSdblux2 ? 256 : 128) | (a9wpCYS.UgSSdblux(j3) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str) ? 16384 : 8192) | (a9wpCYS.l844Z(ixqarvkbd == null ? -1 : ixqarvkbd.ordinal()) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i3) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(hZG6iE9) ? 536870912 : 268435456);
        int i6 = (a9wpCYS.HFMOOd6dn(str2) ? 4 : 2) | 3072 | (a9wpCYS.UgSSdblux(j4) ? 32 : 16);
        if (a9wpCYS.ADIKda(ktuo5n5xh)) {
            i4 = 256;
        }
        int i7 = i6 | i4 | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i5 & 1, ((306783379 & i5) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            Da39ps whjgU = WelpCxzvB.whjgU();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : whjgU) {
                if (QX8cFO.whjgU.contains((WelpCxzvB) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            int Ads_i8 = i7 << 6;
            int UI_i9 = ((i5 >> 27) & 14) | (Ads_i8 & 896) | (Ads_i8 & 7168) | (Ads_i8 & 57344);
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context2 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj).f6rOkeW, str)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf5 == ss1Var) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf5;
            WJ1Ypqu wJ1Ypqu2 = (WJ1Ypqu) bcoboemnl.getValue();
            if (wJ1Ypqu2 != null) {
                if (wJ1Ypqu2 != WJ1Ypqu.AAWjF6fH) {
                    Ads_z = true;
                } else if (xsf5ve8ae2 != null) {
                    Ads_z = true;
                }
                wJ1Ypqu = wJ1Ypqu2;
                NypfFTf = a9wpCYS.NypfFTf();
                if (NypfFTf == ss1Var) {
                    NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (NypfFTf2 == ss1Var) {
                    NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                final bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
                if (((UI_i9 & 896) ^ 384) <= 256) {
                    str3 = str2;
                } else {
                    str3 = str2;
                }
                if ((UI_i9 & 384) != 256) {
                    z2 = false;
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (!z2 || NypfFTf3 == ss1Var) {
                        NypfFTf3 = new bVWC7MU(str3, null);
                        a9wpCYS.IlzY9q(NypfFTf3);
                    }
                    final bVWC7MU bvwc7mu = (bVWC7MU) NypfFTf3;
                    boolean Ads_z4 = Ads_z;
                    QVd7WzeM = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
                    boolean z5 = xsf5ve8ae2 != null ? Ads_z4 : false;
                    NypfFTf4 = a9wpCYS.NypfFTf();
                    if (NypfFTf4 == ss1Var) {
                        dlg4i4 = dlg4i;
                        dlg4i5 = dlg4i2;
                        z3 = false;
                        NypfFTf4 = new rvz0X(dlg4i4, dlg4i5, 0);
                        a9wpCYS.IlzY9q(NypfFTf4);
                    } else {
                        dlg4i4 = dlg4i;
                        dlg4i5 = dlg4i2;
                        z3 = false;
                    }
                    UgSSdblux = PoseTrack_O0iJc.UgSSdblux(QVd7WzeM, z5, (OeH2scV0n) NypfFTf4, a9wpCYS);
                    if (UgSSdblux.whjgU() || xsf5ve8ae2 == null) {
                        i54hsdt = QVd7WzeM;
                        i2 = i7;
                        arrayList = arrayList2;
                        clntcv2m = clntcv2m2;
                        context = context2;
                        a9wpCYS.rinpGNjq6(229541079);
                        a9wpCYS.VqSO4Lt(z3);
                        i5TUgJER = null;
                        xsf5ve8ae = xsf5ve8ae2;
                    } else {
                        a9wpCYS.rinpGNjq6(228184799);
                        i2 = i7;
                        xsf5ve8ae = xsf5ve8ae2;
                        arrayList = arrayList2;
                        clntcv2m = clntcv2m2;
                        context = context2;
                        i54hsdt = QVd7WzeM;
                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1546749130, new GlzAvFsH2(QVd7WzeM, xsf5ve8ae, dlg4i3, list, str, UgSSdblux, dlg4i4, dlg4i5, j, context, clntcv2m, 0), a9wpCYS);
                        a9wpCYS.VqSO4Lt(z3);
                        i5TUgJER = ABtCvv;
                    }
                    final Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae;
                    final Context context3 = context;
                    final clnTCv2M clntcv2m3 = clntcv2m;
                    PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-1586429803, new GDlMcAC() { // from class: DfAAyse
                        /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
                        
                            if (r5 != null) goto L40;
                         */
                        @Override // defpackage.GDlMcAC
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                            Timeline_xsf5Ve8AE xsf5ve8ae4;
                            Object obj6;
                            boolean z6;
                            ixQaRVkBD ixqarvkbd2;
                            Gygsa5xIX gygsa5xIX;
                            Object hgowiN;
                            List list2;
                            long j5;
                            clnTCv2M clntcv2m4;
                            YUcJTl yUcJTl;
                            int ezDzCv6;
                            PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj3;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                            int intValue = ((Integer) obj5).intValue();
                            jmuqrVar.getClass();
                            if ((intValue & 6) == 0) {
                                intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                            }
                            int i10 = 0;
                            if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                                a9wpCYS2.rinpGNjq6(154351431);
                                long j6 = j3;
                                Timeline_xsf5Ve8AE xsf5ve8ae5 = xsf5ve8ae3;
                                ixQaRVkBD ixqarvkbd3 = ixqarvkbd;
                                clnTCv2M clntcv2m5 = clntcv2m3;
                                List list3 = list;
                                dLG4I dlg4i6 = dlg4i3;
                                Object obj7 = FIgRr.f6rOkeW;
                                if (xsf5ve8ae5 == null || ixqarvkbd3 == null || !xsf5ve8ae5.HFMOOd6dn(true).contains(ixqarvkbd3)) {
                                    xsf5ve8ae4 = xsf5ve8ae5;
                                    obj6 = obj7;
                                    z6 = false;
                                    ixqarvkbd2 = ixqarvkbd3;
                                    a9wpCYS2.rinpGNjq6(1884928283);
                                    a9wpCYS2.VqSO4Lt(false);
                                    gygsa5xIX = null;
                                } else {
                                    a9wpCYS2.rinpGNjq6(1884229327);
                                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn || NypfFTf6 == obj7) {
                                        NypfFTf6 = new JbJDb9(dlg4i6, list3, xsf5ve8ae5, i10);
                                        a9wpCYS2.IlzY9q(NypfFTf6);
                                    }
                                    dLG4I dlg4i7 = (dLG4I) NypfFTf6;
                                    HZG6iE9 hZG6iE92 = hZG6iE9;
                                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(hZG6iE92) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                                    Object NypfFTf7 = a9wpCYS2.NypfFTf();
                                    if (HFMOOd6dn2 || NypfFTf7 == obj7) {
                                        NypfFTf7 = new S2C5w(hZG6iE92, xsf5ve8ae5, 0);
                                        a9wpCYS2.IlzY9q(NypfFTf7);
                                    }
                                    dLG4I dlg4i8 = (dLG4I) NypfFTf7;
                                    boolean l844Z = xsf5ve8ae5.l844Z();
                                    OfhZnUJa ofhZnUJa = xsf5ve8ae5.HFMOOd6dn;
                                    if (l844Z) {
                                        String rGxYDgGQl = MediaCodec_L8WylxF6.rGxYDgGQl(ixqarvkbd3);
                                        if (rGxYDgGQl != null) {
                                            QardIN whjgU2 = ofhZnUJa.whjgU(rGxYDgGQl);
                                            yUcJTl = whjgU2 != null ? whjgU2.ul9uLJUM : null;
                                        }
                                        yUcJTl = ofhZnUJa.HFMOOd6dn;
                                        ezDzCv6 = o6XZn.ezDzCv6(bvwc7mu, yUcJTl);
                                    } else {
                                        ezDzCv6 = 1;
                                    }
                                    List yzolvGg = PoseTrack_wQ9Vct4zY.yzolvGg(xsf5ve8ae5, ixqarvkbd3, dlg4i7, clntcv2m5);
                                    obj6 = obj7;
                                    gygsa5xIX = DOQxh9.ul9uLJUM(ezDzCv6, j6, dlg4i7, dlg4i8, ixqarvkbd3, xsf5ve8ae5, yzolvGg);
                                    ixqarvkbd2 = ixqarvkbd3;
                                    xsf5ve8ae4 = xsf5ve8ae5;
                                    z6 = false;
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                                a9wpCYS2.VqSO4Lt(z6);
                                DataModel_yluye yluyeVar = new DataModel_yluye(xsf5ve8ae4 != null ? xsf5ve8ae4.f6rOkeW : null, ixqarvkbd2);
                                boolean z7 = !list3.isEmpty();
                                boolean ADIKda = a9wpCYS2.ADIKda(list3);
                                long j7 = j;
                                boolean UgSSdblux3 = ADIKda | a9wpCYS2.UgSSdblux(j7);
                                Context context4 = context3;
                                boolean ADIKda2 = UgSSdblux3 | a9wpCYS2.ADIKda(context4) | a9wpCYS2.ADIKda(clntcv2m5);
                                Object NypfFTf8 = a9wpCYS2.NypfFTf();
                                if (ADIKda2 || NypfFTf8 == obj6) {
                                    list2 = list3;
                                    hgowiN = new HgowiN(list2, j7, context4, clntcv2m5, 0);
                                    j5 = j7;
                                    clntcv2m4 = clntcv2m5;
                                    a9wpCYS2.IlzY9q(hgowiN);
                                } else {
                                    hgowiN = NypfFTf8;
                                    clntcv2m4 = clntcv2m5;
                                    j5 = j7;
                                    list2 = list3;
                                }
                                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) hgowiN;
                                boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list2);
                                int i11 = intValue;
                                dLG4I dlg4i9 = dlg4i;
                                boolean HFMOOd6dn3 = UgSSdblux4 | a9wpCYS2.HFMOOd6dn(dlg4i9);
                                uHflR uhflr = UgSSdblux;
                                boolean HFMOOd6dn4 = HFMOOd6dn3 | a9wpCYS2.HFMOOd6dn(uhflr);
                                dLG4I dlg4i10 = dlg4i2;
                                boolean HFMOOd6dn5 = HFMOOd6dn4 | a9wpCYS2.HFMOOd6dn(dlg4i10);
                                Object NypfFTf9 = a9wpCYS2.NypfFTf();
                                if (HFMOOd6dn5 || NypfFTf9 == obj6) {
                                    Object tsepk1jhy = new tsepK1JHy(j5, dlg4i6, list2, dlg4i10, dlg4i9, uhflr, 0);
                                    a9wpCYS2.IlzY9q(tsepk1jhy);
                                    NypfFTf9 = tsepk1jhy;
                                }
                                EffectDef_rFNUJbAal.l844Z(jmuqrVar, gygsa5xIX, j2, j6, yluyeVar, null, null, PoseTrack_hIZMnwM.AAWjF6fH(clntcv2m4, z7, oeH2scV0n2, (OeH2scV0n) NypfFTf9), a9wpCYS2, i11 & 14, 48);
                            } else {
                                a9wpCYS2.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS);
                    final Context context4 = context;
                    final clnTCv2M clntcv2m4 = clntcv2m;
                    final WJ1Ypqu wJ1Ypqu3 = wJ1Ypqu;
                    final ArrayList arrayList3 = arrayList;
                    Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, ABtCvv2, null, i5TUgJER, i54hsdt, null, EffectDef_ahYTF0COw.ABtCvv(844320662, new GDlMcAC() { // from class: azjxHzdo
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.GDlMcAC
                        public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                            Object obj6;
                            uHflR uhflr;
                            String str4;
                            uHflR uhflr2;
                            dLG4I dlg4i6;
                            dLG4I dlg4i7;
                            uHflR uhflr3;
                            bcOBOeMNL bcoboemnl4;
                            boolean z6;
                            uHflR uhflr4;
                            Timeline_xsf5Ve8AE xsf5ve8ae4;
                            bcOBOeMNL bcoboemnl5;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                            int intValue = ((Integer) obj5).intValue();
                            ((PoseTrack_jmuqr) obj3).getClass();
                            if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                                bcOBOeMNL bcoboemnl6 = bcoboemnl2;
                                String str5 = (String) bcoboemnl6.getValue();
                                final List list2 = list;
                                Timeline_xsf5Ve8AE xsf5ve8ae5 = null;
                                if (str5 != null) {
                                    Iterator it2 = list2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        Object next = it2.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, FrFCZD.rhcemTaC(str5, ":"))) {
                                            xsf5ve8ae5 = next;
                                            break;
                                        }
                                    }
                                    xsf5ve8ae5 = xsf5ve8ae5;
                                }
                                final Timeline_xsf5Ve8AE xsf5ve8ae6 = xsf5ve8ae5;
                                final long j5 = j2;
                                final long j6 = j3;
                                final dLG4I dlg4i8 = dlg4i3;
                                Object obj7 = FIgRr.f6rOkeW;
                                if (xsf5ve8ae6 != null) {
                                    a9wpCYS2.rinpGNjq6(1828576461);
                                    String str6 = (String) bcoboemnl6.getValue();
                                    str6.getClass();
                                    final boolean startsWith = str6.startsWith("aeStroke:");
                                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                                    if (NypfFTf6 == obj7) {
                                        NypfFTf6 = new Qblxt(bcoboemnl6, 5);
                                        a9wpCYS2.IlzY9q(NypfFTf6);
                                    }
                                    PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf6, a9wpCYS2, 6);
                                    String str7 = startsWith ? "Stroke Color" : "Fill Color";
                                    long AAWjF6fH2 = PoseTrack_wQ9Vct4zY.AAWjF6fH(xsf5ve8ae6, startsWith, j5);
                                    boolean ADIKda = a9wpCYS2.ADIKda(xsf5ve8ae6) | a9wpCYS2.pCMOplmOO(startsWith) | a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.UgSSdblux(j6) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                    Object NypfFTf7 = a9wpCYS2.NypfFTf();
                                    if (ADIKda || NypfFTf7 == obj7) {
                                        NypfFTf7 = new dLG4I() { // from class: ZedzD
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj8) {
                                                Timeline_xsf5Ve8AE ADIKda2 = PoseTrack_wQ9Vct4zY.ADIKda(Timeline_xsf5Ve8AE.this, startsWith, ((Long) obj8).longValue(), j5, j6);
                                                List<Timeline_xsf5Ve8AE> list3 = list2;
                                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                                for (Timeline_xsf5Ve8AE xsf5ve8ae7 : list3) {
                                                    if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae7.f6rOkeW, ADIKda2.f6rOkeW)) {
                                                        xsf5ve8ae7 = ADIKda2;
                                                    }
                                                    arrayList4.add(xsf5ve8ae7);
                                                }
                                                dlg4i8.invoke(arrayList4);
                                                return RHta768t.f6rOkeW;
                                            }
                                        };
                                        a9wpCYS2.IlzY9q(NypfFTf7);
                                    }
                                    UI_ktUO5n5xH ktuo5n5xh2 = UI_ktUO5n5xH.this;
                                    List list3 = (List) ktuo5n5xh2.AAWjF6fH;
                                    dLG4I dlg4i9 = (dLG4I) ktuo5n5xh2.QVd7WzeM;
                                    dLG4I dlg4i10 = (dLG4I) ktuo5n5xh2.ETXmI;
                                    dLG4I dlg4i11 = (dLG4I) ktuo5n5xh2.yzolvGg;
                                    String str8 = (String) bcoboemnl6.getValue();
                                    str8.getClass();
                                    EffectDef_a21.ezDzCv6(str7, AAWjF6fH2, (dLG4I) NypfFTf7, list3, dlg4i9, dlg4i10, dlg4i11, false, null, str8, a9wpCYS2, 0, 384);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    WJ1Ypqu wJ1Ypqu4 = WJ1Ypqu.ADIKda;
                                    WJ1Ypqu wJ1Ypqu5 = wJ1Ypqu3;
                                    dLG4I dlg4i12 = dlg4i;
                                    uHflR uhflr5 = UgSSdblux;
                                    dLG4I dlg4i13 = dlg4i2;
                                    bcOBOeMNL bcoboemnl7 = bcoboemnl;
                                    if (wJ1Ypqu5 == wJ1Ypqu4) {
                                        a9wpCYS2.rinpGNjq6(1829462596);
                                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                                        if (NypfFTf8 == obj7) {
                                            NypfFTf8 = new Qblxt(bcoboemnl7, 7);
                                            a9wpCYS2.IlzY9q(NypfFTf8);
                                        }
                                        PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf8, a9wpCYS2, 6);
                                        boolean ADIKda2 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.HFMOOd6dn(dlg4i12) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i13);
                                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                                        if (ADIKda2 || NypfFTf9 == obj7) {
                                            bcoboemnl5 = bcoboemnl7;
                                            Object aZnz2Pm = new AZnz2Pm(bcoboemnl5, list2, dlg4i8, dlg4i13, dlg4i12, uhflr5, 0);
                                            a9wpCYS2.IlzY9q(aZnz2Pm);
                                            NypfFTf9 = aZnz2Pm;
                                        } else {
                                            bcoboemnl5 = bcoboemnl7;
                                        }
                                        dLG4I dlg4i14 = (dLG4I) NypfFTf9;
                                        Object NypfFTf10 = a9wpCYS2.NypfFTf();
                                        if (NypfFTf10 == obj7) {
                                            NypfFTf10 = new Qblxt(bcoboemnl5, 8);
                                            a9wpCYS2.IlzY9q(NypfFTf10);
                                        }
                                        EffectDef_SzY3wFc.f6rOkeW(dlg4i14, (OeH2scV0n) NypfFTf10, a9wpCYS2, 48);
                                        a9wpCYS2.VqSO4Lt(false);
                                    } else {
                                        dLG4I dlg4i15 = dlg4i13;
                                        dLG4I dlg4i16 = dlg4i12;
                                        WJ1Ypqu wJ1Ypqu6 = WJ1Ypqu.QVd7WzeM;
                                        long j7 = j;
                                        if (wJ1Ypqu5 == wJ1Ypqu6) {
                                            a9wpCYS2.rinpGNjq6(1829744479);
                                            Object NypfFTf11 = a9wpCYS2.NypfFTf();
                                            if (NypfFTf11 == obj7) {
                                                NypfFTf11 = new Qblxt(bcoboemnl7, 9);
                                                a9wpCYS2.IlzY9q(NypfFTf11);
                                            }
                                            PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf11, a9wpCYS2, 6);
                                            boolean UgSSdblux3 = a9wpCYS2.UgSSdblux(j7);
                                            long j8 = j4;
                                            boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j8) | UgSSdblux3 | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                            Object NypfFTf12 = a9wpCYS2.NypfFTf();
                                            if (UgSSdblux4 || NypfFTf12 == obj7) {
                                                Object l0kFAw = new L0kFAw(j7, j8, dlg4i8, list2, dlg4i15, bcoboemnl7, dlg4i16, uhflr5, 0);
                                                a9wpCYS2.IlzY9q(l0kFAw);
                                                NypfFTf12 = l0kFAw;
                                            }
                                            EffectDef_SzY3wFc.yzolvGg((dLG4I) NypfFTf12, a9wpCYS2, 0);
                                            a9wpCYS2.VqSO4Lt(false);
                                        } else {
                                            WJ1Ypqu wJ1Ypqu7 = WJ1Ypqu.AAWjF6fH;
                                            Timeline_xsf5Ve8AE xsf5ve8ae7 = xsf5ve8ae3;
                                            ArrayList arrayList4 = arrayList3;
                                            ixQaRVkBD ixqarvkbd2 = ixqarvkbd;
                                            bcOBOeMNL bcoboemnl8 = bcoboemnl3;
                                            if (wJ1Ypqu5 != wJ1Ypqu7 || xsf5ve8ae7 == null) {
                                                a9wpCYS2.rinpGNjq6(-356574376);
                                                String str9 = str;
                                                boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(str9) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true);
                                                Object NypfFTf13 = a9wpCYS2.NypfFTf();
                                                if (HFMOOd6dn || NypfFTf13 == obj7) {
                                                    obj6 = obj7;
                                                    Object znzo1 = new znzO1(str9, uhflr5, dlg4i16, dlg4i15, list2, 0);
                                                    uhflr = uhflr5;
                                                    str4 = str9;
                                                    dlg4i15 = dlg4i15;
                                                    dlg4i16 = dlg4i16;
                                                    a9wpCYS2.IlzY9q(znzo1);
                                                    NypfFTf13 = znzo1;
                                                } else {
                                                    str4 = str9;
                                                    uhflr = uhflr5;
                                                    obj6 = obj7;
                                                }
                                                dLG4I dlg4i17 = (dLG4I) NypfFTf13;
                                                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                                Object NypfFTf14 = a9wpCYS2.NypfFTf();
                                                if (HFMOOd6dn2 || NypfFTf14 == obj6) {
                                                    NypfFTf14 = new Ubrh8(4, dlg4i8, list2);
                                                    a9wpCYS2.IlzY9q(NypfFTf14);
                                                }
                                                dLG4I dlg4i18 = (dLG4I) NypfFTf14;
                                                boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str4) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                                Object NypfFTf15 = a9wpCYS2.NypfFTf();
                                                if (HFMOOd6dn3 || NypfFTf15 == obj6) {
                                                    dLG4I dlg4i19 = dlg4i15;
                                                    String str10 = str4;
                                                    dLG4I dlg4i20 = dlg4i16;
                                                    uhflr2 = uhflr;
                                                    Object r3XfyHTo = new R3XfyHTo(str10, dlg4i20, dlg4i19, dlg4i8, list2, 0);
                                                    dlg4i16 = dlg4i20;
                                                    dlg4i6 = dlg4i8;
                                                    dlg4i15 = dlg4i19;
                                                    a9wpCYS2.IlzY9q(r3XfyHTo);
                                                    NypfFTf15 = r3XfyHTo;
                                                } else {
                                                    dlg4i6 = dlg4i8;
                                                    uhflr2 = uhflr;
                                                }
                                                dLG4I dlg4i21 = (dLG4I) NypfFTf15;
                                                boolean UgSSdblux5 = a9wpCYS2.UgSSdblux(j7);
                                                Context context5 = context4;
                                                boolean ADIKda3 = UgSSdblux5 | a9wpCYS2.ADIKda(context5);
                                                clnTCv2M clntcv2m5 = clntcv2m4;
                                                boolean ADIKda4 = ADIKda3 | a9wpCYS2.ADIKda(clntcv2m5);
                                                Object NypfFTf16 = a9wpCYS2.NypfFTf();
                                                if (ADIKda4 || NypfFTf16 == obj6) {
                                                    NypfFTf16 = new hQ8zox7Zz(j7, context5, clntcv2m5, 0);
                                                    a9wpCYS2.IlzY9q(NypfFTf16);
                                                }
                                                dLG4I dlg4i22 = (dLG4I) NypfFTf16;
                                                boolean ADIKda5 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr2) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                                Object NypfFTf17 = a9wpCYS2.NypfFTf();
                                                if (ADIKda5 || NypfFTf17 == obj6) {
                                                    dLG4I dlg4i23 = dlg4i15;
                                                    uHflR uhflr6 = uhflr2;
                                                    NypfFTf17 = new Ab5jn7lh5(list2, dlg4i6, dlg4i23, dlg4i16, uhflr6, 0);
                                                    dlg4i7 = dlg4i6;
                                                    uhflr3 = uhflr6;
                                                    list2 = list2;
                                                    dlg4i15 = dlg4i23;
                                                    a9wpCYS2.IlzY9q(NypfFTf17);
                                                } else {
                                                    uhflr3 = uhflr2;
                                                    dlg4i7 = dlg4i6;
                                                }
                                                dLG4I dlg4i24 = (dLG4I) NypfFTf17;
                                                boolean ADIKda6 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7);
                                                Object NypfFTf18 = a9wpCYS2.NypfFTf();
                                                if (ADIKda6 || NypfFTf18 == obj6) {
                                                    NypfFTf18 = new waF2MR2p(0, dlg4i7, list2);
                                                    a9wpCYS2.IlzY9q(NypfFTf18);
                                                }
                                                HZG6iE9 hZG6iE92 = (HZG6iE9) NypfFTf18;
                                                boolean ADIKda7 = a9wpCYS2.ADIKda(arrayList4) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr3) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                                Object NypfFTf19 = a9wpCYS2.NypfFTf();
                                                if (ADIKda7 || NypfFTf19 == obj6) {
                                                    uHflR uhflr7 = uhflr3;
                                                    bcoboemnl4 = bcoboemnl7;
                                                    dLG4I dlg4i25 = dlg4i7;
                                                    z6 = false;
                                                    Object qblxt = new Qblxt(arrayList4, bcoboemnl4, list2, dlg4i25, dlg4i15, dlg4i16, uhflr7);
                                                    dlg4i7 = dlg4i25;
                                                    uhflr4 = uhflr7;
                                                    a9wpCYS2.IlzY9q(qblxt);
                                                    NypfFTf19 = qblxt;
                                                } else {
                                                    uhflr4 = uhflr3;
                                                    bcoboemnl4 = bcoboemnl7;
                                                    z6 = false;
                                                }
                                                a9wpCYS2.rinpGNjq6(-356527611);
                                                HZG6iE9 hZG6iE93 = hZG6iE9;
                                                PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(296606729, new z0YHG9DM(j5, j6, ixqarvkbd2, dlg4i15, dlg4i7, list2, hZG6iE93, bvwc7mu, bcoboemnl4, bcoboemnl8, bcoboemnl6), a9wpCYS2);
                                                a9wpCYS2.VqSO4Lt(z6);
                                                PoseTrack_hIZMnwM.l844Z(uhflr4, list2, xsf5ve8ae7, j5, j6, ixqarvkbd2, dlg4i15, dlg4i17, dlg4i18, dlg4i21, dlg4i22, dlg4i24, hZG6iE92, (OeH2scV0n) NypfFTf19, hZG6iE93, ABtCvv3, a9wpCYS2, 0);
                                                a9wpCYS2.VqSO4Lt(z6);
                                            } else {
                                                a9wpCYS2.rinpGNjq6(1830278392);
                                                Object NypfFTf20 = a9wpCYS2.NypfFTf();
                                                if (NypfFTf20 == obj7) {
                                                    NypfFTf20 = new Qblxt(bcoboemnl7, 10);
                                                    a9wpCYS2.IlzY9q(NypfFTf20);
                                                }
                                                PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf20, a9wpCYS2, 6);
                                                boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true) | a9wpCYS2.l844Z(ixqarvkbd2 == null ? -1 : ixqarvkbd2.ordinal()) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                                Object NypfFTf21 = a9wpCYS2.NypfFTf();
                                                if (HFMOOd6dn4 || NypfFTf21 == obj7) {
                                                    xsf5ve8ae4 = xsf5ve8ae7;
                                                    Object jds0l = new Jds0l(dlg4i8, list2, ixqarvkbd2, dlg4i15, bcoboemnl7, bcoboemnl8, 0);
                                                    a9wpCYS2.IlzY9q(jds0l);
                                                    NypfFTf21 = jds0l;
                                                } else {
                                                    xsf5ve8ae4 = xsf5ve8ae7;
                                                }
                                                HZG6iE9 hZG6iE94 = (HZG6iE9) NypfFTf21;
                                                boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                                Object NypfFTf22 = a9wpCYS2.NypfFTf();
                                                if (HFMOOd6dn5 || NypfFTf22 == obj7) {
                                                    NypfFTf22 = new Ubrh8(5, dlg4i8, list2);
                                                    a9wpCYS2.IlzY9q(NypfFTf22);
                                                }
                                                EffectDef_SzY3wFc.ezDzCv6(xsf5ve8ae4, hZG6iE94, (dLG4I) NypfFTf22, arrayList4, a9wpCYS2, 0, 0);
                                                a9wpCYS2.VqSO4Lt(false);
                                            }
                                        }
                                    }
                                }
                            } else {
                                a9wpCYS2.VIhQS3();
                            }
                            return RHta768t.f6rOkeW;
                        }
                    }, a9wpCYS), a9wpCYS, (i2 >> 9) & Token.VAR, Token.COLONCOLON);
                }
                z2 = Ads_z;
                NypfFTf3 = a9wpCYS.NypfFTf();
                if (!z2) {
                }
                NypfFTf3 = new bVWC7MU(str3, null);
                a9wpCYS.IlzY9q(NypfFTf3);
                final bVWC7MU bvwc7mu2 = (bVWC7MU) NypfFTf3;
                boolean MediaCodec_z42 = Ads_z;
                QVd7WzeM = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
                if (xsf5ve8ae2 != null) {
                }
                NypfFTf4 = a9wpCYS.NypfFTf();
                if (NypfFTf4 == ss1Var) {
                }
                UgSSdblux = PoseTrack_O0iJc.UgSSdblux(QVd7WzeM, z5, (OeH2scV0n) NypfFTf4, a9wpCYS);
                if (UgSSdblux.whjgU()) {
                }
                i54hsdt = QVd7WzeM;
                i2 = i7;
                arrayList = arrayList2;
                clntcv2m = clntcv2m2;
                context = context2;
                a9wpCYS.rinpGNjq6(229541079);
                a9wpCYS.VqSO4Lt(z3);
                i5TUgJER = null;
                xsf5ve8ae = xsf5ve8ae2;
                final Timeline_xsf5Ve8AE xsf5ve8ae32 = xsf5ve8ae;
                final Context context32 = context;
                final clnTCv2M clntcv2m32 = clntcv2m;
                PoseTrack_I5TUgJER ABtCvv22 = EffectDef_ahYTF0COw.ABtCvv(-1586429803, new GDlMcAC() { // from class: DfAAyse
                    /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
                    
                        if (r5 != null) goto L40;
                     */
                    @Override // defpackage.GDlMcAC
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                        Timeline_xsf5Ve8AE xsf5ve8ae4;
                        Object obj6;
                        boolean z6;
                        ixQaRVkBD ixqarvkbd2;
                        Gygsa5xIX gygsa5xIX;
                        Object hgowiN;
                        List list2;
                        long j5;
                        clnTCv2M clntcv2m42;
                        YUcJTl yUcJTl;
                        int ezDzCv6;
                        PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj3;
                        PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                        int intValue = ((Integer) obj5).intValue();
                        jmuqrVar.getClass();
                        if ((intValue & 6) == 0) {
                            intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                        }
                        int i10 = 0;
                        if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                            a9wpCYS2.rinpGNjq6(154351431);
                            long j6 = j3;
                            Timeline_xsf5Ve8AE xsf5ve8ae5 = xsf5ve8ae32;
                            ixQaRVkBD ixqarvkbd3 = ixqarvkbd;
                            clnTCv2M clntcv2m5 = clntcv2m32;
                            List list3 = list;
                            dLG4I dlg4i6 = dlg4i3;
                            Object obj7 = FIgRr.f6rOkeW;
                            if (xsf5ve8ae5 == null || ixqarvkbd3 == null || !xsf5ve8ae5.HFMOOd6dn(true).contains(ixqarvkbd3)) {
                                xsf5ve8ae4 = xsf5ve8ae5;
                                obj6 = obj7;
                                z6 = false;
                                ixqarvkbd2 = ixqarvkbd3;
                                a9wpCYS2.rinpGNjq6(1884928283);
                                a9wpCYS2.VqSO4Lt(false);
                                gygsa5xIX = null;
                            } else {
                                a9wpCYS2.rinpGNjq6(1884229327);
                                boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                                if (HFMOOd6dn || NypfFTf6 == obj7) {
                                    NypfFTf6 = new JbJDb9(dlg4i6, list3, xsf5ve8ae5, i10);
                                    a9wpCYS2.IlzY9q(NypfFTf6);
                                }
                                dLG4I dlg4i7 = (dLG4I) NypfFTf6;
                                HZG6iE9 hZG6iE92 = hZG6iE9;
                                boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(hZG6iE92) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                                Object NypfFTf7 = a9wpCYS2.NypfFTf();
                                if (HFMOOd6dn2 || NypfFTf7 == obj7) {
                                    NypfFTf7 = new S2C5w(hZG6iE92, xsf5ve8ae5, 0);
                                    a9wpCYS2.IlzY9q(NypfFTf7);
                                }
                                dLG4I dlg4i8 = (dLG4I) NypfFTf7;
                                boolean l844Z = xsf5ve8ae5.l844Z();
                                OfhZnUJa ofhZnUJa = xsf5ve8ae5.HFMOOd6dn;
                                if (l844Z) {
                                    String rGxYDgGQl = MediaCodec_L8WylxF6.rGxYDgGQl(ixqarvkbd3);
                                    if (rGxYDgGQl != null) {
                                        QardIN whjgU2 = ofhZnUJa.whjgU(rGxYDgGQl);
                                        yUcJTl = whjgU2 != null ? whjgU2.ul9uLJUM : null;
                                    }
                                    yUcJTl = ofhZnUJa.HFMOOd6dn;
                                    ezDzCv6 = o6XZn.ezDzCv6(bvwc7mu2, yUcJTl);
                                } else {
                                    ezDzCv6 = 1;
                                }
                                List yzolvGg = PoseTrack_wQ9Vct4zY.yzolvGg(xsf5ve8ae5, ixqarvkbd3, dlg4i7, clntcv2m5);
                                obj6 = obj7;
                                gygsa5xIX = DOQxh9.ul9uLJUM(ezDzCv6, j6, dlg4i7, dlg4i8, ixqarvkbd3, xsf5ve8ae5, yzolvGg);
                                ixqarvkbd2 = ixqarvkbd3;
                                xsf5ve8ae4 = xsf5ve8ae5;
                                z6 = false;
                                a9wpCYS2.VqSO4Lt(false);
                            }
                            a9wpCYS2.VqSO4Lt(z6);
                            DataModel_yluye yluyeVar = new DataModel_yluye(xsf5ve8ae4 != null ? xsf5ve8ae4.f6rOkeW : null, ixqarvkbd2);
                            boolean z7 = !list3.isEmpty();
                            boolean ADIKda = a9wpCYS2.ADIKda(list3);
                            long j7 = j;
                            boolean UgSSdblux3 = ADIKda | a9wpCYS2.UgSSdblux(j7);
                            Context context42 = context32;
                            boolean ADIKda2 = UgSSdblux3 | a9wpCYS2.ADIKda(context42) | a9wpCYS2.ADIKda(clntcv2m5);
                            Object NypfFTf8 = a9wpCYS2.NypfFTf();
                            if (ADIKda2 || NypfFTf8 == obj6) {
                                list2 = list3;
                                hgowiN = new HgowiN(list2, j7, context42, clntcv2m5, 0);
                                j5 = j7;
                                clntcv2m42 = clntcv2m5;
                                a9wpCYS2.IlzY9q(hgowiN);
                            } else {
                                hgowiN = NypfFTf8;
                                clntcv2m42 = clntcv2m5;
                                j5 = j7;
                                list2 = list3;
                            }
                            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) hgowiN;
                            boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list2);
                            int i11 = intValue;
                            dLG4I dlg4i9 = dlg4i;
                            boolean HFMOOd6dn3 = UgSSdblux4 | a9wpCYS2.HFMOOd6dn(dlg4i9);
                            uHflR uhflr = UgSSdblux;
                            boolean HFMOOd6dn4 = HFMOOd6dn3 | a9wpCYS2.HFMOOd6dn(uhflr);
                            dLG4I dlg4i10 = dlg4i2;
                            boolean HFMOOd6dn5 = HFMOOd6dn4 | a9wpCYS2.HFMOOd6dn(dlg4i10);
                            Object NypfFTf9 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn5 || NypfFTf9 == obj6) {
                                Object tsepk1jhy = new tsepK1JHy(j5, dlg4i6, list2, dlg4i10, dlg4i9, uhflr, 0);
                                a9wpCYS2.IlzY9q(tsepk1jhy);
                                NypfFTf9 = tsepk1jhy;
                            }
                            EffectDef_rFNUJbAal.l844Z(jmuqrVar, gygsa5xIX, j2, j6, yluyeVar, null, null, PoseTrack_hIZMnwM.AAWjF6fH(clntcv2m42, z7, oeH2scV0n2, (OeH2scV0n) NypfFTf9), a9wpCYS2, i11 & 14, 48);
                        } else {
                            a9wpCYS2.VIhQS3();
                        }
                        return RHta768t.f6rOkeW;
                    }
                }, a9wpCYS);
                final Context context42 = context;
                final clnTCv2M clntcv2m42 = clntcv2m;
                final WJ1Ypqu wJ1Ypqu32 = wJ1Ypqu;
                final ArrayList arrayList32 = arrayList;
                Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, ABtCvv22, null, i5TUgJER, i54hsdt, null, EffectDef_ahYTF0COw.ABtCvv(844320662, new GDlMcAC() { // from class: azjxHzdo
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.GDlMcAC
                    public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                        Object obj6;
                        uHflR uhflr;
                        String str4;
                        uHflR uhflr2;
                        dLG4I dlg4i6;
                        dLG4I dlg4i7;
                        uHflR uhflr3;
                        bcOBOeMNL bcoboemnl4;
                        boolean z6;
                        uHflR uhflr4;
                        Timeline_xsf5Ve8AE xsf5ve8ae4;
                        bcOBOeMNL bcoboemnl5;
                        PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                        int intValue = ((Integer) obj5).intValue();
                        ((PoseTrack_jmuqr) obj3).getClass();
                        if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                            bcOBOeMNL bcoboemnl6 = bcoboemnl2;
                            String str5 = (String) bcoboemnl6.getValue();
                            final List list2 = list;
                            Timeline_xsf5Ve8AE xsf5ve8ae5 = null;
                            if (str5 != null) {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    Object next = it2.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, FrFCZD.rhcemTaC(str5, ":"))) {
                                        xsf5ve8ae5 = next;
                                        break;
                                    }
                                }
                                xsf5ve8ae5 = xsf5ve8ae5;
                            }
                            final Timeline_xsf5Ve8AE xsf5ve8ae6 = xsf5ve8ae5;
                            final long j5 = j2;
                            final long j6 = j3;
                            final dLG4I dlg4i8 = dlg4i3;
                            Object obj7 = FIgRr.f6rOkeW;
                            if (xsf5ve8ae6 != null) {
                                a9wpCYS2.rinpGNjq6(1828576461);
                                String str6 = (String) bcoboemnl6.getValue();
                                str6.getClass();
                                final boolean startsWith = str6.startsWith("aeStroke:");
                                Object NypfFTf6 = a9wpCYS2.NypfFTf();
                                if (NypfFTf6 == obj7) {
                                    NypfFTf6 = new Qblxt(bcoboemnl6, 5);
                                    a9wpCYS2.IlzY9q(NypfFTf6);
                                }
                                PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf6, a9wpCYS2, 6);
                                String str7 = startsWith ? "Stroke Color" : "Fill Color";
                                long AAWjF6fH2 = PoseTrack_wQ9Vct4zY.AAWjF6fH(xsf5ve8ae6, startsWith, j5);
                                boolean ADIKda = a9wpCYS2.ADIKda(xsf5ve8ae6) | a9wpCYS2.pCMOplmOO(startsWith) | a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.UgSSdblux(j6) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                Object NypfFTf7 = a9wpCYS2.NypfFTf();
                                if (ADIKda || NypfFTf7 == obj7) {
                                    NypfFTf7 = new dLG4I() { // from class: ZedzD
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj8) {
                                            Timeline_xsf5Ve8AE ADIKda2 = PoseTrack_wQ9Vct4zY.ADIKda(Timeline_xsf5Ve8AE.this, startsWith, ((Long) obj8).longValue(), j5, j6);
                                            List<Timeline_xsf5Ve8AE> list3 = list2;
                                            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                            for (Timeline_xsf5Ve8AE xsf5ve8ae7 : list3) {
                                                if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae7.f6rOkeW, ADIKda2.f6rOkeW)) {
                                                    xsf5ve8ae7 = ADIKda2;
                                                }
                                                arrayList4.add(xsf5ve8ae7);
                                            }
                                            dlg4i8.invoke(arrayList4);
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    a9wpCYS2.IlzY9q(NypfFTf7);
                                }
                                UI_ktUO5n5xH ktuo5n5xh2 = UI_ktUO5n5xH.this;
                                List list3 = (List) ktuo5n5xh2.AAWjF6fH;
                                dLG4I dlg4i9 = (dLG4I) ktuo5n5xh2.QVd7WzeM;
                                dLG4I dlg4i10 = (dLG4I) ktuo5n5xh2.ETXmI;
                                dLG4I dlg4i11 = (dLG4I) ktuo5n5xh2.yzolvGg;
                                String str8 = (String) bcoboemnl6.getValue();
                                str8.getClass();
                                EffectDef_a21.ezDzCv6(str7, AAWjF6fH2, (dLG4I) NypfFTf7, list3, dlg4i9, dlg4i10, dlg4i11, false, null, str8, a9wpCYS2, 0, 384);
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                WJ1Ypqu wJ1Ypqu4 = WJ1Ypqu.ADIKda;
                                WJ1Ypqu wJ1Ypqu5 = wJ1Ypqu32;
                                dLG4I dlg4i12 = dlg4i;
                                uHflR uhflr5 = UgSSdblux;
                                dLG4I dlg4i13 = dlg4i2;
                                bcOBOeMNL bcoboemnl7 = bcoboemnl;
                                if (wJ1Ypqu5 == wJ1Ypqu4) {
                                    a9wpCYS2.rinpGNjq6(1829462596);
                                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                                    if (NypfFTf8 == obj7) {
                                        NypfFTf8 = new Qblxt(bcoboemnl7, 7);
                                        a9wpCYS2.IlzY9q(NypfFTf8);
                                    }
                                    PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf8, a9wpCYS2, 6);
                                    boolean ADIKda2 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.HFMOOd6dn(dlg4i12) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i13);
                                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                                    if (ADIKda2 || NypfFTf9 == obj7) {
                                        bcoboemnl5 = bcoboemnl7;
                                        Object aZnz2Pm = new AZnz2Pm(bcoboemnl5, list2, dlg4i8, dlg4i13, dlg4i12, uhflr5, 0);
                                        a9wpCYS2.IlzY9q(aZnz2Pm);
                                        NypfFTf9 = aZnz2Pm;
                                    } else {
                                        bcoboemnl5 = bcoboemnl7;
                                    }
                                    dLG4I dlg4i14 = (dLG4I) NypfFTf9;
                                    Object NypfFTf10 = a9wpCYS2.NypfFTf();
                                    if (NypfFTf10 == obj7) {
                                        NypfFTf10 = new Qblxt(bcoboemnl5, 8);
                                        a9wpCYS2.IlzY9q(NypfFTf10);
                                    }
                                    EffectDef_SzY3wFc.f6rOkeW(dlg4i14, (OeH2scV0n) NypfFTf10, a9wpCYS2, 48);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    dLG4I dlg4i15 = dlg4i13;
                                    dLG4I dlg4i16 = dlg4i12;
                                    WJ1Ypqu wJ1Ypqu6 = WJ1Ypqu.QVd7WzeM;
                                    long j7 = j;
                                    if (wJ1Ypqu5 == wJ1Ypqu6) {
                                        a9wpCYS2.rinpGNjq6(1829744479);
                                        Object NypfFTf11 = a9wpCYS2.NypfFTf();
                                        if (NypfFTf11 == obj7) {
                                            NypfFTf11 = new Qblxt(bcoboemnl7, 9);
                                            a9wpCYS2.IlzY9q(NypfFTf11);
                                        }
                                        PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf11, a9wpCYS2, 6);
                                        boolean UgSSdblux3 = a9wpCYS2.UgSSdblux(j7);
                                        long j8 = j4;
                                        boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j8) | UgSSdblux3 | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                        Object NypfFTf12 = a9wpCYS2.NypfFTf();
                                        if (UgSSdblux4 || NypfFTf12 == obj7) {
                                            Object l0kFAw = new L0kFAw(j7, j8, dlg4i8, list2, dlg4i15, bcoboemnl7, dlg4i16, uhflr5, 0);
                                            a9wpCYS2.IlzY9q(l0kFAw);
                                            NypfFTf12 = l0kFAw;
                                        }
                                        EffectDef_SzY3wFc.yzolvGg((dLG4I) NypfFTf12, a9wpCYS2, 0);
                                        a9wpCYS2.VqSO4Lt(false);
                                    } else {
                                        WJ1Ypqu wJ1Ypqu7 = WJ1Ypqu.AAWjF6fH;
                                        Timeline_xsf5Ve8AE xsf5ve8ae7 = xsf5ve8ae32;
                                        ArrayList arrayList4 = arrayList32;
                                        ixQaRVkBD ixqarvkbd2 = ixqarvkbd;
                                        bcOBOeMNL bcoboemnl8 = bcoboemnl3;
                                        if (wJ1Ypqu5 != wJ1Ypqu7 || xsf5ve8ae7 == null) {
                                            a9wpCYS2.rinpGNjq6(-356574376);
                                            String str9 = str;
                                            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(str9) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true);
                                            Object NypfFTf13 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn || NypfFTf13 == obj7) {
                                                obj6 = obj7;
                                                Object znzo1 = new znzO1(str9, uhflr5, dlg4i16, dlg4i15, list2, 0);
                                                uhflr = uhflr5;
                                                str4 = str9;
                                                dlg4i15 = dlg4i15;
                                                dlg4i16 = dlg4i16;
                                                a9wpCYS2.IlzY9q(znzo1);
                                                NypfFTf13 = znzo1;
                                            } else {
                                                str4 = str9;
                                                uhflr = uhflr5;
                                                obj6 = obj7;
                                            }
                                            dLG4I dlg4i17 = (dLG4I) NypfFTf13;
                                            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                            Object NypfFTf14 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn2 || NypfFTf14 == obj6) {
                                                NypfFTf14 = new Ubrh8(4, dlg4i8, list2);
                                                a9wpCYS2.IlzY9q(NypfFTf14);
                                            }
                                            dLG4I dlg4i18 = (dLG4I) NypfFTf14;
                                            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str4) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                            Object NypfFTf15 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn3 || NypfFTf15 == obj6) {
                                                dLG4I dlg4i19 = dlg4i15;
                                                String str10 = str4;
                                                dLG4I dlg4i20 = dlg4i16;
                                                uhflr2 = uhflr;
                                                Object r3XfyHTo = new R3XfyHTo(str10, dlg4i20, dlg4i19, dlg4i8, list2, 0);
                                                dlg4i16 = dlg4i20;
                                                dlg4i6 = dlg4i8;
                                                dlg4i15 = dlg4i19;
                                                a9wpCYS2.IlzY9q(r3XfyHTo);
                                                NypfFTf15 = r3XfyHTo;
                                            } else {
                                                dlg4i6 = dlg4i8;
                                                uhflr2 = uhflr;
                                            }
                                            dLG4I dlg4i21 = (dLG4I) NypfFTf15;
                                            boolean UgSSdblux5 = a9wpCYS2.UgSSdblux(j7);
                                            Context context5 = context42;
                                            boolean ADIKda3 = UgSSdblux5 | a9wpCYS2.ADIKda(context5);
                                            clnTCv2M clntcv2m5 = clntcv2m42;
                                            boolean ADIKda4 = ADIKda3 | a9wpCYS2.ADIKda(clntcv2m5);
                                            Object NypfFTf16 = a9wpCYS2.NypfFTf();
                                            if (ADIKda4 || NypfFTf16 == obj6) {
                                                NypfFTf16 = new hQ8zox7Zz(j7, context5, clntcv2m5, 0);
                                                a9wpCYS2.IlzY9q(NypfFTf16);
                                            }
                                            dLG4I dlg4i22 = (dLG4I) NypfFTf16;
                                            boolean ADIKda5 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr2) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                            Object NypfFTf17 = a9wpCYS2.NypfFTf();
                                            if (ADIKda5 || NypfFTf17 == obj6) {
                                                dLG4I dlg4i23 = dlg4i15;
                                                uHflR uhflr6 = uhflr2;
                                                NypfFTf17 = new Ab5jn7lh5(list2, dlg4i6, dlg4i23, dlg4i16, uhflr6, 0);
                                                dlg4i7 = dlg4i6;
                                                uhflr3 = uhflr6;
                                                list2 = list2;
                                                dlg4i15 = dlg4i23;
                                                a9wpCYS2.IlzY9q(NypfFTf17);
                                            } else {
                                                uhflr3 = uhflr2;
                                                dlg4i7 = dlg4i6;
                                            }
                                            dLG4I dlg4i24 = (dLG4I) NypfFTf17;
                                            boolean ADIKda6 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7);
                                            Object NypfFTf18 = a9wpCYS2.NypfFTf();
                                            if (ADIKda6 || NypfFTf18 == obj6) {
                                                NypfFTf18 = new waF2MR2p(0, dlg4i7, list2);
                                                a9wpCYS2.IlzY9q(NypfFTf18);
                                            }
                                            HZG6iE9 hZG6iE92 = (HZG6iE9) NypfFTf18;
                                            boolean ADIKda7 = a9wpCYS2.ADIKda(arrayList4) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr3) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                            Object NypfFTf19 = a9wpCYS2.NypfFTf();
                                            if (ADIKda7 || NypfFTf19 == obj6) {
                                                uHflR uhflr7 = uhflr3;
                                                bcoboemnl4 = bcoboemnl7;
                                                dLG4I dlg4i25 = dlg4i7;
                                                z6 = false;
                                                Object qblxt = new Qblxt(arrayList4, bcoboemnl4, list2, dlg4i25, dlg4i15, dlg4i16, uhflr7);
                                                dlg4i7 = dlg4i25;
                                                uhflr4 = uhflr7;
                                                a9wpCYS2.IlzY9q(qblxt);
                                                NypfFTf19 = qblxt;
                                            } else {
                                                uhflr4 = uhflr3;
                                                bcoboemnl4 = bcoboemnl7;
                                                z6 = false;
                                            }
                                            a9wpCYS2.rinpGNjq6(-356527611);
                                            HZG6iE9 hZG6iE93 = hZG6iE9;
                                            PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(296606729, new z0YHG9DM(j5, j6, ixqarvkbd2, dlg4i15, dlg4i7, list2, hZG6iE93, bvwc7mu2, bcoboemnl4, bcoboemnl8, bcoboemnl6), a9wpCYS2);
                                            a9wpCYS2.VqSO4Lt(z6);
                                            PoseTrack_hIZMnwM.l844Z(uhflr4, list2, xsf5ve8ae7, j5, j6, ixqarvkbd2, dlg4i15, dlg4i17, dlg4i18, dlg4i21, dlg4i22, dlg4i24, hZG6iE92, (OeH2scV0n) NypfFTf19, hZG6iE93, ABtCvv3, a9wpCYS2, 0);
                                            a9wpCYS2.VqSO4Lt(z6);
                                        } else {
                                            a9wpCYS2.rinpGNjq6(1830278392);
                                            Object NypfFTf20 = a9wpCYS2.NypfFTf();
                                            if (NypfFTf20 == obj7) {
                                                NypfFTf20 = new Qblxt(bcoboemnl7, 10);
                                                a9wpCYS2.IlzY9q(NypfFTf20);
                                            }
                                            PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf20, a9wpCYS2, 6);
                                            boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true) | a9wpCYS2.l844Z(ixqarvkbd2 == null ? -1 : ixqarvkbd2.ordinal()) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                            Object NypfFTf21 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn4 || NypfFTf21 == obj7) {
                                                xsf5ve8ae4 = xsf5ve8ae7;
                                                Object jds0l = new Jds0l(dlg4i8, list2, ixqarvkbd2, dlg4i15, bcoboemnl7, bcoboemnl8, 0);
                                                a9wpCYS2.IlzY9q(jds0l);
                                                NypfFTf21 = jds0l;
                                            } else {
                                                xsf5ve8ae4 = xsf5ve8ae7;
                                            }
                                            HZG6iE9 hZG6iE94 = (HZG6iE9) NypfFTf21;
                                            boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                            Object NypfFTf22 = a9wpCYS2.NypfFTf();
                                            if (HFMOOd6dn5 || NypfFTf22 == obj7) {
                                                NypfFTf22 = new Ubrh8(5, dlg4i8, list2);
                                                a9wpCYS2.IlzY9q(NypfFTf22);
                                            }
                                            EffectDef_SzY3wFc.ezDzCv6(xsf5ve8ae4, hZG6iE94, (dLG4I) NypfFTf22, arrayList4, a9wpCYS2, 0, 0);
                                            a9wpCYS2.VqSO4Lt(false);
                                        }
                                    }
                                }
                            }
                        } else {
                            a9wpCYS2.VIhQS3();
                        }
                        return RHta768t.f6rOkeW;
                    }
                }, a9wpCYS), a9wpCYS, (i2 >> 9) & Token.VAR, Token.COLONCOLON);
            }
            Ads_z = true;
            wJ1Ypqu = null;
            NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == ss1Var) {
            }
            final bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) NypfFTf;
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
            }
            final bcOBOeMNL bcoboemnl32 = (bcOBOeMNL) NypfFTf2;
            if (((UI_i9 & 896) ^ 384) <= 256) {
            }
            if ((UI_i9 & 384) != 256) {
            }
            z2 = Ads_z;
            NypfFTf3 = a9wpCYS.NypfFTf();
            if (!z2) {
            }
            NypfFTf3 = new bVWC7MU(str3, null);
            a9wpCYS.IlzY9q(NypfFTf3);
            final bVWC7MU bvwc7mu22 = (bVWC7MU) NypfFTf3;
            boolean z422 = Ads_z;
            QVd7WzeM = PoseTrack_fr1.QVd7WzeM(a9wpCYS);
            if (xsf5ve8ae2 != null) {
            }
            NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == ss1Var) {
            }
            UgSSdblux = PoseTrack_O0iJc.UgSSdblux(QVd7WzeM, z5, (OeH2scV0n) NypfFTf4, a9wpCYS);
            if (UgSSdblux.whjgU()) {
            }
            i54hsdt = QVd7WzeM;
            i2 = i7;
            arrayList = arrayList2;
            clntcv2m = clntcv2m2;
            context = context2;
            a9wpCYS.rinpGNjq6(229541079);
            a9wpCYS.VqSO4Lt(z3);
            i5TUgJER = null;
            xsf5ve8ae = xsf5ve8ae2;
            final Timeline_xsf5Ve8AE xsf5ve8ae322 = xsf5ve8ae;
            final Context context322 = context;
            final clnTCv2M clntcv2m322 = clntcv2m;
            PoseTrack_I5TUgJER ABtCvv222 = EffectDef_ahYTF0COw.ABtCvv(-1586429803, new GDlMcAC() { // from class: DfAAyse
                /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
                
                    if (r5 != null) goto L40;
                 */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    Timeline_xsf5Ve8AE xsf5ve8ae4;
                    Object obj6;
                    boolean z6;
                    ixQaRVkBD ixqarvkbd2;
                    Gygsa5xIX gygsa5xIX;
                    Object hgowiN;
                    List list2;
                    long j5;
                    clnTCv2M clntcv2m422;
                    YUcJTl yUcJTl;
                    int ezDzCv6;
                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj3;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    jmuqrVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                    }
                    int i10 = 0;
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        a9wpCYS2.rinpGNjq6(154351431);
                        long j6 = j3;
                        Timeline_xsf5Ve8AE xsf5ve8ae5 = xsf5ve8ae322;
                        ixQaRVkBD ixqarvkbd3 = ixqarvkbd;
                        clnTCv2M clntcv2m5 = clntcv2m322;
                        List list3 = list;
                        dLG4I dlg4i6 = dlg4i3;
                        Object obj7 = FIgRr.f6rOkeW;
                        if (xsf5ve8ae5 == null || ixqarvkbd3 == null || !xsf5ve8ae5.HFMOOd6dn(true).contains(ixqarvkbd3)) {
                            xsf5ve8ae4 = xsf5ve8ae5;
                            obj6 = obj7;
                            z6 = false;
                            ixqarvkbd2 = ixqarvkbd3;
                            a9wpCYS2.rinpGNjq6(1884928283);
                            a9wpCYS2.VqSO4Lt(false);
                            gygsa5xIX = null;
                        } else {
                            a9wpCYS2.rinpGNjq6(1884229327);
                            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                            Object NypfFTf6 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn || NypfFTf6 == obj7) {
                                NypfFTf6 = new JbJDb9(dlg4i6, list3, xsf5ve8ae5, i10);
                                a9wpCYS2.IlzY9q(NypfFTf6);
                            }
                            dLG4I dlg4i7 = (dLG4I) NypfFTf6;
                            HZG6iE9 hZG6iE92 = hZG6iE9;
                            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(hZG6iE92) | a9wpCYS2.ADIKda(xsf5ve8ae5);
                            Object NypfFTf7 = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf7 == obj7) {
                                NypfFTf7 = new S2C5w(hZG6iE92, xsf5ve8ae5, 0);
                                a9wpCYS2.IlzY9q(NypfFTf7);
                            }
                            dLG4I dlg4i8 = (dLG4I) NypfFTf7;
                            boolean l844Z = xsf5ve8ae5.l844Z();
                            OfhZnUJa ofhZnUJa = xsf5ve8ae5.HFMOOd6dn;
                            if (l844Z) {
                                String rGxYDgGQl = MediaCodec_L8WylxF6.rGxYDgGQl(ixqarvkbd3);
                                if (rGxYDgGQl != null) {
                                    QardIN whjgU2 = ofhZnUJa.whjgU(rGxYDgGQl);
                                    yUcJTl = whjgU2 != null ? whjgU2.ul9uLJUM : null;
                                }
                                yUcJTl = ofhZnUJa.HFMOOd6dn;
                                ezDzCv6 = o6XZn.ezDzCv6(bvwc7mu22, yUcJTl);
                            } else {
                                ezDzCv6 = 1;
                            }
                            List yzolvGg = PoseTrack_wQ9Vct4zY.yzolvGg(xsf5ve8ae5, ixqarvkbd3, dlg4i7, clntcv2m5);
                            obj6 = obj7;
                            gygsa5xIX = DOQxh9.ul9uLJUM(ezDzCv6, j6, dlg4i7, dlg4i8, ixqarvkbd3, xsf5ve8ae5, yzolvGg);
                            ixqarvkbd2 = ixqarvkbd3;
                            xsf5ve8ae4 = xsf5ve8ae5;
                            z6 = false;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.VqSO4Lt(z6);
                        DataModel_yluye yluyeVar = new DataModel_yluye(xsf5ve8ae4 != null ? xsf5ve8ae4.f6rOkeW : null, ixqarvkbd2);
                        boolean z7 = !list3.isEmpty();
                        boolean ADIKda = a9wpCYS2.ADIKda(list3);
                        long j7 = j;
                        boolean UgSSdblux3 = ADIKda | a9wpCYS2.UgSSdblux(j7);
                        Context context422 = context322;
                        boolean ADIKda2 = UgSSdblux3 | a9wpCYS2.ADIKda(context422) | a9wpCYS2.ADIKda(clntcv2m5);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (ADIKda2 || NypfFTf8 == obj6) {
                            list2 = list3;
                            hgowiN = new HgowiN(list2, j7, context422, clntcv2m5, 0);
                            j5 = j7;
                            clntcv2m422 = clntcv2m5;
                            a9wpCYS2.IlzY9q(hgowiN);
                        } else {
                            hgowiN = NypfFTf8;
                            clntcv2m422 = clntcv2m5;
                            j5 = j7;
                            list2 = list3;
                        }
                        OeH2scV0n oeH2scV0n2 = (OeH2scV0n) hgowiN;
                        boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.ADIKda(list2);
                        int i11 = intValue;
                        dLG4I dlg4i9 = dlg4i;
                        boolean HFMOOd6dn3 = UgSSdblux4 | a9wpCYS2.HFMOOd6dn(dlg4i9);
                        uHflR uhflr = UgSSdblux;
                        boolean HFMOOd6dn4 = HFMOOd6dn3 | a9wpCYS2.HFMOOd6dn(uhflr);
                        dLG4I dlg4i10 = dlg4i2;
                        boolean HFMOOd6dn5 = HFMOOd6dn4 | a9wpCYS2.HFMOOd6dn(dlg4i10);
                        Object NypfFTf9 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn5 || NypfFTf9 == obj6) {
                            Object tsepk1jhy = new tsepK1JHy(j5, dlg4i6, list2, dlg4i10, dlg4i9, uhflr, 0);
                            a9wpCYS2.IlzY9q(tsepk1jhy);
                            NypfFTf9 = tsepk1jhy;
                        }
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, gygsa5xIX, j2, j6, yluyeVar, null, null, PoseTrack_hIZMnwM.AAWjF6fH(clntcv2m422, z7, oeH2scV0n2, (OeH2scV0n) NypfFTf9), a9wpCYS2, i11 & 14, 48);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS);
            final Context context422 = context;
            final clnTCv2M clntcv2m422 = clntcv2m;
            final WJ1Ypqu wJ1Ypqu322 = wJ1Ypqu;
            final ArrayList arrayList322 = arrayList;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, ABtCvv222, null, i5TUgJER, i54hsdt, null, EffectDef_ahYTF0COw.ABtCvv(844320662, new GDlMcAC() { // from class: azjxHzdo
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    Object obj6;
                    uHflR uhflr;
                    String str4;
                    uHflR uhflr2;
                    dLG4I dlg4i6;
                    dLG4I dlg4i7;
                    uHflR uhflr3;
                    bcOBOeMNL bcoboemnl4;
                    boolean z6;
                    uHflR uhflr4;
                    Timeline_xsf5Ve8AE xsf5ve8ae4;
                    bcOBOeMNL bcoboemnl5;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ((PoseTrack_jmuqr) obj3).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        bcOBOeMNL bcoboemnl6 = bcoboemnl22;
                        String str5 = (String) bcoboemnl6.getValue();
                        final List list2 = list;
                        Timeline_xsf5Ve8AE xsf5ve8ae5 = null;
                        if (str5 != null) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, FrFCZD.rhcemTaC(str5, ":"))) {
                                    xsf5ve8ae5 = next;
                                    break;
                                }
                            }
                            xsf5ve8ae5 = xsf5ve8ae5;
                        }
                        final Timeline_xsf5Ve8AE xsf5ve8ae6 = xsf5ve8ae5;
                        final long j5 = j2;
                        final long j6 = j3;
                        final dLG4I dlg4i8 = dlg4i3;
                        Object obj7 = FIgRr.f6rOkeW;
                        if (xsf5ve8ae6 != null) {
                            a9wpCYS2.rinpGNjq6(1828576461);
                            String str6 = (String) bcoboemnl6.getValue();
                            str6.getClass();
                            final boolean startsWith = str6.startsWith("aeStroke:");
                            Object NypfFTf6 = a9wpCYS2.NypfFTf();
                            if (NypfFTf6 == obj7) {
                                NypfFTf6 = new Qblxt(bcoboemnl6, 5);
                                a9wpCYS2.IlzY9q(NypfFTf6);
                            }
                            PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf6, a9wpCYS2, 6);
                            String str7 = startsWith ? "Stroke Color" : "Fill Color";
                            long AAWjF6fH2 = PoseTrack_wQ9Vct4zY.AAWjF6fH(xsf5ve8ae6, startsWith, j5);
                            boolean ADIKda = a9wpCYS2.ADIKda(xsf5ve8ae6) | a9wpCYS2.pCMOplmOO(startsWith) | a9wpCYS2.UgSSdblux(j5) | a9wpCYS2.UgSSdblux(j6) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                            Object NypfFTf7 = a9wpCYS2.NypfFTf();
                            if (ADIKda || NypfFTf7 == obj7) {
                                NypfFTf7 = new dLG4I() { // from class: ZedzD
                                    @Override // defpackage.dLG4I
                                    public final Object invoke(Object obj8) {
                                        Timeline_xsf5Ve8AE ADIKda2 = PoseTrack_wQ9Vct4zY.ADIKda(Timeline_xsf5Ve8AE.this, startsWith, ((Long) obj8).longValue(), j5, j6);
                                        List<Timeline_xsf5Ve8AE> list3 = list2;
                                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                        for (Timeline_xsf5Ve8AE xsf5ve8ae7 : list3) {
                                            if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae7.f6rOkeW, ADIKda2.f6rOkeW)) {
                                                xsf5ve8ae7 = ADIKda2;
                                            }
                                            arrayList4.add(xsf5ve8ae7);
                                        }
                                        dlg4i8.invoke(arrayList4);
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                a9wpCYS2.IlzY9q(NypfFTf7);
                            }
                            UI_ktUO5n5xH ktuo5n5xh2 = UI_ktUO5n5xH.this;
                            List list3 = (List) ktuo5n5xh2.AAWjF6fH;
                            dLG4I dlg4i9 = (dLG4I) ktuo5n5xh2.QVd7WzeM;
                            dLG4I dlg4i10 = (dLG4I) ktuo5n5xh2.ETXmI;
                            dLG4I dlg4i11 = (dLG4I) ktuo5n5xh2.yzolvGg;
                            String str8 = (String) bcoboemnl6.getValue();
                            str8.getClass();
                            EffectDef_a21.ezDzCv6(str7, AAWjF6fH2, (dLG4I) NypfFTf7, list3, dlg4i9, dlg4i10, dlg4i11, false, null, str8, a9wpCYS2, 0, 384);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            WJ1Ypqu wJ1Ypqu4 = WJ1Ypqu.ADIKda;
                            WJ1Ypqu wJ1Ypqu5 = wJ1Ypqu322;
                            dLG4I dlg4i12 = dlg4i;
                            uHflR uhflr5 = UgSSdblux;
                            dLG4I dlg4i13 = dlg4i2;
                            bcOBOeMNL bcoboemnl7 = bcoboemnl;
                            if (wJ1Ypqu5 == wJ1Ypqu4) {
                                a9wpCYS2.rinpGNjq6(1829462596);
                                Object NypfFTf8 = a9wpCYS2.NypfFTf();
                                if (NypfFTf8 == obj7) {
                                    NypfFTf8 = new Qblxt(bcoboemnl7, 7);
                                    a9wpCYS2.IlzY9q(NypfFTf8);
                                }
                                PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf8, a9wpCYS2, 6);
                                boolean ADIKda2 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.HFMOOd6dn(dlg4i12) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i13);
                                Object NypfFTf9 = a9wpCYS2.NypfFTf();
                                if (ADIKda2 || NypfFTf9 == obj7) {
                                    bcoboemnl5 = bcoboemnl7;
                                    Object aZnz2Pm = new AZnz2Pm(bcoboemnl5, list2, dlg4i8, dlg4i13, dlg4i12, uhflr5, 0);
                                    a9wpCYS2.IlzY9q(aZnz2Pm);
                                    NypfFTf9 = aZnz2Pm;
                                } else {
                                    bcoboemnl5 = bcoboemnl7;
                                }
                                dLG4I dlg4i14 = (dLG4I) NypfFTf9;
                                Object NypfFTf10 = a9wpCYS2.NypfFTf();
                                if (NypfFTf10 == obj7) {
                                    NypfFTf10 = new Qblxt(bcoboemnl5, 8);
                                    a9wpCYS2.IlzY9q(NypfFTf10);
                                }
                                EffectDef_SzY3wFc.f6rOkeW(dlg4i14, (OeH2scV0n) NypfFTf10, a9wpCYS2, 48);
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                dLG4I dlg4i15 = dlg4i13;
                                dLG4I dlg4i16 = dlg4i12;
                                WJ1Ypqu wJ1Ypqu6 = WJ1Ypqu.QVd7WzeM;
                                long j7 = j;
                                if (wJ1Ypqu5 == wJ1Ypqu6) {
                                    a9wpCYS2.rinpGNjq6(1829744479);
                                    Object NypfFTf11 = a9wpCYS2.NypfFTf();
                                    if (NypfFTf11 == obj7) {
                                        NypfFTf11 = new Qblxt(bcoboemnl7, 9);
                                        a9wpCYS2.IlzY9q(NypfFTf11);
                                    }
                                    PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf11, a9wpCYS2, 6);
                                    boolean UgSSdblux3 = a9wpCYS2.UgSSdblux(j7);
                                    long j8 = j4;
                                    boolean UgSSdblux4 = a9wpCYS2.UgSSdblux(j8) | UgSSdblux3 | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                    Object NypfFTf12 = a9wpCYS2.NypfFTf();
                                    if (UgSSdblux4 || NypfFTf12 == obj7) {
                                        Object l0kFAw = new L0kFAw(j7, j8, dlg4i8, list2, dlg4i15, bcoboemnl7, dlg4i16, uhflr5, 0);
                                        a9wpCYS2.IlzY9q(l0kFAw);
                                        NypfFTf12 = l0kFAw;
                                    }
                                    EffectDef_SzY3wFc.yzolvGg((dLG4I) NypfFTf12, a9wpCYS2, 0);
                                    a9wpCYS2.VqSO4Lt(false);
                                } else {
                                    WJ1Ypqu wJ1Ypqu7 = WJ1Ypqu.AAWjF6fH;
                                    Timeline_xsf5Ve8AE xsf5ve8ae7 = xsf5ve8ae322;
                                    ArrayList arrayList4 = arrayList322;
                                    ixQaRVkBD ixqarvkbd2 = ixqarvkbd;
                                    bcOBOeMNL bcoboemnl8 = bcoboemnl32;
                                    if (wJ1Ypqu5 != wJ1Ypqu7 || xsf5ve8ae7 == null) {
                                        a9wpCYS2.rinpGNjq6(-356574376);
                                        String str9 = str;
                                        boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(str9) | a9wpCYS2.HFMOOd6dn(uhflr5) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true);
                                        Object NypfFTf13 = a9wpCYS2.NypfFTf();
                                        if (HFMOOd6dn || NypfFTf13 == obj7) {
                                            obj6 = obj7;
                                            Object znzo1 = new znzO1(str9, uhflr5, dlg4i16, dlg4i15, list2, 0);
                                            uhflr = uhflr5;
                                            str4 = str9;
                                            dlg4i15 = dlg4i15;
                                            dlg4i16 = dlg4i16;
                                            a9wpCYS2.IlzY9q(znzo1);
                                            NypfFTf13 = znzo1;
                                        } else {
                                            str4 = str9;
                                            uhflr = uhflr5;
                                            obj6 = obj7;
                                        }
                                        dLG4I dlg4i17 = (dLG4I) NypfFTf13;
                                        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                        Object NypfFTf14 = a9wpCYS2.NypfFTf();
                                        if (HFMOOd6dn2 || NypfFTf14 == obj6) {
                                            NypfFTf14 = new Ubrh8(4, dlg4i8, list2);
                                            a9wpCYS2.IlzY9q(NypfFTf14);
                                        }
                                        dLG4I dlg4i18 = (dLG4I) NypfFTf14;
                                        boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str4) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                        Object NypfFTf15 = a9wpCYS2.NypfFTf();
                                        if (HFMOOd6dn3 || NypfFTf15 == obj6) {
                                            dLG4I dlg4i19 = dlg4i15;
                                            String str10 = str4;
                                            dLG4I dlg4i20 = dlg4i16;
                                            uhflr2 = uhflr;
                                            Object r3XfyHTo = new R3XfyHTo(str10, dlg4i20, dlg4i19, dlg4i8, list2, 0);
                                            dlg4i16 = dlg4i20;
                                            dlg4i6 = dlg4i8;
                                            dlg4i15 = dlg4i19;
                                            a9wpCYS2.IlzY9q(r3XfyHTo);
                                            NypfFTf15 = r3XfyHTo;
                                        } else {
                                            dlg4i6 = dlg4i8;
                                            uhflr2 = uhflr;
                                        }
                                        dLG4I dlg4i21 = (dLG4I) NypfFTf15;
                                        boolean UgSSdblux5 = a9wpCYS2.UgSSdblux(j7);
                                        Context context5 = context422;
                                        boolean ADIKda3 = UgSSdblux5 | a9wpCYS2.ADIKda(context5);
                                        clnTCv2M clntcv2m5 = clntcv2m422;
                                        boolean ADIKda4 = ADIKda3 | a9wpCYS2.ADIKda(clntcv2m5);
                                        Object NypfFTf16 = a9wpCYS2.NypfFTf();
                                        if (ADIKda4 || NypfFTf16 == obj6) {
                                            NypfFTf16 = new hQ8zox7Zz(j7, context5, clntcv2m5, 0);
                                            a9wpCYS2.IlzY9q(NypfFTf16);
                                        }
                                        dLG4I dlg4i22 = (dLG4I) NypfFTf16;
                                        boolean ADIKda5 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i6) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr2) | a9wpCYS2.HFMOOd6dn(dlg4i15) | a9wpCYS2.pCMOplmOO(true);
                                        Object NypfFTf17 = a9wpCYS2.NypfFTf();
                                        if (ADIKda5 || NypfFTf17 == obj6) {
                                            dLG4I dlg4i23 = dlg4i15;
                                            uHflR uhflr6 = uhflr2;
                                            NypfFTf17 = new Ab5jn7lh5(list2, dlg4i6, dlg4i23, dlg4i16, uhflr6, 0);
                                            dlg4i7 = dlg4i6;
                                            uhflr3 = uhflr6;
                                            list2 = list2;
                                            dlg4i15 = dlg4i23;
                                            a9wpCYS2.IlzY9q(NypfFTf17);
                                        } else {
                                            uhflr3 = uhflr2;
                                            dlg4i7 = dlg4i6;
                                        }
                                        dLG4I dlg4i24 = (dLG4I) NypfFTf17;
                                        boolean ADIKda6 = a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7);
                                        Object NypfFTf18 = a9wpCYS2.NypfFTf();
                                        if (ADIKda6 || NypfFTf18 == obj6) {
                                            NypfFTf18 = new waF2MR2p(0, dlg4i7, list2);
                                            a9wpCYS2.IlzY9q(NypfFTf18);
                                        }
                                        HZG6iE9 hZG6iE92 = (HZG6iE9) NypfFTf18;
                                        boolean ADIKda7 = a9wpCYS2.ADIKda(arrayList4) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.HFMOOd6dn(dlg4i7) | a9wpCYS2.HFMOOd6dn(dlg4i16) | a9wpCYS2.HFMOOd6dn(uhflr3) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                        Object NypfFTf19 = a9wpCYS2.NypfFTf();
                                        if (ADIKda7 || NypfFTf19 == obj6) {
                                            uHflR uhflr7 = uhflr3;
                                            bcoboemnl4 = bcoboemnl7;
                                            dLG4I dlg4i25 = dlg4i7;
                                            z6 = false;
                                            Object qblxt = new Qblxt(arrayList4, bcoboemnl4, list2, dlg4i25, dlg4i15, dlg4i16, uhflr7);
                                            dlg4i7 = dlg4i25;
                                            uhflr4 = uhflr7;
                                            a9wpCYS2.IlzY9q(qblxt);
                                            NypfFTf19 = qblxt;
                                        } else {
                                            uhflr4 = uhflr3;
                                            bcoboemnl4 = bcoboemnl7;
                                            z6 = false;
                                        }
                                        a9wpCYS2.rinpGNjq6(-356527611);
                                        HZG6iE9 hZG6iE93 = hZG6iE9;
                                        PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(296606729, new z0YHG9DM(j5, j6, ixqarvkbd2, dlg4i15, dlg4i7, list2, hZG6iE93, bvwc7mu22, bcoboemnl4, bcoboemnl8, bcoboemnl6), a9wpCYS2);
                                        a9wpCYS2.VqSO4Lt(z6);
                                        PoseTrack_hIZMnwM.l844Z(uhflr4, list2, xsf5ve8ae7, j5, j6, ixqarvkbd2, dlg4i15, dlg4i17, dlg4i18, dlg4i21, dlg4i22, dlg4i24, hZG6iE92, (OeH2scV0n) NypfFTf19, hZG6iE93, ABtCvv3, a9wpCYS2, 0);
                                        a9wpCYS2.VqSO4Lt(z6);
                                    } else {
                                        a9wpCYS2.rinpGNjq6(1830278392);
                                        Object NypfFTf20 = a9wpCYS2.NypfFTf();
                                        if (NypfFTf20 == obj7) {
                                            NypfFTf20 = new Qblxt(bcoboemnl7, 10);
                                            a9wpCYS2.IlzY9q(NypfFTf20);
                                        }
                                        PoseTrack_hIZMnwM.ADIKda((OeH2scV0n) NypfFTf20, a9wpCYS2, 6);
                                        boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2) | a9wpCYS2.pCMOplmOO(true) | a9wpCYS2.l844Z(ixqarvkbd2 == null ? -1 : ixqarvkbd2.ordinal()) | a9wpCYS2.HFMOOd6dn(dlg4i15);
                                        Object NypfFTf21 = a9wpCYS2.NypfFTf();
                                        if (HFMOOd6dn4 || NypfFTf21 == obj7) {
                                            xsf5ve8ae4 = xsf5ve8ae7;
                                            Object jds0l = new Jds0l(dlg4i8, list2, ixqarvkbd2, dlg4i15, bcoboemnl7, bcoboemnl8, 0);
                                            a9wpCYS2.IlzY9q(jds0l);
                                            NypfFTf21 = jds0l;
                                        } else {
                                            xsf5ve8ae4 = xsf5ve8ae7;
                                        }
                                        HZG6iE9 hZG6iE94 = (HZG6iE9) NypfFTf21;
                                        boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(dlg4i8) | a9wpCYS2.ADIKda(list2);
                                        Object NypfFTf22 = a9wpCYS2.NypfFTf();
                                        if (HFMOOd6dn5 || NypfFTf22 == obj7) {
                                            NypfFTf22 = new Ubrh8(5, dlg4i8, list2);
                                            a9wpCYS2.IlzY9q(NypfFTf22);
                                        }
                                        EffectDef_SzY3wFc.ezDzCv6(xsf5ve8ae4, hZG6iE94, (dLG4I) NypfFTf22, arrayList4, a9wpCYS2, 0, 0);
                                        a9wpCYS2.VqSO4Lt(false);
                                    }
                                }
                            }
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, (i2 >> 9) & Token.VAR, Token.COLONCOLON);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(list, j, j2, j3, str, dlg4i, ixqarvkbd, dlg4i2, dlg4i3, hZG6iE9, str2, j4, ktuo5n5xh, oeH2scV0n, xxxbs8, i) { // from class: Bcryn
                public final /* synthetic */ long AAWjF6fH;
                public final /* synthetic */ List ADIKda;
                public final /* synthetic */ long ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ xxxBs8 LjzdkTaiR;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ UI_ktUO5n5xH O6GpiiET;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ HZG6iE9 qLct9R1Ik;
                public final /* synthetic */ long rGxYDgGQl;
                public final /* synthetic */ String rj2oTU;
                public final /* synthetic */ OeH2scV0n v1apS;
                public final /* synthetic */ ixQaRVkBD wZgCypW;
                public final /* synthetic */ String yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12779521);
                    EffectDef_swMCD5Wa.LyrUgTu(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static String Nz1TwXGk(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str.hashCode()) {
            case 1743582862:
                return str.equals("requester_type_0") ? "0" : str;
            case 1743582863:
                return str.equals("requester_type_1") ? "1" : str;
            case 1743582864:
                return str.equals("requester_type_2") ? "2" : str;
            case 1743582865:
                return str.equals("requester_type_3") ? "3" : str;
            case 1743582866:
                return str.equals("requester_type_4") ? "4" : str;
            case 1743582867:
                return str.equals("requester_type_5") ? "5" : str;
            case 1743582868:
                return str.equals("requester_type_6") ? "6" : str;
            case 1743582869:
                return str.equals("requester_type_7") ? "7" : str;
            case 1743582870:
                return str.equals("requester_type_8") ? "8" : str;
            default:
                return str;
        }
    }

    public static p1HJVeMJ1 O6GpiiET(Gs0LuPN gs0LuPN) {
        p1HJVeMJ1 p1hjvemj1 = new p1HJVeMJ1();
        for (pqQzwqi3 pqqzwqi3 : Graphics_yhKfRoIU.ICM9sxe(p1hjvemj1)) {
            String str = EffectDef_kpF3wsvz.efpUr(pqqzwqi3.f6rOkeW, "kind") ? "lightKind" : pqqzwqi3.f6rOkeW;
            if (gs0LuPN.f6rOkeW.containsKey(str)) {
                p1hjvemj1 = Graphics_yhKfRoIU.kpJ6UDC(p1hjvemj1, pqqzwqi3.f6rOkeW(), (float) gs0LuPN.ezDzCv6(str));
            }
        }
        return p1hjvemj1;
    }

    public static final Object[] VqSO4Lt(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        vgE25n5N.nRQYckxJL(0, i, 6, objArr, objArr2);
        vgE25n5N.ABtCvv(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final long efpUr(long j, float f) {
        long floatToRawIntBits = j | (Float.floatToRawIntBits(f) & 4294967295L);
        w7oyHK[] w7oyhkArr = zqRE0.whjgU;
        return floatToRawIntBits;
    }

    public static int jFnKp(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return 2;
        }
        switch (string.hashCode()) {
            case 1743582862:
                return string.equals("requester_type_0") ? 1 : 2;
            case 1743582863:
                return string.equals("requester_type_1") ? 3 : 2;
            case 1743582864:
                return string.equals("requester_type_2") ? 4 : 2;
            case 1743582865:
                return string.equals("requester_type_3") ? 5 : 2;
            case 1743582866:
                return string.equals("requester_type_4") ? 6 : 2;
            case 1743582867:
                return string.equals("requester_type_5") ? 7 : 2;
            case 1743582868:
                return string.equals("requester_type_6") ? 8 : 2;
            case 1743582869:
                return string.equals("requester_type_7") ? 9 : 2;
            case 1743582870:
                return string.equals("requester_type_8") ? 10 : 2;
            default:
                return 2;
        }
    }

    public static final long kYyJL6z(int i) {
        return efpUr(4294967296L, i);
    }

    public static byte[] lfEweIeJ(byte[] bArr) {
        if (bArr.length != 16) {
            Analytics_hLre3N.wZgCypW("value must be a block.");
            return null;
        }
        byte[] bArr2 = new byte[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            byte Ads_b = bArr[i];
            byte b2 = (byte) ((Ads_b + Ads_b) & 254);
            bArr2[i] = b2;
            if (i < 15) {
                bArr2[i] = (byte) (((bArr[i2] >> 7) & 1) | b2);
            }
            i = i2;
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & Token.TARGET)) ^ bArr2[15]);
        return bArr2;
    }

    public static ju7kUcQ nccOKIk2y(HZG6iE9 hZG6iE9) {
        ju7kUcQ ju7kucq = new ju7kUcQ();
        ju7kucq.QVd7WzeM = EffectDef_ahYTF0COw.efpUr(ju7kucq, ju7kucq, hZG6iE9);
        return ju7kucq;
    }

    public static final void pCMOplmOO(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Skjdi skjdi;
        Object obj;
        Object obj2;
        eCD0vO1o ecd0vo1o;
        DataModel_ku1nCC8J ku1ncc8j = wcEWMG.f6rOkeW;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(-941790259);
        int i2 = 16;
        int i3 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            OuxWHqp ouxWHqp = (OuxWHqp) gkvO8DQb.ADIKda.getValue();
            if (ouxWHqp == null) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 15);
                    return;
                }
                return;
            }
            ListIterator listIterator = ku1ncc8j.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                skjdi = null;
                if (!l3yuamda6.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = l3yuamda6.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, ouxWHqp.f6rOkeW)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw = (wrznDVW) obj;
            ListIterator listIterator2 = ku1ncc8j.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                if (!l3yuamda62.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = l3yuamda62.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, ouxWHqp.whjgU)) {
                        break;
                    }
                }
            }
            wrznDVW wrzndvw2 = (wrznDVW) obj2;
            fGWhN ezDzCv6 = (wrzndvw2 == null || (ecd0vo1o = wrzndvw2.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(ouxWHqp.ezDzCv6);
            if (wrzndvw == null || wrzndvw2 == null || ezDzCv6 == null) {
                a9wpCYS.rinpGNjq6(-2146883799);
                boolean ADIKda = a9wpCYS.ADIKda(gkvO8DQb) | a9wpCYS.HFMOOd6dn(ouxWHqp);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new Graphics_Xh2PCzxk(gkvO8DQb, ouxWHqp, skjdi, 27);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, ouxWHqp);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
                if (v1apS2 != null) {
                    v1apS2.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i2);
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(2145637845);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.QsFrG(1177678226, ouxWHqp);
            ETXmI(wcEWMG, gkvO8DQb, ouxWHqp, wrzndvw, wrzndvw2, ezDzCv6, a9wpCYS, i3 & Token.VAR);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS3 = a9wpCYS.v1apS();
        if (v1apS3 != null) {
            v1apS3.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 17);
        }
    }

    public static Graphics_YAHK1u qLct9R1Ik(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        iArr2.getClass();
        iArr3.getClass();
        int[] iArr4 = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            iArr4[iArr[i3]] = i3;
        }
        int[] iArr5 = new int[i];
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = iArr[i4];
            int i6 = iArr2[i5 + 1];
            int i7 = i4;
            for (int Ads_i8 = iArr2[i5]; Ads_i8 < i6; Ads_i8++) {
                int UI_i9 = iArr4[iArr3[Ads_i8]];
                if (UI_i9 < i7) {
                    i7 = UI_i9;
                }
            }
            iArr5[i4] = i7;
        }
        int[] iArr6 = new int[i + 1];
        while (i2 < i) {
            int i10 = i2 + 1;
            iArr6[i10] = (i2 - iArr5[i2]) + 1 + iArr6[i2];
            i2 = i10;
        }
        return new Graphics_YAHK1u(i, iArr, iArr4, iArr5, iArr6);
    }

    public static byte[] rDKpR1() {
        int i = (((((~1070575321) & 53864535) | 741512112) + ((1070575321 & 1665624655) | 1758594712)) - 1358657052) ^ (1555319301 % 382697713);
        int i2 = (((((~1529195746) & 118097808) | 3345166) + ((1529195746 & 656934035) | 821390159)) - 940522761) ^ (1037127828 % 1034949299);
        int[] iArr = {350322227, 1077471394, 1759186290, 18931840, 769005128, 1847857001, 24413078, 1982275856, 1275373743};
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        int i7 = iArr[4];
        int Ads_i8 = iArr[5];
        int UI_i9 = iArr[6];
        ByteBuffer allocate = ByteBuffer.allocate((iArr[7] % 1275373743) ^ cJndfciT.QVd7WzeM((i4 & (~i3)) | i5, (i3 & i6) | i7, Ads_i8, UI_i9));
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putShort((short) i2);
        allocate.putInt(i);
        return allocate.array();
    }

    public static final void rGxYDgGQl(long j, long j2) {
        w7oyHK[] w7oyhkArr = zqRE0.whjgU;
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            Fdx0M1wO.f6rOkeW("Cannot perform operation for Unspecified type.");
        }
        if (w7oyHK.f6rOkeW(zqRE0.whjgU(j), zqRE0.whjgU(j2))) {
            return;
        }
        Fdx0M1wO.f6rOkeW("Cannot perform operation for " + ((Object) w7oyHK.whjgU(zqRE0.whjgU(j))) + " and " + ((Object) w7oyHK.whjgU(zqRE0.whjgU(j2))));
    }

    public static final void rj2oTU(long j) {
        w7oyHK[] w7oyhkArr = zqRE0.whjgU;
        if ((j & 1095216660480L) == 0) {
            Fdx0M1wO.f6rOkeW("Cannot perform operation for Unspecified type.");
        }
    }

    public static final int u7AVZt5(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final PKZt48 v1apS() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.Redo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(18.4f, 10.6f);
        HFMOOd6dn.ul9uLJUM(16.55f, 8.99f, 14.15f, 8.0f, 11.5f, 8.0f);
        HFMOOd6dn.l844Z(-4.65f, TimelineKeyframeEngine.ezDzCv6, -8.58f, 3.03f, -9.96f, 7.22f);
        HFMOOd6dn.pCMOplmOO(3.9f, 16.0f);
        HFMOOd6dn.l844Z(1.05f, -3.19f, 4.05f, -5.5f, 7.6f, -5.5f);
        HFMOOd6dn.l844Z(1.95f, TimelineKeyframeEngine.ezDzCv6, 3.73f, 0.72f, 5.12f, 1.88f);
        HFMOOd6dn.pCMOplmOO(13.0f, 16.0f);
        HFMOOd6dn.HFMOOd6dn(9.0f);
        HFMOOd6dn.yzolvGg(7.0f);
        HFMOOd6dn.ADIKda(-3.6f, 3.6f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU;
        return whjgU;
    }

    public static final float wDcZsq(float f, float f2, float f3, float f4) {
        return EffectDef_p54LN8d.j8bBm6Bc(ModelVideoImportPipeline.JYycKj(f4 * f) / f, f2, f3);
    }

    public static boolean wG8XtF(long j, long j2) {
        long j3 = -j;
        long j4 = j3 / 1000;
        if (j3 % 1000 != 0 && (j3 ^ 1000) < 0) {
            j4--;
        }
        return (-j4) >= j2;
    }

    public static final Object[] wZgCypW(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        vgE25n5N.nRQYckxJL(0, i, 6, objArr, objArr2);
        vgE25n5N.ABtCvv(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final void yzolvGg(String str, fGWhN fgwhn, float f, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1320372168);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ADIKda(fgwhn) ? 32 : 16) | (a9wpCYS2.ul9uLJUM(f) ? 256 : Token.CATCH);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int wG8XtF = PoseTrack_HQZUzW.wG8XtF(fgwhn);
            float f2 = fgwhn.ul9uLJUM;
            float f3 = fgwhn.ezDzCv6;
            int LjzdkTaiR = PoseTrack_HQZUzW.LjzdkTaiR(wG8XtF);
            float f4 = LjzdkTaiR;
            int JYycKj = ModelVideoImportPipeline.JYycKj(Math.min(f3, f2) * f4);
            int JYycKj2 = ModelVideoImportPipeline.JYycKj(Math.max(f3, f2) * f4);
            int i3 = JYycKj + 1;
            if (JYycKj2 < i3) {
                JYycKj2 = i3;
            }
            yLL1s yll1s = new yLL1s(JYycKj, JYycKj2, 1);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 48.0f);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, pCMOplmOO);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 56.0f), XcKdE5p6S.IexGxNR, kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i2 & 14) | 28080, 992);
            a9wpCYS2 = a9wpCYS;
            int IexGxNR = EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj(f * f4), yll1s);
            boolean l844Z = a9wpCYS2.l844Z(LjzdkTaiR);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (l844Z || NypfFTf == ss1Var) {
                NypfFTf = new dziLkcFId(dlg4i, LjzdkTaiR, 1);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf;
            boolean l844Z2 = a9wpCYS2.l844Z(wG8XtF);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (l844Z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new GLRender_SUeOQ7x(wG8XtF, 18);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_sZJ9jWcP.f6rOkeW(IexGxNR, dlg4i2, yll1s, null, (dLG4I) NypfFTf2, wG8XtF, false, XcKdE5p6S.QVd7WzeM, new LayoutWeightElement(1.0f, true), a9wpCYS2, 12582912, 72);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new tLJ6N(str, fgwhn, f, dlg4i, i, 1);
        }
    }

    public abstract Object j8bBm6Bc();

    public String toString() {
        switch (this.ADIKda) {
            case 13:
                return j8bBm6Bc().toString();
            default:
                return super.toString();
        }
    }
}
