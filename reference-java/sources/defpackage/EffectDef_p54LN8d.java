package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_p54LN8d implements SyYIMECNS {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static final /* synthetic */ int QVd7WzeM = 0;

    public static String A05T2PMh(String str, String str2, List list) {
        if (str2 != null) {
            str = v9PYFr2V.ETXmI(str, "x", str2);
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((kQodHQ) it.next()).f6rOkeW);
        }
        if (!hashSet.contains(str)) {
            return str;
        }
        int i = 2;
        while (true) {
            if (!hashSet.contains(str + i)) {
                return str + i;
            }
            i++;
        }
    }

    public static final void AAWjF6fH(boolean Ads_z, int i, ArrayList arrayList, DiUbf diUbf, int i2) {
        int i3;
        I3SCFW l844Z;
        TIe1hOChq tIe1hOChq;
        List list;
        VlqFMIt vlqFMIt;
        if (Ads_z) {
            if (i < 0) {
                i3 = i2 > 0 ? 0 : arrayList.size() - 1;
            } else {
                int size = arrayList.size();
                int i4 = (i + i2) % size;
                i3 = (size & (((i4 ^ size) & ((-i4) | i4)) >> 31)) + i4;
            }
            xDn4fNikm xdn4fnikm = (xDn4fNikm) arrayList.get(i3);
            QdQ93 qdQ93 = (QdQ93) diUbf.ETXmI.getValue();
            if (qdQ93 == null) {
                diUbf.UgSSdblux(xdn4fnikm);
                return;
            }
            xdn4fnikm.getClass();
            DiUbf diUbf2 = qdQ93.f6rOkeW;
            if (diUbf2.f6rOkeW() || (l844Z = qdQ93.l844Z()) == null || (tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(l844Z.f6rOkeW, xdn4fnikm.f6rOkeW)) == null || (list = tIe1hOChq.f6rOkeW) == null || (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(list, xdn4fnikm.whjgU)) == null) {
                return;
            }
            float f = vlqFMIt.whjgU;
            float f2 = vlqFMIt.f6rOkeW;
            diUbf2.UgSSdblux(xdn4fnikm);
            BpwpezWGZ bpwpezWGZ = (BpwpezWGZ) qdQ93.ul9uLJUM.getValue();
            diUbf2.l844Z(bpwpezWGZ != null ? bpwpezWGZ.f6rOkeW(f2, f) : EffectDef_rFNUJbAal.AAWjF6fH((m9fuUr) qdQ93.ezDzCv6.getValue(), l844Z, f2, f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static W6rmK8c ABtCvv(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, ixiNe ixine, List list, ngElQn ngelqn) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        m9fuur.getClass();
        ixine.getClass();
        list.getClass();
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        float whjgU = f6rOkeW.whjgU();
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        if ((whjgU <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) && !(bR5hKZl9 instanceof uPkbNEF)) {
            return null;
        }
        HZG6iE9 oi1me3gJ = Graphics_yhKfRoIU.oi1me3gJ(wrzndvw, m9fuur, f, f2, ixine, list, ngelqn);
        long floatToRawIntBits = (Float.floatToRawIntBits(f6rOkeW.whjgU() * m9fuur.HFMOOd6dn) << 32) | (Float.floatToRawIntBits(f6rOkeW.f6rOkeW() * m9fuur.pCMOplmOO) & 4294967295L);
        List u7AVZt5 = bR5hKZl9 instanceof uPkbNEF ? Graphics_yhKfRoIU.u7AVZt5(wrzndvw, m9fuur, f, f2, ixine, list, ngelqn) : oq9Xze3p.w1oFEcp8(oi1me3gJ.invoke(valueOf, valueOf), oi1me3gJ.invoke(Float.valueOf(f6rOkeW.whjgU()), valueOf), oi1me3gJ.invoke(Float.valueOf(f6rOkeW.whjgU()), Float.valueOf(f6rOkeW.f6rOkeW())), oi1me3gJ.invoke(valueOf, Float.valueOf(f6rOkeW.f6rOkeW())));
        if (u7AVZt5.isEmpty()) {
            return null;
        }
        long j = ((GXIrryl0) oi1me3gJ.invoke(Float.valueOf(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))), Float.valueOf(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))))).f6rOkeW;
        if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) > Float.MAX_VALUE) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(u7AVZt5, 10));
            Iterator it = u7AVZt5.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(Float.intBitsToFloat((int) (((GXIrryl0) it.next()).f6rOkeW >> 32))));
            }
            float RJNeFuOXC = (float) BVWVeKmIb.RJNeFuOXC(arrayList);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(u7AVZt5, 10));
            Iterator it2 = u7AVZt5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((GXIrryl0) it2.next()).f6rOkeW & 4294967295L))));
            }
            j = (Float.floatToRawIntBits((float) BVWVeKmIb.RJNeFuOXC(arrayList2)) & 4294967295L) | (Float.floatToRawIntBits(RJNeFuOXC) << 32);
        }
        return new W6rmK8c(u7AVZt5, j, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), floatToRawIntBits);
    }

    public static long BeCsUfuE(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j3, "Cannot coerce value to an empty range: maximum ", " Net_is less than minimum ");
        VqSO4Lt.append(j2);
        VqSO4Lt.append('.');
        throw new IllegalArgumentException(VqSO4Lt.toString());
    }

    public static elzyV CaRhJh1(ArrayList arrayList, ArrayList arrayList2, double[] dArr) {
        double[] dArr2;
        double d;
        int size = arrayList.size();
        if (size < 3) {
            return null;
        }
        double d2 = 1.0d;
        int i = 0;
        if (dArr == null) {
            dArr2 = new double[size];
            for (int i2 = 0; i2 < size; i2++) {
                dArr2[i2] = 1.0d;
            }
        } else {
            dArr2 = dArr;
        }
        double d3 = 0.0d;
        double d4 = 0.0d;
        for (double d5 : dArr2) {
            d4 += d5;
        }
        if (d4 <= 0.0d) {
            return null;
        }
        double[] dArr3 = new double[3];
        int i3 = 0;
        while (i3 < 3) {
            Iterator it = rinpGNjq6(0, size).iterator();
            double d6 = d2;
            double d7 = 0.0d;
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    int nextInt = vga4y9fVar.nextInt();
                    d7 = (dArr2[nextInt] * ((double[]) arrayList.get(nextInt))[i3]) + d7;
                }
            }
            dArr3[i3] = d7 / d4;
            i3++;
            d2 = d6;
        }
        double d8 = d2;
        double[] dArr4 = new double[3];
        int i4 = 0;
        while (i4 < 3) {
            Iterator it2 = rinpGNjq6(i, size).iterator();
            int i5 = i;
            double Ads_d9 = d3;
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                d = d3;
                if (vga4y9fVar2.QVd7WzeM) {
                    int nextInt2 = vga4y9fVar2.nextInt();
                    Ads_d9 += dArr2[nextInt2] * ((double[]) arrayList2.get(nextInt2))[i4];
                    d3 = d;
                }
            }
            dArr4[i4] = Ads_d9 / d4;
            i4++;
            i = i5;
            d3 = d;
        }
        int i6 = i;
        double Graphics_d10 = d3;
        double[] dArr5 = new double[9];
        int i7 = i6;
        double UI_d11 = Graphics_d10;
        while (i7 < size) {
            double d12 = dArr2[i7] / d4;
            int Ads_i8 = i6;
            while (Ads_i8 < 3) {
                int UI_i9 = size;
                for (int i10 = i6; i10 < 3; i10++) {
                    int i11 = (Ads_i8 * 3) + i10;
                    dArr5[i11] = x81uH1X.LjzdkTaiR(((double[]) arrayList.get(i7))[i10], dArr3[i10], (((double[]) arrayList2.get(i7))[Ads_i8] - dArr4[Ads_i8]) * d12, dArr5[i11]);
                }
                Ads_i8++;
                size = UI_i9;
            }
            int i12 = size;
            double d13 = UI_d11;
            for (int i13 = i6; i13 < 3; i13++) {
                d13 = x81uH1X.LjzdkTaiR(((double[]) arrayList.get(i7))[i13], dArr3[i13], (((double[]) arrayList.get(i7))[i13] - dArr3[i13]) * d12, d13);
            }
            i7++;
            size = i12;
            UI_d11 = d13;
        }
        if (UI_d11 <= 1.0E-12d) {
            return null;
        }
        GLRender_lv1 RJNeFuOXC = EffectDef_kpF3wsvz.RJNeFuOXC(dArr5);
        double[] dArr6 = (double[]) RJNeFuOXC.ETXmI;
        double[] dArr7 = (double[]) RJNeFuOXC.AAWjF6fH;
        double[] dArr8 = (double[]) RJNeFuOXC.QVd7WzeM;
        double d14 = dArr8[1];
        double d15 = dArr8[i6];
        if (d15 < 1.0E-300d) {
            d15 = 1.0E-300d;
        }
        if (d14 <= d15 * 1.0E-9d) {
            return null;
        }
        double d16 = EffectDef_kpF3wsvz.Nz1TwXGk(dArr6) * EffectDef_kpF3wsvz.Nz1TwXGk(dArr7) < Graphics_d10 ? -1.0d : d8;
        double[] dArr9 = new double[9];
        dArr9[i6] = d8;
        dArr9[1] = Graphics_d10;
        dArr9[2] = Graphics_d10;
        dArr9[3] = Graphics_d10;
        dArr9[4] = d8;
        dArr9[5] = Graphics_d10;
        dArr9[6] = Graphics_d10;
        dArr9[7] = Graphics_d10;
        dArr9[8] = d16;
        double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr7, dArr9), EffectDef_kpF3wsvz.tbvUv(dArr6));
        double d17 = ((d16 * dArr8[2]) + (dArr8[i6] + dArr8[1])) / UI_d11;
        double[] VIhQS3 = EffectDef_kpF3wsvz.VIhQS3(ABtCvv, dArr3[i6], dArr3[1], dArr3[2]);
        double[] dArr10 = new double[3];
        for (int i14 = i6; i14 < 3; i14++) {
            dArr10[i14] = dArr4[i14] - (VIhQS3[i14] * d17);
        }
        return new elzyV(d17, ABtCvv, dArr10);
    }

    public static Comparable DeqBrqJkz(Comparable comparable, XDGk235gC xDGk235gC) {
        xDGk235gC.getClass();
        if (!xDGk235gC.isEmpty()) {
            return (!xDGk235gC.l844Z(comparable, xDGk235gC.UgSSdblux()) || xDGk235gC.l844Z(xDGk235gC.UgSSdblux(), comparable)) ? (!xDGk235gC.l844Z(xDGk235gC.pCMOplmOO(), comparable) || xDGk235gC.l844Z(comparable, xDGk235gC.pCMOplmOO())) ? comparable : xDGk235gC.pCMOplmOO() : xDGk235gC.UgSSdblux();
        }
        MLInfer_w0AmcI.rj2oTU(xDGk235gC, "Cannot coerce value to an empty range: ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(final DiUbf diUbf, xxxBs8 xxxbs8, float f, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        xxxBs8 xxxbs82;
        int i4;
        float f2;
        final xxxBs8 xxxbs83;
        final float f3;
        d1j8kzvbl v1apS;
        diUbf.getClass();
        a9wpCYS.tGbU5au(42684125);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(diUbf) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                f2 = f;
                i3 |= a9wpCYS.ul9uLJUM(f2) ? 256 : Token.CATCH;
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 xxxbs84 = i5 != 0 ? ag92vGOx1 : xxxbs82;
                    float f4 = i4 != 0 ? 28.0f : f2;
                    clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                    boolean f6rOkeW = diUbf.f6rOkeW();
                    xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(xxxbs84, f4), kw71SC.whjgU(8.0f)), f6rOkeW ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
                    boolean pCMOplmOO = ((i3 & 14) == 4) | a9wpCYS.pCMOplmOO(f6rOkeW);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (pCMOplmOO || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new B3boyOt(diUbf, f6rOkeW, 3);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(whjgU, false, null, null, (OeH2scV0n) NypfFTf, 15);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_b7.LjzdkTaiR(), clntcv2m.WAs82OgJ(), K1RHrz.wZgCypW(ag92vGOx1, 16.0f), f6rOkeW ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.jFnKp, a9wpCYS, 384, 0);
                    a9wpCYS.VqSO4Lt(true);
                    xxxbs83 = xxxbs84;
                    f3 = f4;
                } else {
                    a9wpCYS.VIhQS3();
                    xxxbs83 = xxxbs82;
                    f3 = f2;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: BwyxG
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            EffectDef_p54LN8d.ETXmI(DiUbf.this, xxxbs83, f3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
            f2 = f;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        xxxbs82 = xxxbs8;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f2 = f;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static int EdgpIq(float f, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Math.abs(((Number) it.next()).floatValue() - f) <= 1.0E-4f) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void HFMOOd6dn(I3SCFW i3scfw, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1772812625);
        int i2 = i | (a9wpCYS2.ADIKda(i3scfw) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 44.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            VqSO4Lt(i3scfw, K1RHrz.wZgCypW(ag92vGOx1, 44.0f), 0L, a9wpCYS2, (i2 & 14) | 48, 4);
            List list = i3scfw.f6rOkeW;
            a9wpCYS2.VqSO4Lt(true);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH3);
            PoseTrack_SOH0xex.whjgU(clntcv2m.xud3bMvuI(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            Iterator it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                i3 += ((TIe1hOChq) it.next()).f6rOkeW.size();
            }
            PoseTrack_SOH0xex.whjgU(clntcv2m.E9aJG(i3, list.size()), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_QEu4ziTZ(i3scfw, i, 9);
        }
    }

    public static Comparable HyZdy(zoc2E zoc2e, zoc2E zoc2e2, zoc2E zoc2e3) {
        if (zoc2e2.compareTo(zoc2e3) <= 0) {
            return zoc2e.compareTo(zoc2e2) < 0 ? zoc2e2 : zoc2e.compareTo(zoc2e3) > 0 ? zoc2e3 : zoc2e;
        }
        MLInfer_w0AmcI.ezDzCv6(46, zoc2e3, " Net_is less than minimum ", zoc2e2, "Cannot coerce value to an empty range: maximum ");
        return null;
    }

    public static boolean ICM9sxe(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static int IexGxNR(int i, ldvGb ldvgb) {
        ldvgb.getClass();
        if (ldvgb instanceof XDGk235gC) {
            return ((Number) DeqBrqJkz(Integer.valueOf(i), (XDGk235gC) ldvgb)).intValue();
        }
        if (!ldvgb.isEmpty()) {
            return i < ((Number) ldvgb.UgSSdblux()).intValue() ? ((Number) ldvgb.UgSSdblux()).intValue() : i > ((Number) ldvgb.pCMOplmOO()).intValue() ? ((Number) ldvgb.pCMOplmOO()).intValue() : i;
        }
        MLInfer_w0AmcI.rj2oTU(ldvgb, "Cannot coerce value to an empty range: ");
        return 0;
    }

    public static void IlzY9q(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }

    public static Comparable JDp16(Comparable comparable, zoc2E zoc2e) {
        return comparable.compareTo(zoc2e) < 0 ? zoc2e : comparable;
    }

    public static String JYycKj(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'a' && charAt <= 'Ads_z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'Ads_z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static final float Je7HgT(List list, int i, int i2, int i3, int i4) {
        int i5 = ((((i + 1) * i3) + i2) * 2) + i4;
        return ((Number) ((i5 < 0 || i5 >= list.size()) ? Float.valueOf(TimelineKeyframeEngine.ezDzCv6) : list.get(i5))).floatValue();
    }

    public static final void K9OlLG(final I3SCFW i3scfw, final DiUbf diUbf, final ArrayList arrayList, final Object obj, final dLG4I dlg4i, final long j, final long j2, final dLG4I dlg4i2, final HZG6iE9 hZG6iE9, final List list, final dLG4I dlg4i3, final dLG4I dlg4i4, final dLG4I dlg4i5, final OeH2scV0n oeH2scV0n, final XNeNLHcM xNeNLHcM, final EZ7ef eZ7ef, final dLG4I dlg4i6, final xxxBs8 xxxbs8, final int i, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        Object obj2;
        ArrayList arrayList2 = arrayList;
        dlg4i.getClass();
        dlg4i2.getClass();
        hZG6iE9.getClass();
        list.getClass();
        dlg4i3.getClass();
        dlg4i4.getClass();
        dlg4i5.getClass();
        oeH2scV0n.getClass();
        dlg4i6.getClass();
        a9wpCYS.tGbU5au(-644331627);
        int i3 = i2 | (a9wpCYS.ADIKda(i3scfw) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(diUbf) ? 32 : 16);
        boolean ADIKda2 = a9wpCYS.ADIKda(arrayList2);
        int i4 = Token.CATCH;
        int i5 = i3 | (ADIKda2 ? 256 : 128) | (a9wpCYS.ADIKda(obj) ? 2048 : 1024);
        boolean UgSSdblux = a9wpCYS.UgSSdblux(j);
        int i6 = Parser.ARGC_LIMIT;
        int i7 = i5 | (UgSSdblux ? 131072 : 65536) | (a9wpCYS.UgSSdblux(j2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i2) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(hZG6iE9) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(list) ? 536870912 : 268435456);
        int Ads_i8 = 1575936 | (a9wpCYS.ADIKda(dlg4i3) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i4) ? 32 : 16);
        if (a9wpCYS.ADIKda(dlg4i5)) {
            i4 = 256;
        }
        int UI_i9 = Ads_i8 | i4 | (a9wpCYS.HFMOOd6dn(xNeNLHcM) ? 16384 : 8192);
        if (a9wpCYS.ADIKda(eZ7ef)) {
            i6 = 131072;
        }
        int i10 = UI_i9 | i6 | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304) | (a9wpCYS.l844Z(i) ? 67108864 : 33554432);
        if (a9wpCYS.EdgpIq(i7 & 1, ((306783379 & i7) == 306783378 && (i10 & 38347923) == 38347922) ? false : true)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList2.get(i11);
                i11++;
                if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj2).getKey(), obj)) {
                    break;
                } else {
                    arrayList2 = arrayList;
                }
            }
            final DzgBfVgY dzgBfVgY = (DzgBfVgY) obj2;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(529853437, new GDlMcAC() { // from class: xC5ZscJZR
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj3;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    jmuqrVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        int i12 = i;
                        long j3 = j;
                        long j4 = j2;
                        if (i12 == 0) {
                            a9wpCYS2.rinpGNjq6(-1911953067);
                            EffectDef_rFNUJbAal.l844Z(jmuqrVar, xNeNLHcM, j3, j4, null, null, null, null, a9wpCYS2, intValue & 14, 120);
                            a9wpCYS2.VqSO4Lt(false);
                        } else if (i12 != 1) {
                            a9wpCYS2.rinpGNjq6(-1911939583);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1911946184);
                            EffectDef_rFNUJbAal.l844Z(jmuqrVar, dzgBfVgY, j3, j4, null, null, null, null, a9wpCYS2, intValue & 14, 120);
                            a9wpCYS2.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(-1457215850, new PoseTrack_F0ODe(clntcv2m, diUbf, i, dlg4i6), a9wpCYS), null, null, clntcv2m.gYzyDbw(), EffectDef_ahYTF0COw.ABtCvv(-593618814, new GDlMcAC() { // from class: O9RAv
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ((PoseTrack_jmuqr) obj3).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        int i12 = i;
                        I3SCFW i3scfw2 = i3scfw;
                        if (i12 == 0) {
                            a9wpCYS2.rinpGNjq6(762972022);
                            EffectDef_p54LN8d.whjgU(i3scfw2, diUbf, eZ7ef, false, dlg4i2, a9wpCYS2, 3072, 0);
                            a9wpCYS2.VqSO4Lt(false);
                        } else if (i12 != 1) {
                            a9wpCYS2.rinpGNjq6(762993421);
                            clnTCv2M clntcv2m2 = clntcv2m;
                            AudioDecodeAAC_Merged.QVd7WzeM(oq9Xze3p.w1oFEcp8(new zFgK768Tb("fill", clntcv2m2.iypDQvy(), i3scfw2.ul9uLJUM, true, false, 48), new zFgK768Tb("stroke", clntcv2m2.NE6sl2Ec(), i3scfw2.l844Z, true, false, 48)), hZG6iE9, list, dlg4i3, dlg4i4, dlg4i5, null, a9wpCYS2, 0);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-2117487789);
                            EffectDef_p54LN8d.HFMOOd6dn(i3scfw2, a9wpCYS2, 0);
                            Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rGxYDgGQl, a9wpCYS2, 384, 3);
                            EffectDef_rFNUJbAal.ul9uLJUM(arrayList, obj, dlg4i, j, j2, null, 0, AudioDecodeAAC_Merged.whjgU, a9wpCYS2, 12582912, 96);
                            a9wpCYS2.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100690950 | ((i10 >> 18) & Token.DOT), 100);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(diUbf, arrayList, obj, dlg4i, j, j2, dlg4i2, hZG6iE9, list, dlg4i3, dlg4i4, dlg4i5, oeH2scV0n, xNeNLHcM, eZ7ef, dlg4i6, xxxbs8, i, i2) { // from class: aSfisHvk7
                public final /* synthetic */ DiUbf AAWjF6fH;
                public final /* synthetic */ Object ETXmI;
                public final /* synthetic */ dLG4I K9OlLG;
                public final /* synthetic */ XNeNLHcM LjzdkTaiR;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ ArrayList QVd7WzeM;
                public final /* synthetic */ HZG6iE9 VqSO4Lt;
                public final /* synthetic */ int efpUr;
                public final /* synthetic */ EZ7ef kYyJL6z;
                public final /* synthetic */ xxxBs8 nccOKIk2y;
                public final /* synthetic */ List qLct9R1Ik;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ dLG4I rj2oTU;
                public final /* synthetic */ dLG4I u7AVZt5;
                public final /* synthetic */ OeH2scV0n v1apS;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                    EffectDef_p54LN8d.K9OlLG(I3SCFW.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final double LjzdkTaiR(double d, elzyV elzyv, IT7vTij4 iT7vTij4, IT7vTij4 iT7vTij42) {
        double[] f6rOkeW = elzyv.f6rOkeW(iT7vTij4.f6rOkeW, iT7vTij4.whjgU, iT7vTij4.ezDzCv6);
        double d2 = f6rOkeW[0] - iT7vTij42.f6rOkeW;
        double d3 = f6rOkeW[1] - iT7vTij42.whjgU;
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = f6rOkeW[2] - iT7vTij42.ezDzCv6;
        return Math.sqrt((d5 * d5) + d4) / (v1apS(d, iT7vTij4) * elzyv.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LyrUgTu(final List list, final Object obj, final dLG4I dlg4i, xxxBs8 xxxbs8, boolean Ads_z, boolean z2, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        xxxBs8 xxxbs82;
        int i4;
        boolean z3;
        int i5;
        boolean Ads_z4;
        int i6;
        final xxxBs8 xxxbs83;
        final boolean z5;
        final boolean z6;
        d1j8kzvbl v1apS;
        xxxBs8 xxxbs84;
        boolean z7;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-1267714565);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS2.ADIKda(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? a9wpCYS2.HFMOOd6dn(obj) : a9wpCYS2.ADIKda(obj) ? 32 : 16;
        }
        int i7 = 256;
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int Ads_i8 = i2 & 8;
        if (Ads_i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS2.HFMOOd6dn(xxxbs82) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z3 = Ads_z;
                i3 |= a9wpCYS2.pCMOplmOO(z3) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    Ads_z4 = z2;
                    i3 |= a9wpCYS2.pCMOplmOO(Ads_z4) ? 131072 : Parser.ARGC_LIMIT;
                    i6 = i3;
                    byte Ads_b = 0;
                    boolean z8 = true;
                    if (a9wpCYS2.EdgpIq(i6 & 1, (74899 & i6) == 74898)) {
                        a9wpCYS2.VIhQS3();
                        xxxbs83 = xxxbs82;
                        z5 = z3;
                        z6 = Ads_z4;
                    } else {
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxbs83 = Ads_i8 != 0 ? ag92vGOx1 : xxxbs82;
                        boolean z9 = i4 != 0 ? true : z3;
                        boolean z10 = i5 != 0 ? false : Ads_z4;
                        xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(xxxbs83, 30.0f), XcKdE5p6S.wZgCypW, kw71SC.whjgU(8.0f)), 2.0f);
                        wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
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
                        Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH, aeKBw8qF.ul9uLJUM, -728332802, list);
                        while (qLct9R1Ik.hasNext()) {
                            YetTl yetTl = (YetTl) qLct9R1Ik.next();
                            boolean z11 = (z9 && EffectDef_kpF3wsvz.efpUr(yetTl.f6rOkeW, obj)) ? z8 : false;
                            long onAccentComposeColor = !z9 ? XcKdE5p6S.NypfFTf : z11 ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.vnhhF08tq;
                            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(z10 ? new LayoutWeightElement(1.0f, z8) : ag92vGOx1, 1.0f), kw71SC.whjgU(6.0f)), z11 ? XcKdE5p6S.LjzdkTaiR : FLGa5.ETXmI, EffectDef_vg0.l844Z);
                            boolean ADIKda2 = ((i6 & 896) == i7) | a9wpCYS2.ADIKda(yetTl);
                            Object NypfFTf = a9wpCYS2.NypfFTf();
                            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                                NypfFTf = new iMffIuZ0x(dlg4i, 0, yetTl);
                                a9wpCYS2.IlzY9q(NypfFTf);
                            }
                            boolean z12 = z9;
                            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(whjgU, z9, null, null, (OeH2scV0n) NypfFTf, 14), z10 ? 4.0f : 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(1, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                            a9wpCYS2.WfEYtijf();
                            if (a9wpCYS2.w1oFEcp8) {
                                a9wpCYS2.ETXmI(kJ6awnFR52);
                            } else {
                                a9wpCYS2.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi2);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
                            xxxBs8 xxxbs85 = xxxbs83;
                            PKZt48 pKZt48 = yetTl.ezDzCv6;
                            if (pKZt48 == null) {
                                a9wpCYS2.rinpGNjq6(242604403);
                                a9wpCYS2.VqSO4Lt(false);
                                z7 = true;
                                xxxbs84 = xxxbs85;
                            } else {
                                a9wpCYS2.rinpGNjq6(242604404);
                                xxxbs84 = xxxbs85;
                                z7 = true;
                                PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), onAccentComposeColor, a9wpCYS2, 432, 0);
                                a9wpCYS2.VqSO4Lt(false);
                            }
                            boolean z13 = z7;
                            AudioDecodeAAC_Merged.pCMOplmOO(yetTl.whjgU, null, onAccentComposeColor, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
                            a9wpCYS2 = a9wpCYS;
                            a9wpCYS2.VqSO4Lt(z13);
                            xxxbs83 = xxxbs84;
                            z8 = z13;
                            z9 = z12;
                            i7 = 256;
                            i6 = i6;
                            ag92vGOx1 = ag92vGOx1;
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(z8);
                        z5 = z9;
                        z6 = z10;
                    }
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new HZG6iE9() { // from class: NgEX7Bp18
                            @Override // defpackage.HZG6iE9
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                EffectDef_p54LN8d.LyrUgTu(list, obj, dlg4i, xxxbs83, z5, z6, (PoseTrack_A9wpCYS) obj2, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                                return RHta768t.f6rOkeW;
                            }
                        };
                        return;
                    }
                    return;
                }
                Ads_z4 = z2;
                i6 = i3;
                byte b2 = 0;
                boolean z82 = true;
                if (a9wpCYS2.EdgpIq(i6 & 1, (74899 & i6) == 74898)) {
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS == null) {
                }
            }
            z3 = Ads_z;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            Ads_z4 = z2;
            i6 = i3;
            byte EffectDef_b22 = 0;
            boolean z822 = true;
            if (a9wpCYS2.EdgpIq(i6 & 1, (74899 & i6) == 74898)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
            }
        }
        xxxbs82 = xxxbs8;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z3 = Ads_z;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        Ads_z4 = z2;
        i6 = i3;
        byte b222 = 0;
        boolean z8222 = true;
        if (a9wpCYS2.EdgpIq(i6 & 1, (74899 & i6) == 74898)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static LinkedHashMap NypfFTf(Map map, Map map2, Set set, HashSet hashSet) {
        m9fuUr m9fuur;
        map.getClass();
        map2.getClass();
        hashSet.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            m9fuUr m9fuur2 = (m9fuUr) entry.getValue();
            if (!set.contains(str) && !hashSet.contains(str) && (m9fuur = (m9fuUr) map2.get(str)) != null) {
                m9fuur2 = m9fuur;
            }
            linkedHashMap.put(key, m9fuur2);
        }
        return linkedHashMap;
    }

    public static int Nz1TwXGk(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " Net_is less than minimum " + i2 + '.');
    }

    public static elzyV O6GpiiET(List list, List list2, float f) {
        list.getClass();
        list2.getClass();
        HashMap hashMap = new HashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            IT7vTij4 iT7vTij4 = (IT7vTij4) it.next();
            int i = iT7vTij4.HFMOOd6dn;
            if (i >= 0) {
                hashMap.put(Integer.valueOf(i), iT7vTij4);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IT7vTij4 iT7vTij42 = (IT7vTij4) it2.next();
            IT7vTij4 iT7vTij43 = (IT7vTij4) hashMap.get(Integer.valueOf(iT7vTij42.HFMOOd6dn));
            DataModel_yluye yluyeVar = iT7vTij43 != null ? new DataModel_yluye(iT7vTij42, iT7vTij43) : null;
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        if (arrayList.size() < 12) {
            return null;
        }
        double d = -((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))));
        List<DataModel_yluye> list3 = arrayList;
        int i2 = 0;
        elzyV elzyv = null;
        while (i2 < 4) {
            int size = list3.size();
            double[] dArr = new double[size];
            for (int i3 = 0; i3 < size; i3++) {
                double v1apS = v1apS(d, (IT7vTij4) ((DataModel_yluye) list3.get(i3)).ADIKda);
                dArr[i3] = 1.0d / (v1apS * v1apS);
            }
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                IT7vTij4 iT7vTij44 = (IT7vTij4) ((DataModel_yluye) it3.next()).ADIKda;
                arrayList2.add(new double[]{iT7vTij44.f6rOkeW, iT7vTij44.whjgU, iT7vTij44.ezDzCv6});
                i2 = i2;
                d = d;
            }
            int i4 = i2;
            double d2 = d;
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                IT7vTij4 iT7vTij45 = (IT7vTij4) ((DataModel_yluye) it4.next()).AAWjF6fH;
                arrayList3.add(new double[]{iT7vTij45.f6rOkeW, iT7vTij45.whjgU, iT7vTij45.ezDzCv6});
            }
            elzyv = CaRhJh1(arrayList2, arrayList3, dArr);
            if (elzyv == null) {
                return null;
            }
            List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList, new lEbGzP(elzyv, d2));
            int size2 = (int) (arrayList.size() * 0.8d);
            if (size2 < 12) {
                size2 = 12;
            }
            list3 = BVWVeKmIb.tDwmhV29(pKfbhz1, size2);
            d = d2;
            i2 = i4 + 1;
        }
        double d3 = d;
        if (elzyv == null) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
        for (DataModel_yluye yluyeVar2 : list3) {
            arrayList4.add(Double.valueOf(LjzdkTaiR(d3, elzyv, (IT7vTij4) yluyeVar2.ADIKda, (IT7vTij4) yluyeVar2.AAWjF6fH)));
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList4);
        if (((Number) kpJ6UDC.get(kpJ6UDC.size() / 2)).doubleValue() > 0.005d) {
            return null;
        }
        return elzyv;
    }

    public static long OR3ZV9Ue(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return (((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16)) & 4294967295L;
    }

    public static final void QVd7WzeM(I3SCFW i3scfw, DiUbf diUbf, EZ7ef eZ7ef, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xYSOy xysoy;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        kyNQXH7st kynqxh7st;
        I3SCFW i3scfw2 = i3scfw;
        dLG4I dlg4i2 = dlg4i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        List list = i3scfw2.f6rOkeW;
        a9wpCYS2.tGbU5au(1864194517);
        int i2 = (i & 6) == 0 ? (a9wpCYS2.ADIKda(i3scfw2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(diUbf) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(eZ7ef) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 2048 : 1024;
        }
        int i3 = i2;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(((TIe1hOChq) obj).f6rOkeW);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                Iterator it = udFZ2CUi.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        arrayList2.add(new xDn4fNikm(i4, vga4y9fVar.nextInt()));
                    }
                }
                kD6XDyk.rinpGNjq6(arrayList2, arrayList);
                i4 = i5;
            }
            xDn4fNikm whjgU = diUbf.whjgU();
            if (whjgU == null || !arrayList.contains(whjgU) || diUbf.f6rOkeW()) {
                whjgU = null;
            }
            VlqFMIt vlqFMIt = whjgU != null ? (VlqFMIt) ((TIe1hOChq) list.get(whjgU.f6rOkeW)).f6rOkeW.get(whjgU.whjgU) : null;
            xYSOy xysoy2 = xYSOy.AAWjF6fH;
            xYSOy xysoy3 = xYSOy.ADIKda;
            xYSOy xysoy4 = xYSOy.QVd7WzeM;
            if (vlqFMIt != null) {
                if (!EffectDef_kpF3wsvz.efpUr((xDn4fNikm) diUbf.UgSSdblux.getValue(), whjgU) || (!vlqFMIt.whjgU() && !vlqFMIt.ezDzCv6())) {
                    if (!vlqFMIt.whjgU() && !vlqFMIt.ezDzCv6()) {
                        xysoy = xysoy3;
                    } else if (EffectDef_wUzRf.HyZdy(vlqFMIt)) {
                        xysoy = xysoy2;
                    }
                }
                xysoy = xysoy4;
            } else {
                xysoy = null;
            }
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 30.0f);
            VlqFMIt vlqFMIt2 = vlqFMIt;
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(eZ7ef != null ? 2.0f : 5.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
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
            float f = eZ7ef != null ? 26.0f : 34.0f;
            int i6 = i3 & Token.DOT;
            pCMOplmOO(i3scfw2, diUbf, f, a9wpCYS2, i3 & Token.VAR);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new YetTl(xysoy3, clntcv2m.WFCWR3NNL(), null), new YetTl(xysoy2, clntcv2m.tMzyGcGc(), null), new YetTl(xysoy4, clntcv2m.Vwhi5mgOL(), null));
            boolean Ads_z4 = whjgU != null;
            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(whjgU) | a9wpCYS2.HFMOOd6dn(diUbf) | a9wpCYS2.HFMOOd6dn(dlg4i2) | a9wpCYS2.ADIKda(i3scfw2);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                xDn4fNikm xdn4fnikm = whjgU;
                GLRender_wD1oe4 wd1oe4 = new GLRender_wD1oe4(xdn4fnikm, diUbf, dlg4i2, i3scfw, 19);
                whjgU = xdn4fnikm;
                i3scfw2 = i3scfw;
                a9wpCYS2.IlzY9q(wd1oe4);
                NypfFTf = wd1oe4;
            }
            LyrUgTu(w1oFEcp8, xysoy, (dLG4I) NypfFTf, layoutWeightElement, Ads_z4, true, a9wpCYS2, 196608, 0);
            if (eZ7ef != null) {
                a9wpCYS2.rinpGNjq6(896186388);
                EffectDef_P7QN3tBz.HFMOOd6dn((vlqFMIt2 == null || (kynqxh7st = vlqFMIt2.HFMOOd6dn) == null) ? null : kynqxh7st.f6rOkeW, whjgU != null, eZ7ef, a9wpCYS2, i3 & 896);
                Ads_z = false;
            } else {
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(1986656337);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            PKZt48 w1oFEcp82 = EffectDef_a21.w1oFEcp8();
            String Szllnl = clntcv2m.Szllnl();
            if (whjgU != null) {
                z3 = Ads_z;
                z2 = true;
            } else {
                z2 = Ads_z;
                z3 = z2;
            }
            long j = XcKdE5p6S.YjE2wtb2;
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(whjgU) | ((i3 & 7168) == 2048 ? true : z3) | a9wpCYS2.ADIKda(i3scfw2);
            if (i6 == 32) {
                z3 = true;
            }
            boolean z5 = HFMOOd6dn2 | z3;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (z5 || NypfFTf2 == ss1Var) {
                dlg4i2 = dlg4i;
                NypfFTf2 = new PZ6pw(whjgU, dlg4i2, i3scfw2, diUbf);
                a9wpCYS2.IlzY9q(NypfFTf2);
            } else {
                dlg4i2 = dlg4i;
            }
            ezDzCv6(w1oFEcp82, Szllnl, z2, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) ((igZqu) NypfFTf2), a9wpCYS2, 3072, 16);
            a9wpCYS2 = a9wpCYS2;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wwk9TW(i3scfw2, diUbf, eZ7ef, dlg4i2, i, 0);
        }
    }

    public static Aksdoe QsFrG(yLL1s yll1s, int i) {
        yll1s.getClass();
        boolean Ads_z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (!Ads_z) {
            MLInfer_w0AmcI.rj2oTU(valueOf, "Step must be positive, was: ");
            return null;
        }
        int i2 = yll1s.ADIKda;
        int i3 = yll1s.AAWjF6fH;
        if (yll1s.QVd7WzeM <= 0) {
            i = -i;
        }
        return new Aksdoe(i2, i3, i);
    }

    public static HashMap RJNeFuOXC(Bundle bundle) {
        HashMap hashMap = new HashMap();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    hashMap.put(str, string);
                }
            }
        }
        return hashMap;
    }

    public static final void UgSSdblux(String str, String str2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-186238662);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            bRz34 brz34 = new bRz34();
            int ul9uLJUM = brz34.ul9uLJUM(new lgwbZ1J(XcKdE5p6S.vnhhF08tq, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65534));
            try {
                brz34.whjgU(str);
                brz34.ezDzCv6(ul9uLJUM);
                brz34.whjgU("  ");
                brz34.whjgU(str2);
                AudioDecodeAAC_Merged.HFMOOd6dn(brz34.l844Z(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1010);
            } catch (Throwable th) {
                brz34.ezDzCv6(ul9uLJUM);
                throw th;
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new b9Dvl(str, i, str2, 4);
        }
    }

    public static final PKZt48 UhKhm3qDn() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Waves", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(17.0f, 16.99f);
        HFMOOd6dn.l844Z(-1.35f, TimelineKeyframeEngine.ezDzCv6, -2.2f, 0.42f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.33f, -1.18f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.57f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ETXmI(-2.2f, 0.42f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.33f, -1.17f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.LyrUgTu(1.95f);
        HFMOOd6dn.l844Z(1.35f, TimelineKeyframeEngine.ezDzCv6, 2.2f, -0.42f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.33f, 1.17f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.ETXmI(1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.57f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.ETXmI(2.2f, -0.42f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.33f, 1.18f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.l844Z(0.9f, TimelineKeyframeEngine.ezDzCv6, 1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.58f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.LyrUgTu(-1.95f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.6f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(17.0f, 12.54f);
        HFMOOd6dn.l844Z(-1.35f, TimelineKeyframeEngine.ezDzCv6, -2.2f, 0.43f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.32f, -1.18f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.57f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ETXmI(-2.2f, 0.43f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.32f, -1.17f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.LyrUgTu(1.95f);
        HFMOOd6dn.l844Z(1.35f, TimelineKeyframeEngine.ezDzCv6, 2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.35f, 1.15f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.ETXmI(1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.57f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.ETXmI(2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.35f, 1.15f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.ETXmI(1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.58f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.LyrUgTu(-1.95f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.6f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(19.95f, 4.46f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.58f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ETXmI(-2.2f, 0.42f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.32f, -1.18f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.37f, -1.57f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ETXmI(-2.2f, 0.42f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.33f, -1.17f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.LyrUgTu(1.93f);
        HFMOOd6dn.l844Z(1.35f, TimelineKeyframeEngine.ezDzCv6, 2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.33f, 1.17f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.ETXmI(1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.57f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.ETXmI(2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.32f, 1.18f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.l844Z(0.9f, TimelineKeyframeEngine.ezDzCv6, 1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.58f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.pCMOplmOO(22.0f, 5.04f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.58f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(17.0f, 8.09f);
        HFMOOd6dn.l844Z(-1.35f, TimelineKeyframeEngine.ezDzCv6, -2.2f, 0.43f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.35f, -1.15f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.ETXmI(-1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.57f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ETXmI(-2.2f, 0.43f, -2.95f, 0.8f);
        HFMOOd6dn.l844Z(-0.65f, 0.35f, -1.15f, 0.6f, -2.05f, 0.6f);
        HFMOOd6dn.LyrUgTu(1.95f);
        HFMOOd6dn.l844Z(1.35f, TimelineKeyframeEngine.ezDzCv6, 2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.32f, 1.18f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.ETXmI(1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.57f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.ETXmI(2.2f, -0.43f, 2.95f, -0.8f);
        HFMOOd6dn.l844Z(0.65f, -0.32f, 1.18f, -0.6f, 2.05f, -0.6f);
        HFMOOd6dn.l844Z(0.9f, TimelineKeyframeEngine.ezDzCv6, 1.4f, 0.25f, 2.05f, 0.6f);
        HFMOOd6dn.l844Z(0.75f, 0.38f, 1.58f, 0.8f, 2.95f, 0.8f);
        HFMOOd6dn.pCMOplmOO(22.0f, 9.49f);
        HFMOOd6dn.l844Z(-0.9f, TimelineKeyframeEngine.ezDzCv6, -1.4f, -0.25f, -2.05f, -0.6f);
        HFMOOd6dn.l844Z(-0.75f, -0.38f, -1.6f, -0.8f, -2.95f, -0.8f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU;
        return whjgU;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0034, code lost:
    
        if (EffectDef_r20.size() == ((r3 + 1) * ((r2 + 1) * 2))) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List VIhQS3(List list, int i, int i2, int i3, int i4) {
        list.getClass();
        if (!list.isEmpty()) {
            int max = Math.max(1, i);
            int max2 = Math.max(1, i2);
            int max3 = Math.max(1, i3);
            int max4 = Math.max(1, i4);
            int i5 = 2;
            if (max == max3 && max2 == max4) {
            }
            ArrayList arrayList = new ArrayList((max4 + 1) * (max3 + 1) * 2);
            if (max4 >= 0) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int Nz1TwXGk = Nz1TwXGk((int) Math.floor(r9), i6, max2);
                    int min = Math.min(Nz1TwXGk + 1, max2);
                    float f = ((i7 * max2) / max4) - Nz1TwXGk;
                    if (max3 >= 0) {
                        int Ads_i8 = i6;
                        while (true) {
                            int Nz1TwXGk2 = Nz1TwXGk((int) Math.floor(r13), i6, max);
                            int min2 = Math.min(Nz1TwXGk2 + 1, max);
                            float f2 = ((Ads_i8 * max) / max3) - Nz1TwXGk2;
                            int UI_i9 = 0;
                            while (UI_i9 < i5) {
                                float Je7HgT = ((Je7HgT(list, max, min2, Nz1TwXGk, UI_i9) - Je7HgT(list, max, Nz1TwXGk2, Nz1TwXGk, UI_i9)) * f2) + Je7HgT(list, max, Nz1TwXGk2, Nz1TwXGk, UI_i9);
                                arrayList.add(Float.valueOf((((((Je7HgT(list, max, min2, min, UI_i9) - Je7HgT(list, max, Nz1TwXGk2, min, UI_i9)) * f2) + Je7HgT(list, max, Nz1TwXGk2, min, UI_i9)) - Je7HgT) * f) + Je7HgT));
                                UI_i9++;
                                i5 = 2;
                            }
                            if (Ads_i8 == max3) {
                                break;
                            }
                            Ads_i8++;
                            i5 = 2;
                            i6 = 0;
                        }
                    }
                    if (i7 == max4) {
                        break;
                    }
                    i7++;
                    i5 = 2;
                    i6 = 0;
                }
            }
            return arrayList;
        }
        return list;
    }

    public static final void VqSO4Lt(I3SCFW i3scfw, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        long j2;
        a9wpCYS.tGbU5au(1382964607);
        int i4 = i | (a9wpCYS.ADIKda(i3scfw) ? 4 : 2);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH);
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            long j3 = i5 != 0 ? FLGa5.l844Z : j;
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(xxxbs8, 6.0f);
            boolean ADIKda2 = a9wpCYS.ADIKda(i3scfw) | ((i3 & 896) == 256);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new wBMUm(i3scfw, j3, 12);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(LyrUgTu, (dLG4I) NypfFTf, a9wpCYS, 0);
            j2 = j3;
        } else {
            a9wpCYS.VIhQS3();
            j2 = j;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new XNl3m(i3scfw, xxxbs8, j2, i, i2);
        }
    }

    public static boolean WfEYtijf(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == null && bundle2 == null;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null || obj2 == null) {
                if (obj != null || obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!(obj2 instanceof Bundle) || !WfEYtijf((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                if (!obj2.getClass().isArray() || length != Array.getLength(obj2)) {
                    return false;
                }
                for (int i = 0; i < length; i++) {
                    if (!Objects.equals(Array.get(obj, i), Array.get(obj2, i))) {
                        return false;
                    }
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public static float YjE2wtb2(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long efpUr(int i, byte[] bArr) {
        return (qLct9R1Ik(i, bArr) | (qLct9R1Ik(i + 2, bArr) << 16)) & 4294967295L;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final PKZt48 pKZt48, final String str, final boolean Ads_z, final long j, float f, final OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        float f2;
        OeH2scV0n oeH2scV0n2;
        int i4;
        d1j8kzvbl v1apS;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        str.getClass();
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(2131785474);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS2.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS2.UgSSdblux(j) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            f2 = f;
            i3 |= a9wpCYS2.ul9uLJUM(f2) ? 16384 : 8192;
            if ((196608 & i) != 0) {
                oeH2scV0n2 = oeH2scV0n;
                i3 |= a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT;
            } else {
                oeH2scV0n2 = oeH2scV0n;
            }
            i4 = i3;
            if (a9wpCYS2.EdgpIq(i4 & 1, (74899 & i4) == 74898)) {
                a9wpCYS2.VIhQS3();
            } else {
                float f3 = i5 != 0 ? 28.0f : f2;
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                float f4 = f3;
                xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, f3), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), Ads_z, null, null, oeH2scV0n2, 14);
                BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                PoseTrack_kDhNd.f6rOkeW(pKZt48, str, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), Ads_z ? j : XcKdE5p6S.NypfFTf, a9wpCYS2, (i4 & 14) | 384 | (i4 & Token.DOT), 0);
                a9wpCYS2 = a9wpCYS2;
                a9wpCYS2.VqSO4Lt(true);
                f2 = f4;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                final float f5 = f2;
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: zSquSsA
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        EffectDef_p54LN8d.ezDzCv6(PKZt48.this, str, Ads_z, j, f5, oeH2scV0n, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        f2 = f;
        if ((196608 & i) != 0) {
        }
        i4 = i3;
        if (a9wpCYS2.EdgpIq(i4 & 1, (74899 & i4) == 74898)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static float j8bBm6Bc(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " Net_is less than minimum " + f2 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jFnKp(long j, wGMl1V wgml1v) {
        long j2 = wgml1v.AAWjF6fH;
        long j3 = wgml1v.ADIKda;
        if (wgml1v instanceof XDGk235gC) {
            return ((Number) DeqBrqJkz(Long.valueOf(j), (XDGk235gC) wgml1v)).longValue();
        }
        if (!wgml1v.isEmpty()) {
            return j < Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
        }
        MLInfer_w0AmcI.rj2oTU(wgml1v, "Cannot coerce value to an empty range: ");
        return 0L;
    }

    public static final boolean kYyJL6z(QM13DLl5f qM13DLl5f, Path path, Paint paint, String str, bVWC7MU bvwc7mu, int i, float f) {
        try {
            int ul9uLJUM = qM13DLl5f.whjgU.ul9uLJUM(i);
            path.rewind();
            paint.getTextPath(str, i, ((int[]) bvwc7mu.whjgU.ETXmI)[i], f, XVlhE5l1x.f6rOkeW(qM13DLl5f, ul9uLJUM), path);
            return !path.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void l844Z(I3SCFW i3scfw, DiUbf diUbf, EZ7ef eZ7ef, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1731871359);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(i3scfw) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(diUbf) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(eZ7ef) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 nxY6Wnl = EffectDef_IbZHUkiv.nxY6Wnl();
            String MJwbab = clntcv2m.MJwbab();
            long j = XcKdE5p6S.jFnKp;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new SLcHJ8(bcoboemnl, i3);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            ezDzCv6(nxY6Wnl, MJwbab, true, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf2, a9wpCYS2, 200064, 16);
            boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new SLcHJ8(bcoboemnl, 5);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, kw71SC.whjgU(10.0f));
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(1858255220, new EffectDef_pEJ5421(eZ7ef, i3scfw, diUbf, dlg4i, clntcv2m, bcoboemnl), a9wpCYS2);
            a9wpCYS2 = a9wpCYS;
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf3, whjgU, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, ABtCvv, a9wpCYS2, 48, 2040);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wwk9TW(i3scfw, diUbf, eZ7ef, dlg4i, i, 1);
        }
    }

    public static double lfEweIeJ(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " Net_is less than minimum " + d2 + '.');
    }

    public static byte[] nATouEU(byte[] bArr, byte[] bArr2) {
        long OR3ZV9Ue = OR3ZV9Ue(0, bArr) & 67108863;
        int i = 3;
        long OR3ZV9Ue2 = OR3ZV9Ue(3, bArr) >> 2;
        long OR3ZV9Ue3 = OR3ZV9Ue(6, bArr) >> 4;
        long OR3ZV9Ue4 = OR3ZV9Ue(9, bArr) >> 6;
        long OR3ZV9Ue5 = OR3ZV9Ue(12, bArr) >> 8;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = ((j10 >> 26) * 5) + j5;
                long j13 = j12 >> 26;
                long j14 = j12 & 67108863;
                long j15 = j14 + 5;
                long j16 = (j2 & 67108863) + j13;
                long j17 = j16 + (j15 >> 26);
                long j18 = j7 + (j17 >> 26);
                long j19 = j9 + (j18 >> 26);
                long j20 = (j11 + (j19 >> 26)) - 67108864;
                long DataModel_j21 = j20 >> 63;
                long j22 = ~DataModel_j21;
                long j23 = (j16 & DataModel_j21) | (j17 & 67108863 & j22);
                long j24 = (j7 & DataModel_j21) | (j18 & 67108863 & j22);
                long j25 = (j9 & DataModel_j21) | (j19 & 67108863 & j22);
                long OR3ZV9Ue6 = OR3ZV9Ue(16, bArr) + (((j15 & 67108863 & j22) | (j14 & DataModel_j21) | (j23 << 26)) & 4294967295L);
                long OR3ZV9Ue7 = OR3ZV9Ue(20, bArr);
                long OR3ZV9Ue8 = OR3ZV9Ue(24, bArr);
                long OR3ZV9Ue9 = OR3ZV9Ue(28, bArr) + (((j25 >> 18) | (((j11 & DataModel_j21) | (j20 & j22)) << 8)) & 4294967295L);
                byte[] bArr4 = new byte[16];
                IlzY9q(bArr4, OR3ZV9Ue6 & 4294967295L, 0);
                long j26 = OR3ZV9Ue7 + (((j23 >> 6) | (j24 << 20)) & 4294967295L) + (OR3ZV9Ue6 >> 32);
                IlzY9q(bArr4, j26 & 4294967295L, 4);
                long j27 = OR3ZV9Ue8 + (((j25 << 14) | (j24 >> 12)) & 4294967295L) + (j26 >> 32);
                IlzY9q(bArr4, j27 & 4294967295L, 8);
                IlzY9q(bArr4, (OR3ZV9Ue9 + (j27 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int min = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, 17, (byte) 0);
            }
            long j28 = OR3ZV9Ue5 & 1048575;
            long j29 = OR3ZV9Ue4 & 66076671;
            long j30 = OR3ZV9Ue3 & 67092735;
            long j31 = OR3ZV9Ue2 & 67108611;
            long j32 = j28 * 5;
            long j33 = j29 * 5;
            long j34 = j30 * 5;
            long OR3ZV9Ue10 = j5 + (OR3ZV9Ue(0, bArr3) & 67108863);
            long OR3ZV9Ue11 = j2 + ((OR3ZV9Ue(i, bArr3) >> 2) & 67108863);
            long OR3ZV9Ue12 = j + ((OR3ZV9Ue(6, bArr3) >> 4) & 67108863);
            long OR3ZV9Ue13 = j3 + (OR3ZV9Ue(9, bArr3) >> 6);
            long OR3ZV9Ue14 = j4 + ((OR3ZV9Ue(12, bArr3) >> 8) | (bArr3[16] << 24));
            long j35 = (j31 * 5 * OR3ZV9Ue14) + (OR3ZV9Ue13 * j34) + (OR3ZV9Ue12 * j33) + (OR3ZV9Ue11 * j32) + (OR3ZV9Ue10 * OR3ZV9Ue);
            long j36 = j35 & 67108863;
            long HFMOOd6dn = H6OWkXZ5h.HFMOOd6dn(OR3ZV9Ue14, j34, (OR3ZV9Ue13 * j33) + (OR3ZV9Ue12 * j32) + (OR3ZV9Ue10 * j31) + (OR3ZV9Ue11 * OR3ZV9Ue), j35 >> 26);
            long HFMOOd6dn2 = H6OWkXZ5h.HFMOOd6dn(OR3ZV9Ue14, j33, (OR3ZV9Ue13 * j32) + H6OWkXZ5h.HFMOOd6dn(OR3ZV9Ue11, j31, OR3ZV9Ue10 * j30, OR3ZV9Ue12 * OR3ZV9Ue), HFMOOd6dn >> 26);
            long HFMOOd6dn3 = H6OWkXZ5h.HFMOOd6dn(OR3ZV9Ue14, j32, H6OWkXZ5h.HFMOOd6dn(OR3ZV9Ue12, j31, (OR3ZV9Ue11 * j30) + (OR3ZV9Ue10 * j29), OR3ZV9Ue13 * OR3ZV9Ue), HFMOOd6dn2 >> 26);
            long j37 = (OR3ZV9Ue13 * j31) + (OR3ZV9Ue12 * j30) + (OR3ZV9Ue11 * j29) + (OR3ZV9Ue10 * j28) + (OR3ZV9Ue14 * OR3ZV9Ue) + (HFMOOd6dn3 >> 26);
            long j38 = ((j37 >> 26) * 5) + j36;
            long j39 = j38 >> 26;
            j5 = j38 & 67108863;
            long j40 = (HFMOOd6dn & 67108863) + j39;
            i2 += 16;
            j4 = j37 & 67108863;
            j3 = HFMOOd6dn3 & 67108863;
            j = HFMOOd6dn2 & 67108863;
            j2 = j40;
            OR3ZV9Ue2 = OR3ZV9Ue2;
            i = 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ixiNe nRQYckxJL(List list, Map map, long j, long j2, Map map2, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92) {
        BR5hKZl9 bR5hKZl9;
        String str;
        Object obj;
        BR5hKZl9 bR5hKZl92;
        nyPG7 nypg7;
        double[] wG8XtF;
        rb3uIK rb3uik;
        list.getClass();
        map.getClass();
        map2.getClass();
        wrznDVW rGxYDgGQl = rGxYDgGQl(list, j, j2, map2);
        if (rGxYDgGQl == null) {
            return ixiNe.ADIKda;
        }
        if (hZG6iE9 == null || (bR5hKZl9 = (BR5hKZl9) hZG6iE9.invoke(rGxYDgGQl, Long.valueOf(j))) == null) {
            bR5hKZl9 = rGxYDgGQl.ul9uLJUM;
        }
        BR5hKZl9 bR5hKZl93 = bR5hKZl9;
        wrznDVW whjgU = wrznDVW.whjgU(rGxYDgGQl, null, null, null, bR5hKZl93, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
        m9fuUr m9fuur = (m9fuUr) map.get(rGxYDgGQl.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = rGxYDgGQl.l844Z;
        }
        m9fuur.getClass();
        BR5hKZl9 bR5hKZl94 = whjgU.ul9uLJUM;
        Qcmk62 qcmk62 = bR5hKZl94 instanceof Qcmk62 ? (Qcmk62) bR5hKZl94 : null;
        ixiNe ixine = new ixiNe(m9fuur.f6rOkeW, m9fuur.whjgU, m9fuur.ADIKda, m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, qcmk62 != null ? qcmk62.f6rOkeW : 1.0f, Token.CATCH);
        Qcmk62 qcmk622 = bR5hKZl93 instanceof Qcmk62 ? (Qcmk62) bR5hKZl93 : null;
        if (qcmk622 != null && (str = qcmk622.whjgU) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                    break;
                }
            }
            wrznDVW wrzndvw = (wrznDVW) obj;
            if (wrzndvw != null) {
                String str2 = wrzndvw.f6rOkeW;
                if (!EffectDef_kpF3wsvz.efpUr(map2.get(str2), Boolean.FALSE) && wrzndvw.K9OlLG(j, j2)) {
                    if (hZG6iE9 == null || (bR5hKZl92 = (BR5hKZl9) hZG6iE9.invoke(wrzndvw, Long.valueOf(j))) == null) {
                        bR5hKZl92 = wrzndvw.ul9uLJUM;
                    }
                    FLGIkr fLGIkr = bR5hKZl92 instanceof FLGIkr ? (FLGIkr) bR5hKZl92 : null;
                    if (fLGIkr != null && (nypg7 = fLGIkr.ADIKda) != null) {
                        if (!nypg7.ezDzCv6()) {
                            nypg7 = null;
                        }
                        if (nypg7 != null) {
                            long j3 = fLGIkr.l844Z;
                            if (j3 <= 0) {
                                j3 = Long.MAX_VALUE;
                            }
                            nypg7.ul9uLJUM().f6rOkeW(BeCsUfuE(hZG6iE92 != null ? ((Number) hZG6iE92.invoke(wrzndvw, Long.valueOf(j))).longValue() : (j - wrzndvw.pCMOplmOO) + fLGIkr.UgSSdblux, 0L, j3), new float[6]);
                            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                            m9fuUr m9fuur2 = (m9fuUr) map.get(str2);
                            if (m9fuur2 == null) {
                                m9fuur2 = wrzndvw.l844Z;
                            }
                            float[] IexGxNR = GLRender_Nah0nt.IexGxNR(m9fuur2, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW());
                            float whjgU2 = f6rOkeW.whjgU();
                            float f6rOkeW2 = f6rOkeW.f6rOkeW();
                            if (whjgU2 > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW2 > TimelineKeyframeEngine.ezDzCv6 && (wG8XtF = EffectDef_Vc02bE4.wG8XtF(new double[]{r8[0], r8[1], r8[2], r8[3], r8[4], r8[5]})) != null) {
                                double d = whjgU2;
                                double d2 = f6rOkeW2;
                                double[] dArr = {wG8XtF[0], (wG8XtF[1] * d) / d2, wG8XtF[2] * d, (wG8XtF[3] * d2) / d, wG8XtF[4], wG8XtF[5] * d2};
                                double[] dArr2 = {IexGxNR[0], IexGxNR[1], IexGxNR[2], IexGxNR[3], IexGxNR[4], IexGxNR[5]};
                                double[] wG8XtF2 = EffectDef_Vc02bE4.wG8XtF(dArr2);
                                if (wG8XtF2 != null) {
                                    double[] j8bBm6Bc = EffectDef_Vc02bE4.j8bBm6Bc(dArr2, EffectDef_Vc02bE4.j8bBm6Bc(dArr, wG8XtF2));
                                    float f = (float) j8bBm6Bc[0];
                                    float f2 = (float) j8bBm6Bc[1];
                                    float f3 = (float) j8bBm6Bc[2];
                                    float f4 = (float) j8bBm6Bc[3];
                                    float f5 = (float) j8bBm6Bc[4];
                                    float f6 = (float) j8bBm6Bc[5];
                                    rb3uIK rb3uik2 = new rb3uIK(f, f2, f3, f4, f5, f6);
                                    if (f != 1.0f || f2 != TimelineKeyframeEngine.ezDzCv6 || f3 != TimelineKeyframeEngine.ezDzCv6 || f4 != TimelineKeyframeEngine.ezDzCv6 || f5 != 1.0f || f6 != TimelineKeyframeEngine.ezDzCv6) {
                                        rb3uik = rb3uik2;
                                        if (rb3uik != null) {
                                            return new ixiNe(ixine.f6rOkeW, ixine.whjgU, ixine.ezDzCv6, ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, ixine.HFMOOd6dn, rb3uik);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            rb3uik = null;
            if (rb3uik != null) {
            }
        }
        return ixine;
    }

    public static final int nccOKIk2y(long j, long[] jArr) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final float nxY6Wnl(float f, float f2, float f3) {
        return v9PYFr2V.whjgU(f3, f2, f, f2);
    }

    public static DataModel_yluye oi1me3gJ(kQodHQ kqodhq, float f) {
        int i;
        fHqyRIS fhqyris;
        List list = kqodhq.ezDzCv6;
        List list2 = kqodhq.UgSSdblux;
        int EdgpIq = EdgpIq(f, list);
        List list3 = kqodhq.ezDzCv6;
        int size = list3.size();
        String str = kqodhq.ul9uLJUM;
        List list4 = kqodhq.l844Z;
        int size2 = (str == null || list4.isEmpty()) ? 1 : list4.size();
        int i2 = 0;
        if (EdgpIq >= 0) {
            int i3 = size * size2;
            if (list2.size() >= i3) {
                return new DataModel_yluye(kqodhq, Integer.valueOf(EdgpIq));
            }
            ArrayList arrayList = new ArrayList(i3);
            while (i2 < i3) {
                arrayList.add((fHqyRIS) ((i2 < 0 || i2 >= list2.size()) ? fHqyRIS.AAWjF6fH : list2.get(i2)));
                i2++;
            }
            return new DataModel_yluye(kQodHQ.f6rOkeW(kqodhq, null, null, arrayList, 31), Integer.valueOf(EdgpIq));
        }
        if (size >= 16) {
            return null;
        }
        if (list3.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list3.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Number) it.next()).floatValue() < f && (i = i + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(list3);
        arrayList2.add(i, Float.valueOf(f));
        ArrayList arrayList3 = new ArrayList((size + 1) * size2);
        int i4 = 0;
        while (i4 < size2) {
            float floatValue = ((Number) ((i4 < 0 || i4 >= list4.size()) ? Float.valueOf(TimelineKeyframeEngine.ezDzCv6) : list4.get(i4))).floatValue();
            if (size >= 0) {
                int i5 = 0;
                while (true) {
                    if (i5 < i) {
                        int i6 = (i4 * size) + i5;
                        fhqyris = (fHqyRIS) ((i6 < 0 || i6 >= list2.size()) ? fHqyRIS.AAWjF6fH : list2.get(i6));
                    } else if (i5 == i) {
                        fhqyris = EB0R1dRr.whjgU(kqodhq, f, floatValue);
                    } else {
                        int i7 = ((i4 * size) + i5) - 1;
                        fhqyris = (fHqyRIS) ((i7 < 0 || i7 >= list2.size()) ? fHqyRIS.AAWjF6fH : list2.get(i7));
                    }
                    arrayList3.add(fhqyris);
                    if (i5 != size) {
                        i5++;
                    }
                }
            }
            i4++;
        }
        return new DataModel_yluye(kQodHQ.f6rOkeW(kqodhq, arrayList2, null, arrayList3, 27), Integer.valueOf(i));
    }

    public static final void pCMOplmOO(final I3SCFW i3scfw, DiUbf diUbf, final float f, PoseTrack_A9wpCYS a9wpCYS, int i) {
        final int i2;
        Object obj;
        final boolean Ads_z;
        final DiUbf diUbf2 = diUbf;
        a9wpCYS.tGbU5au(1099026076);
        int i3 = (i & 6) == 0 ? (a9wpCYS.ADIKda(i3scfw) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(diUbf2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(f) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            List list = i3scfw.f6rOkeW;
            final ArrayList arrayList = new ArrayList();
            int i4 = 0;
            for (Object obj2 : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(((TIe1hOChq) obj2).f6rOkeW);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                Iterator it = udFZ2CUi.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        arrayList2.add(new xDn4fNikm(i4, vga4y9fVar.nextInt()));
                    }
                }
                kD6XDyk.rinpGNjq6(arrayList2, arrayList);
                i4 = i5;
            }
            xDn4fNikm whjgU = diUbf2.whjgU();
            final int indexOf = whjgU != null ? arrayList.indexOf(whjgU) : -1;
            final boolean z2 = (arrayList.isEmpty() || diUbf2.f6rOkeW()) ? false : true;
            PKZt48 YjE2wtb2 = EffectDef_uz.YjE2wtb2();
            String thMT7gh = clntcv2m.thMT7gh();
            long j = FLGa5.l844Z;
            boolean pCMOplmOO = a9wpCYS.pCMOplmOO(z2) | a9wpCYS.l844Z(indexOf) | a9wpCYS.ADIKda(arrayList);
            int i6 = i3 & Token.DOT;
            boolean z3 = (i6 == 32) | pCMOplmOO;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (z3 || NypfFTf == obj3) {
                final int i7 = 0;
                Object obj4 = new OeH2scV0n() { // from class: oYrM57S
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int Ads_i8 = i7;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        DiUbf diUbf3 = diUbf2;
                        ArrayList arrayList3 = arrayList;
                        int UI_i9 = indexOf;
                        boolean Ads_z4 = z2;
                        switch (Ads_i8) {
                            case 0:
                                EffectDef_p54LN8d.AAWjF6fH(Ads_z4, UI_i9, arrayList3, diUbf3, -1);
                                break;
                            default:
                                EffectDef_p54LN8d.AAWjF6fH(Ads_z4, UI_i9, arrayList3, diUbf3, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(obj4);
                NypfFTf = obj4;
            }
            boolean Ads_z4 = z2;
            ezDzCv6(YjE2wtb2, thMT7gh, Ads_z4, j, TimelineKeyframeEngine.ezDzCv6, (OeH2scV0n) NypfFTf, a9wpCYS, 3072, 16);
            AudioDecodeAAC_Merged.pCMOplmOO(indexOf >= 0 ? (indexOf + 1) + "/" + arrayList.size() : lwH0w.pCMOplmOO(arrayList.size(), "–/"), K1RHrz.rj2oTU(Ag92vGOx1.f6rOkeW, f), XcKdE5p6S.HyZdy, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.LyrUgTu, null, 0L, 3, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 864);
            PKZt48 rDKpR1 = EffectDef_r20.rDKpR1();
            String y3OWt = clntcv2m.y3OWt();
            boolean pCMOplmOO2 = a9wpCYS.pCMOplmOO(Ads_z4) | a9wpCYS.l844Z(indexOf) | a9wpCYS.ADIKda(arrayList) | (i6 == 32);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (pCMOplmOO2 || NypfFTf2 == obj3) {
                Ads_z = Ads_z4;
                final int Ads_i8 = 1;
                diUbf2 = diUbf;
                obj = new OeH2scV0n() { // from class: oYrM57S
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i82 = Ads_i8;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        DiUbf diUbf3 = diUbf2;
                        ArrayList arrayList3 = arrayList;
                        int UI_i9 = indexOf;
                        boolean MediaCodec_z42 = Ads_z;
                        switch (i82) {
                            case 0:
                                EffectDef_p54LN8d.AAWjF6fH(MediaCodec_z42, UI_i9, arrayList3, diUbf3, -1);
                                break;
                            default:
                                EffectDef_p54LN8d.AAWjF6fH(MediaCodec_z42, UI_i9, arrayList3, diUbf3, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(obj);
            } else {
                obj = NypfFTf2;
                Ads_z = Ads_z4;
                diUbf2 = diUbf;
            }
            OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
            i2 = i;
            ezDzCv6(rDKpR1, y3OWt, Ads_z, j, TimelineKeyframeEngine.ezDzCv6, oeH2scV0n, a9wpCYS, 3072, 16);
        } else {
            i2 = i;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: qvLJRl
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1);
                    EffectDef_p54LN8d.pCMOplmOO(I3SCFW.this, diUbf2, f, (PoseTrack_A9wpCYS) obj5, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static int qLct9R1Ik(int i, byte[] bArr) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    public static long rDKpR1(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static wrznDVW rGxYDgGQl(List list, long j, long j2, Map map) {
        Object obj;
        list.getClass();
        map.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            wrznDVW wrzndvw = (wrznDVW) obj;
            if ((wrzndvw.ul9uLJUM instanceof Qcmk62) && !EffectDef_kpF3wsvz.efpUr(map.get(wrzndvw.f6rOkeW), Boolean.FALSE) && wrzndvw.K9OlLG(j, j2)) {
                break;
            }
        }
        return (wrznDVW) obj;
    }

    public static yLL1s rinpGNjq6(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new yLL1s(i, i2 - 1, 1);
        }
        yLL1s yll1s = yLL1s.ETXmI;
        return yLL1s.ETXmI;
    }

    public static final String rj2oTU(clnTCv2M clntcv2m, duwccwY duwccwy) {
        switch (duwccwy.ordinal()) {
            case 0:
                return clntcv2m.Ur7XjeO();
            case 1:
                return clntcv2m.GWHEhs8x();
            case 2:
                return clntcv2m.hxUMR();
            case 3:
                return clntcv2m.NkDpu6();
            case 4:
                return clntcv2m.y1ncL1YK();
            case 5:
                return clntcv2m.nyNtEV7i();
            case 6:
                return clntcv2m.YdqlSklH5();
            case 7:
                return clntcv2m.mPw7q();
            case 8:
                return clntcv2m.skrR3dy5();
            case 9:
                return clntcv2m.G5CK4();
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public static String tGbU5au(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (ICM9sxe(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (ICM9sxe(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static int u7AVZt5(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static Aksdoe udFZ2CUi(int i, int i2) {
        return new Aksdoe(i, i2, -1);
    }

    public static final void ul9uLJUM(int i, PoseTrack_A9wpCYS a9wpCYS, boolean Ads_z) {
        int i2;
        a9wpCYS.tGbU5au(-2079384986);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 K9OlLG = K1RHrz.K9OlLG(ag92vGOx1, 38.0f, 20.0f);
            long j = Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.wZgCypW;
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.whjgU(K9OlLG, j, tjvwlVar), 2.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(Ads_z ? DepthMeshTextureRenderer.K9OlLG : DepthMeshTextureRenderer.LyrUgTu, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(K1RHrz.wZgCypW(ag92vGOx1, 16.0f), Ads_z ? FLGa5.whjgU : XcKdE5p6S.nxY6Wnl, tjvwlVar), a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ulBCI8tYW(i, i3, Ads_z);
        }
    }

    public static final double v1apS(double d, IT7vTij4 iT7vTij4) {
        double d2 = iT7vTij4.ezDzCv6 - d;
        float f = iT7vTij4.f6rOkeW;
        double d3 = f * f;
        float f2 = iT7vTij4.whjgU;
        double sqrt = Math.sqrt((d2 * d2) + (f2 * f2) + d3);
        if (sqrt < 1.0E-6d) {
            return 1.0E-6d;
        }
        return sqrt;
    }

    public static bGT0H10G vm8bbaTX(List list, long j, long j2, Map map, HZG6iE9 hZG6iE9) {
        bGT0H10G bgt0h10g;
        BR5hKZl9 bR5hKZl9;
        list.getClass();
        map.getClass();
        wrznDVW rGxYDgGQl = rGxYDgGQl(list, j, j2, map);
        if (rGxYDgGQl != null) {
            BR5hKZl9 bR5hKZl92 = rGxYDgGQl.ul9uLJUM;
            Qcmk62 qcmk62 = bR5hKZl92 instanceof Qcmk62 ? (Qcmk62) bR5hKZl92 : null;
            if (qcmk62 != null && (bgt0h10g = qcmk62.ezDzCv6) != null && bgt0h10g.f6rOkeW) {
                if (hZG6iE9 != null && (bR5hKZl9 = (BR5hKZl9) hZG6iE9.invoke(rGxYDgGQl, Long.valueOf(j))) != null) {
                    bR5hKZl92 = bR5hKZl9;
                }
                Qcmk62 qcmk622 = bR5hKZl92 instanceof Qcmk62 ? (Qcmk62) bR5hKZl92 : null;
                if (qcmk622 != null) {
                    bGT0H10G bgt0h10g2 = qcmk622.ezDzCv6;
                    if (bgt0h10g2.f6rOkeW && bgt0h10g2.ul9uLJUM > TimelineKeyframeEngine.ezDzCv6) {
                        return bgt0h10g2;
                    }
                }
            }
        }
        return null;
    }

    public static final float vnhhF08tq(float f, float f2) {
        float f3 = f2 - f;
        return (Math.abs(f3) > Float.MAX_VALUE || Math.abs(f3) < 0.001f) ? TimelineKeyframeEngine.ezDzCv6 : f3;
    }

    public static final PKZt48 w1oFEcp8() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = lwH0w.HFMOOd6dn(12.0f, 4.0f, 12.0f, 1.0f);
        HFMOOd6dn.pCMOplmOO(8.0f, 5.0f);
        HFMOOd6dn.ADIKda(4.0f, 4.0f);
        HFMOOd6dn.pCMOplmOO(12.0f, 6.0f);
        HFMOOd6dn.l844Z(3.31f, TimelineKeyframeEngine.ezDzCv6, 6.0f, 2.69f, 6.0f, 6.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.01f, -0.25f, 1.97f, -0.7f, 2.8f);
        HFMOOd6dn.ADIKda(1.46f, 1.46f);
        HFMOOd6dn.ul9uLJUM(19.54f, 15.03f, 20.0f, 13.57f, 20.0f, 12.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        HFMOOd6dn.ezDzCv6();
        HFMOOd6dn.AAWjF6fH(12.0f, 18.0f);
        HFMOOd6dn.l844Z(-3.31f, TimelineKeyframeEngine.ezDzCv6, -6.0f, -2.69f, -6.0f, -6.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.01f, 0.25f, -1.97f, 0.7f, -2.8f);
        HFMOOd6dn.pCMOplmOO(5.24f, 7.74f);
        HFMOOd6dn.ul9uLJUM(4.46f, 8.97f, 4.0f, 10.43f, 4.0f, 12.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        HFMOOd6dn.LyrUgTu(3.0f);
        HFMOOd6dn.ADIKda(4.0f, -4.0f);
        HFMOOd6dn.ADIKda(-4.0f, -4.0f);
        HFMOOd6dn.LyrUgTu(3.0f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static int wDcZsq(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static float[] wG8XtF(double[] dArr, float[] fArr) {
        double[] efpUr = EffectDef_r20.efpUr(dArr, fArr != null ? new double[]{fArr[2], -fArr[1], -fArr[0]} : null);
        return new float[]{((float) (-efpUr[2])) + TimelineKeyframeEngine.ezDzCv6, ((float) (-efpUr[1])) + TimelineKeyframeEngine.ezDzCv6, ((float) efpUr[0]) + TimelineKeyframeEngine.ezDzCv6};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void wZgCypW(DiUbf diUbf, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        int i3;
        clnTCv2M clntcv2m;
        D9swh9 d9swh9;
        String str;
        int i4;
        long j;
        Ag92vGOx1 ag92vGOx1;
        KJ6awnFR5 kJ6awnFR5;
        JUSbAW jUSbAW;
        clnTCv2M clntcv2m2;
        String str2;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        PoseTrack_B4nhmkOZi b4nhmkOZi4;
        BJ6if9D7 bJ6if9D7;
        String str3;
        JUSbAW jUSbAW2;
        ?? r1;
        PoseTrack_A9wpCYS a9wpCYS3;
        int i5;
        PoseTrack_A9wpCYS a9wpCYS4;
        String ETXmI;
        String str4;
        Ag92vGOx1 ag92vGOx12;
        BJ6if9D7 bJ6if9D72;
        PoseTrack_A9wpCYS a9wpCYS5;
        clnTCv2M clntcv2m3;
        PoseTrack_A9wpCYS a9wpCYS6;
        JUSbAW jUSbAW3;
        long j2;
        long j3;
        Float f;
        Float f2;
        PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
        a9wpCYS7.tGbU5au(214600753);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS7.HFMOOd6dn(diUbf) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS7.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if (a9wpCYS7.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m4 = (clnTCv2M) a9wpCYS7.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float f6rOkeW = ((RIs4oPKOG) a9wpCYS7.QVd7WzeM(RyRPy.pCMOplmOO)).f6rOkeW();
            float UgSSdblux = ((KDFtU) a9wpCYS7.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl((K77fg) a9wpCYS7.QVd7WzeM(RyRPy.ETXmI), a9wpCYS7);
            JUSbAW jUSbAW4 = (JUSbAW) diUbf.AAWjF6fH.getValue();
            boolean f6rOkeW2 = diUbf.f6rOkeW();
            QdQ93 qdQ93 = (QdQ93) diUbf.ETXmI.getValue();
            if (f6rOkeW2) {
                qdQ93 = null;
            }
            dEUeyy HFMOOd6dn = qdQ93 != null ? qdQ93.HFMOOd6dn() : null;
            if (qdQ93 != null) {
                DataModel_V5wTnZ v5wTnZ = qdQ93.l844Z;
                DiUbf diUbf2 = qdQ93.f6rOkeW;
                DataModel_V5wTnZ v5wTnZ2 = diUbf2.pCMOplmOO;
                float f3 = ((xIoW1C) v5wTnZ.getValue()).f6rOkeW / 2.0f;
                float f4 = ((xIoW1C) v5wTnZ.getValue()).whjgU / 2.0f;
                I3SCFW l844Z = qdQ93.l844Z();
                qHB1ilMGT pCMOplmOO = l844Z != null ? qdQ93.pCMOplmOO(l844Z) : null;
                if (l844Z == null || pCMOplmOO == null) {
                    i3 = i2;
                    clntcv2m = clntcv2m4;
                    d9swh9 = new D9swh9(Float.intBitsToFloat((int) (((GXIrryl0) v5wTnZ2.getValue()).f6rOkeW >> 32)) + f3, Float.intBitsToFloat((int) (((GXIrryl0) v5wTnZ2.getValue()).f6rOkeW & 4294967295L)) + f4, null, null);
                } else {
                    MLInfer_zvu5c f6rOkeW3 = qdQ93.f6rOkeW(l844Z, pCMOplmOO);
                    clntcv2m = clntcv2m4;
                    long j4 = f6rOkeW3.ADIKda;
                    VlqFMIt lfEweIeJ = EffectDef_rFNUJbAal.lfEweIeJ(l844Z.f6rOkeW, diUbf2, f6rOkeW3, qdQ93.yzolvGg != null);
                    if (lfEweIeJ != null) {
                        long ezDzCv6 = pCMOplmOO.ezDzCv6(lfEweIeJ.f6rOkeW, lfEweIeJ.whjgU);
                        i3 = i2;
                        float intBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (ezDzCv6 >> 32));
                        j3 = j4;
                        double d = intBitsToFloat;
                        f = Float.valueOf((float) Math.hypot(d, Float.intBitsToFloat((int) (j3 & 4294967295L)) - Float.intBitsToFloat((int) (ezDzCv6 & 4294967295L))));
                        f2 = Float.valueOf((float) Math.toDegrees((float) Math.atan2(-r4, d)));
                    } else {
                        i3 = i2;
                        j3 = j4;
                        f = null;
                        f2 = null;
                    }
                    d9swh9 = new D9swh9(Float.intBitsToFloat((int) (j3 >> 32)) + f3, Float.intBitsToFloat((int) (j3 & 4294967295L)) + f4, f, f2);
                }
            } else {
                i3 = i2;
                clntcv2m = clntcv2m4;
                d9swh9 = null;
            }
            boolean Ads_z = diUbf.ezDzCv6() == QWR0q2V.AAWjF6fH && diUbf.whjgU() != null;
            String nyNtEV7i = ((Boolean) diUbf.l844Z.getValue()) == null ? clntcv2m.nyNtEV7i() : clntcv2m.YdqlSklH5();
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(xxxbs8, kw71SC.whjgU(10.0f));
            JUSbAW jUSbAW5 = JUSbAW.ETXmI;
            if (jUSbAW4 == jUSbAW5) {
                i4 = i3;
                str = nyNtEV7i;
                j = Timeline_an1.HyZdy(0.14f, XcKdE5p6S.wZgCypW, XcKdE5p6S.LjzdkTaiR);
            } else {
                str = nyNtEV7i;
                i4 = i3;
                j = XcKdE5p6S.wZgCypW;
            }
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(kYyJL6z, j, EffectDef_vg0.l844Z);
            boolean ul9uLJUM = ((i4 & 14) == 4) | a9wpCYS7.ul9uLJUM(UgSSdblux) | a9wpCYS7.HFMOOd6dn(nxY6Wnl) | a9wpCYS7.ul9uLJUM(f6rOkeW);
            Object NypfFTf = a9wpCYS7.NypfFTf();
            if (ul9uLJUM || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_x2pHAD(diUbf, f6rOkeW, UgSSdblux, nxY6Wnl);
                a9wpCYS7.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW4 = PoseTrack_xSvDYbMr.f6rOkeW(whjgU, diUbf, (PointerInputEventHandler) NypfFTf);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS7.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS7.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS7, f6rOkeW4);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS7.WfEYtijf();
            if (a9wpCYS7.w1oFEcp8) {
                a9wpCYS7.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS7.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi5, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi6, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS7.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS7, hashCode, b4nhmkOZi7);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi8, hnbcH);
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            BJ6if9D7 bJ6if9D73 = BJ6if9D7.f6rOkeW;
            if (d9swh9 == null) {
                a9wpCYS7.rinpGNjq6(-1427525095);
                a9wpCYS7.VqSO4Lt(false);
                ag92vGOx1 = ag92vGOx13;
                r1 = 0;
                b4nhmkOZi4 = b4nhmkOZi8;
                b4nhmkOZi2 = b4nhmkOZi6;
                b4nhmkOZi = b4nhmkOZi7;
                jUSbAW2 = jUSbAW5;
                kJ6awnFR5 = kJ6awnFR52;
                b4nhmkOZi3 = b4nhmkOZi5;
                jUSbAW = jUSbAW4;
                bJ6if9D7 = bJ6if9D73;
                str3 = str;
                clntcv2m2 = clntcv2m;
                i5 = 1;
                str2 = null;
                a9wpCYS4 = a9wpCYS7;
            } else {
                Float f5 = d9swh9.ul9uLJUM;
                Float f6 = d9swh9.ezDzCv6;
                a9wpCYS7.rinpGNjq6(-1427525094);
                xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(bJ6if9D73.f6rOkeW(ag92vGOx13, djrprtrj), 8.0f, 6.0f);
                uTZMx f6rOkeW5 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS7, 0);
                int hashCode2 = Long.hashCode(a9wpCYS7.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS7.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS7, wZgCypW);
                a9wpCYS7.WfEYtijf();
                if (a9wpCYS7.w1oFEcp8) {
                    a9wpCYS7.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS7.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi5, f6rOkeW5);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi6, yzolvGg2);
                if (a9wpCYS7.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS7.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS7, hashCode2, b4nhmkOZi7);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS7, b4nhmkOZi8, hnbcH2);
                ag92vGOx1 = ag92vGOx13;
                kJ6awnFR5 = kJ6awnFR52;
                jUSbAW = jUSbAW4;
                clntcv2m2 = clntcv2m;
                str2 = null;
                b4nhmkOZi = b4nhmkOZi7;
                b4nhmkOZi2 = b4nhmkOZi6;
                b4nhmkOZi3 = b4nhmkOZi5;
                b4nhmkOZi4 = b4nhmkOZi8;
                bJ6if9D7 = bJ6if9D73;
                str3 = str;
                jUSbAW2 = jUSbAW5;
                r1 = 0;
                PoseTrack_SOH0xex.whjgU(lwH0w.AAWjF6fH("X ", ModelVideoImportPipeline.JYycKj(d9swh9.f6rOkeW), " · Y ", ModelVideoImportPipeline.JYycKj(d9swh9.whjgU)), null, XcKdE5p6S.HyZdy, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS;
                if (f6 == null || f5 == null) {
                    a9wpCYS8.rinpGNjq6(-1990968777);
                    a9wpCYS3 = a9wpCYS8;
                } else {
                    a9wpCYS8.rinpGNjq6(-1971297417);
                    PoseTrack_SOH0xex.whjgU(v9PYFr2V.ADIKda(" px · ", ModelVideoImportPipeline.JYycKj(f6.floatValue()), "°", ModelVideoImportPipeline.JYycKj(f5.floatValue())), null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS3 = a9wpCYS;
                }
                a9wpCYS3.VqSO4Lt(false);
                i5 = 1;
                a9wpCYS3.VqSO4Lt(true);
                a9wpCYS3.VqSO4Lt(false);
                a9wpCYS4 = a9wpCYS3;
            }
            if (f6rOkeW2) {
                ETXmI = clntcv2m2.cuxJalo();
            } else {
                int ordinal = jUSbAW.ordinal();
                if (ordinal == 0) {
                    ETXmI = Ads_z ? v9PYFr2V.ETXmI(clntcv2m2.m90aEw(), " · ", str3) : clntcv2m2.u8iKB1q();
                } else if (ordinal == i5) {
                    ETXmI = Ads_z ? str3 : clntcv2m2.BFu1Wj68();
                } else if (ordinal == 2) {
                    ETXmI = str2;
                } else {
                    if (ordinal != 3) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                    ETXmI = clntcv2m2.VXtlSxY1();
                }
            }
            if (ETXmI != null) {
                a9wpCYS4.rinpGNjq6(-1426523701);
                if (f6rOkeW2) {
                    jUSbAW3 = jUSbAW;
                } else {
                    jUSbAW3 = jUSbAW;
                    if (jUSbAW3 != JUSbAW.ADIKda) {
                        j2 = XcKdE5p6S.LjzdkTaiR;
                        jUSbAW = jUSbAW3;
                        str4 = str3;
                        ag92vGOx12 = ag92vGOx1;
                        bJ6if9D72 = bJ6if9D7;
                        PoseTrack_SOH0xex.whjgU(ETXmI, bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.wZgCypW), j2, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262056);
                        a9wpCYS5 = a9wpCYS;
                    }
                }
                j2 = XcKdE5p6S.udFZ2CUi;
                jUSbAW = jUSbAW3;
                str4 = str3;
                ag92vGOx12 = ag92vGOx1;
                bJ6if9D72 = bJ6if9D7;
                PoseTrack_SOH0xex.whjgU(ETXmI, bJ6if9D7.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.wZgCypW), j2, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262056);
                a9wpCYS5 = a9wpCYS;
            } else {
                str4 = str3;
                ag92vGOx12 = ag92vGOx1;
                bJ6if9D72 = bJ6if9D7;
                a9wpCYS4.rinpGNjq6(-1446854121);
                a9wpCYS5 = a9wpCYS4;
            }
            a9wpCYS5.VqSO4Lt(r1);
            xxxBs8 wZgCypW2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(bJ6if9D72.f6rOkeW(ag92vGOx12, DepthMeshTextureRenderer.qLct9R1Ik), 1.0f), 8.0f, 6.0f);
            wf0ukyY f6rOkeW6 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS5, 48);
            int hashCode3 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS5.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, wZgCypW2);
            a9wpCYS5.WfEYtijf();
            if (a9wpCYS5.w1oFEcp8) {
                a9wpCYS5.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS5.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, f6rOkeW6);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi4, hnbcH3);
            if (f6rOkeW2) {
                a9wpCYS5.rinpGNjq6(-2016546315);
                a9wpCYS5.VqSO4Lt(r1);
                a9wpCYS6 = a9wpCYS5;
            } else if (jUSbAW == jUSbAW2) {
                a9wpCYS5.rinpGNjq6(-2016435056);
                PoseTrack_SOH0xex.whjgU(clntcv2m2.lE1hC3J(), K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 25008, 0, 261096);
                PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS;
                a9wpCYS9.VqSO4Lt(r1);
                a9wpCYS6 = a9wpCYS9;
            } else {
                a9wpCYS5.rinpGNjq6(-2016192915);
                dEUeyy deueyy = HFMOOd6dn;
                duwccwY duwccwy = deueyy != null ? deueyy.f6rOkeW : str2;
                if (duwccwy == 0) {
                    a9wpCYS5.rinpGNjq6(-2016169542);
                    a9wpCYS5.VqSO4Lt(r1);
                    clntcv2m3 = clntcv2m2;
                } else {
                    a9wpCYS5.rinpGNjq6(-2016169541);
                    clntcv2m3 = clntcv2m2;
                    UgSSdblux(clntcv2m2.QQAw8(), rj2oTU(clntcv2m3, duwccwy), a9wpCYS5, r1);
                    a9wpCYS5.VqSO4Lt(r1);
                }
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, new LayoutWeightElement(1.0f, true));
                if (Ads_z) {
                    a9wpCYS5.rinpGNjq6(-2004695822);
                    UgSSdblux(clntcv2m3.m90aEw(), str4, a9wpCYS5, r1);
                    a9wpCYS5.VqSO4Lt(r1);
                } else {
                    a9wpCYS5.rinpGNjq6(-2015948294);
                    duwccwY duwccwy2 = deueyy != null ? deueyy.whjgU : str2;
                    if (duwccwy2 == 0) {
                        a9wpCYS5.rinpGNjq6(-2015948295);
                    } else {
                        a9wpCYS5.rinpGNjq6(-2015948294);
                        UgSSdblux(clntcv2m3.rJYng6Cri(), rj2oTU(clntcv2m3, duwccwy2), a9wpCYS5, r1);
                    }
                    a9wpCYS5.VqSO4Lt(r1);
                    a9wpCYS5.VqSO4Lt(r1);
                }
                a9wpCYS5.VqSO4Lt(r1);
                a9wpCYS6 = a9wpCYS5;
            }
            a9wpCYS6.VqSO4Lt(true);
            a9wpCYS6.VqSO4Lt(true);
            a9wpCYS2 = a9wpCYS6;
        } else {
            a9wpCYS7.VIhQS3();
            a9wpCYS2 = a9wpCYS7;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(diUbf, xxxbs8, i, 26);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(I3SCFW i3scfw, DiUbf diUbf, EZ7ef eZ7ef, boolean Ads_z, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        EZ7ef eZ7ef2;
        int i3;
        boolean z2;
        int i4;
        EZ7ef eZ7ef3;
        boolean z3;
        d1j8kzvbl v1apS;
        float f;
        Ag92vGOx1 ag92vGOx1;
        boolean Ads_z4;
        diUbf.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1145245220);
        int i5 = (a9wpCYS.ADIKda(i3scfw) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(diUbf) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            eZ7ef2 = eZ7ef;
        } else {
            eZ7ef2 = eZ7ef;
            i3 = i5 | (a9wpCYS.ADIKda(eZ7ef2) ? 256 : Token.CATCH);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z2 = Ads_z;
            i3 |= a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024;
            i4 = i3 | (!a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
            if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) == 9362)) {
                a9wpCYS.VIhQS3();
                eZ7ef3 = eZ7ef2;
                z3 = z2;
            } else {
                EZ7ef eZ7ef4 = i6 != 0 ? null : eZ7ef2;
                boolean z5 = i7 != 0 ? true : z2;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), 30.0f);
                wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new YetTl(QWR0q2V.ADIKda, clntcv2m.btfjPLm(), EffectDef_wMIEmhTEE.vMWSEP5G()), new YetTl(QWR0q2V.AAWjF6fH, clntcv2m.jiev3(), Timeline_lw0.lfEweIeJ()));
                QWR0q2V ezDzCv6 = diUbf.ezDzCv6();
                boolean z6 = !diUbf.f6rOkeW();
                boolean z7 = (i4 & Token.DOT) == 32;
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (z7 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new SCODRa(11, diUbf);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                LyrUgTu(w1oFEcp8, ezDzCv6, (dLG4I) NypfFTf, null, z6, false, a9wpCYS, 0, 40);
                PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, new LayoutWeightElement(1.0f, true));
                if (z5) {
                    a9wpCYS2.rinpGNjq6(479314979);
                    f = 1.0f;
                    ETXmI(diUbf, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i4 >> 3) & 14, 6);
                    a9wpCYS2 = a9wpCYS;
                    ag92vGOx1 = ag92vGOx12;
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 5.0f));
                    Ads_z4 = false;
                } else {
                    f = 1.0f;
                    ag92vGOx1 = ag92vGOx12;
                    Ads_z4 = false;
                    a9wpCYS2.rinpGNjq6(467467802);
                }
                a9wpCYS2.VqSO4Lt(Ads_z4);
                int Ads_i8 = i4 >> 3;
                int UI_i9 = (i4 & 1022) | (Ads_i8 & 7168);
                EZ7ef eZ7ef5 = eZ7ef4;
                l844Z(i3scfw, diUbf, eZ7ef5, dlg4i, a9wpCYS2, UI_i9);
                a9wpCYS2.VqSO4Lt(true);
                wZgCypW(diUbf, K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, f), Timeline_UIHeku9.l844Z(a9wpCYS2) + 140.0f), a9wpCYS2, Ads_i8 & 14);
                QVd7WzeM(i3scfw, diUbf, eZ7ef5, dlg4i, a9wpCYS2, UI_i9);
                eZ7ef3 = eZ7ef5;
                z3 = z5;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new Yda4ZmDj(i3scfw, diUbf, eZ7ef3, z3, dlg4i, i, i2);
                return;
            }
            return;
        }
        z2 = Ads_z;
        i4 = i3 | (!a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 9363) == 9362)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" Net_is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:92)
        	at jadx.core.dex.visitors.regions.TernaryMod.replaceWithTernary(TernaryMod.java:340)
        	at jadx.core.dex.visitors.regions.TernaryMod.processOneBranchTernary(TernaryMod.java:272)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:77)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:57)
        */
    public static boolean y5Wb1RRUB(java.lang.CharSequence UI_r6, java.lang.String r7) {
        /*
            int r0 = r7.length()
            if (r7 != UI_r6) goto L7
            goto L30
        L7:
            int r1 = UI_r6.length()
            r2 = 0
            if (r0 != r1) goto L32
            r1 = r2
        Lf:
            if (r1 >= r0) goto L30
            char r3 = r7.charAt(r1)
            char r4 = UI_r6.charAt(r1)
            if (r3 != r4) goto L1c
            goto L2d
        L1c:
            r3 = r3 | 32
            int r3 = r3 + (-97)
            char r3 = (char) r3
            r5 = 26
            if (r3 >= r5) goto L32
            r4 = r4 | 32
            int r4 = r4 + (-97)
            char r4 = (char) r4
            if (r3 == r4) goto L2d
            goto L32
        L2d:
            int r1 = r1 + 1
            goto Lf
        L30:
            UI_r6 = 1
            return UI_r6
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_p54LN8d.y5Wb1RRUB(java.lang.CharSequence, java.lang.String):boolean");
    }

    public static final void yzolvGg(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(691302211);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 262058);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LEpHQLqxd(str, i, 4);
        }
    }

    public abstract void M2b6zB(rw1 rw1Var, rw1 rw1Var2);

    public abstract boolean bZnQgG(Billing_xy1 xy1Var, w41 w41Var, w41 w41Var2);

    public abstract void krCyMP(rw1 rw1Var, Thread thread);

    public abstract boolean tbvUv(Billing_xy1 xy1Var, Object obj, Object obj2);

    public abstract boolean vMWSEP5G(Billing_xy1 xy1Var, rw1 rw1Var, rw1 rw1Var2);
}
