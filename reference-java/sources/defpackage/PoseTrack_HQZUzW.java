package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.graphics.MediaCodec_X5PRUel;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_HQZUzW implements SyYIMECNS {
    public static final /* synthetic */ int ADIKda = 0;

    public static boolean AAWjF6fH(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = DataModel_GWQUwc.AAWjF6fH;
            }
        } else {
            if (!(collection instanceof yOnTW0Ixf)) {
                return false;
            }
            obj = ((yOnTW0Ixf) collection).LyrUgTu;
        }
        return comparator.equals(obj);
    }

    public static final ztup5343z ETXmI(JFQRMx jFQRMx, ZsGXTw2sM zsGXTw2sM, ztup5343z ztup5343zVar) {
        int i = zsGXTw2sM.QVd7WzeM;
        int i2 = zsGXTw2sM.AAWjF6fH;
        boolean Ads_z = jFQRMx.AAWjF6fH;
        int i3 = Ads_z ? i2 : i;
        QM13DLl5f qM13DLl5f = (QM13DLl5f) zsGXTw2sM.yzolvGg;
        int i4 = zsGXTw2sM.ETXmI;
        GLRender_o3c3D o3c3d = new GLRender_o3c3D(zsGXTw2sM, i3, 2);
        JLpte67F jLpte67F = JLpte67F.QVd7WzeM;
        DAfRLw qLct9R1Ik = EffectDef_t4.qLct9R1Ik(jLpte67F, o3c3d);
        DAfRLw qLct9R1Ik2 = EffectDef_t4.qLct9R1Ik(jLpte67F, new RfM1ySsz(zsGXTw2sM, i3, Ads_z ? i : i2, jFQRMx, qLct9R1Ik));
        if (1 != ztup5343zVar.ezDzCv6) {
            return (ztup5343z) qLct9R1Ik2.getValue();
        }
        if (i3 == i4) {
            return ztup5343zVar;
        }
        if (((Number) qLct9R1Ik.getValue()).intValue() != qM13DLl5f.whjgU.ul9uLJUM(i4)) {
            return (ztup5343z) qLct9R1Ik2.getValue();
        }
        int i5 = ztup5343zVar.whjgU;
        long AAWjF6fH = qM13DLl5f.AAWjF6fH(i5);
        if (i4 != -1) {
            if (i3 != i4) {
                khNjx khnjx = khNjx.ADIKda;
                if (!(((i2 < i ? khNjx.AAWjF6fH : i2 > i ? khnjx : khNjx.QVd7WzeM) == khnjx) ^ Ads_z)) {
                }
            }
            return zsGXTw2sM.whjgU(i3);
        }
        int i6 = daAp3zg.ezDzCv6;
        return (i5 == ((int) (AAWjF6fH >> 32)) || i5 == ((int) (4294967295L & AAWjF6fH))) ? (ztup5343z) qLct9R1Ik2.getValue() : zsGXTw2sM.whjgU(i3);
    }

    public static final GXIrryl0 HFMOOd6dn(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, long j, long j2) {
        yuVIJjIt yuvijjit = (yuVIJjIt) bcoboemnl.getValue();
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = 1.0f - Float.intBitsToFloat((int) (j & 4294967295L));
        GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), yuvijjit.f6rOkeW);
        if (vm8bbaTX == null) {
            return null;
        }
        long ADIKda2 = GXIrryl0.ADIKda(vm8bbaTX.f6rOkeW, UgSSdblux(j2, bcoboemnl2, bcoboemnl3));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f;
        return new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(ADIKda2, (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32)), ((GXIrryl0) bcoboemnl4.getValue()).f6rOkeW));
    }

    public static boolean IexGxNR(int i, xi0 xi0Var, boolean Ads_z) {
        if (xi0Var.wG8XtF() < 7) {
            if (Ads_z) {
                return false;
            }
            int wG8XtF = xi0Var.wG8XtF();
            StringBuilder sb = new StringBuilder(String.valueOf(wG8XtF).length() + 18);
            sb.append("too short header: ");
            sb.append(wG8XtF);
            throw y.f6rOkeW(null, sb.toString());
        }
        if (xi0Var.BeCsUfuE() != i) {
            if (Ads_z) {
                return false;
            }
            throw y.f6rOkeW(null, "expected header type ".concat(String.valueOf(Integer.toHexString(i))));
        }
        if (xi0Var.BeCsUfuE() == 118 && xi0Var.BeCsUfuE() == 111 && xi0Var.BeCsUfuE() == 114 && xi0Var.BeCsUfuE() == 98 && xi0Var.BeCsUfuE() == 105 && xi0Var.BeCsUfuE() == 115) {
            return true;
        }
        if (Ads_z) {
            return false;
        }
        throw y.f6rOkeW(null, "expected characters 'vorbis'");
    }

    public static final long JDp16(long j, float f) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static U9CwLCnci K9OlLG(long j, long j2, long j3, long j4, long j5, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j6 = FLGa5.ETXmI;
        long ul9uLJUM = frhJOs.ul9uLJUM(EffectDef_merbN6e.YjE2wtb2, a9wpCYS);
        long ul9uLJUM2 = (i & 64) != 0 ? frhJOs.ul9uLJUM(EffectDef_merbN6e.Nz1TwXGk, a9wpCYS) : j5;
        long ul9uLJUM3 = frhJOs.ul9uLJUM(EffectDef_merbN6e.BeCsUfuE, a9wpCYS);
        long ezDzCv6 = FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.LyrUgTu, a9wpCYS), EffectDef_merbN6e.wZgCypW);
        jKCVpB2J jkcvpb2j = frhJOs.f6rOkeW;
        long LjzdkTaiR = Timeline_an1.LjzdkTaiR(ezDzCv6, ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG);
        long ul9uLJUM4 = frhJOs.ul9uLJUM(EffectDef_merbN6e.qLct9R1Ik, a9wpCYS);
        float f = EffectDef_merbN6e.rj2oTU;
        return new U9CwLCnci(ThemeColorManager.ensureButtonContrastComposeColor(j2, j), j2, j6, ul9uLJUM, j3, j4, ul9uLJUM2, ul9uLJUM3, LjzdkTaiR, Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(ul9uLJUM4, f), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG), j6, Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.K9OlLG, a9wpCYS), EffectDef_merbN6e.VqSO4Lt), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG), Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.rGxYDgGQl, a9wpCYS), EffectDef_merbN6e.O6GpiiET), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG), Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.kYyJL6z, a9wpCYS), f), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG), Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.u7AVZt5, a9wpCYS), f), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG), Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(frhJOs.ul9uLJUM(EffectDef_merbN6e.v1apS, a9wpCYS), EffectDef_merbN6e.LjzdkTaiR), ((AuZolZg1) a9wpCYS.QVd7WzeM(jkcvpb2j)).K9OlLG));
    }

    public static final int LjzdkTaiR(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 2 ? 1000 : 100;
        }
        return 10;
    }

    public static final ztup5343z LyrUgTu(ztup5343z ztup5343zVar, ZsGXTw2sM zsGXTw2sM, int i) {
        return new ztup5343z(((QM13DLl5f) zsGXTw2sM.yzolvGg).f6rOkeW(i), i, ztup5343zVar.ezDzCv6);
    }

    public static UI_kt Nz1TwXGk(xi0 xi0Var, boolean Ads_z, boolean z2) {
        if (Ads_z) {
            IexGxNR(3, xi0Var, false);
        }
        xi0Var.QVd7WzeM((int) xi0Var.f6rOkeW(), StandardCharsets.UTF_8);
        long f6rOkeW = xi0Var.f6rOkeW();
        String[] strArr = new String[(int) f6rOkeW];
        for (int i = 0; i < f6rOkeW; i++) {
            strArr[i] = xi0Var.QVd7WzeM((int) xi0Var.f6rOkeW(), StandardCharsets.UTF_8);
        }
        if (z2 && (xi0Var.BeCsUfuE() & 1) == 0) {
            throw y.f6rOkeW(null, "framing bit expected to be set");
        }
        return new UI_kt(15, strArr);
    }

    public static final String O6GpiiET(Set set) {
        int length;
        int i;
        while (true) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < 8; i2++) {
                sb.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(JBbjfPGY0.ADIKda.l844Z(36)));
            }
            String sb2 = sb.toString();
            if (!set.contains(sb2) && 1 <= (length = sb2.length()) && length < 17) {
                while (i < sb2.length()) {
                    char charAt = sb2.charAt(i);
                    i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
                }
                return sb2;
            }
        }
    }

    public static final hgDwR QVd7WzeM(JFQRMx jFQRMx, kSsNXz1 kssnxz1) {
        khNjx whjgU = jFQRMx.whjgU();
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) jFQRMx.ETXmI;
        boolean Ads_z = whjgU == khNjx.ADIKda;
        return new hgDwR(yzolvGg(zsGXTw2sM, Ads_z, true, kssnxz1), yzolvGg(zsGXTw2sM, Ads_z, false, kssnxz1), Ads_z);
    }

    public static final float UgSSdblux(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        return ((Number) bcoboemnl2.getValue()).floatValue() * Math.min(Float.intBitsToFloat((int) (j >> 32)) / ((xIoW1C) bcoboemnl.getValue()).f6rOkeW, Float.intBitsToFloat((int) (j & 4294967295L)) / ((xIoW1C) bcoboemnl.getValue()).whjgU);
    }

    public static final void VqSO4Lt(ejyIx ejyix, TKw6KU tKw6KU) {
        List list = tKw6KU.qLct9R1Ik;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            kZBYl1 kzbyl1 = (kZBYl1) list.get(i);
            if (kzbyl1 instanceof gzxc75wb4) {
                PaTpGJ4w paTpGJ4w = new PaTpGJ4w();
                gzxc75wb4 gzxc75wb4Var = (gzxc75wb4) kzbyl1;
                paTpGJ4w.ul9uLJUM = gzxc75wb4Var.AAWjF6fH;
                paTpGJ4w.LyrUgTu = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.rj2oTU.LyrUgTu(gzxc75wb4Var.QVd7WzeM);
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.whjgU = gzxc75wb4Var.ETXmI;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.ezDzCv6 = gzxc75wb4Var.yzolvGg;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.HFMOOd6dn = gzxc75wb4Var.LyrUgTu;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.l844Z = gzxc75wb4Var.wZgCypW;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.UgSSdblux = gzxc75wb4Var.K9OlLG;
                paTpGJ4w.wZgCypW = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.pCMOplmOO = gzxc75wb4Var.VqSO4Lt;
                paTpGJ4w.wZgCypW = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.ADIKda = gzxc75wb4Var.qLct9R1Ik;
                paTpGJ4w.wZgCypW = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.AAWjF6fH = gzxc75wb4Var.rj2oTU;
                paTpGJ4w.wZgCypW = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.QVd7WzeM = gzxc75wb4Var.rGxYDgGQl;
                paTpGJ4w.K9OlLG = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.ETXmI = gzxc75wb4Var.O6GpiiET;
                paTpGJ4w.K9OlLG = true;
                paTpGJ4w.ezDzCv6();
                paTpGJ4w.yzolvGg = gzxc75wb4Var.v1apS;
                paTpGJ4w.K9OlLG = true;
                paTpGJ4w.ezDzCv6();
                ejyix.l844Z(i, paTpGJ4w);
            } else if (kzbyl1 instanceof TKw6KU) {
                ejyIx ejyix2 = new ejyIx();
                TKw6KU tKw6KU2 = (TKw6KU) kzbyl1;
                ejyix2.QVd7WzeM = tKw6KU2.ADIKda;
                ejyix2.ezDzCv6();
                ejyix2.ETXmI = tKw6KU2.AAWjF6fH;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.wZgCypW = tKw6KU2.yzolvGg;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.K9OlLG = tKw6KU2.LyrUgTu;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.VqSO4Lt = tKw6KU2.wZgCypW;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.qLct9R1Ik = tKw6KU2.K9OlLG;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.yzolvGg = tKw6KU2.QVd7WzeM;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.LyrUgTu = tKw6KU2.ETXmI;
                ejyix2.rj2oTU = true;
                ejyix2.ezDzCv6();
                ejyix2.UgSSdblux = tKw6KU2.VqSO4Lt;
                ejyix2.HFMOOd6dn = true;
                ejyix2.ezDzCv6();
                VqSO4Lt(ejyix2, tKw6KU2);
                ejyix.l844Z(i, ejyix2);
            }
        }
    }

    public static final xxxBs8 YjE2wtb2(xxxBs8 xxxbs8, float f, float f2) {
        return (f == 1.0f && f2 == 1.0f) ? xxxbs8 : MediaCodec_X5PRUel.ezDzCv6(xxxbs8, f, f2, TimelineKeyframeEngine.ezDzCv6, null, 524284);
    }

    public static final String efpUr(float f) {
        int JYycKj = ModelVideoImportPipeline.JYycKj(f * 100.0f);
        int abs = Math.abs(JYycKj);
        String str = JYycKj < 0 ? "-" : "";
        int i = abs / 100;
        int i2 = abs % 100;
        if (i2 == 0) {
            return str + i;
        }
        if (i2 % 10 == 0) {
            return str + i + "." + (i2 / 10);
        }
        return str + i + "." + FrFCZD.RJNeFuOXC(2, String.valueOf(i2));
    }

    public static final void ezDzCv6(final KOgPpo kOgPpo, final yuVIJjIt yuvijjit, final xIoW1C xiow1c, final float f, final long j, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        float f2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        Object wkc6usl;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        kOgPpo.getClass();
        Object obj6 = kOgPpo.whjgU;
        Object obj7 = kOgPpo.f6rOkeW;
        yuvijjit.getClass();
        a9wpCYS.tGbU5au(-149194389);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(kOgPpo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(yuvijjit) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            f2 = f;
            i2 |= a9wpCYS.ul9uLJUM(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(kOgPpo, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(yuvijjit, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(xiow1c, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f2), a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(new GXIrryl0(j), a9wpCYS);
            float UgSSdblux = ((KDFtU) a9wpCYS.QVd7WzeM(RyRPy.rj2oTU)).UgSSdblux();
            String hI510bb = ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).hI510bb("Wave Warp anchor handle");
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj7) | a9wpCYS.HFMOOd6dn(obj6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj8 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj8) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            if (ul9uLJUM(nxY6Wnl3, kOgPpo) == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i3 = 0;
                    final float f3 = f2;
                    hZG6iE9 = new HZG6iE9() { // from class: ewxcUkLl
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj9, Object obj10) {
                            int i4 = i3;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i5 = i;
                            switch (i4) {
                                case 0:
                                    ((Integer) obj10).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5 | 1);
                                    PoseTrack_HQZUzW.ezDzCv6(kOgPpo, yuvijjit, xiow1c, f3, j, xxxbs8, (PoseTrack_A9wpCYS) obj9, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj10).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5 | 1);
                                    PoseTrack_HQZUzW.ezDzCv6(kOgPpo, yuvijjit, xiow1c, f3, j, xxxbs8, (PoseTrack_A9wpCYS) obj9, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            xxxBs8 l844Z = xxxbs8.l844Z(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(hI510bb);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj8) {
                NypfFTf2 = new dJXlO9avQ(hI510bb, 17);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(l844Z, false, (dLG4I) NypfFTf2);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ul9uLJUM(UgSSdblux);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == obj8) {
                wkc6usl = new PoseTrack_wKC6Usl(UgSSdblux, nxY6Wnl, nxY6Wnl3, nxY6Wnl2, nxY6Wnl4, nxY6Wnl5, bcoboemnl, 2);
                obj = nxY6Wnl3;
                obj2 = nxY6Wnl2;
                obj3 = nxY6Wnl4;
                obj4 = nxY6Wnl5;
                obj5 = bcoboemnl;
                a9wpCYS.IlzY9q(wkc6usl);
            } else {
                obj5 = bcoboemnl;
                obj2 = nxY6Wnl2;
                obj = nxY6Wnl3;
                obj3 = nxY6Wnl4;
                wkc6usl = NypfFTf3;
                obj4 = nxY6Wnl5;
            }
            xxxBs8 whjgU = PoseTrack_xSvDYbMr.whjgU(f6rOkeW, obj7, obj6, (PointerInputEventHandler) wkc6usl);
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.ADIKda(kOgPpo) | a9wpCYS.HFMOOd6dn(obj2) | a9wpCYS.HFMOOd6dn(obj3) | a9wpCYS.HFMOOd6dn(obj4) | a9wpCYS.HFMOOd6dn(obj5);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf4 == obj8) {
                Object in05yeQw = new Graphics_In05yeQw(kOgPpo, obj, obj2, obj3, obj4, obj5, 14);
                a9wpCYS.IlzY9q(in05yeQw);
                NypfFTf4 = in05yeQw;
            }
            EffectDef_wUzRf.f6rOkeW(whjgU, (dLG4I) NypfFTf4, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final int i4 = 1;
            hZG6iE9 = new HZG6iE9() { // from class: ewxcUkLl
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj9, Object obj10) {
                    int i42 = i4;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i5 = i;
                    switch (i42) {
                        case 0:
                            ((Integer) obj10).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5 | 1);
                            PoseTrack_HQZUzW.ezDzCv6(kOgPpo, yuvijjit, xiow1c, f, j, xxxbs8, (PoseTrack_A9wpCYS) obj9, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj10).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5 | 1);
                            PoseTrack_HQZUzW.ezDzCv6(kOgPpo, yuvijjit, xiow1c, f, j, xxxbs8, (PoseTrack_A9wpCYS) obj9, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static int j8bBm6Bc(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = str.charAt(i);
            if (charAt < 2048) {
                i2 += (127 - charAt) >>> 31;
                i++;
            } else {
                try {
                    int i3 = ws1.f6rOkeW;
                    int length2 = str.length();
                    int i4 = 0;
                    while (i < length2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 < 2048) {
                            i4 += (127 - charAt2) >>> 31;
                        } else {
                            i4 += 2;
                            if (charAt2 >= 55296 && charAt2 <= 57343) {
                                if (Character.codePointAt(str, i) < 65536) {
                                    throw new us1("Unpaired surrogate at index " + i + " Ads_of " + length2);
                                }
                                i++;
                            }
                        }
                        i++;
                    }
                    i2 += i4;
                } catch (us1 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i2 >= length) {
            return i2;
        }
        Analytics_BvM6dqV.l844Z(i2 + 4294967296L);
        return 0;
    }

    public static final VflyhM kYyJL6z(PoseTrack_A9wpCYS a9wpCYS) {
        Cx6aSDZpW cx6aSDZpW = (Cx6aSDZpW) a9wpCYS.QVd7WzeM(RyRPy.QVd7WzeM);
        RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        bf7HG bf7hg = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(cx6aSDZpW) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.l844Z(bf7hg.ordinal()) | a9wpCYS.l844Z(8);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new VflyhM(cx6aSDZpW, rIs4oPKOG, bf7hg);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (VflyhM) NypfFTf;
    }

    public static final OEaAD l844Z(GH189hEdB gH189hEdB, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, List list) {
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        Iterator it = list.iterator();
        boolean Ads_z = false;
        while (it.hasNext()) {
            GXIrryl0 HFMOOd6dn = HFMOOd6dn(bcoboemnl, bcoboemnl2, bcoboemnl3, bcoboemnl4, ((GXIrryl0) it.next()).f6rOkeW, gH189hEdB.l844Z());
            if (HFMOOd6dn != null) {
                long j = HFMOOd6dn.f6rOkeW;
                if (Ads_z) {
                    f6rOkeW.ADIKda(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                } else {
                    f6rOkeW.AAWjF6fH(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                    Ads_z = true;
                }
            }
        }
        if (Ads_z) {
            return f6rOkeW;
        }
        return null;
    }

    public static int lfEweIeJ(int i) {
        int i2 = 0;
        while (i > 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    public static final HashSet nccOKIk2y(List list) {
        list.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eCD0vO1o ecd0vo1o = ((wrznDVW) it.next()).VqSO4Lt;
            List list2 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
            if (list2 == null) {
                list2 = iSrlW8ZYG.ADIKda;
            }
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((fGWhN) it2.next()).f6rOkeW);
            }
            kD6XDyk.rinpGNjq6(arrayList, hashSet);
        }
        return hashSet;
    }

    public static final long pCMOplmOO(float f, long j, long j2) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j >> 32)), f, Math.max(f, Float.intBitsToFloat((int) (j2 >> 32)) - f));
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j & 4294967295L)), f, Math.max(f, Float.intBitsToFloat((int) (j2 & 4294967295L)) - f));
        return (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(j8bBm6Bc2) & 4294967295L);
    }

    public static IP4dvpDs qLct9R1Ik(byte[] bArr) {
        Object qTFpCLH;
        To5tjQ to5tjQ;
        try {
            to5tjQ = new To5tjQ(bArr, 5, (byte) 0);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (to5tjQ.ul9uLJUM() == 1263817291 && to5tjQ.ul9uLJUM() == 1) {
            int ul9uLJUM = to5tjQ.ul9uLJUM();
            int ul9uLJUM2 = to5tjQ.ul9uLJUM();
            int ul9uLJUM3 = to5tjQ.ul9uLJUM();
            if (ul9uLJUM3 >= 0 && ul9uLJUM3 <= 100000) {
                long[] jArr = new long[ul9uLJUM3];
                for (int i = 0; i < ul9uLJUM3; i++) {
                    jArr[i] = (to5tjQ.ul9uLJUM() & 4294967295L) | (to5tjQ.ul9uLJUM() << 32);
                }
                int ul9uLJUM4 = to5tjQ.ul9uLJUM();
                if (ul9uLJUM4 >= 0 && ul9uLJUM4 <= 1000000) {
                    ArrayList arrayList = new ArrayList(ul9uLJUM4);
                    for (int i2 = 0; i2 < ul9uLJUM4; i2++) {
                        int ul9uLJUM5 = to5tjQ.ul9uLJUM();
                        int ul9uLJUM6 = to5tjQ.ul9uLJUM();
                        int ul9uLJUM7 = to5tjQ.ul9uLJUM();
                        float[] fArr = new float[ul9uLJUM7];
                        float[] fArr2 = new float[ul9uLJUM7];
                        for (int i3 = 0; i3 < ul9uLJUM7; i3++) {
                            fArr[i3] = Float.intBitsToFloat(to5tjQ.ul9uLJUM());
                            fArr2[i3] = Float.intBitsToFloat(to5tjQ.ul9uLJUM());
                        }
                        iCSxP icsxp = new iCSxP(ul9uLJUM5, ul9uLJUM6);
                        for (int i4 = 0; i4 < ul9uLJUM7; i4++) {
                            icsxp.f6rOkeW(fArr[i4], fArr2[i4]);
                        }
                        arrayList.add(icsxp);
                    }
                    qTFpCLH = new IP4dvpDs(ul9uLJUM, ul9uLJUM2, jArr, arrayList);
                    return (IP4dvpDs) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                }
            }
        }
        return null;
    }

    public static int rDKpR1(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            default:
                return 0;
        }
    }

    public static String rGxYDgGQl(long j, long j2, String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("v1|t2|");
        sb.append(str);
        sb.append("|");
        sb.append(j);
        int length = v9PYFr2V.wZgCypW(sb, "|", j2, "|960").length();
        long j3 = -3750763034362895579L;
        for (int i = 0; i < length; i++) {
            j3 = (j3 ^ r2.charAt(i)) * 1099511628211L;
        }
        EffectDef_ahYTF0COw.u7AVZt5(16);
        return "trk_".concat(EffectDef_sZJ9jWcP.kYyJL6z(16, j3));
    }

    public static final String rj2oTU(int i, int i2) {
        if (i2 <= 0) {
            return String.valueOf(i);
        }
        int LjzdkTaiR = LjzdkTaiR(i2);
        int abs = Math.abs(i);
        return (i < 0 ? "-" : "") + (abs / LjzdkTaiR) + "." + FrFCZD.RJNeFuOXC(i2, String.valueOf(abs % LjzdkTaiR));
    }

    public static final e9Gfm u7AVZt5(PKZt48 pKZt48, PoseTrack_A9wpCYS a9wpCYS) {
        RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        float f = pKZt48.AAWjF6fH;
        boolean UgSSdblux = a9wpCYS.UgSSdblux((Float.floatToRawIntBits(rIs4oPKOG.f6rOkeW()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (UgSSdblux || NypfFTf == FIgRr.f6rOkeW) {
            ejyIx ejyix = new ejyIx();
            VqSO4Lt(ejyix, pKZt48.UgSSdblux);
            float f2 = pKZt48.whjgU;
            float f3 = pKZt48.ezDzCv6;
            long floatToRawIntBits = (Float.floatToRawIntBits(rIs4oPKOG.JYycKj(f2)) << 32) | (Float.floatToRawIntBits(rIs4oPKOG.JYycKj(f3)) & 4294967295L);
            float f4 = pKZt48.ul9uLJUM;
            float f5 = pKZt48.l844Z;
            if (Float.isNaN(f4)) {
                f4 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            }
            if (Float.isNaN(f5)) {
                f5 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            }
            long floatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
            e9Gfm e9gfm = new e9Gfm(ejyix);
            String str = pKZt48.f6rOkeW;
            long j = pKZt48.HFMOOd6dn;
            Graphics_AWCbWhO aWCbWhO = j != 16 ? new Graphics_AWCbWhO(j, pKZt48.pCMOplmOO) : null;
            boolean Ads_z = pKZt48.ADIKda;
            e9gfm.l844Z.setValue(new gGXc3OEx(floatToRawIntBits));
            e9gfm.UgSSdblux.setValue(Boolean.valueOf(Ads_z));
            Graphics_pwKfuf pwkfuf = e9gfm.HFMOOd6dn;
            pwkfuf.HFMOOd6dn.setValue(aWCbWhO);
            pwkfuf.ADIKda.setValue(new gGXc3OEx(floatToRawIntBits2));
            pwkfuf.ezDzCv6 = str;
            a9wpCYS.IlzY9q(e9gfm);
            NypfFTf = e9gfm;
        }
        return (e9Gfm) NypfFTf;
    }

    public static final y7TgmE ul9uLJUM(bcOBOeMNL bcoboemnl, KOgPpo kOgPpo) {
        char c;
        long j;
        long floatToRawIntBits;
        int floatToRawIntBits2;
        long j2;
        Float LyrUgTu = kOgPpo.LyrUgTu("taper");
        if (LyrUgTu == null) {
            return null;
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(LyrUgTu.floatValue());
        Float LyrUgTu2 = kOgPpo.LyrUgTu("anchorX");
        if (LyrUgTu2 == null) {
            return null;
        }
        float floatValue = LyrUgTu2.floatValue();
        Float LyrUgTu3 = kOgPpo.LyrUgTu("anchorY");
        if (LyrUgTu3 == null) {
            return null;
        }
        float floatValue2 = LyrUgTu3.floatValue();
        Float LyrUgTu4 = kOgPpo.LyrUgTu("taperLength");
        if (LyrUgTu4 == null) {
            return null;
        }
        float floatValue3 = LyrUgTu4.floatValue();
        Float LyrUgTu5 = kOgPpo.LyrUgTu("direction");
        float floatValue4 = LyrUgTu5 != null ? LyrUgTu5.floatValue() : 90.0f;
        float f = ((xIoW1C) bcoboemnl.getValue()).f6rOkeW;
        int i = ((xIoW1C) bcoboemnl.getValue()).whjgU;
        if (i < 1) {
            i = 1;
        }
        float f2 = f / i;
        if (JYycKj == 0 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        char c2 = ' ';
        long floatToRawIntBits3 = (Float.floatToRawIntBits(floatValue) << 32) | (Float.floatToRawIntBits(floatValue2) & 4294967295L);
        long floatToRawIntBits4 = (Float.floatToRawIntBits(floatValue2) & 4294967295L) | (Float.floatToRawIntBits(floatValue * f2) << 32);
        float max = Math.max(floatValue3, 1.0E-4f);
        if (JYycKj != 4) {
            if (JYycKj == 1) {
                c = 1;
                j = floatToRawIntBits3;
                floatToRawIntBits = Float.floatToRawIntBits(1.0f);
                floatToRawIntBits2 = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
            } else {
                if (JYycKj != 2) {
                    c = 1;
                    j = floatToRawIntBits3;
                    float cos = (float) Math.cos((floatValue4 * 3.1415927f) / 180.0f);
                    j2 = (Float.floatToRawIntBits((float) Math.sin(r0)) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32);
                    long floatToRawIntBits5 = (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (j2 & 4294967295L))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32))) & 4294967295L);
                    float f3 = f2 + 4.0f;
                    long j3 = j2;
                    List wDcZsq = wDcZsq(floatToRawIntBits4, j3, floatToRawIntBits5, f3, f2, TimelineKeyframeEngine.ezDzCv6);
                    List wDcZsq2 = wDcZsq(floatToRawIntBits4, j3, floatToRawIntBits5, f3, f2, -max);
                    List wDcZsq3 = wDcZsq(floatToRawIntBits4, j3, floatToRawIntBits5, f3, f2, max);
                    List[] listArr = new List[2];
                    listArr[0] = wDcZsq2;
                    listArr[c] = wDcZsq3;
                    return new y7TgmE(j, wDcZsq, oq9Xze3p.w1oFEcp8(listArr));
                }
                c = 1;
                j = floatToRawIntBits3;
                floatToRawIntBits = Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6);
                floatToRawIntBits2 = Float.floatToRawIntBits(1.0f);
            }
            j2 = (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L);
            long floatToRawIntBits52 = (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (j2 & 4294967295L))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32))) & 4294967295L);
            float f32 = f2 + 4.0f;
            long j32 = j2;
            List wDcZsq4 = wDcZsq(floatToRawIntBits4, j32, floatToRawIntBits52, f32, f2, TimelineKeyframeEngine.ezDzCv6);
            List wDcZsq22 = wDcZsq(floatToRawIntBits4, j32, floatToRawIntBits52, f32, f2, -max);
            List wDcZsq32 = wDcZsq(floatToRawIntBits4, j32, floatToRawIntBits52, f32, f2, max);
            List[] listArr2 = new List[2];
            listArr2[0] = wDcZsq22;
            listArr2[c] = wDcZsq32;
            return new y7TgmE(j, wDcZsq4, oq9Xze3p.w1oFEcp8(listArr2));
        }
        yLL1s yll1s = new yLL1s(0, 64, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it = yll1s.iterator();
        while (true) {
            if (!((vga4y9f) it).QVd7WzeM) {
                return new y7TgmE(floatToRawIntBits3, iSrlW8ZYG.ADIKda, Timeline_xc1.LjzdkTaiR(arrayList));
            }
            char c3 = c2;
            float cos2 = (float) Math.cos(((r5.nextInt() * 2.0f) * 3.1415927f) / 64.0f);
            arrayList.add(new GXIrryl0(JDp16(GXIrryl0.pCMOplmOO(floatToRawIntBits4, GXIrryl0.ADIKda((Float.floatToRawIntBits((float) Math.sin(r10)) & 4294967295L) | (Float.floatToRawIntBits(cos2) << c3), max)), f2)));
            c2 = c3;
        }
    }

    public static final int v1apS(yLL1s yll1s) {
        RqOq5ph rqOq5ph = JBbjfPGY0.ADIKda;
        if (yll1s.isEmpty()) {
            MLInfer_w0AmcI.VqSO4Lt(yll1s, "Cannot get random in empty range: ");
            return 0;
        }
        int i = yll1s.AAWjF6fH;
        int i2 = yll1s.ADIKda;
        if (i < Integer.MAX_VALUE) {
            return JBbjfPGY0.ADIKda.ezDzCv6(i2, i + 1);
        }
        if (i2 <= Integer.MIN_VALUE) {
            return JBbjfPGY0.ADIKda.whjgU();
        }
        return JBbjfPGY0.ADIKda.ezDzCv6(i2 - 1, i) + 1;
    }

    public static final List wDcZsq(long j, long j2, long j3, float f, float f2, float f3) {
        return oq9Xze3p.w1oFEcp8(new GXIrryl0(JDp16(GXIrryl0.HFMOOd6dn(GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(j2, f3)), GXIrryl0.ADIKda(j3, f)), f2)), new GXIrryl0(JDp16(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(j2, f3)), GXIrryl0.ADIKda(j3, f)), f2)));
    }

    public static final int wG8XtF(fGWhN fgwhn) {
        fgwhn.getClass();
        float f = fgwhn.ul9uLJUM - fgwhn.ezDzCv6;
        if (f <= 2.0f) {
            return 2;
        }
        return f <= 8.0f ? 1 : 0;
    }

    public static final DataModel_a9Dr4 whjgU(int i) {
        int i2 = i >> 31;
        int i3 = ~i;
        DataModel_a9Dr4 a9dr4 = new DataModel_a9Dr4();
        a9dr4.AAWjF6fH = i;
        a9dr4.QVd7WzeM = i2;
        a9dr4.ETXmI = 0;
        a9dr4.yzolvGg = 0;
        a9dr4.LyrUgTu = i3;
        a9dr4.wZgCypW = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            Analytics_hLre3N.wZgCypW("Initial state must have at least one non-zero element.");
            return null;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            a9dr4.whjgU();
        }
        return a9dr4;
    }

    public static final ztup5343z yzolvGg(ZsGXTw2sM zsGXTw2sM, boolean Ads_z, boolean z2, kSsNXz1 kssnxz1) {
        long j;
        long yzolvGg = kssnxz1.yzolvGg(zsGXTw2sM, z2 ? zsGXTw2sM.AAWjF6fH : zsGXTw2sM.QVd7WzeM);
        if (Ads_z ^ z2) {
            int i = daAp3zg.ezDzCv6;
            j = yzolvGg >> 32;
        } else {
            int i2 = daAp3zg.ezDzCv6;
            j = 4294967295L & yzolvGg;
        }
        return zsGXTw2sM.whjgU((int) j);
    }

    public abstract void wZgCypW();
}
