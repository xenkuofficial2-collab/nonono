package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.FileInputStream;
import java.Ads_io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_b22 {
    public static final h7SNN AAWjF6fH;
    public static final h7SNN ADIKda;
    public static final h7SNN ETXmI;
    public static final h7SNN HFMOOd6dn;
    public static final WorkMgr_kKz4q K9OlLG;
    public static final float LjzdkTaiR = 32.0f;
    public static final WorkMgr_kKz4q LyrUgTu;
    public static PKZt48 O6GpiiET;
    public static final float QVd7WzeM;
    public static final float UgSSdblux;
    public static final Graphics_eUIIUBuip VqSO4Lt;
    public static final h7SNN ezDzCv6;
    public static tdjJqA9 f6rOkeW;
    public static PKZt48 kYyJL6z;
    public static final h7SNN l844Z;
    public static final float pCMOplmOO;
    public static final MLInfer_p40 qLct9R1Ik;
    public static PKZt48 rGxYDgGQl;
    public static final ak0 rj2oTU;
    public static final float ul9uLJUM;
    public static PKZt48 v1apS;
    public static final WorkMgr_kKz4q wZgCypW;
    public static final PoseTrack_I5TUgJER whjgU;
    public static final float yzolvGg;

    static {
        int i = 11;
        whjgU = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(i), false, -2061816763);
        h7SNN h7snn = h7SNN.K9OlLG;
        ezDzCv6 = h7snn;
        ul9uLJUM = 0.38f;
        l844Z = h7snn;
        UgSSdblux = 0.38f;
        HFMOOd6dn = h7snn;
        pCMOplmOO = 0.38f;
        ADIKda = h7snn;
        h7SNN h7snn2 = h7SNN.VqSO4Lt;
        AAWjF6fH = h7snn2;
        QVd7WzeM = 24.0f;
        ETXmI = h7snn2;
        yzolvGg = 24.0f;
        LyrUgTu = new WorkMgr_kKz4q(new zYXev9(29), i, new UETcSn(21));
        wZgCypW = new WorkMgr_kKz4q(new UvFCBjnK9(0), i, new UETcSn(22));
        K9OlLG = new WorkMgr_kKz4q(new UvFCBjnK9(1), i, new UETcSn(23));
        VqSO4Lt = new Graphics_eUIIUBuip(18);
        qLct9R1Ik = new MLInfer_p40(4);
        rj2oTU = new ak0(14);
    }

    public static void A05T2PMh(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final void AAWjF6fH(String str, List list, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        list.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1529599754);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = new GrIF41zF(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            GrIF41zF grIF41zF = (GrIF41zF) NypfFTf;
            grIF41zF.f6rOkeW(Boolean.TRUE);
            jKCVpB2J jkcvpb2j = RyRPy.pCMOplmOO;
            int tbvUv = ((RIs4oPKOG) a9wpCYS.QVd7WzeM(jkcvpb2j)).tbvUv(4.0f);
            zoc2E zoc2e = new zoc2E(360.0f);
            a9wpCYS.rinpGNjq6(-1066538352);
            float UhKhm3qDn = ((RIs4oPKOG) a9wpCYS.QVd7WzeM(jkcvpb2j)).UhKhm3qDn((int) (((OSk2R) ((NBaEN) a9wpCYS.QVd7WzeM(RyRPy.rGxYDgGQl))).f6rOkeW() & 4294967295L)) - 16.0f;
            a9wpCYS.VqSO4Lt(false);
            Comparable BeCsUfuE = Timeline_vOY1MgJ.BeCsUfuE(zoc2e, new zoc2E(UhKhm3qDn));
            zoc2E zoc2e2 = new zoc2E(120.0f);
            if (((zoc2E) BeCsUfuE).compareTo(zoc2e2) < 0) {
                BeCsUfuE = zoc2e2;
            }
            float f = ((zoc2E) BeCsUfuE).ADIKda;
            boolean l844Z2 = a9wpCYS.l844Z(tbvUv);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new PGCvc(tbvUv);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            PoseTrack_M5fnhTK.f6rOkeW((PGCvc) NypfFTf2, oeH2scV0n, new Eq1ja(14, true), EffectDef_ahYTF0COw.ABtCvv(-1627474024, new PoseTrack_ty8u8Er0(grIF41zF, f, str, list, oeH2scV0n), a9wpCYS), a9wpCYS, 3504, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_HJB2i4((Object) str, (Object) list, oeH2scV0n, i, 26);
        }
    }

    public static String ABtCvv(String str) {
        str.getClass();
        int max = Math.max(FrFCZD.OR3ZV9Ue(str, '/'), FrFCZD.OR3ZV9Ue(str, '\\')) + 1;
        String substring = str.substring(max);
        if (substring.startsWith("modelrig_") && T2AXuk0.BeCsUfuE(substring, ".json", false)) {
            return cJndfciT.VqSO4Lt(str.substring(0, max), "modelrigw_", FrFCZD.ICM9sxe(FrFCZD.IlzY9q(substring, "modelrig_"), ".json"), ".bin");
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final void ADIKda(RioTN2 rioTN2, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(2089520478);
        int i2 = (a9wpCYS.HFMOOd6dn(rioTN2) ? 4 : 2) | i;
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean Ads_z = rioTN2 instanceof CBvOxjn6;
            boolean pCMOplmOO2 = a9wpCYS.pCMOplmOO(Ads_z);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (pCMOplmOO2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new B3boyOt(Ads_z, oeH2scV0n, i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Timeline_lEaEuxc.HFMOOd6dn((OeH2scV0n) NypfFTf, null, EffectDef_ahYTF0COw.ABtCvv(1267681255, new PoseTrack_iyNh6ke(clntcv2m, rioTN2, Ads_z, oeH2scV0n, 0), a9wpCYS), a9wpCYS, 384, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_IBowIUW(rioTN2, oeH2scV0n, i, 28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b8uCqkl BeCsUfuE(List list, float f, float f2, float f3, float f4, float f5, dLG4I dlg4i, float f6, float UI_f7) {
        HashMap hashMap;
        float f8;
        int i;
        int i2;
        Graphics_o35Jb o35jb;
        int i3;
        jKjpnh jkjpnh;
        int i4;
        Graphics_d1CbL d1cbl;
        int[] iArr;
        float jFnKp;
        b8uCqkl b8ucqkl;
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            l7wYZH l7wyzh = (l7wYZH) obj;
            if (l7wyzh.ezDzCv6()) {
                if (l7wyzh.pCMOplmOO != null) {
                    b8uCqkl b8ucqkl2 = (b8uCqkl) dlg4i.invoke(l7wyzh);
                    if (b8ucqkl2 != null) {
                        hashMap2.put(l7wyzh.f6rOkeW, b8ucqkl2);
                        b8ucqkl = b8ucqkl2;
                    } else {
                        b8ucqkl = null;
                    }
                    if (b8ucqkl != null) {
                    }
                }
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || f3 <= TimelineKeyframeEngine.ezDzCv6 || f4 <= TimelineKeyframeEngine.ezDzCv6 || f5 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f3 * f5), 1, 4096);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f4 * f5), 1, 4096);
        float Ads_f9 = Nz1TwXGk / f3;
        float f10 = Nz1TwXGk2 / f4;
        float f11 = (Ads_f9 + f10) / 2.0f;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        l7wYZH l7wyzh2 = (l7wYZH) it.next();
        VYOb3qYYf vYOb3qYYf = VYOb3qYYf.FEATHER;
        l7wyzh2.getClass();
        vYOb3qYYf.getClass();
        Float f12 = (Float) l7wyzh2.HFMOOd6dn.get(vYOb3qYYf.getId());
        float f13 = 4.0f;
        float j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(f12 != null ? f12.floatValue() : vYOb3qYYf.f6rOkeW(), vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6()) * f11) / 4.0f;
        if (j8bBm6Bc < TimelineKeyframeEngine.ezDzCv6) {
            j8bBm6Bc = 0.0f;
        }
        while (it.hasNext()) {
            l7wYZH l7wyzh3 = (l7wYZH) it.next();
            VYOb3qYYf vYOb3qYYf2 = VYOb3qYYf.FEATHER;
            l7wyzh3.getClass();
            vYOb3qYYf2.getClass();
            float f14 = f13;
            Float f15 = (Float) l7wyzh3.HFMOOd6dn.get(vYOb3qYYf2.getId());
            float j8bBm6Bc2 = (EffectDef_p54LN8d.j8bBm6Bc(f15 != null ? f15.floatValue() : vYOb3qYYf2.f6rOkeW(), vYOb3qYYf2.ul9uLJUM(), vYOb3qYYf2.ezDzCv6()) * f11) / f14;
            if (j8bBm6Bc2 < TimelineKeyframeEngine.ezDzCv6) {
                j8bBm6Bc2 = 0.0f;
            }
            j8bBm6Bc = Math.max(j8bBm6Bc, j8bBm6Bc2);
            f13 = f14;
        }
        float f16 = f13;
        int i5 = j8bBm6Bc <= TimelineKeyframeEngine.ezDzCv6 ? 0 : ((int) (j8bBm6Bc * 3.0f)) + 2;
        int i6 = i5 * 2;
        int i7 = Nz1TwXGk + i6;
        int Ads_i8 = i6 + Nz1TwXGk2;
        Graphics_d1CbL ETXmI2 = EffectDef_a21.ETXmI(i7, Ads_i8, 0);
        Graphics_YU2hfiI ezDzCv62 = ezDzCv6(ETXmI2);
        int UI_i9 = i7 * Ads_i8;
        int[] iArr2 = new int[UI_i9];
        float[] fArr = new float[UI_i9];
        int i10 = Nz1TwXGk;
        float[] fArr2 = new float[UI_i9];
        float[] fArr3 = new float[UI_i9];
        Graphics_d1CbL d1cbl2 = ETXmI2;
        jKjpnh jkjpnh2 = ((l7wYZH) BVWVeKmIb.K54fJgGL(arrayList)).l844Z;
        int i11 = jkjpnh2 == null ? -1 : XlJxtH.f6rOkeW[jkjpnh2.ordinal()];
        int[] iArr3 = iArr2;
        Arrays.fill(fArr3, 0, UI_i9, (i11 == 1 || i11 == 2 || i11 == 3) ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
        Graphics_o35Jb LyrUgTu2 = EffectDef_IbZHUkiv.LyrUgTu();
        ((Paint) LyrUgTu2.QVd7WzeM).setAntiAlias(true);
        LyrUgTu2.O6GpiiET(FLGa5.l844Z);
        LyrUgTu2.YjE2wtb2(0);
        Graphics_o35Jb LyrUgTu3 = EffectDef_IbZHUkiv.LyrUgTu();
        LyrUgTu3.rGxYDgGQl(0);
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            int i13 = i12 + 1;
            int i14 = size;
            l7wYZH l7wyzh4 = (l7wYZH) obj2;
            ArrayList arrayList2 = arrayList;
            String str = l7wyzh4.f6rOkeW;
            boolean Ads_z = l7wyzh4.UgSSdblux;
            Graphics_o35Jb o35jb2 = LyrUgTu2;
            jKjpnh jkjpnh3 = l7wyzh4.l844Z;
            float f17 = Ads_f9;
            Map map = l7wyzh4.HFMOOd6dn;
            b8uCqkl b8ucqkl3 = (b8uCqkl) hashMap2.get(str);
            if (b8ucqkl3 != null) {
                hashMap = hashMap2;
                int i15 = b8ucqkl3.f6rOkeW;
                f8 = f10;
                int i16 = b8ucqkl3.whjgU;
                int i17 = i5;
                float f18 = i15 / f6;
                float f19 = i16 / UI_f7;
                byte[] bArr = b8ucqkl3.ezDzCv6;
                int i18 = 0;
                while (i18 < Ads_i8) {
                    int i19 = i18;
                    float f20 = f19;
                    Graphics_o35Jb o35jb3 = LyrUgTu3;
                    float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((((((i19 - i17) + 0.5f) / f8) + f2) * f19) - 0.5f, TimelineKeyframeEngine.ezDzCv6, i16 - 1);
                    int i20 = (int) j8bBm6Bc3;
                    int DataModel_i21 = i16 - 2;
                    if (i20 > DataModel_i21) {
                        i20 = DataModel_i21;
                    }
                    if (i20 < 0) {
                        i20 = 0;
                    }
                    float f21 = j8bBm6Bc3 - i20;
                    int i22 = i16 > 1 ? i20 + 1 : i20;
                    int i23 = i20;
                    int i24 = 0;
                    while (i24 < i7) {
                        int i25 = i24;
                        float f22 = f21;
                        int i26 = i22;
                        float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc((((((i25 - i17) + 0.5f) / f17) + f) * f18) - 0.5f, TimelineKeyframeEngine.ezDzCv6, i15 - 1);
                        int i27 = (int) j8bBm6Bc4;
                        int i28 = i15 - 2;
                        if (i27 > i28) {
                            i27 = i28;
                        }
                        if (i27 < 0) {
                            i27 = 0;
                        }
                        float f23 = j8bBm6Bc4 - i27;
                        int i29 = i15 > 1 ? i27 + 1 : i27;
                        int i30 = i23 * i15;
                        int i31 = bArr[i30 + i27] & 255;
                        int i32 = i15;
                        int i33 = bArr[i30 + i29] & 255;
                        float f24 = ((i33 - i31) * f23) + i31;
                        fArr[(i19 * i7) + i25] = (((((((bArr[MediaCodec_r42 + i29] & 255) - r3) * f23) + (bArr[(i26 * i32) + i27] & 255)) - f24) * f22) + f24) / 255.0f;
                        i24 = i25 + 1;
                        f21 = f22;
                        i22 = i26;
                        i15 = i32;
                    }
                    i18 = i19 + 1;
                    f19 = f20;
                    LyrUgTu3 = o35jb3;
                }
                o35jb = LyrUgTu3;
                VYOb3qYYf vYOb3qYYf3 = VYOb3qYYf.EXPANSION;
                vYOb3qYYf3.getClass();
                Float f25 = (Float) map.get(vYOb3qYYf3.getId());
                float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(f25 != null ? f25.floatValue() : vYOb3qYYf3.f6rOkeW(), vYOb3qYYf3.ul9uLJUM(), vYOb3qYYf3.ezDzCv6()) * f11;
                if (j8bBm6Bc5 != TimelineKeyframeEngine.ezDzCv6) {
                    int abs = (int) Math.abs(j8bBm6Bc5);
                    int i34 = abs > 256 ? 256 : abs;
                    boolean z2 = j8bBm6Bc5 > TimelineKeyframeEngine.ezDzCv6;
                    if (i34 > 0 && i7 > 0 && Ads_i8 > 0) {
                        float[] fArr4 = new float[UI_i9];
                        float[] fArr5 = new float[Math.max(i7, Ads_i8)];
                        float[] fArr6 = new float[Math.max(i7, Ads_i8)];
                        int[] iArr4 = new int[Math.max(i7, Ads_i8)];
                        int i35 = 0;
                        while (i35 < Ads_i8) {
                            for (int i36 = 0; i36 < i7; i36++) {
                                fArr5[i36] = fArr[(i35 * i7) + i36];
                            }
                            float[] fArr7 = fArr5;
                            float[] fArr8 = fArr6;
                            int[] iArr5 = iArr4;
                            int i37 = i7;
                            EffectDef_ts0.nATouEU(fArr7, i37, i34, z2, fArr8, iArr5);
                            for (int i38 = 0; i38 < i37; i38++) {
                                fArr4[(i35 * i37) + i38] = fArr8[i38];
                            }
                            i35++;
                            i7 = i37;
                            fArr5 = fArr7;
                            fArr6 = fArr8;
                            iArr4 = iArr5;
                        }
                        float[] fArr9 = fArr5;
                        float[] fArr10 = fArr6;
                        int[] iArr6 = iArr4;
                        i2 = i7;
                        int i39 = 0;
                        while (i39 < i2) {
                            for (int i40 = 0; i40 < Ads_i8; i40++) {
                                fArr9[i40] = fArr4[(i40 * i2) + i39];
                            }
                            int i41 = Ads_i8;
                            EffectDef_ts0.nATouEU(fArr9, i41, i34, z2, fArr10, iArr6);
                            for (int i42 = 0; i42 < i41; i42++) {
                                fArr[(i42 * i2) + i39] = fArr10[i42];
                            }
                            i39++;
                            Ads_i8 = i41;
                        }
                        i = Ads_i8;
                        jFnKp = (Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.FEATHER) * f11) / f16;
                        if (jFnKp < TimelineKeyframeEngine.ezDzCv6) {
                            jFnKp = TimelineKeyframeEngine.ezDzCv6;
                        }
                        EffectDef_ts0.jFnKp(fArr, i2, i, jFnKp, fArr2);
                        EffectDef_ts0.IexGxNR(fArr3, fArr, jkjpnh3, Ads_z, Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.OPACITY) / 100.0f);
                        d1cbl = d1cbl2;
                        iArr = iArr3;
                        i3 = i17;
                    }
                }
                i = Ads_i8;
                i2 = i7;
                jFnKp = (Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.FEATHER) * f11) / f16;
                if (jFnKp < TimelineKeyframeEngine.ezDzCv6) {
                }
                EffectDef_ts0.jFnKp(fArr, i2, i, jFnKp, fArr2);
                EffectDef_ts0.IexGxNR(fArr3, fArr, jkjpnh3, Ads_z, Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.OPACITY) / 100.0f);
                d1cbl = d1cbl2;
                iArr = iArr3;
                i3 = i17;
            } else {
                hashMap = hashMap2;
                int i43 = i5;
                f8 = f10;
                i = Ads_i8;
                i2 = i7;
                Graphics_o35Jb o35jb4 = LyrUgTu3;
                ezDzCv62.f6rOkeW.drawRect(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, i2, i, (Paint) o35jb4.QVd7WzeM);
                ArrayList whjgU2 = l7wyzh4.whjgU();
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(whjgU2, 10));
                int size2 = whjgU2.size();
                int i44 = 0;
                while (i44 < size2) {
                    Object obj3 = whjgU2.get(i44);
                    i44++;
                    ArrayList arrayList4 = whjgU2;
                    TIe1hOChq tIe1hOChq = (TIe1hOChq) obj3;
                    int i45 = size2;
                    Graphics_o35Jb o35jb5 = o35jb4;
                    if (!tIe1hOChq.whjgU) {
                        tIe1hOChq = TIe1hOChq.f6rOkeW(tIe1hOChq, null, true, 1);
                    }
                    arrayList3.add(tIe1hOChq);
                    size2 = i45;
                    whjgU2 = arrayList4;
                    o35jb4 = o35jb5;
                }
                o35jb = o35jb4;
                OEaAD EdgpIq = EffectDef_lpDEzQ097.EdgpIq(arrayList3, l7wyzh4.ul9uLJUM);
                VYOb3qYYf vYOb3qYYf4 = VYOb3qYYf.EXPANSION;
                vYOb3qYYf4.getClass();
                Float f26 = (Float) map.get(vYOb3qYYf4.getId());
                float j8bBm6Bc6 = EffectDef_p54LN8d.j8bBm6Bc(f26 != null ? f26.floatValue() : vYOb3qYYf4.f6rOkeW(), vYOb3qYYf4.ul9uLJUM(), vYOb3qYYf4.ezDzCv6());
                ezDzCv62.HFMOOd6dn();
                i3 = i43;
                float f27 = i3;
                ezDzCv62.K9OlLG(f27, f27);
                ezDzCv62.whjgU(f17, f8);
                ezDzCv62.K9OlLG(-f, -f2);
                ezDzCv62.O6GpiiET(EdgpIq, o35jb2);
                if (j8bBm6Bc6 == TimelineKeyframeEngine.ezDzCv6) {
                    o35jb2 = o35jb2;
                    jkjpnh = jkjpnh3;
                    i4 = 0;
                } else {
                    Graphics_o35Jb LyrUgTu4 = EffectDef_IbZHUkiv.LyrUgTu();
                    o35jb2 = o35jb2;
                    ((Paint) LyrUgTu4.QVd7WzeM).setAntiAlias(true);
                    jkjpnh = jkjpnh3;
                    LyrUgTu4.O6GpiiET(FLGa5.l844Z);
                    LyrUgTu4.YjE2wtb2(1);
                    LyrUgTu4.wG8XtF(Math.abs(j8bBm6Bc6) * 2.0f);
                    LyrUgTu4.efpUr(1);
                    LyrUgTu4.nccOKIk2y(1);
                    i4 = 0;
                    if (j8bBm6Bc6 < TimelineKeyframeEngine.ezDzCv6) {
                        LyrUgTu4.rGxYDgGQl(0);
                    }
                    ezDzCv62.O6GpiiET(EdgpIq, LyrUgTu4);
                }
                ezDzCv62.VqSO4Lt();
                d1cbl = d1cbl2;
                iArr = iArr3;
                d1cbl.whjgU(i2, i, i2, iArr);
                for (int i46 = i4; i46 < UI_i9; i46++) {
                    fArr[i46] = (iArr[i46] >>> 24) / 255.0f;
                }
                float jFnKp2 = (Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.FEATHER) * f11) / f16;
                if (jFnKp2 < TimelineKeyframeEngine.ezDzCv6) {
                    jFnKp2 = TimelineKeyframeEngine.ezDzCv6;
                }
                EffectDef_ts0.jFnKp(fArr, i2, i, jFnKp2, fArr2);
                EffectDef_ts0.IexGxNR(fArr3, fArr, jkjpnh, Ads_z, Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.OPACITY) / 100.0f);
            }
            size = i14;
            d1cbl2 = d1cbl;
            i7 = i2;
            iArr3 = iArr;
            Ads_i8 = i;
            i5 = i3;
            arrayList = arrayList2;
            i12 = i13;
            LyrUgTu2 = o35jb2;
            Ads_f9 = f17;
            hashMap2 = hashMap;
            f10 = f8;
            LyrUgTu3 = o35jb;
        }
        int i47 = i5;
        int i48 = i7;
        byte[] bArr2 = new byte[i10 * Nz1TwXGk2];
        int i49 = 0;
        while (i49 < Nz1TwXGk2) {
            int u7AVZt5 = x81uH1X.u7AVZt5(i49, i47, i48, i47);
            int i50 = i49 * i10;
            int DataModel_i51 = i10;
            for (int UI_i52 = 0; UI_i52 < DataModel_i51; UI_i52++) {
                bArr2[i50 + UI_i52] = (byte) ((EffectDef_p54LN8d.j8bBm6Bc(fArr3[u7AVZt5 + UI_i52], TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f) + 0.5f);
            }
            i49++;
            i10 = DataModel_i51;
        }
        return new b8uCqkl(bArr2, i10, Nz1TwXGk2);
    }

    public static long DeqBrqJkz(InputStream inputStream, int i) {
        byte[] jFnKp = jFnKp(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (jFnKp[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ETXmI(gTp5B gtp5b, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        gTp5B gtp5b2 = gtp5b;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-87760027);
        int i2 = i | (a9wpCYS2.l844Z(gtp5b2.ordinal()) ? 4 : 2);
        boolean Ads_z = false;
        Object[] objArr = 0;
        boolean z2 = true;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14.0f, 7);
            Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, objArr == true ? 1 : 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            a9wpCYS2.rinpGNjq6(-1886832308);
            OymPr oymPr = gTp5B.LyrUgTu;
            oymPr.getClass();
            BKDHLJ bkdhlj = new BKDHLJ(oymPr);
            while (bkdhlj.hasNext()) {
                gTp5B gtp5b3 = (gTp5B) bkdhlj.next();
                boolean z3 = gtp5b3 == gtp5b2 ? z2 : Ads_z;
                String str = gtp5b3.AAWjF6fH;
                long onAccentComposeColor = z3 ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.nxY6Wnl;
                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(12);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.wZgCypW;
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ag92vGOx12, kw71SC.f6rOkeW(50)), z3 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
                boolean l844Z2 = a9wpCYS2.l844Z(gtp5b3.ordinal());
                Object NypfFTf = a9wpCYS2.NypfFTf();
                if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new Billing_d7QC5z58(dlg4i, 26, gtp5b3);
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                PoseTrack_SOH0xex.whjgU(str, MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 12.0f, 6.0f), onAccentComposeColor, kYyJL6z2, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262056);
                z2 = true;
                Ads_z = false;
                a9wpCYS2 = a9wpCYS;
                bkdhlj = bkdhlj;
                ag92vGOx12 = ag92vGOx12;
                gtp5b2 = gtp5b;
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_aKkBB3WU(gtp5b, dlg4i, i, 7);
        }
    }

    public static final H2ruV EdgpIq(double[] dArr, long j, float f, float f2, float f3) {
        dArr.getClass();
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        double intBitsToFloat = ((Float.intBitsToFloat((int) (j >> 32)) / f2) * 2.0d) - 1.0d;
        double intBitsToFloat2 = 1.0d - ((Float.intBitsToFloat((int) (j & 4294967295L)) / f3) * 2.0d);
        double[] dArr2 = new double[4];
        for (int i = 0; i < 4; i++) {
            dArr2[i] = (dArr[i + 8] * f) + (dArr[i + 4] * intBitsToFloat2) + (dArr[i] * intBitsToFloat) + dArr[i + 12];
        }
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (!(Math.abs(dArr2[i2]) <= Double.MAX_VALUE)) {
                    break;
                }
                i2++;
            } else if (Math.abs(dArr2[3]) >= 1.0E-15d) {
                double d = dArr2[0];
                double d2 = dArr2[3];
                return new H2ruV((float) (d / d2), (float) (dArr2[1] / d2), (float) (dArr2[2] / d2));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HFMOOd6dn(wSFoeOw wsfoeow, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        wSFoeOw wsfoeow2;
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(518900091);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(wsfoeow) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = wsfoeow instanceof T0n9RW;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            if (z2) {
                a9wpCYS2.rinpGNjq6(965461882);
                T0n9RW t0n9RW = (T0n9RW) wsfoeow;
                int i3 = t0n9RW.f6rOkeW;
                if (i3 == 1) {
                    yluyeVar = new DataModel_yluye(new zqRE0(EffectDef_swMCD5Wa.kYyJL6z(22)), new zoc2E(TimelineKeyframeEngine.ezDzCv6));
                } else if (i3 != 2) {
                    yluyeVar2 = new DataModel_yluye(new zqRE0(EffectDef_swMCD5Wa.kYyJL6z(14)), new zoc2E(12.0f));
                    long j = ((zqRE0) yluyeVar2.ADIKda).f6rOkeW;
                    float f = ((zoc2E) yluyeVar2.AAWjF6fH).ADIKda;
                    Zmx3Uz2p wG8XtF = wG8XtF(t0n9RW.whjgU);
                    long j2 = i3 != 2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR;
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    EffectDef_swMCD5Wa.rj2oTU(j);
                    PoseTrack_SOH0xex.ezDzCv6(wG8XtF, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, 8.0f, 5), j2, j, zSYDwg6, 0L, EffectDef_swMCD5Wa.efpUr(1095216660480L & j, zqRE0.ezDzCv6(j) * 1.25f), 0, false, 0, 0, null, null, null, a9wpCYS, 1572864, 0, 522152);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    yluyeVar = new DataModel_yluye(new zqRE0(EffectDef_swMCD5Wa.kYyJL6z(17)), new zoc2E(18.0f));
                }
                yluyeVar2 = yluyeVar;
                long j3 = ((zqRE0) yluyeVar2.ADIKda).f6rOkeW;
                float f2 = ((zoc2E) yluyeVar2.AAWjF6fH).ADIKda;
                Zmx3Uz2p wG8XtF2 = wG8XtF(t0n9RW.whjgU);
                long j22 = i3 != 2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR;
                ZSYDwg6 zSYDwg62 = ZSYDwg6.K9OlLG;
                EffectDef_swMCD5Wa.rj2oTU(j3);
                PoseTrack_SOH0xex.ezDzCv6(wG8XtF2, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, 8.0f, 5), j22, j3, zSYDwg62, 0L, EffectDef_swMCD5Wa.efpUr(1095216660480L & j3, zqRE0.ezDzCv6(j3) * 1.25f), 0, false, 0, 0, null, null, null, a9wpCYS, 1572864, 0, 522152);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else if (wsfoeow instanceof Cf3ADRwD3) {
                a9wpCYS2.rinpGNjq6(446802417);
                whjgU(((Cf3ADRwD3) wsfoeow).f6rOkeW, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, 7), 0L, a9wpCYS2, 48, 4);
                a9wpCYS2.VqSO4Lt(false);
            } else if (wsfoeow instanceof KfXd1l) {
                a9wpCYS2.rinpGNjq6(446805400);
                xxxBs8 qLct9R1Ik2 = MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Ads_z ? 4.0f : 12.0f, 6);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 0);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                PoseTrack_SOH0xex.whjgU("•", null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(19), 0, false, 0, 0, null, null, a9wpCYS, 24966, 48, 260074);
                a9wpCYS2 = a9wpCYS;
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
                whjgU(((KfXd1l) wsfoeow).f6rOkeW, null, 0L, a9wpCYS2, 0, 6);
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
                wsfoeow2 = wsfoeow;
            } else if (wsfoeow instanceof B0TCGg) {
                a9wpCYS2.rinpGNjq6(446814708);
                xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(EffectDef_yk.vnhhF08tq(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12.0f, 7), kw71SC.whjgU(10.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z), PoseTrack_fr1.QVd7WzeM(a9wpCYS2)), 12.0f);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
                wsfoeow2 = wsfoeow;
                PoseTrack_SOH0xex.whjgU(((B0TCGg) wsfoeow).f6rOkeW, null, XcKdE5p6S.jFnKp, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, lCFmWy0v.ETXmI, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS, 24960, 3120, 251754);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                wsfoeow2 = wsfoeow;
                if (!(wsfoeow2 instanceof JNnRIy1w)) {
                    throw lwH0w.UgSSdblux(446785375, a9wpCYS2, false);
                }
                a9wpCYS2.rinpGNjq6(446830412);
                pCMOplmOO((JNnRIy1w) wsfoeow2, a9wpCYS2, 0);
                a9wpCYS2.VqSO4Lt(false);
            }
            wsfoeow2 = wsfoeow;
        } else {
            wsfoeow2 = wsfoeow;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new EffectDef_usEymCAlp(wsfoeow2, Ads_z, i, 6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] HyZdy(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int i4 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i4 += inflater.inflate(bArr, i4, i2 - i4);
                    i3 += read;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static final H2ruV IexGxNR(float[] fArr, H2ruV h2ruV, float f, float f2) {
        float f3;
        float f4;
        h2ruV.getClass();
        float[] fArr2 = new float[4];
        for (int i = 0; i < 4; i++) {
            fArr2[i] = (fArr[i + 8] * h2ruV.ezDzCv6) + (fArr[i + 4] * h2ruV.whjgU) + (fArr[i] * h2ruV.f6rOkeW) + fArr[i + 12];
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (Math.abs(fArr2[i2]) > Float.MAX_VALUE) {
                return null;
            }
        }
        if (fArr2[3] <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        Iterable yll1s = new yLL1s(0, 2, 1);
        if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
            Iterator it = yll1s.iterator();
            do {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    f3 = fArr2[vga4y9fVar.nextInt()];
                    f4 = fArr2[3];
                    if (f3 < (-f4)) {
                        return null;
                    }
                }
            } while (f3 <= f4);
            return null;
        }
        float f5 = fArr2[0];
        float f6 = fArr2[3];
        return new H2ruV((((f5 / f6) + 1.0f) * f) / 2.0f, ((1.0f - (fArr2[1] / f6)) * f2) / 2.0f, fArr2[2] / f6);
    }

    public static final int JDp16(hbHet hbhet, tzaMwI tzamwi, H2ruV h2ruV, ArrayList arrayList, ArrayList arrayList2, rQxAQQ rqxaqq, ArrayList arrayList3, x2svbq7ot x2svbq7otVar, ArrayList arrayList4, HashMap hashMap) {
        DataModel_yluye yluyeVar;
        H2ruV h2ruV2;
        H2ruV UgSSdblux2;
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        Integer num = hbhet.whjgU;
        int i = hbhet.f6rOkeW;
        if (num == null || (yluyeVar = (DataModel_yluye) arrayList3.get(num.intValue())) == null) {
            yluyeVar = new DataModel_yluye(valueOf, valueOf);
        } else if (x2svbq7otVar != null) {
            yluyeVar = new DataModel_yluye(Float.valueOf((((Number) yluyeVar.ADIKda).floatValue() * x2svbq7otVar.f6rOkeW) + x2svbq7otVar.ezDzCv6), Float.valueOf((((Number) yluyeVar.AAWjF6fH).floatValue() * x2svbq7otVar.whjgU) + x2svbq7otVar.ul9uLJUM));
        }
        Integer num2 = hbhet.ezDzCv6;
        if (num2 == null || (UgSSdblux2 = (H2ruV) arrayList4.get(num2.intValue())) == null) {
            String str = tzamwi.ezDzCv6;
            if (str == null) {
                h2ruV.getClass();
                h2ruV2 = h2ruV;
                Object obj = arrayList2.get(i);
                obj.getClass();
                arrayList.add(new bLo1z0((H2ruV) obj, h2ruV2, null, ((Number) yluyeVar.ADIKda).floatValue(), 1.0f - ((Number) yluyeVar.AAWjF6fH).floatValue(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 16332));
                rQxAQQ.f6rOkeW(arrayList.size(), rqxaqq.ezDzCv6, "vertices");
                return arrayList.size() - 1;
            }
            UgSSdblux2 = ((H2ruV) P70L5.EdgpIq(new DataModel_yluye(Integer.valueOf(i), str), hashMap)).UgSSdblux();
        }
        h2ruV2 = UgSSdblux2;
        Object obj2 = arrayList2.get(i);
        obj2.getClass();
        arrayList.add(new bLo1z0((H2ruV) obj2, h2ruV2, null, ((Number) yluyeVar.ADIKda).floatValue(), 1.0f - ((Number) yluyeVar.AAWjF6fH).floatValue(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 16332));
        rQxAQQ.f6rOkeW(arrayList.size(), rqxaqq.ezDzCv6, "vertices");
        return arrayList.size() - 1;
    }

    public static synchronized b12 Je7HgT(Context context, Intent intent) {
        tdjJqA9 tdjjqa9;
        synchronized (EffectDef_b22.class) {
            try {
                if (f6rOkeW == null) {
                    tdjJqA9 tdjjqa92 = new tdjJqA9(context.getApplicationContext(), intent);
                    tdjjqa92.ul9uLJUM = new bwXgxUG(tdjjqa92);
                    ((CopyOnWriteArrayList) tdjjqa92.whjgU.yzolvGg).add(tdjjqa92);
                    f6rOkeW = tdjjqa92;
                }
                tdjjqa9 = f6rOkeW;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tdjjqa9;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void K9OlLG(PoseTrack_I5TUgJER i5TUgJER, String str, boolean Ads_z, boolean z2, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z3;
        PoseTrack_I5TUgJER i5TUgJER2;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean Ads_z4;
        d1j8kzvbl v1apS2;
        xxxBs8 xxxbs8;
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(-1199127998);
        int i3 = (a9wpCYS.HFMOOd6dn(str) ? 32 : 16) | i;
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z3 = z2;
            i3 |= a9wpCYS.pCMOplmOO(z3) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                i5TUgJER2 = i5TUgJER;
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VIhQS3();
                Ads_z4 = z3;
            } else {
                boolean z5 = i4 != 0 ? true : z3;
                long j = !z5 ? XcKdE5p6S.udFZ2CUi : Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.HyZdy;
                Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                xxxBs8 xxxbs83 = Ag92vGOx1.f6rOkeW;
                xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.O6GpiiET(K1RHrz.UgSSdblux(xxxbs83, 1.0f), 210.0f, TimelineKeyframeEngine.ezDzCv6, 2), 34.0f);
                if (z5) {
                    xxxbs82 = xxxbs83;
                    xxxbs8 = pCMOplmOO2;
                    xxxbs83 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(xxxbs82, false, null, null, oeH2scV0n, 15);
                } else {
                    xxxbs8 = pCMOplmOO2;
                    xxxbs82 = xxxbs83;
                }
                xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(xxxbs8.l844Z(xxxbs83), kw71SC.whjgU(6.0f)), Ads_z ? FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.18f) : FLGa5.ETXmI, EffectDef_vg0.l844Z).l844Z(Ads_z ? EffectDef_rFNUJbAal.K9OlLG(xxxbs82, 1.5f, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(6.0f)) : xxxbs82), 14.0f, 7.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs82);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
                i5TUgJER2 = i5TUgJER;
                lwH0w.O6GpiiET(6, i5TUgJER2, a9wpCYS, true);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(xxxbs82, 10.0f));
                AudioDecodeAAC_Merged.pCMOplmOO(str, null, j, EffectDef_swMCD5Wa.kYyJL6z(12), Ads_z ? ZSYDwg6.K9OlLG : ZSYDwg6.LyrUgTu, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, ((i3 >> 3) & 14) | 3072, 994);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                Ads_z4 = z5;
            }
            v1apS2 = a9wpCYS2.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new PoseTrack_o95rx(i5TUgJER2, str, Ads_z, Ads_z4, oeH2scV0n, i, i2);
                return;
            }
            return;
        }
        z3 = z2;
        if ((i & 24576) == 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
        }
        v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static wrznDVW LjzdkTaiR(wrznDVW wrzndvw, I3SCFW i3scfw, String str) {
        rMiNPd rminpd = rMiNPd.VECTOR;
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        return wrznDVW.whjgU(wrzndvw, null, str, rminpd, i3scfw, null, null, 0L, 0L, null, null, false, false, false, null, ib3ryy != null ? ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, null, null, 447) : null, null, null, null, false, null, 2064369);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LyrUgTu(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        xxxBs8 xxxbs82;
        xxxBs8 xxxbs83;
        d1j8kzvbl v1apS2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(-611286376);
        if ((i & 6) == 0) {
            i3 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS2.HFMOOd6dn(xxxbs82) ? 32 : 16;
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) == 18)) {
                a9wpCYS2.VIhQS3();
                xxxbs83 = xxxbs82;
            } else {
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 xxxbs84 = i4 != 0 ? ag92vGOx1 : xxxbs82;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(xxxbs84, 1.0f), kw71SC.whjgU(14.0f)), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 14.0f, 12.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                PKZt48 pKZt48 = GLRender_Nah0nt.ETXmI;
                if (pKZt48 == null) {
                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.MenuBook", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                    int i5 = eYdkT.f6rOkeW;
                    long j = FLGa5.whjgU;
                    T6lqm57d t6lqm57d = new T6lqm57d(j);
                    oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(21.0f, 5.0f);
                    HFMOOd6dn2.l844Z(-1.11f, -0.35f, -2.33f, -0.5f, -3.5f, -0.5f);
                    HFMOOd6dn2.l844Z(-1.95f, TimelineKeyframeEngine.ezDzCv6, -4.05f, 0.4f, -5.5f, 1.5f);
                    HFMOOd6dn2.l844Z(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
                    HFMOOd6dn2.QVd7WzeM(2.45f, 4.9f, 1.0f, 6.0f);
                    HFMOOd6dn2.LyrUgTu(14.65f);
                    HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.25f, 0.25f, 0.5f, 0.5f, 0.5f);
                    HFMOOd6dn2.l844Z(0.1f, TimelineKeyframeEngine.ezDzCv6, 0.15f, -0.05f, 0.25f, -0.05f);
                    HFMOOd6dn2.ul9uLJUM(3.1f, 20.45f, 5.05f, 20.0f, 6.5f, 20.0f);
                    HFMOOd6dn2.l844Z(1.95f, TimelineKeyframeEngine.ezDzCv6, 4.05f, 0.4f, 5.5f, 1.5f);
                    HFMOOd6dn2.l844Z(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
                    HFMOOd6dn2.l844Z(1.65f, TimelineKeyframeEngine.ezDzCv6, 3.35f, 0.3f, 4.75f, 1.05f);
                    HFMOOd6dn2.l844Z(0.1f, 0.05f, 0.15f, 0.05f, 0.25f, 0.05f);
                    HFMOOd6dn2.l844Z(0.25f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.25f, 0.5f, -0.5f);
                    HFMOOd6dn2.yzolvGg(6.0f);
                    HFMOOd6dn2.ul9uLJUM(22.4f, 5.55f, 21.75f, 5.25f, 21.0f, 5.0f);
                    HFMOOd6dn2.ezDzCv6();
                    HFMOOd6dn2.AAWjF6fH(21.0f, 18.5f);
                    HFMOOd6dn2.l844Z(-1.1f, -0.35f, -2.3f, -0.5f, -3.5f, -0.5f);
                    HFMOOd6dn2.l844Z(-1.7f, TimelineKeyframeEngine.ezDzCv6, -4.15f, 0.65f, -5.5f, 1.5f);
                    HFMOOd6dn2.yzolvGg(8.0f);
                    HFMOOd6dn2.l844Z(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
                    HFMOOd6dn2.l844Z(1.2f, TimelineKeyframeEngine.ezDzCv6, 2.4f, 0.15f, 3.5f, 0.5f);
                    HFMOOd6dn2.yzolvGg(18.5f);
                    HFMOOd6dn2.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    T6lqm57d t6lqm57d2 = new T6lqm57d(j);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new bLzE5q(17.5f, 10.5f));
                    arrayList.add(new P2ygzH392(0.88f, TimelineKeyframeEngine.ezDzCv6, 1.73f, 0.09f, 2.5f, 0.26f));
                    arrayList.add(new lk90kxk(9.24f));
                    arrayList.add(new MTla2sKeD(19.21f, 9.09f, 18.36f, 9.0f, 17.5f, 9.0f));
                    arrayList.add(new P2ygzH392(-1.7f, TimelineKeyframeEngine.ezDzCv6, -3.24f, 0.29f, -4.5f, 0.83f));
                    arrayList.add(new pcf73e(1.66f));
                    arrayList.add(new MTla2sKeD(14.13f, 10.85f, 15.7f, 10.5f, 17.5f, 10.5f));
                    t9lJdj t9ljdj = t9lJdj.ezDzCv6;
                    arrayList.add(t9ljdj);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    T6lqm57d t6lqm57d3 = new T6lqm57d(j);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new bLzE5q(13.0f, 12.49f));
                    arrayList2.add(new pcf73e(1.66f));
                    arrayList2.add(new P2ygzH392(1.13f, -0.64f, 2.7f, -0.99f, 4.5f, -0.99f));
                    arrayList2.add(new P2ygzH392(0.88f, TimelineKeyframeEngine.ezDzCv6, 1.73f, 0.09f, 2.5f, 0.26f));
                    arrayList2.add(new lk90kxk(11.9f));
                    arrayList2.add(new P2ygzH392(-0.79f, -0.15f, -1.64f, -0.24f, -2.5f, -0.24f));
                    arrayList2.add(new MTla2sKeD(15.8f, 11.66f, 14.26f, 11.96f, 13.0f, 12.49f));
                    arrayList2.add(t9ljdj);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList2, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    T6lqm57d t6lqm57d4 = new T6lqm57d(j);
                    ArrayList arrayList3 = new ArrayList(32);
                    arrayList3.add(new bLzE5q(17.5f, 14.33f));
                    arrayList3.add(new P2ygzH392(-1.7f, TimelineKeyframeEngine.ezDzCv6, -3.24f, 0.29f, -4.5f, 0.83f));
                    arrayList3.add(new pcf73e(1.66f));
                    arrayList3.add(new P2ygzH392(1.13f, -0.64f, 2.7f, -0.99f, 4.5f, -0.99f));
                    arrayList3.add(new P2ygzH392(0.88f, TimelineKeyframeEngine.ezDzCv6, 1.73f, 0.09f, 2.5f, 0.26f));
                    arrayList3.add(new pcf73e(-1.52f));
                    arrayList3.add(new MTla2sKeD(19.21f, 14.41f, 18.36f, 14.33f, 17.5f, 14.33f));
                    arrayList3.add(t9ljdj);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList3, 0, t6lqm57d4, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    pKZt48 = d5fsfvv1s.whjgU();
                    GLRender_Nah0nt.ETXmI = pKZt48;
                }
                PoseTrack_kDhNd.f6rOkeW(pKZt48, null, K1RHrz.wZgCypW(ag92vGOx1, 22.0f), XcKdE5p6S.LjzdkTaiR, a9wpCYS2, 3504, 0);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, layoutWeightElement);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                PoseTrack_SOH0xex.whjgU(clntcv2m.O8XyZ2(), null, XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                PoseTrack_SOH0xex.whjgU(clntcv2m.B7MRo(), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(16), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(true);
                xxxbs83 = xxxbs84;
            }
            v1apS2 = a9wpCYS2.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new tQnTlqg(oeH2scV0n, xxxbs83, i, i2, 1);
                return;
            }
            return;
        }
        xxxbs82 = xxxbs8;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) == 18)) {
        }
        v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static float NypfFTf(float f, float f2, float f3, float f4) {
        float f5;
        if (Math.abs(f2) > Float.MAX_VALUE || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            f5 = 1.0f;
        } else {
            float vm8bbaTX = ModelVideoImportPipeline.vm8bbaTX(f2) * 2.0f;
            double d = vm8bbaTX;
            float rint = (float) Math.rint(d);
            if (Math.abs(vm8bbaTX - rint) >= 0.03f) {
                rint = (float) Math.ceil(d);
            }
            f5 = (float) Math.pow(2.0d, rint / 2.0f);
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f * f5, 0.01f, 8.0f);
        if (f3 <= TimelineKeyframeEngine.ezDzCv6 || f4 <= TimelineKeyframeEngine.ezDzCv6) {
            return j8bBm6Bc;
        }
        float max = Math.max(f3, f4) * j8bBm6Bc;
        if (max > 4096.0f) {
            j8bBm6Bc *= 4096.0f / max;
        }
        return ((f3 * j8bBm6Bc) * f4) * j8bBm6Bc > 4000000.0f ? j8bBm6Bc * ((float) Math.sqrt(4000000.0f / r8)) : j8bBm6Bc;
    }

    public static final Map Nz1TwXGk(Map map, PoseTrack_gUo9vfan guo9vfan, Rm7UYhg rm7UYhg, float f, float f2, float f3) {
        map.getClass();
        guo9vfan.getClass();
        rm7UYhg.getClass();
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            return LQieKsISC.ADIKda;
        }
        float[] kYyJL6z2 = kYyJL6z(guo9vfan, rm7UYhg, f, f2, f3);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            H2ruV IexGxNR = IexGxNR(kYyJL6z2, (H2ruV) entry.getValue(), f2, f3);
            DataModel_yluye yluyeVar = IexGxNR != null ? new DataModel_yluye(str, IexGxNR) : null;
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList);
    }

    public static final double O6GpiiET(SEssj sEssj, double d, double d2, double d3, float f, float f2) {
        double d4 = f - sEssj.f6rOkeW;
        double d5 = f2 - sEssj.whjgU;
        double d6 = 0.0d;
        if (d != 0.0d) {
            d6 = EffectDef_p54LN8d.lfEweIeJ(((d5 * d3) + (d4 * d2)) / (d * d), 0.0d, 1.0d);
        }
        double d7 = d4 - (d6 * d2);
        double d8 = d5 - (d6 * d3);
        return Math.sqrt((d8 * d8) + (d7 * d7));
    }

    public static final void QVd7WzeM(final pZSE20 pzse20, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(2139297891);
        int i2 = 4;
        int i3 = (a9wpCYS.HFMOOd6dn(pzse20) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        final int i4 = 0;
        final int i5 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            boolean Ads_z = pzse20.ezDzCv6;
            Avma1e f6rOkeW2 = MediaCodec_X5PRUel.f6rOkeW(12.0f, 2);
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-871257453, new HZG6iE9() { // from class: ZNHWk2g
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    pZSE20 pzse202 = pzse20;
                    switch (i6) {
                        case 0:
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                            int intValue = ((Integer) obj2).intValue();
                            if (!a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                                a9wpCYS2.VIhQS3();
                                break;
                            } else {
                                uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                                msyZfDThs.whjgU.getClass();
                                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                    a9wpCYS2.ETXmI(kJ6awnFR5);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                                String str = pzse202.f6rOkeW;
                                boolean z2 = pzse202.ezDzCv6;
                                PoseTrack_SOH0xex.whjgU(str, null, z2 ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262122);
                                String str2 = pzse202.ul9uLJUM;
                                if (str2 == null) {
                                    a9wpCYS2.rinpGNjq6(-1809291161);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-1809291160);
                                    PoseTrack_SOH0xex.whjgU(str2, null, z2 ? XcKdE5p6S.vnhhF08tq : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262122);
                                }
                                a9wpCYS2.VqSO4Lt(false);
                                a9wpCYS2.VqSO4Lt(true);
                                break;
                            }
                            break;
                        default:
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                            int intValue2 = ((Integer) obj2).intValue();
                            if (!a9wpCYS3.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                                a9wpCYS3.VIhQS3();
                                break;
                            } else {
                                PoseTrack_kDhNd.f6rOkeW(pzse202.whjgU, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), pzse202.ezDzCv6 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS3, 432, 0);
                                break;
                            }
                    }
                    return rHta768t;
                }
            }, a9wpCYS);
            boolean z2 = ((i3 & 14) == 4) | ((i3 & Token.DOT) == 32);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Billing_d7QC5z58(oeH2scV0n, i2, pzse20);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bXf5na.whjgU(ABtCvv, (OeH2scV0n) NypfFTf, null, EffectDef_ahYTF0COw.ABtCvv(465581936, new HZG6iE9() { // from class: ZNHWk2g
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    pZSE20 pzse202 = pzse20;
                    switch (i6) {
                        case 0:
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                            int intValue = ((Integer) obj2).intValue();
                            if (!a9wpCYS2.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                                a9wpCYS2.VIhQS3();
                                break;
                            } else {
                                uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                                msyZfDThs.whjgU.getClass();
                                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                                a9wpCYS2.WfEYtijf();
                                if (a9wpCYS2.w1oFEcp8) {
                                    a9wpCYS2.ETXmI(kJ6awnFR5);
                                } else {
                                    a9wpCYS2.tbvUv();
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                                }
                                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                                String str = pzse202.f6rOkeW;
                                boolean z22 = pzse202.ezDzCv6;
                                PoseTrack_SOH0xex.whjgU(str, null, z22 ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262122);
                                String str2 = pzse202.ul9uLJUM;
                                if (str2 == null) {
                                    a9wpCYS2.rinpGNjq6(-1809291161);
                                } else {
                                    a9wpCYS2.rinpGNjq6(-1809291160);
                                    PoseTrack_SOH0xex.whjgU(str2, null, z22 ? XcKdE5p6S.vnhhF08tq : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262122);
                                }
                                a9wpCYS2.VqSO4Lt(false);
                                a9wpCYS2.VqSO4Lt(true);
                                break;
                            }
                            break;
                        default:
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                            int intValue2 = ((Integer) obj2).intValue();
                            if (!a9wpCYS3.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                                a9wpCYS3.VIhQS3();
                                break;
                            } else {
                                PoseTrack_kDhNd.f6rOkeW(pzse202.whjgU, null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), pzse202.ezDzCv6 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS3, 432, 0);
                                break;
                            }
                    }
                    return rHta768t;
                }
            }, a9wpCYS), null, Ads_z, null, f6rOkeW2, a9wpCYS, 12585990, 340);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_aKkBB3WU(pzse20, oeH2scV0n, i, i4);
        }
    }

    public static final void UgSSdblux(FPKWETiy fPKWETiy, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-710060320);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS.HFMOOd6dn(fPKWETiy) : a9wpCYS.ADIKda(fPKWETiy) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            LandscapeIdlePanel.registerCurveCloseCallback(oeH2scV0n);
            xxxBs8 K9OlLG2 = EffectDef_merbN6e.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.v1apS(K1RHrz.UgSSdblux(xxxbs8, 1.0f), 3), XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z));
            long j = XcKdE5p6S.rGxYDgGQl;
            K9OlLG2.getClass();
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(EffectDef_merbN6e.qLct9R1Ik(a9wpCYS, androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(K9OlLG2, new APYNkonMU(j, 3))), 10.0f, XcKdE5p6S.l844Z);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            a9wpCYS.rinpGNjq6(1702341847);
            EffectDef_gcCRFU.f6rOkeW(fPKWETiy, oeH2scV0n, a9wpCYS, i2 & Token.DOT);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_p5pMSR(fPKWETiy, oeH2scV0n, xxxbs8, i, 13);
        }
    }

    public static Map UhKhm3qDn(float f, int i, int i2) {
        lzfJt10 lzfjt10 = lzfJt10.STROKE_WIDTH;
        return P70L5.VIhQS3(new DataModel_yluye(lzfjt10.getId(), Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f, lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6()))), new DataModel_yluye(lzfJt10.CAP.getId(), Float.valueOf(i)), new DataModel_yluye(lzfJt10.JOIN.getId(), Float.valueOf(i2)));
    }

    public static void VIhQS3(ByteArrayOutputStream byteArrayOutputStream, int i) {
        A05T2PMh(byteArrayOutputStream, i, 2);
    }

    public static final void VqSO4Lt(QQ2dl qQ2dl, Context context, final boolean Ads_z, final String str, final long j) {
        if (daAp3zg.ezDzCv6(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List list = (List) EffectDef_t4.ul9uLJUM.invoke(context2);
        if (list.isEmpty()) {
            return;
        }
        V4v3QFHZ v4v3QFHZ = qQ2dl.f6rOkeW;
        V4v3QFHZ v4v3QFHZ2 = qQ2dl.f6rOkeW;
        pF8d9X7 pf8d9x7 = pF8d9X7.whjgU;
        v4v3QFHZ.f6rOkeW(pf8d9x7);
        int size = list.size();
        int i = 0;
        while (i < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            v4v3QFHZ2.f6rOkeW(new IBgmF(new tnfwa(i), resolveInfo.loadLabel(packageManager).toString(), 0, new dLG4I() { // from class: mlipyExCa
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj) {
                    EffectDef_t4.l844Z.HFMOOd6dn(context2, resolveInfo, Boolean.valueOf(Ads_z), str, new daAp3zg(j));
                    ((NBD6W1) obj).close();
                    return RHta768t.f6rOkeW;
                }
            }));
            i++;
            context2 = context;
        }
        v4v3QFHZ2.f6rOkeW(pf8d9x7);
    }

    public static final String YjE2wtb2(Map map, long j, float f) {
        Set entrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            H2ruV h2ruV = (H2ruV) ((Map.Entry) obj).getValue();
            float f2 = h2ruV.f6rOkeW;
            float f3 = h2ruV.whjgU;
            if (Math.abs(f2) <= Float.MAX_VALUE && Math.abs(f3) <= Float.MAX_VALUE && Math.abs(h2ruV.ezDzCv6) <= Float.MAX_VALUE) {
                if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn((Float.floatToRawIntBits(h2ruV.f6rOkeW) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), j)) <= f) {
                    arrayList.add(obj);
                }
            }
        }
        Map.Entry entry = (Map.Entry) BVWVeKmIb.s58UT5AXy(arrayList, new pLeqNID(4, new pLeqNID(3, new dNQcGzg(j, 0))));
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static final PKZt48 efpUr() {
        PKZt48 pKZt48 = v1apS;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ColorLens", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(12.0f, 3.0f);
        HFMOOd6dn2.l844Z(-4.97f, TimelineKeyframeEngine.ezDzCv6, -9.0f, 4.03f, -9.0f, 9.0f);
        HFMOOd6dn2.ETXmI(4.03f, 9.0f, 9.0f, 9.0f);
        HFMOOd6dn2.l844Z(0.83f, TimelineKeyframeEngine.ezDzCv6, 1.5f, -0.67f, 1.5f, -1.5f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.39f, -0.15f, -0.74f, -0.39f, -1.01f);
        HFMOOd6dn2.l844Z(-0.23f, -0.26f, -0.38f, -0.61f, -0.38f, -0.99f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        HFMOOd6dn2.pCMOplmOO(16.0f, 16.0f);
        HFMOOd6dn2.l844Z(2.76f, TimelineKeyframeEngine.ezDzCv6, 5.0f, -2.24f, 5.0f, -5.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -4.42f, -4.03f, -8.0f, -9.0f, -8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(6.5f, 12.0f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, -0.67f, -1.5f, -1.5f);
        HFMOOd6dn2.QVd7WzeM(5.67f, 9.0f, 6.5f, 9.0f);
        HFMOOd6dn2.QVd7WzeM(8.0f, 9.67f, 8.0f, 10.5f);
        HFMOOd6dn2.QVd7WzeM(7.33f, 12.0f, 6.5f, 12.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(9.5f, 8.0f);
        HFMOOd6dn2.ul9uLJUM(8.67f, 8.0f, 8.0f, 7.33f, 8.0f, 6.5f);
        HFMOOd6dn2.QVd7WzeM(8.67f, 5.0f, 9.5f, 5.0f);
        HFMOOd6dn2.ETXmI(1.5f, 0.67f, 1.5f, 1.5f);
        HFMOOd6dn2.QVd7WzeM(10.33f, 8.0f, 9.5f, 8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.5f, 8.0f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, -0.67f, -1.5f, -1.5f);
        HFMOOd6dn2.QVd7WzeM(13.67f, 5.0f, 14.5f, 5.0f);
        HFMOOd6dn2.ETXmI(1.5f, 0.67f, 1.5f, 1.5f);
        HFMOOd6dn2.QVd7WzeM(15.33f, 8.0f, 14.5f, 8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.5f, 12.0f);
        HFMOOd6dn2.l844Z(-0.83f, TimelineKeyframeEngine.ezDzCv6, -1.5f, -0.67f, -1.5f, -1.5f);
        HFMOOd6dn2.QVd7WzeM(16.67f, 9.0f, 17.5f, 9.0f);
        HFMOOd6dn2.ETXmI(1.5f, 0.67f, 1.5f, 1.5f);
        HFMOOd6dn2.ETXmI(-0.67f, 1.5f, -1.5f, 1.5f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        v1apS = whjgU2;
        return whjgU2;
    }

    public static final Graphics_YU2hfiI ezDzCv6(Graphics_d1CbL d1cbl) {
        Canvas canvas = Graphics_Huh3c.f6rOkeW;
        Graphics_YU2hfiI yU2hfiI = new Graphics_YU2hfiI();
        yU2hfiI.f6rOkeW = new Canvas(EffectDef_wMIEmhTEE.M2b6zB(d1cbl));
        return yU2hfiI;
    }

    public static final void f6rOkeW(boolean Ads_z, OeH2scV0n oeH2scV0n, List list, List list2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        list.getClass();
        list2.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(645150030);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(list2) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            bXf5na.f6rOkeW(Ads_z, oeH2scV0n, androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(Ag92vGOx1.f6rOkeW, XcKdE5p6S.QVd7WzeM, EffectDef_vg0.l844Z), 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(2065541769, new Graphics_aQLJ5IA((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW), list2, dlg4i, list, PoseTrack_fr1.QVd7WzeM(a9wpCYS)), a9wpCYS), a9wpCYS, (i2 & 14) | 432, 2040);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_e1hDne(Ads_z, oeH2scV0n, list, list2, dlg4i, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0ba0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0bad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static I3PlEqzb5 j8bBm6Bc(wrznDVW wrzndvw, hykPaUvU hykpauvu, long j, Timeline_DK9QFO dk9qfo, c1mDCdi27 c1mdcdi27, PoseTrack_rr7SV rr7sv) {
        I3PlEqzb5 i3PlEqzb5;
        float f;
        iSrlW8ZYG isrlw8zyg;
        float f2;
        boolean Ads_z;
        dqe5KkZ dqe5kkz;
        HpA4EkJv hpA4EkJv;
        HpA4EkJv hpA4EkJv2;
        dqe5KkZ dqe5kkz2;
        float f3;
        XCDBAfzn xCDBAfzn;
        float f4;
        dqe5KkZ dqe5kkz3;
        dqe5KkZ dqe5kkz4;
        boolean z2;
        etFoia etfoia;
        boolean z3;
        float f5;
        float f6;
        float UI_f7;
        boolean Ads_z4;
        List ChGta;
        BR5hKZl9 bR5hKZl9 = (BR5hKZl9) new PoseTrack_IBowIUW(hykpauvu, 2, (Object) null).invoke(wrzndvw, Long.valueOf(j));
        BR5hKZl9 bR5hKZl92 = wrzndvw.ul9uLJUM;
        boolean z5 = bR5hKZl92 instanceof dqe5KkZ;
        iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
        if (z5) {
            dqe5KkZ dqe5kkz5 = (dqe5KkZ) bR5hKZl92;
            float f8 = dqe5kkz5.l844Z;
            dqe5KkZ dqe5kkz6 = bR5hKZl9 instanceof dqe5KkZ ? (dqe5KkZ) bR5hKZl9 : null;
            if (dqe5kkz6 == null) {
                dqe5kkz6 = dqe5kkz5;
            }
            float Ads_f9 = dqe5kkz6.l844Z;
            float f10 = dqe5kkz6.UgSSdblux;
            yToyNaXI ytoynaxi = dqe5kkz6.f6rOkeW;
            if (Ads_f9 > TimelineKeyframeEngine.ezDzCv6 && f10 > TimelineKeyframeEngine.ezDzCv6) {
                float f11 = Ads_f9 / 2.0f;
                float f12 = f10 / 2.0f;
                float min = Math.min(Ads_f9, f10);
                if (Ads_f9 == Ads_f9 && f10 == f10) {
                    i3PlEqzb5 = null;
                    f3 = Ads_f9;
                    dqe5kkz2 = dqe5kkz6;
                } else {
                    dqe5KkZ dqe5kkz7 = dqe5kkz6;
                    dqe5kkz6 = dqe5KkZ.f6rOkeW(dqe5kkz7, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f10, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8143);
                    i3PlEqzb5 = null;
                    dqe5kkz2 = dqe5kkz7;
                    f3 = Ads_f9;
                }
                List ul9uLJUM2 = MmrCFq.ul9uLJUM(ytoynaxi);
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ul9uLJUM2, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (Object obj : ul9uLJUM2) {
                    linkedHashMap.put(((kMVczY) obj).f6rOkeW, obj);
                }
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.DEPTH) / 100.0f, 0.05f, 0.95f);
                TjRrM3 tjRrM3 = TjRrM3.ANGLE;
                f = f8;
                isrlw8zyg = isrlw8zyg2;
                double ul9uLJUM3 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, tjRrM3) * 3.141592653589793d) / 180.0d;
                XCDBAfzn xCDBAfzn2 = new XCDBAfzn();
                etFoia etfoia2 = etFoia.NON_ZERO;
                switch (W3zzWZ.f6rOkeW[ytoynaxi.ordinal()]) {
                    case 1:
                        dqe5KkZ dqe5kkz8 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz8;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        Ads_z = true;
                        xCDBAfzn.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, f12);
                        xCDBAfzn.l844Z(Ads_f9, f12);
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                            hpA4EkJv = new HpA4EkJv(ChGta, etfoia, z3, 8);
                            if (hpA4EkJv != 0) {
                                if (!hpA4EkJv.ezDzCv6) {
                                    try {
                                        hpA4EkJv2 = (HpA4EkJv) rr7sv.invoke(dqe5kkz);
                                    } catch (Throwable unused) {
                                        hpA4EkJv2 = i3PlEqzb5;
                                    }
                                    if (hpA4EkJv2 != 0 && !hpA4EkJv2.f6rOkeW.isEmpty()) {
                                        hpA4EkJv = hpA4EkJv2;
                                    }
                                }
                                List list = hpA4EkJv.f6rOkeW;
                                long j2 = dqe5kkz5.whjgU;
                                float f13 = dqe5kkz5.UgSSdblux;
                                if (Ads_f9 != f || f2 != f13) {
                                    m9fuUr HyZdy = Timeline_t78RT.HyZdy(hykpauvu, wrzndvw.f6rOkeW, j, dk9qfo);
                                    list = EffectDef_wUzRf.tGbU5au(list, (f - Ads_f9) * HyZdy.HFMOOd6dn, (f13 - f2) * HyZdy.pCMOplmOO);
                                }
                                List list2 = list;
                                boolean z6 = dqe5kkz5.f6rOkeW == yToyNaXI.LINE ? Ads_z : false;
                                float f14 = dqe5kkz5.ul9uLJUM;
                                if (z6) {
                                    f14 = f14 >= 2.0f ? f14 : 2.0f;
                                }
                                p6aM5 p6am5 = z6 ? i3PlEqzb5 : dqe5kkz5.yzolvGg;
                                boolean z7 = z6;
                                float f15 = dqe5kkz5.l844Z;
                                float f16 = dqe5kkz5.UgSSdblux;
                                long j3 = z7 ? 0L : j2;
                                if (!z7) {
                                    j2 = dqe5kkz5.ezDzCv6;
                                }
                                I3SCFW i3scfw = new I3SCFW(list2, f15, f16, j3, j2, hpA4EkJv.whjgU, UhKhm3qDn(f14, 0, 0), p6am5, false, 768);
                                ArrayList arrayList = BF09FfRF7.f6rOkeW;
                                String f6rOkeW2 = BF09FfRF7.f6rOkeW(TjRrM3.STROKE);
                                wrznDVW LjzdkTaiR2 = LjzdkTaiR(wrzndvw, i3scfw, wrzndvw.whjgU);
                                ArrayList arrayList2 = BF09FfRF7.f6rOkeW;
                                ArrayList arrayList3 = new ArrayList();
                                int size = arrayList2.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    if (!EffectDef_kpF3wsvz.efpUr((String) obj2, f6rOkeW2)) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList UwABhz = BVWVeKmIb.UwABhz(p6am5 == 0 ? m89cWBg3t.f6rOkeW : isrlw8zyg, arrayList3);
                                int i2 = OHhjxRwm.f6rOkeW;
                                break;
                            }
                        }
                        break;
                    case 2:
                    case 3:
                        dqe5KkZ dqe5kkz9 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz9;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        Ads_z = true;
                        float ul9uLJUM4 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.CORNER);
                        float f17 = min / 2.0f;
                        if (ul9uLJUM4 > f17) {
                            ul9uLJUM4 = f17;
                        }
                        BitmapEffectRenderer_Merged.pCMOplmOO(xCDBAfzn, Ads_f9, f2, ul9uLJUM4);
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 4:
                        dqe5KkZ dqe5kkz10 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz10;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        Ads_z = true;
                        xCDBAfzn.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f2);
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 5:
                        dqe5KkZ dqe5kkz11 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz11;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        Ads_z = true;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.TIP) / 100.0f) * Ads_f9, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f2, TimelineKeyframeEngine.ezDzCv6, f2);
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 6:
                        dqe5KkZ dqe5kkz12 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz12;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float ul9uLJUM5 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.TIP) / 100.0f) * f2;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, f11, TimelineKeyframeEngine.ezDzCv6, Ads_f9, ul9uLJUM5, f11, f2, TimelineKeyframeEngine.ezDzCv6, ul9uLJUM5);
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 7:
                        dqe5KkZ dqe5kkz13 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz13;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 3, 64);
                        for (int i3 = 0; i3 < Nz1TwXGk; i3++) {
                            double d = (((i3 * 2) * 3.141592653589793d) / Nz1TwXGk) - 1.5707963267948966d;
                            float l844Z2 = BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, 1.0f, d);
                            float UgSSdblux2 = BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, 1.0f, d);
                            if (i3 == 0) {
                                xCDBAfzn.UgSSdblux(l844Z2, UgSSdblux2);
                            } else {
                                xCDBAfzn.l844Z(l844Z2, UgSSdblux2);
                            }
                        }
                        xCDBAfzn.whjgU();
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 8:
                        dqe5KkZ dqe5kkz14 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz14;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float f18 = f11;
                        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 3, 64);
                        int i4 = Nz1TwXGk2 * 2;
                        int i5 = 0;
                        while (i5 < i4) {
                            float f19 = i5 % 2 == 0 ? 1.0f : j8bBm6Bc;
                            float f20 = j8bBm6Bc;
                            double d2 = ((i5 * 3.141592653589793d) / Nz1TwXGk2) - 1.5707963267948966d;
                            if (i5 == 0) {
                                f4 = f18;
                                xCDBAfzn.UgSSdblux(BitmapEffectRenderer_Merged.l844Z(f18, f18, ul9uLJUM3, f19, d2), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f19, d2));
                            } else {
                                f4 = f18;
                                xCDBAfzn.l844Z(BitmapEffectRenderer_Merged.l844Z(f18, f4, ul9uLJUM3, f19, d2), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f19, d2));
                            }
                            i5++;
                            j8bBm6Bc = f20;
                            f18 = f4;
                        }
                        xCDBAfzn.whjgU();
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 9:
                        dqe5KkZ dqe5kkz15 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz15;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float f21 = Ads_f9 * j8bBm6Bc * 0.5f;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, f21, TimelineKeyframeEngine.ezDzCv6, Ads_f9 - f21, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f2, TimelineKeyframeEngine.ezDzCv6, f2);
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 10:
                        dqe5KkZ dqe5kkz16 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz16;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float f22 = Ads_f9 * j8bBm6Bc * 0.5f;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, f22, TimelineKeyframeEngine.ezDzCv6, Ads_f9, TimelineKeyframeEngine.ezDzCv6, Ads_f9 - f22, f2, TimelineKeyframeEngine.ezDzCv6, f2);
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 11:
                        dqe5KkZ dqe5kkz17 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz17;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float f23 = (1.0f - j8bBm6Bc) / 2.0f;
                        float f24 = Ads_f9 * f23;
                        float f25 = 1.0f - f23;
                        float f26 = Ads_f9 * f25;
                        float f27 = f2 * f23;
                        float f28 = f2 * f25;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, f24, TimelineKeyframeEngine.ezDzCv6, f26, TimelineKeyframeEngine.ezDzCv6, f26, f27, Ads_f9, f27, Ads_f9, f28, f26, f28, f26, f2, f24, f2, f24, f28, TimelineKeyframeEngine.ezDzCv6, f28, TimelineKeyframeEngine.ezDzCv6, f27, f24, f27);
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 12:
                        dqe5KkZ dqe5kkz18 = dqe5kkz2;
                        Ads_f9 = f3;
                        dqe5kkz = dqe5kkz18;
                        xCDBAfzn = xCDBAfzn2;
                        f2 = f10;
                        float j8bBm6Bc2 = Ads_f9 - EffectDef_p54LN8d.j8bBm6Bc((BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.HEAD) / 100.0f) * Ads_f9, 1.0f > Ads_f9 ? Ads_f9 : 1.0f, Ads_f9);
                        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.SHAFT) / 100.0f) * f2, 1.0f > f2 ? f2 : 1.0f, f2) / 2.0f;
                        float f29 = f12 - j8bBm6Bc3;
                        float f30 = j8bBm6Bc3 + f12;
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, TimelineKeyframeEngine.ezDzCv6, f29, j8bBm6Bc2, f29, j8bBm6Bc2, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f12, j8bBm6Bc2, f2, j8bBm6Bc2, f30, TimelineKeyframeEngine.ezDzCv6, f30);
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 13:
                        float f31 = f10 * j8bBm6Bc * 0.625f;
                        xCDBAfzn2.UgSSdblux(f11, f31);
                        float f32 = 0.25f * f3;
                        float f33 = f10 * 0.35f;
                        xCDBAfzn2.ezDzCv6(f11 - f32, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f33);
                        float f34 = f10 * 0.6f;
                        float f35 = f10 * 0.85f;
                        xCDBAfzn2.ezDzCv6(TimelineKeyframeEngine.ezDzCv6, f34, f11, f35, f11, f10);
                        f2 = f10;
                        float f36 = f3;
                        float f37 = f3;
                        dqe5kkz = dqe5kkz2;
                        xCDBAfzn2.ezDzCv6(f11, f35, f37, f34, f36, f33);
                        Ads_f9 = f37;
                        xCDBAfzn2.ezDzCv6(Ads_f9, TimelineKeyframeEngine.ezDzCv6, f11 + f32, TimelineKeyframeEngine.ezDzCv6, f11, f31);
                        xCDBAfzn = xCDBAfzn2;
                        xCDBAfzn.whjgU();
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 14:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz3 = dqe5kkz2;
                        float ul9uLJUM6 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.THICKNESS) / 100.0f) * min;
                        float f38 = (min / 2.0f) - 0.5f;
                        float f39 = f38 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f38;
                        if (ul9uLJUM6 > f39) {
                            ul9uLJUM6 = f39;
                        }
                        etfoia2 = etFoia.EVEN_ODD;
                        xCDBAfzn.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f10);
                        xCDBAfzn.HFMOOd6dn(ul9uLJUM6, ul9uLJUM6, f3 - ul9uLJUM6, f10 - ul9uLJUM6);
                        Ads_f9 = f3;
                        f2 = f10;
                        z2 = false;
                        etfoia = etfoia2;
                        dqe5kkz = dqe5kkz3;
                        z3 = true;
                        Ads_z = true;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 15:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz4 = dqe5kkz2;
                        float ul9uLJUM7 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.SWEEP);
                        float ul9uLJUM8 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, tjRrM3) - 90.0f;
                        if (ul9uLJUM7 >= 359.9f) {
                            xCDBAfzn.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f10);
                        } else {
                            xCDBAfzn.UgSSdblux(f11, f12);
                            xCDBAfzn.f6rOkeW(f11, f12, f11, f12, (ul9uLJUM8 * 3.141592653589793d) / 180.0d, (ul9uLJUM7 * 3.141592653589793d) / 180.0d, false);
                            xCDBAfzn.whjgU();
                        }
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 16:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz3 = dqe5kkz2;
                        float ul9uLJUM9 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.THICKNESS) / 100.0f) * min;
                        float f40 = (min / 2.0f) - 0.5f;
                        if (f40 < TimelineKeyframeEngine.ezDzCv6) {
                            f40 = TimelineKeyframeEngine.ezDzCv6;
                        }
                        if (ul9uLJUM9 > f40) {
                            ul9uLJUM9 = f40;
                        }
                        float ul9uLJUM10 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.SWEEP);
                        float ul9uLJUM11 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, tjRrM3) - 90.0f;
                        if (ul9uLJUM10 >= 359.9f) {
                            etfoia2 = etFoia.EVEN_ODD;
                            xCDBAfzn.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f10);
                            xCDBAfzn.HFMOOd6dn(ul9uLJUM9, ul9uLJUM9, f3 - ul9uLJUM9, f10 - ul9uLJUM9);
                        } else {
                            double d3 = (ul9uLJUM11 * 3.141592653589793d) / 180.0d;
                            double d4 = (ul9uLJUM10 * 3.141592653589793d) / 180.0d;
                            xCDBAfzn.f6rOkeW(f11, f12, f11, f12, d3, d4, true);
                            xCDBAfzn.f6rOkeW(f11, f12, f11 - ul9uLJUM9, f12 - ul9uLJUM9, d3 + d4, -d4, false);
                            xCDBAfzn = xCDBAfzn;
                            xCDBAfzn.whjgU();
                        }
                        Ads_f9 = f3;
                        f2 = f10;
                        z2 = false;
                        etfoia = etfoia2;
                        dqe5kkz = dqe5kkz3;
                        z3 = true;
                        Ads_z = true;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 17:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz3 = dqe5kkz2;
                        float f41 = f11;
                        float f42 = f12;
                        int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 3, 32);
                        double d5 = 6.283185307179586d / Nz1TwXGk3;
                        double d6 = 0.25d * d5;
                        double d7 = 0.09d * d5;
                        float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(1.0f - (j8bBm6Bc * 0.5f), 0.3f, 0.95f);
                        etfoia2 = etFoia.EVEN_ODD;
                        int i6 = 0;
                        while (i6 < Nz1TwXGk3) {
                            int i7 = Nz1TwXGk3;
                            double d8 = (i6 * d5) - 1.5707963267948966d;
                            double Ads_d9 = d8 - d6;
                            if (i6 == 0) {
                                float f43 = f42;
                                f5 = f43;
                                xCDBAfzn.UgSSdblux(BitmapEffectRenderer_Merged.l844Z(f41, f41, ul9uLJUM3, j8bBm6Bc4, Ads_d9), BitmapEffectRenderer_Merged.UgSSdblux(f43, f42, ul9uLJUM3, j8bBm6Bc4, Ads_d9));
                                f6 = j8bBm6Bc4;
                            } else {
                                f5 = f42;
                                f6 = j8bBm6Bc4;
                                xCDBAfzn.l844Z(BitmapEffectRenderer_Merged.l844Z(f41, f41, ul9uLJUM3, j8bBm6Bc4, Ads_d9), BitmapEffectRenderer_Merged.UgSSdblux(f5, f5, ul9uLJUM3, j8bBm6Bc4, Ads_d9));
                            }
                            double Graphics_d10 = Ads_d9 + d7;
                            xCDBAfzn.l844Z(BitmapEffectRenderer_Merged.l844Z(f41, f41, ul9uLJUM3, 1.0f, Graphics_d10), BitmapEffectRenderer_Merged.UgSSdblux(f5, f5, ul9uLJUM3, 1.0f, Graphics_d10));
                            double UI_d11 = d8 + d6;
                            double d12 = UI_d11 - d7;
                            xCDBAfzn.l844Z(BitmapEffectRenderer_Merged.l844Z(f41, f41, ul9uLJUM3, 1.0f, d12), BitmapEffectRenderer_Merged.UgSSdblux(f5, f5, ul9uLJUM3, 1.0f, d12));
                            float f44 = f41;
                            j8bBm6Bc4 = f6;
                            float l844Z3 = BitmapEffectRenderer_Merged.l844Z(f44, f41, ul9uLJUM3, j8bBm6Bc4, UI_d11);
                            float f45 = f5;
                            xCDBAfzn.l844Z(l844Z3, BitmapEffectRenderer_Merged.UgSSdblux(f45, f5, ul9uLJUM3, j8bBm6Bc4, UI_d11));
                            i6++;
                            Nz1TwXGk3 = i7;
                            f41 = f44;
                            f42 = f45;
                        }
                        float f46 = f42;
                        float f47 = f41;
                        xCDBAfzn.whjgU();
                        float ul9uLJUM12 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.HUB) / 100.0f) * j8bBm6Bc4;
                        if (ul9uLJUM12 > 0.01f) {
                            float f48 = f47 * ul9uLJUM12;
                            float f49 = f46 * ul9uLJUM12;
                            xCDBAfzn.HFMOOd6dn(f47 - f48, f46 - f49, f48 + f47, f46 + f49);
                        }
                        Ads_f9 = f3;
                        f2 = f10;
                        z2 = false;
                        etfoia = etfoia2;
                        dqe5kkz = dqe5kkz3;
                        z3 = true;
                        Ads_z = true;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 18:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz4 = dqe5kkz2;
                        int Nz1TwXGk4 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 3, 32);
                        double d13 = 6.283185307179586d / Nz1TwXGk4;
                        float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, 0.05f, 0.9f);
                        float whjgU2 = v9PYFr2V.whjgU(1.0f, j8bBm6Bc5, 0.55f, j8bBm6Bc5);
                        int Ads_i8 = 0;
                        while (Ads_i8 < Nz1TwXGk4) {
                            double d14 = (Ads_i8 * d13) - 1.5707963267948966d;
                            double d15 = d13 / 2.0d;
                            double d16 = d14 - d15;
                            double d17 = d14 + d15;
                            if (Ads_i8 == 0) {
                                float f50 = j8bBm6Bc5;
                                UI_f7 = f50;
                                xCDBAfzn.UgSSdblux(BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f50, d16), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f50, d16));
                            } else {
                                UI_f7 = j8bBm6Bc5;
                            }
                            float f51 = whjgU2;
                            float l844Z4 = BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f51, d16);
                            float UgSSdblux3 = BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f51, d16);
                            double d18 = d13 * 0.42d;
                            double d19 = d14 - d18;
                            xCDBAfzn.ezDzCv6(l844Z4, UgSSdblux3, BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, 1.0f, d19), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, 1.0f, d19), BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, 1.0f, d14), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, 1.0f, d14));
                            double d20 = d14 + d18;
                            float l844Z5 = BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, 1.0f, d20);
                            float UgSSdblux4 = BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, 1.0f, d20);
                            float l844Z6 = BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f51, d17);
                            float UgSSdblux5 = BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f51, d17);
                            float f52 = UI_f7;
                            xCDBAfzn.ezDzCv6(l844Z5, UgSSdblux4, l844Z6, UgSSdblux5, BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f52, d17), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, f52, d17));
                            Ads_i8++;
                            whjgU2 = f51;
                            j8bBm6Bc5 = f52;
                        }
                        xCDBAfzn.whjgU();
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 19:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz4 = dqe5kkz2;
                        int Nz1TwXGk5 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 3, 48);
                        double d21 = 6.283185307179586d / Nz1TwXGk5;
                        double UI_d22 = d21 / 2.0d;
                        float j8bBm6Bc6 = 1.0f - EffectDef_p54LN8d.j8bBm6Bc(Math.min(j8bBm6Bc * 0.35f, ((float) Math.sin(UI_d22)) * 1.05f), 0.02f, 0.45f);
                        float cos = 2.0f - (j8bBm6Bc6 * ((float) Math.cos(UI_d22)));
                        if (cos < j8bBm6Bc6) {
                            cos = j8bBm6Bc6;
                        }
                        float f53 = f12;
                        float f54 = j8bBm6Bc6;
                        xCDBAfzn.UgSSdblux(BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, j8bBm6Bc6, -1.5707963267948966d), BitmapEffectRenderer_Merged.UgSSdblux(f12, f12, ul9uLJUM3, j8bBm6Bc6, -1.5707963267948966d));
                        int UI_i9 = 0;
                        while (UI_i9 < Nz1TwXGk5) {
                            double d23 = (UI_i9 * d21) - 1.5707963267948966d;
                            double d24 = d23 + UI_d22;
                            float f55 = cos;
                            float l844Z7 = BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f55, d24);
                            float UgSSdblux6 = BitmapEffectRenderer_Merged.UgSSdblux(f53, f53, ul9uLJUM3, f55, d24);
                            double d25 = d23 + d21;
                            float f56 = f54;
                            float f57 = f53;
                            xCDBAfzn.pCMOplmOO(l844Z7, UgSSdblux6, BitmapEffectRenderer_Merged.l844Z(f11, f11, ul9uLJUM3, f56, d25), BitmapEffectRenderer_Merged.UgSSdblux(f57, f53, ul9uLJUM3, f56, d25));
                            UI_i9++;
                            f53 = f57;
                            cos = f55;
                            f54 = f56;
                        }
                        xCDBAfzn.whjgU();
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 20:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5KkZ dqe5kkz19 = dqe5kkz2;
                        float f58 = 0.78f * f10;
                        float ul9uLJUM13 = BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.CORNER);
                        float min2 = Math.min(f3, f58) / 2.0f;
                        if (ul9uLJUM13 > min2) {
                            ul9uLJUM13 = min2;
                        }
                        float j8bBm6Bc7 = EffectDef_p54LN8d.j8bBm6Bc(((BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.TIP) / 100.0f) - 0.5f) * f3, (-f3) * 0.22f, f3 * 0.52f);
                        float f59 = (f3 * 0.22f) + j8bBm6Bc7;
                        float f60 = (f3 * 0.3f) + j8bBm6Bc7;
                        float f61 = (0.48f * f3) + j8bBm6Bc7;
                        float f62 = f58 - 1.0f;
                        float f63 = f10 - f62;
                        float f64 = f63 > TimelineKeyframeEngine.ezDzCv6 ? 1.0f / f63 : 1.0f;
                        float whjgU3 = v9PYFr2V.whjgU(f60, f59, f64, f59);
                        float whjgU4 = v9PYFr2V.whjgU(f60, f61, f64, f61);
                        if (f63 > 1.0f && whjgU3 >= ul9uLJUM13) {
                            float f65 = f3 - ul9uLJUM13;
                            if (whjgU4 <= f65) {
                                if (ul9uLJUM13 <= TimelineKeyframeEngine.ezDzCv6) {
                                    BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, TimelineKeyframeEngine.ezDzCv6, f3, f58, whjgU4, f58, f60, f10, whjgU3, f58, TimelineKeyframeEngine.ezDzCv6, f58);
                                } else {
                                    xCDBAfzn.UgSSdblux(ul9uLJUM13, TimelineKeyframeEngine.ezDzCv6);
                                    xCDBAfzn.l844Z(f65, TimelineKeyframeEngine.ezDzCv6);
                                    float f66 = ul9uLJUM13;
                                    xCDBAfzn.f6rOkeW(f65, f66, ul9uLJUM13, ul9uLJUM13, -1.5707963267948966d, 1.5707963267948966d, false);
                                    float f67 = f58 - f66;
                                    xCDBAfzn.l844Z(f3, f67);
                                    xCDBAfzn.f6rOkeW(f65, f67, f66, f66, 0.0d, 1.5707963267948966d, false);
                                    xCDBAfzn.l844Z(whjgU4, f58);
                                    xCDBAfzn.l844Z(f60, f10);
                                    xCDBAfzn.l844Z(whjgU3, f58);
                                    xCDBAfzn.l844Z(f66, f58);
                                    xCDBAfzn.f6rOkeW(f66, f67, f66, f66, 1.5707963267948966d, 1.5707963267948966d, false);
                                    xCDBAfzn.l844Z(TimelineKeyframeEngine.ezDzCv6, f66);
                                    xCDBAfzn.f6rOkeW(f66, f66, f66, f66, 3.141592653589793d, 1.5707963267948966d, false);
                                    xCDBAfzn.whjgU();
                                }
                                Ads_z4 = true;
                                z3 = Ads_z4;
                                Ads_f9 = f3;
                                f2 = f10;
                                z2 = false;
                                etfoia = etfoia2;
                                dqe5kkz = dqe5kkz19;
                                Ads_z = true;
                                xCDBAfzn.ul9uLJUM(z2);
                                ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                                if (!ChGta.isEmpty()) {
                                }
                            }
                        }
                        BitmapEffectRenderer_Merged.pCMOplmOO(xCDBAfzn, f3, f58, ul9uLJUM13);
                        BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, f59, f62, f61, f62, f60, f10);
                        Ads_z4 = false;
                        z3 = Ads_z4;
                        Ads_f9 = f3;
                        f2 = f10;
                        z2 = false;
                        etfoia = etfoia2;
                        dqe5kkz = dqe5kkz19;
                        Ads_z = true;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 21:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz4 = dqe5kkz2;
                        float ul9uLJUM14 = ((BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.TIP) / 100.0f) - 0.5f) * 0.8f;
                        float[] fArr = {0.55f, TimelineKeyframeEngine.ezDzCv6, 0.16f, 0.56f, 0.44f, 0.56f, 0.34f, 1.0f, 0.86f, 0.42f, 0.56f, 0.42f, 0.8f, TimelineKeyframeEngine.ezDzCv6};
                        float f68 = fArr[0];
                        float f69 = fArr[1];
                        xCDBAfzn.UgSSdblux((((1.0f - f69) * ul9uLJUM14) + f68) * f3, f69 * f10);
                        int i10 = 2;
                        for (int i11 = 14; i10 < i11; i11 = 14) {
                            float f70 = fArr[i10];
                            float f71 = fArr[i10 + 1];
                            xCDBAfzn.l844Z((((1.0f - f71) * ul9uLJUM14) + f70) * f3, f71 * f10);
                            i10 += 2;
                        }
                        xCDBAfzn.whjgU();
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 22:
                        xCDBAfzn = xCDBAfzn2;
                        dqe5kkz4 = dqe5kkz2;
                        int Nz1TwXGk6 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 1, 16);
                        float j8bBm6Bc8 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc * f10, 2.0f > f10 ? f10 : 2.0f, f10);
                        float f72 = (f10 - j8bBm6Bc8) / 2.0f;
                        if (f72 < TimelineKeyframeEngine.ezDzCv6) {
                            f72 = 0.0f;
                        }
                        float f73 = Nz1TwXGk6;
                        float f74 = (f3 / f73) * 0.16f;
                        if (f72 > f74) {
                            f72 = f74;
                        }
                        float ul9uLJUM15 = (BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.AMPLITUDE) / 100.0f) * f72;
                        float f75 = j8bBm6Bc8 / 2.0f;
                        float f76 = f12 - f75;
                        float f77 = f12 + f75;
                        if (ul9uLJUM15 < 0.001f) {
                            BitmapEffectRenderer_Merged.HFMOOd6dn(xCDBAfzn, TimelineKeyframeEngine.ezDzCv6, f76, f3, f76, f3, f77, TimelineKeyframeEngine.ezDzCv6, f77);
                        } else {
                            float f78 = f3 / (f73 * 2.0f);
                            int i12 = Nz1TwXGk6 * 2;
                            ArrayList arrayList4 = new ArrayList(i12 + 1);
                            float f79 = (-f78) / 2.0f;
                            float f80 = -ul9uLJUM15;
                            float f81 = 0.36338025f * f78;
                            float f82 = f79 + f78;
                            arrayList4.add(SEssj.whjgU((SEssj) new SEssj(f79, f80, f79 + f81, f80, f82 - f81, ul9uLJUM15, f82, ul9uLJUM15).l844Z(0.5f).AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 252));
                            int i13 = i12 - 1;
                            float f83 = f78 / 2.0f;
                            int i14 = 0;
                            float f84 = ul9uLJUM15;
                            while (i14 < i13) {
                                float f85 = -f84;
                                float f86 = f83 + f78;
                                arrayList4.add(new SEssj(f83, f84, f83 + f81, f84, f86 - f81, f85, f86, f85));
                                i14++;
                                f84 = f85;
                                f83 = f86;
                            }
                            float f87 = -f84;
                            float f88 = f83 + f78;
                            arrayList4.add(SEssj.whjgU((SEssj) new SEssj(f83, f84, f83 + f81, f84, f88 - f81, f87, f88, f87).l844Z(0.5f).ADIKda, f3, TimelineKeyframeEngine.ezDzCv6, 63));
                            xCDBAfzn.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, f76);
                            int size2 = arrayList4.size();
                            int i15 = 0;
                            while (i15 < size2) {
                                Object obj3 = arrayList4.get(i15);
                                i15++;
                                SEssj sEssj = (SEssj) obj3;
                                float f89 = sEssj.f6rOkeW;
                                float Ads_f90 = sEssj.whjgU + f76;
                                float f91 = sEssj.ezDzCv6;
                                float f92 = sEssj.ul9uLJUM + f76;
                                float f93 = sEssj.l844Z;
                                int i16 = size2;
                                float f94 = sEssj.UgSSdblux + f76;
                                float f95 = sEssj.HFMOOd6dn;
                                float f96 = sEssj.pCMOplmOO + f76;
                                xCDBAfzn.l844Z(f89, Ads_f90);
                                if (f91 == f89 && f92 == Ads_f90 && f93 == f95 && f94 == f96) {
                                    xCDBAfzn.l844Z(f95, f96);
                                } else {
                                    XCDBAfzn xCDBAfzn3 = xCDBAfzn;
                                    xCDBAfzn3.ezDzCv6(f91, f92, f93, f94, f95, f96);
                                    xCDBAfzn = xCDBAfzn3;
                                }
                                size2 = i16;
                            }
                            xCDBAfzn.l844Z(f3, f77);
                            int size3 = arrayList4.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i17 = size3 - 1;
                                    SEssj sEssj2 = (SEssj) arrayList4.get(size3);
                                    float f97 = sEssj2.f6rOkeW;
                                    float f98 = sEssj2.whjgU + f77;
                                    float f99 = sEssj2.ezDzCv6;
                                    float f100 = sEssj2.ul9uLJUM + f77;
                                    float f101 = sEssj2.l844Z;
                                    float f102 = sEssj2.UgSSdblux + f77;
                                    float f103 = sEssj2.HFMOOd6dn;
                                    float f104 = sEssj2.pCMOplmOO + f77;
                                    xCDBAfzn.l844Z(f103, f104);
                                    if (f101 == f103 && f102 == f104 && f99 == f97 && f100 == f98) {
                                        xCDBAfzn.l844Z(f97, f98);
                                    } else {
                                        XCDBAfzn xCDBAfzn4 = xCDBAfzn;
                                        xCDBAfzn4.ezDzCv6(f101, f102, f99, f100, f97, f98);
                                        xCDBAfzn = xCDBAfzn4;
                                    }
                                    if (i17 >= 0) {
                                        size3 = i17;
                                    }
                                }
                            }
                            xCDBAfzn.whjgU();
                        }
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    case 23:
                        int Nz1TwXGk7 = EffectDef_p54LN8d.Nz1TwXGk((int) BitmapEffectRenderer_Merged.ul9uLJUM(linkedHashMap, dqe5kkz6, TjRrM3.POINTS), 2, 16);
                        float j8bBm6Bc9 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc * 0.35f, 0.02f, 0.4f);
                        int i18 = Nz1TwXGk7 + 1;
                        int Nz1TwXGk8 = EffectDef_p54LN8d.Nz1TwXGk(i18 * 6, 18, Token.CATCH);
                        double d26 = 6.283185307179586d / Nz1TwXGk8;
                        float[] fArr2 = new float[Nz1TwXGk8];
                        float[] fArr3 = new float[Nz1TwXGk8];
                        float[] fArr4 = new float[Nz1TwXGk8];
                        float[] fArr5 = new float[Nz1TwXGk8];
                        int i19 = 0;
                        while (i19 < Nz1TwXGk8) {
                            dqe5KkZ dqe5kkz20 = dqe5kkz2;
                            float[] fArr6 = fArr4;
                            double d27 = (i19 * d26) - 1.5707963267948966d;
                            int i20 = i19;
                            float[] fArr7 = fArr3;
                            double d28 = j8bBm6Bc9;
                            double d29 = Nz1TwXGk7;
                            double d30 = d29 * d27;
                            int DataModel_i21 = Nz1TwXGk7;
                            double d31 = i18;
                            double d32 = (d31 * d27) + 2.1d;
                            double d33 = d28 + 1.0d;
                            double sin = ((((Math.sin(d32) * 0.42d) + (Math.sin(d30) * 0.58d)) * d28) + 1.0d) / d33;
                            double cos2 = (((Math.cos(d32) * (d31 * 0.42d)) + (Math.cos(d30) * (d29 * 0.58d))) * d28) / d33;
                            double d34 = d27 + ul9uLJUM3;
                            double cos3 = Math.cos(d34);
                            double sin2 = Math.sin(d34);
                            double d35 = f11;
                            fArr2[i20] = (float) x81uH1X.f6rOkeW(d35, sin, cos3, d35);
                            double d36 = f12;
                            fArr7[i20] = (float) x81uH1X.f6rOkeW(d36, sin, sin2, d36);
                            fArr6[i20] = (float) (((((cos2 * cos3) - (sin * sin2)) * d35) * d26) / 3.0d);
                            fArr5[i20] = (float) (((((sin * cos3) + (cos2 * sin2)) * d36) * d26) / 3.0d);
                            i19 = i20 + 1;
                            Nz1TwXGk7 = DataModel_i21;
                            fArr4 = fArr6;
                            fArr3 = fArr7;
                            j8bBm6Bc9 = j8bBm6Bc9;
                            dqe5kkz2 = dqe5kkz20;
                        }
                        float[] fArr8 = fArr3;
                        dqe5kkz4 = dqe5kkz2;
                        float[] fArr9 = fArr4;
                        xCDBAfzn2.UgSSdblux(fArr2[0], fArr8[0]);
                        int i22 = 0;
                        while (i22 < Nz1TwXGk8) {
                            int i23 = i22 + 1;
                            int i24 = i23 % Nz1TwXGk8;
                            float f105 = fArr2[i22] + fArr9[i22];
                            float f106 = fArr8[i22] + fArr5[i22];
                            float f107 = fArr2[i24];
                            float f108 = f107 - fArr9[i24];
                            float f109 = fArr8[i24];
                            xCDBAfzn2.ezDzCv6(f105, f106, f108, f109 - fArr5[i24], f107, f109);
                            i22 = i23;
                        }
                        xCDBAfzn = xCDBAfzn2;
                        xCDBAfzn.whjgU();
                        Ads_f9 = f3;
                        f2 = f10;
                        dqe5kkz = dqe5kkz4;
                        Ads_z = true;
                        z2 = false;
                        z3 = Ads_z;
                        etfoia = etfoia2;
                        xCDBAfzn.ul9uLJUM(z2);
                        ChGta = BVWVeKmIb.ChGta(xCDBAfzn.f6rOkeW);
                        if (!ChGta.isEmpty()) {
                        }
                        break;
                    default:
                        Analytics_hLre3N.ADIKda();
                        break;
                }
                return i3PlEqzb5;
            }
            i3PlEqzb5 = null;
            f = f8;
            isrlw8zyg = isrlw8zyg2;
            f2 = f10;
            Ads_z = true;
            dqe5kkz = dqe5kkz6;
            hpA4EkJv = i3PlEqzb5;
            if (hpA4EkJv != 0) {
            }
        } else {
            i3PlEqzb5 = null;
            if (bR5hKZl92 instanceof yNf4kkN) {
                yNf4kkN ynf4kkn = (yNf4kkN) bR5hKZl92;
                yNf4kkN ynf4kkn2 = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                yNf4kkN ynf4kkn3 = ynf4kkn2 == null ? ynf4kkn : ynf4kkn2;
                HpA4EkJv hpA4EkJv3 = (HpA4EkJv) c1mdcdi27.whjgU(wrznDVW.whjgU(wrzndvw, null, null, null, ynf4kkn3, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143), ynf4kkn3, Long.valueOf(j));
                if (hpA4EkJv3 == null || hpA4EkJv3.f6rOkeW.isEmpty()) {
                    return null;
                }
                float f110 = ynf4kkn.l844Z;
                boolean z8 = f110 > TimelineKeyframeEngine.ezDzCv6 && (ynf4kkn.ul9uLJUM >>> 24) != 0;
                return new I3PlEqzb5(LjzdkTaiR(wrzndvw, new I3SCFW(hpA4EkJv3.f6rOkeW, ynf4kkn.pCMOplmOO, ynf4kkn.ADIKda, ynf4kkn.ezDzCv6, ynf4kkn.ul9uLJUM, hpA4EkJv3.whjgU, UhKhm3qDn(z8 ? f110 * 2.75f : 0.0f, 1, 1), ynf4kkn.wZgCypW, z8, 512), pE6DD.ul9uLJUM(wrzndvw)), BVWVeKmIb.UwABhz(ynf4kkn.wZgCypW == null ? m89cWBg3t.f6rOkeW : isrlw8zyg2, MSKXjlT.f6rOkeW), isrlw8zyg2);
            }
        }
        return i3PlEqzb5;
    }

    public static byte[] jFnKp(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                Analytics_xd5R7wH.UgSSdblux(lwH0w.pCMOplmOO(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += read;
        }
        return bArr;
    }

    public static final float[] kYyJL6z(PoseTrack_gUo9vfan guo9vfan, Rm7UYhg rm7UYhg, float f, float f2, float f3) {
        guo9vfan.getClass();
        float f4 = guo9vfan.pCMOplmOO;
        float f5 = guo9vfan.HFMOOd6dn;
        rm7UYhg.getClass();
        if (f < 1.0f) {
            f = 1.0f;
        }
        return DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.LyrUgTu((f2 * f) / f3, f, rm7UYhg.f6rOkeW(f), rm7UYhg.whjgU(f, Math.max(f5, f4))), rm7UYhg.ul9uLJUM(f5, f4, f));
    }

    public static final void l844Z(final AQxJ86p36 aQxJ86p36, final Map map, final PoseTrack_gUo9vfan guo9vfan, final Rm7UYhg rm7UYhg, final float f, final String str, final xxxBs8 xxxbs8, J2DyI j2DyI, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        final Rm7UYhg rm7UYhg2;
        final String str2;
        final J2DyI j2DyI2;
        map.getClass();
        guo9vfan.getClass();
        rm7UYhg.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(1808590174);
        int i3 = (i & 6) == 0 ? (a9wpCYS.ADIKda(aQxJ86p36) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(map) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(guo9vfan) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            rm7UYhg2 = rm7UYhg;
            i3 |= a9wpCYS.HFMOOd6dn(rm7UYhg2) ? 2048 : 1024;
        } else {
            rm7UYhg2 = rm7UYhg;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            str2 = str;
            i3 |= a9wpCYS.HFMOOd6dn(str2) ? 131072 : Parser.ARGC_LIMIT;
        } else {
            str2 = str;
        }
        if ((1572864 & i) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 1048576 : 524288;
        }
        int i4 = i2 & Token.CATCH;
        if (i4 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.l844Z(j2DyI == null ? -1 : j2DyI.ordinal()) ? 8388608 : 4194304;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (4793491 & i3) != 4793490)) {
            final J2DyI j2DyI3 = i4 != 0 ? null : j2DyI;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(aQxJ86p36);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                List list = aQxJ86p36.f6rOkeW;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : list) {
                    String str3 = ((Ary37) obj3).ezDzCv6;
                    Object obj4 = linkedHashMap.get(str3);
                    if (obj4 == null) {
                        obj4 = lwH0w.rj2oTU(str3, linkedHashMap);
                    }
                    ((List) obj4).add(obj3);
                }
                a9wpCYS.IlzY9q(linkedHashMap);
                obj2 = linkedHashMap;
            }
            final Map map2 = (Map) obj2;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = Z4fwu.f6rOkeW();
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final OEaAD oEaAD = (OEaAD) NypfFTf2;
            int i5 = i3;
            boolean ADIKda2 = ((i3 & 7168) == 2048) | a9wpCYS.ADIKda(map) | a9wpCYS.ADIKda(guo9vfan) | ((i5 & 57344) == 16384) | a9wpCYS.ADIKda(aQxJ86p36) | ((i5 & 29360128) == 8388608) | a9wpCYS.ADIKda(map2) | ((i5 & 458752) == 131072) | a9wpCYS.ADIKda(oEaAD);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == obj) {
                Object obj5 = new dLG4I() { // from class: J08724
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj6) {
                        String str4;
                        ArrayList arrayList;
                        int i6;
                        vJ6fcA8 vj6fca8;
                        float f2;
                        char c;
                        long j;
                        long j2;
                        float f3;
                        J08724 j08724 = this;
                        GH189hEdB gH189hEdB = (GH189hEdB) obj6;
                        gH189hEdB.getClass();
                        float JYycKj = gH189hEdB.JYycKj(1.0f);
                        char c2 = ' ';
                        long j3 = 4294967295L;
                        List udFZ2CUi = EffectDef_b22.udFZ2CUi(aQxJ86p36, EffectDef_b22.Nz1TwXGk(map, guo9vfan, rm7UYhg2, f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))), j2DyI3, JYycKj, map2);
                        long j4 = XcKdE5p6S.nxY6Wnl;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = udFZ2CUi.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            str4 = str2;
                            if (!hasNext) {
                                break;
                            }
                            Object next = it.next();
                            if (!EffectDef_kpF3wsvz.efpUr(((vJ6fcA8) next).f6rOkeW, str4)) {
                                arrayList2.add(next);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj7 : udFZ2CUi) {
                            if (EffectDef_kpF3wsvz.efpUr(((vJ6fcA8) obj7).f6rOkeW, str4)) {
                                arrayList3.add(obj7);
                            }
                        }
                        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                        int size = UwABhz.size();
                        int i7 = 0;
                        while (i7 < size) {
                            int Ads_i8 = i7 + 1;
                            vJ6fcA8 vj6fca82 = (vJ6fcA8) UwABhz.get(i7);
                            String str5 = vj6fca82.f6rOkeW;
                            long j5 = vj6fca82.whjgU;
                            boolean efpUr = EffectDef_kpF3wsvz.efpUr(str5, str4);
                            long ezDzCv62 = efpUr ? XcKdE5p6S.LjzdkTaiR : FLGa5.ezDzCv6(j4, 0.85f);
                            GXIrryl0 gXIrryl0 = vj6fca82.ezDzCv6;
                            if (gXIrryl0 != null) {
                                f2 = JYycKj;
                                long j6 = gXIrryl0.f6rOkeW;
                                c = c2;
                                j = j3;
                                long HFMOOd6dn3 = GXIrryl0.HFMOOd6dn(j6, j5);
                                float l844Z2 = GXIrryl0.l844Z(HFMOOd6dn3);
                                GH189hEdB gH189hEdB2 = gH189hEdB;
                                arrayList = UwABhz;
                                long ADIKda3 = GXIrryl0.ADIKda((Float.floatToRawIntBits((-Float.intBitsToFloat((int) (HFMOOd6dn3 & j))) / l844Z2) << c) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (HFMOOd6dn3 >> c)) / l844Z2) & j), vj6fca82.ul9uLJUM);
                                long pCMOplmOO2 = GXIrryl0.pCMOplmOO(j5, GXIrryl0.ADIKda(HFMOOd6dn3, 0.2f));
                                OEaAD oEaAD2 = oEaAD;
                                oEaAD2.ETXmI();
                                oEaAD2.AAWjF6fH(Float.intBitsToFloat((int) (j5 >> c)), Float.intBitsToFloat((int) (j5 & j)));
                                int UI_i9 = (int) (pCMOplmOO2 >> c);
                                int i10 = (int) (ADIKda3 >> c);
                                int i11 = (int) (pCMOplmOO2 & j);
                                int i12 = (int) (ADIKda3 & j);
                                oEaAD2.ADIKda(Float.intBitsToFloat(i10) + Float.intBitsToFloat(UI_i9), Float.intBitsToFloat(i12) + Float.intBitsToFloat(i11));
                                oEaAD2.ADIKda(Float.intBitsToFloat((int) (j6 >> c)), Float.intBitsToFloat((int) (j6 & j)));
                                oEaAD2.ADIKda(Float.intBitsToFloat(UI_i9) - Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) - Float.intBitsToFloat(i12));
                                oEaAD2.UgSSdblux();
                                if (efpUr) {
                                    j2 = XcKdE5p6S.LjzdkTaiR;
                                    f3 = 0.4f;
                                } else {
                                    j2 = XcKdE5p6S.QVd7WzeM;
                                    f3 = 0.45f;
                                }
                                long ezDzCv63 = FLGa5.ezDzCv6(j2, f3);
                                vj6fca8 = vj6fca82;
                                i6 = size;
                                gH189hEdB = gH189hEdB2;
                                GH189hEdB.vw9q9qHLp(gH189hEdB, oEaAD2, ezDzCv63, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                GH189hEdB.vw9q9qHLp(gH189hEdB, oEaAD2, ezDzCv62, TimelineKeyframeEngine.ezDzCv6, new rt0wCs((efpUr ? 1.5f : 1.0f) * f2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            } else {
                                arrayList = UwABhz;
                                i6 = size;
                                vj6fca8 = vj6fca82;
                                f2 = JYycKj;
                                c = c2;
                                j = j3;
                            }
                            long j7 = j4;
                            GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.QVd7WzeM, (efpUr ? 6.0f : 4.0f) * f2, vj6fca8.whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            GH189hEdB.nRQYckxJL(gH189hEdB, ezDzCv62, (efpUr ? 4.5f : 2.5f) * f2, vj6fca8.whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            size = i6;
                            j4 = j7;
                            i7 = Ads_i8;
                            JYycKj = f2;
                            c2 = c;
                            j3 = j;
                            UwABhz = arrayList;
                            j08724 = this;
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(obj5);
                NypfFTf3 = obj5;
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf3, a9wpCYS, (i5 >> 18) & 14);
            j2DyI2 = j2DyI3;
        } else {
            a9wpCYS.VIhQS3();
            j2DyI2 = j2DyI;
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: c3cehX
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    EffectDef_b22.l844Z(AQxJ86p36.this, map, guo9vfan, rm7UYhg, f, str, xxxbs8, j2DyI2, (PoseTrack_A9wpCYS) obj6, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final float lfEweIeJ(String str) {
        float parseFloat = Float.parseFloat(str);
        if (Math.abs(parseFloat) <= Float.MAX_VALUE) {
            return parseFloat;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static final PKZt48 nccOKIk2y() {
        PKZt48 pKZt48 = rGxYDgGQl;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(4.0f, 8.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(8.0f, 4.0f);
        v9PYFr2V.v1apS(ol8hshfc, 4.0f, 4.0f, 4.0f);
        lwH0w.LjzdkTaiR(ol8hshfc, 10.0f, 20.0f, 4.0f, -4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.0f, 20.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.pCMOplmOO(4.0f, 16.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.0f, 14.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.pCMOplmOO(4.0f, 10.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 10.0f, 14.0f, 4.0f, -4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(16.0f, 4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(20.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(10.0f, 8.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.pCMOplmOO(14.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 16.0f, 14.0f, 4.0f, -4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(16.0f, 20.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(-4.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rGxYDgGQl = whjgU2;
        return whjgU2;
    }

    public static final C1rnDE nxY6Wnl(PoseTrack_gUo9vfan guo9vfan, PoseTrack_A9wpCYS a9wpCYS) {
        guo9vfan.getClass();
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        Skjdi skjdi = null;
        C1rnDE c1rnDE = new C1rnDE(null, 7);
        Object[] objArr = {guo9vfan.f6rOkeW, guo9vfan.whjgU, guo9vfan.O6GpiiET, vyuNBw};
        boolean ADIKda2 = a9wpCYS.ADIKda(vyuNBw) | a9wpCYS.ADIKda(guo9vfan);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new S0zrp61M(vyuNBw, guo9vfan, skjdi, 6);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (C1rnDE) EffectDef_lpDEzQ097.DeqBrqJkz(c1rnDE, objArr, (HZG6iE9) NypfFTf, a9wpCYS).getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ce, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.NypfFTf(), java.lang.Integer.valueOf(r9)) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void pCMOplmOO(JNnRIy1w jNnRIy1w, PoseTrack_A9wpCYS a9wpCYS, int i) {
        List list;
        Float f;
        Ag92vGOx1 ag92vGOx1;
        char c;
        float f2;
        List list2;
        Object obj;
        List list3;
        Object obj2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
        Float valueOf = Float.valueOf(1.0f);
        a9wpCYS2.tGbU5au(2077252070);
        int i2 = i | (a9wpCYS2.ADIKda(jNnRIy1w) ? 4 : 2);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            List list4 = jNnRIy1w.f6rOkeW;
            if (list4.size() == 2) {
                list = oq9Xze3p.w1oFEcp8(Float.valueOf(0.36f), Float.valueOf(0.64f));
            } else {
                int size = list4.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(valueOf);
                }
                list = arrayList;
            }
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14.0f, 7), kw71SC.whjgU(10.0f));
            long j = XcKdE5p6S.QVd7WzeM;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z2, j, tkgrjv);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                f = valueOf;
            } else {
                f = valueOf;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), XcKdE5p6S.yzolvGg, tkgrjv), 10.0f, 8.0f);
            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 0);
            List list5 = list;
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, wZgCypW2);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi3);
            }
            Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS3, hnbcH2, b4nhmkOZi4, -228091506, list4);
            int i4 = 0;
            while (qLct9R1Ik2.hasNext()) {
                Object next = qLct9R1Ik2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                Zmx3Uz2p wG8XtF = wG8XtF((String) next);
                long j2 = XcKdE5p6S.IexGxNR;
                List list6 = list4;
                long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(12);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.wZgCypW;
                if (i4 < 0 || i4 >= list5.size()) {
                    list3 = list5;
                    obj2 = f;
                } else {
                    list3 = list5;
                    obj2 = list3.get(i4);
                }
                float floatValue = ((Number) obj2).floatValue();
                Rn7KVJ rn7KVJ2 = rn7KVJ;
                pn7NluK0v pn7nluk0v2 = pn7nluk0v;
                if (floatValue <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                if (floatValue > Float.MAX_VALUE) {
                    floatValue = Float.MAX_VALUE;
                }
                PoseTrack_SOH0xex.ezDzCv6(wG8XtF, MediaCodec_X5PRUel.qLct9R1Ik(new LayoutWeightElement(floatValue, true), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, 11), j2, kYyJL6z3, zSYDwg6, 0L, 0L, 0, false, 0, 0, null, null, null, a9wpCYS, 1597824, 0, 524200);
                a9wpCYS3 = a9wpCYS;
                f = f;
                i4 = i5;
                rn7KVJ = rn7KVJ2;
                pn7nluk0v = pn7nluk0v2;
                list4 = list6;
                list5 = list3;
                ag92vGOx12 = ag92vGOx12;
            }
            Rn7KVJ rn7KVJ3 = rn7KVJ;
            pn7NluK0v pn7nluk0v3 = pn7nluk0v;
            List list7 = list4;
            Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
            a9wpCYS2 = a9wpCYS3;
            List list8 = list5;
            Float f3 = f;
            a9wpCYS2.VqSO4Lt(false);
            boolean Ads_z = true;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.rinpGNjq6(35903464);
            int i6 = 0;
            for (Object obj3 : jNnRIy1w.whjgU) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                List list9 = (List) obj3;
                if (i6 > 0) {
                    a9wpCYS2.rinpGNjq6(-1505005476);
                    ag92vGOx1 = ag92vGOx13;
                    c = 2;
                    f2 = 10.0f;
                    Timeline_vOY1MgJ.f6rOkeW(MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, 10.0f, TimelineKeyframeEngine.ezDzCv6, 2), 1.0f, XcKdE5p6S.rGxYDgGQl, a9wpCYS2, 438, 0);
                } else {
                    ag92vGOx1 = ag92vGOx13;
                    c = 2;
                    f2 = 10.0f;
                    a9wpCYS2.rinpGNjq6(-1516640179);
                }
                a9wpCYS2.VqSO4Lt(false);
                xxxBs8 wZgCypW3 = MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), f2, 8.0f);
                Rn7KVJ rn7KVJ4 = rn7KVJ3;
                pn7NluK0v pn7nluk0v4 = pn7nluk0v3;
                wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v4, rn7KVJ4, a9wpCYS2, 48);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW3);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW4);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg4);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH3);
                a9wpCYS2.rinpGNjq6(787129737);
                Iterator it = oq9Xze3p.udFZ2CUi(list7).iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        int nextInt = vga4y9fVar.nextInt();
                        Zmx3Uz2p wG8XtF2 = wG8XtF((String) ((nextInt < 0 || nextInt >= list9.size()) ? "" : list9.get(nextInt)));
                        long j3 = nextInt == 0 ? XcKdE5p6S.BeCsUfuE : XcKdE5p6S.nxY6Wnl;
                        Rn7KVJ rn7KVJ5 = rn7KVJ4;
                        long kYyJL6z4 = EffectDef_swMCD5Wa.kYyJL6z(12);
                        long kYyJL6z5 = EffectDef_swMCD5Wa.kYyJL6z(17);
                        if (nextInt < 0 || nextInt >= list8.size()) {
                            list2 = list8;
                            obj = f3;
                        } else {
                            list2 = list8;
                            obj = list2.get(nextInt);
                        }
                        float floatValue2 = ((Number) obj).floatValue();
                        if (floatValue2 <= 0.0d) {
                            v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                        }
                        if (floatValue2 > Float.MAX_VALUE) {
                            floatValue2 = Float.MAX_VALUE;
                        }
                        list8 = list2;
                        PoseTrack_SOH0xex.ezDzCv6(wG8XtF2, MediaCodec_X5PRUel.qLct9R1Ik(new LayoutWeightElement(floatValue2, Ads_z), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, 11), j3, kYyJL6z4, null, 0L, kYyJL6z5, 0, false, 0, 0, null, null, null, a9wpCYS, 24576, 48, 522216);
                        Ads_z = true;
                        a9wpCYS2 = a9wpCYS;
                        rn7KVJ4 = rn7KVJ5;
                        list9 = list9;
                        pn7nluk0v4 = pn7nluk0v4;
                        ag92vGOx1 = ag92vGOx1;
                        c = 2;
                        f2 = 10.0f;
                    }
                }
                pn7nluk0v3 = pn7nluk0v4;
                ag92vGOx13 = ag92vGOx1;
                a9wpCYS2.VqSO4Lt(false);
                a9wpCYS2.VqSO4Lt(true);
                Ads_z = true;
                rn7KVJ3 = rn7KVJ4;
                i6 = i7;
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_CemLrv(jNnRIy1w, i, 21);
        }
    }

    public static byte[] qLct9R1Ik(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static final int rDKpR1(int i, String str) {
        int parseInt = Integer.parseInt(str);
        if (parseInt == 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return 0;
        }
        int i2 = parseInt > 0 ? parseInt - 1 : parseInt + i;
        if (i2 >= 0 && i2 < i) {
            return i2;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return 0;
    }

    public static final void rGxYDgGQl(ArrayList arrayList, DataModel_xFIPftT xfipftt, SEssj sEssj, int i) {
        SEssj sEssj2;
        double d = sEssj.HFMOOd6dn - sEssj.f6rOkeW;
        float f = sEssj.pCMOplmOO;
        double d2 = f - sEssj.whjgU;
        double sqrt = Math.sqrt((d2 * d2) + (d * d));
        if (sEssj.ezDzCv6()) {
            sEssj2 = sEssj;
        } else {
            sEssj2 = sEssj;
            if (Math.max(O6GpiiET(sEssj2, sqrt, d, d2, sEssj.ezDzCv6, sEssj.ul9uLJUM), O6GpiiET(sEssj2, sqrt, d, d2, sEssj2.l844Z, sEssj2.UgSSdblux)) > 0.25d) {
                if (i >= 24) {
                    Analytics_hLre3N.wZgCypW("shape_point_limit");
                    return;
                }
                DataModel_yluye l844Z2 = sEssj2.l844Z(0.5f);
                SEssj sEssj3 = (SEssj) l844Z2.ADIKda;
                SEssj sEssj4 = (SEssj) l844Z2.AAWjF6fH;
                int i2 = i + 1;
                rGxYDgGQl(arrayList, xfipftt, sEssj3, i2);
                rGxYDgGQl(arrayList, xfipftt, sEssj4, i2);
                return;
            }
        }
        v1apS(arrayList, xfipftt, sEssj2.HFMOOd6dn, f);
    }

    public static ArrayList rj2oTU(List list, boolean Ads_z) {
        list.getClass();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            if (!Ads_z || tIe1hOChq.whjgU) {
                if (tIe1hOChq.whjgU() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            TIe1hOChq tIe1hOChq2 = (TIe1hOChq) obj2;
            ArrayList arrayList3 = new ArrayList();
            List list2 = tIe1hOChq2.f6rOkeW;
            v1apS(arrayList3, xfipftt, ((VlqFMIt) list2.get(i)).f6rOkeW, ((VlqFMIt) list2.get(i)).whjgU);
            int whjgU2 = tIe1hOChq2.whjgU();
            int i3 = i;
            while (i3 < whjgU2) {
                VlqFMIt vlqFMIt = (VlqFMIt) list2.get(i3);
                i3++;
                VlqFMIt vlqFMIt2 = (VlqFMIt) list2.get(i3 % list2.size());
                float f = vlqFMIt.f6rOkeW;
                float f2 = vlqFMIt.whjgU;
                float f3 = vlqFMIt.l844Z + f;
                float f4 = f2 + vlqFMIt.UgSSdblux;
                float f5 = vlqFMIt2.f6rOkeW;
                float f6 = f5 + vlqFMIt2.ezDzCv6;
                float UI_f7 = vlqFMIt2.whjgU;
                SEssj sEssj = new SEssj(f, f2, f3, f4, f6, UI_f7 + vlqFMIt2.ul9uLJUM, f5, UI_f7);
                i = 0;
                rGxYDgGQl(arrayList3, xfipftt, sEssj, 0);
            }
            arrayList2.add(BVWVeKmIb.yAWRFT8N(arrayList3));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (((float[]) obj3).length >= (Ads_z ? 6 : 4)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public static byte[] u7AVZt5(utsFAYc utsfayc) {
        gUgBW1mY gugbw1my = HnToppe.f6rOkeW;
        int whjgU2 = utsfayc.whjgU();
        int f6rOkeW2 = utsfayc.f6rOkeW();
        boolean Ads_z = whjgU2 > 65535;
        int i = Ads_z ? 4 : 2;
        byte[] bArr = new byte[H6OWkXZ5h.l844Z(i, f6rOkeW2, (i * 3 * f6rOkeW2) + (whjgU2 * 8) + 41, 4)];
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        HnToppe.pCMOplmOO(bArr, xfipftt, 1262899277);
        HnToppe.HFMOOd6dn(bArr, xfipftt, 1);
        HnToppe.HFMOOd6dn(bArr, xfipftt, 0);
        HnToppe.pCMOplmOO(bArr, xfipftt, whjgU2);
        HnToppe.pCMOplmOO(bArr, xfipftt, f6rOkeW2);
        HnToppe.pCMOplmOO(bArr, xfipftt, utsfayc.ul9uLJUM);
        HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.l844Z);
        HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.UgSSdblux);
        HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.HFMOOd6dn);
        HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.pCMOplmOO);
        HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.ADIKda);
        int i2 = whjgU2 * 2;
        for (int i3 = 0; i3 < i2; i3++) {
            HnToppe.UgSSdblux(bArr, xfipftt, utsfayc.f6rOkeW[i3]);
        }
        int i4 = xfipftt.ADIKda;
        xfipftt.ADIKda = i4 + 1;
        bArr[i4] = (byte) i;
        int i5 = f6rOkeW2 * 3;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = utsfayc.whjgU[i6];
            if (Ads_z) {
                HnToppe.pCMOplmOO(bArr, xfipftt, i7);
            } else {
                HnToppe.HFMOOd6dn(bArr, xfipftt, i7);
            }
        }
        int Ads_i8 = 0;
        while (Ads_i8 < f6rOkeW2) {
            int[] iArr = utsfayc.ezDzCv6;
            int UI_i9 = Ads_i8 < iArr.length ? iArr[Ads_i8] : 0;
            if (Ads_z) {
                HnToppe.pCMOplmOO(bArr, xfipftt, UI_i9);
            } else {
                HnToppe.HFMOOd6dn(bArr, xfipftt, UI_i9);
            }
            Ads_i8++;
        }
        int i10 = xfipftt.ADIKda;
        int i11 = -2128831035;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 ^ (bArr[i12] & 255)) * 16777619;
        }
        HnToppe.pCMOplmOO(bArr, xfipftt, i11);
        return bArr;
    }

    public static final List udFZ2CUi(AQxJ86p36 aQxJ86p36, Map map, J2DyI j2DyI, float f, Map map2) {
        H2ruV h2ruV;
        char c;
        Object obj;
        long j;
        GXIrryl0 gXIrryl0;
        Object obj2;
        vJ6fcA8 vj6fca8;
        H2ruV h2ruV2;
        map2.getClass();
        List<Ary37> list = aQxJ86p36.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        for (Ary37 ary37 : list) {
            if ((j2DyI == null || ary37.UgSSdblux == j2DyI) && (h2ruV = (H2ruV) map.get(ary37.f6rOkeW)) != null) {
                char c2 = ' ';
                long floatToRawIntBits = (Float.floatToRawIntBits(h2ruV.whjgU) & 4294967295L) | (Float.floatToRawIntBits(h2ruV.f6rOkeW) << 32);
                Iterable iterable = (List) map2.get(ary37.f6rOkeW);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : iterable) {
                    if (map.containsKey(((Ary37) obj3).f6rOkeW)) {
                        arrayList2.add(obj3);
                    }
                }
                int size = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        c = c2;
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i);
                    i++;
                    c = c2;
                    if (((Ary37) obj).UgSSdblux == ary37.UgSSdblux) {
                        break;
                    }
                    c2 = c;
                }
                Ary37 ary372 = (Ary37) obj;
                if (ary372 == null) {
                    ary372 = (Ary37) BVWVeKmIb.Jtx7w0m(arrayList2);
                }
                Ary37 ary373 = ary372;
                if (ary373 == null || (h2ruV2 = (H2ruV) P70L5.EdgpIq(ary373.f6rOkeW, map)) == null) {
                    j = 4294967295L;
                    gXIrryl0 = null;
                } else {
                    j = 4294967295L;
                    gXIrryl0 = new GXIrryl0((Float.floatToRawIntBits(h2ruV2.whjgU) & 4294967295L) | (Float.floatToRawIntBits(h2ruV2.f6rOkeW) << c));
                }
                ArrayList krCyMP = vgE25n5N.krCyMP(new GXIrryl0[]{gXIrryl0, ((H2ruV) map.get(ary37.ezDzCv6)) != null ? new GXIrryl0(GXIrryl0.pCMOplmOO(floatToRawIntBits, GXIrryl0.ADIKda(GXIrryl0.HFMOOd6dn(floatToRawIntBits, (Float.floatToRawIntBits(r9.f6rOkeW) << c) | (Float.floatToRawIntBits(r9.whjgU) & j)), 0.5f))) : null});
                int size2 = krCyMP.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    }
                    Object obj4 = krCyMP.get(i2);
                    i2++;
                    float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(((GXIrryl0) obj4).f6rOkeW, floatToRawIntBits));
                    if (Math.abs(l844Z2) <= Float.MAX_VALUE && l844Z2 >= 1.0f) {
                        obj2 = obj4;
                        break;
                    }
                }
                GXIrryl0 gXIrryl02 = (GXIrryl0) obj2;
                float f2 = TimelineKeyframeEngine.ezDzCv6;
                float l844Z3 = gXIrryl02 != null ? GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(gXIrryl02.f6rOkeW, floatToRawIntBits)) : 0.0f;
                String str = ary37.f6rOkeW;
                if (gXIrryl02 != null) {
                    f2 = EffectDef_p54LN8d.j8bBm6Bc(l844Z3 * 0.18f, 3.0f * f, 12.0f * f);
                }
                vj6fca8 = new vJ6fcA8(f2, h2ruV.ezDzCv6, floatToRawIntBits, gXIrryl02, str);
            } else {
                vj6fca8 = null;
            }
            if (vj6fca8 != null) {
                arrayList.add(vj6fca8);
            }
        }
        return BVWVeKmIb.pKfbhz1(arrayList, new Z7Ehm3(20));
    }

    public static DCw78 ul9uLJUM() {
        return new DCw78(1.0f, 1.0f);
    }

    public static final void v1apS(ArrayList arrayList, DataModel_xFIPftT xfipftt, float f, float f2) {
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        if (arrayList.size() >= 2 && ((Number) arrayList.get(arrayList.size() - 2)).floatValue() == f && ((Number) BVWVeKmIb.Kw4VCW3(arrayList)).floatValue() == f2) {
            return;
        }
        int i = xfipftt.ADIKda + 1;
        xfipftt.ADIKda = i;
        if (i > 50000) {
            Analytics_hLre3N.wZgCypW("shape_point_limit");
        } else {
            arrayList.add(Float.valueOf(f));
            arrayList.add(Float.valueOf(f2));
        }
    }

    public static final Map vnhhF08tq(Model3D_eCfmV ecfmv, Float f, boolean Ads_z, PoseTrack_gUo9vfan guo9vfan, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        Object obj = ecfmv.VqSO4Lt;
        Map map = null;
        if ((i2 & 8) != 0) {
            guo9vfan = null;
        }
        Object obj2 = FIgRr.f6rOkeW;
        if (guo9vfan == null) {
            a9wpCYS.rinpGNjq6(-329698181);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(ecfmv);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf == obj2) {
                NypfFTf = ecfmv.ICM9sxe();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            guo9vfan = (PoseTrack_gUo9vfan) NypfFTf;
        } else {
            a9wpCYS.rinpGNjq6(266458960);
        }
        a9wpCYS.VqSO4Lt(false);
        rZ08VwV84 rz08vwv84 = new rZ08VwV84(guo9vfan, f);
        bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(rz08vwv84, a9wpCYS);
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(vyuNBw);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn3 || NypfFTf2 == obj2) {
            NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
        Boolean valueOf = Boolean.valueOf(Ads_z);
        boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(bcoboemnl) | ((((i & 896) ^ 384) > 256 && a9wpCYS.pCMOplmOO(Ads_z)) || (i & 384) == 256) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.ADIKda(vyuNBw);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn4 || NypfFTf3 == obj2) {
            Object yvclq = new yVcLQ(Ads_z, bcoboemnl, nxY6Wnl, vyuNBw, (Skjdi) null);
            a9wpCYS.IlzY9q(yvclq);
            NypfFTf3 = yvclq;
        }
        EffectDef_wMIEmhTEE.nxY6Wnl(obj, vyuNBw, valueOf, (HZG6iE9) NypfFTf3, a9wpCYS);
        VaGqy vaGqy = (VaGqy) bcoboemnl.getValue();
        if (vaGqy != null) {
            rZ08VwV84 rz08vwv842 = vaGqy.f6rOkeW;
            if (!EffectDef_kpF3wsvz.efpUr(rz08vwv842, rz08vwv84) && !EffectDef_kpF3wsvz.efpUr(rz08vwv842.f6rOkeW.O6GpiiET, guo9vfan.O6GpiiET)) {
                vaGqy = null;
            }
            if (vaGqy != null) {
                map = vaGqy.whjgU;
            }
        }
        return map == null ? LQieKsISC.ADIKda : map;
    }

    public static final float w1oFEcp8(long j, long j2, long j3) {
        long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j3, j2);
        int i = (int) (HFMOOd6dn2 >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i) * Float.intBitsToFloat(i);
        int i2 = (int) (HFMOOd6dn2 & 4294967295L);
        float ezDzCv62 = v9PYFr2V.ezDzCv6(Float.intBitsToFloat(i2), intBitsToFloat, i2);
        if (ezDzCv62 <= TimelineKeyframeEngine.ezDzCv6) {
            return GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, j2));
        }
        return GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, GXIrryl0.pCMOplmOO(j2, GXIrryl0.ADIKda(HFMOOd6dn2, EffectDef_p54LN8d.j8bBm6Bc(((Float.intBitsToFloat(i2) * (Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (4294967295L & j2)))) + (Float.intBitsToFloat(i) * (Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32))))) / ezDzCv62, TimelineKeyframeEngine.ezDzCv6, 1.0f)))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0367, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r1, "0") != false) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:329:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0c0f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_pMMw90wy wDcZsq(String str, String str2, dLG4I dlg4i, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Iterator it;
        Iterator it2;
        int size;
        int i;
        String str3;
        ArrayList arrayList2;
        kwxop kwxopVar;
        int i2;
        ODAl9zR2E oDAl9zR2E;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashMap hashMap;
        ArrayList arrayList5;
        H2ruV h2ruV;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        HashMap hashMap2;
        ArrayList arrayList9;
        ArrayList arrayList10;
        x2svbq7ot x2svbq7otVar;
        int i3;
        int i4;
        ArrayList arrayList11;
        ArrayList arrayList12;
        tzaMwI tzamwi;
        String str4;
        int i5;
        tzaMwI tzamwi2;
        int intValue;
        Object obj;
        ArrayList arrayList13;
        ArrayList arrayList14;
        int i6;
        int i7;
        int Ads_i8;
        LinkedHashSet linkedHashSet3;
        int UI_i9;
        XqhpxJYiZ xqhpxJYiZ;
        int i10;
        List list;
        Object obj2;
        float f;
        Iterator it3;
        Integer num;
        String str5;
        Integer num2;
        OeH2scV0n oeH2scV0n2 = oeH2scV0n;
        str2.getClass();
        oeH2scV0n2.getClass();
        rqxaqq.getClass();
        int i11 = rqxaqq.ezDzCv6;
        rQxAQQ.f6rOkeW(str.length(), rqxaqq.l844Z, "OBJ characters");
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        XqhpxJYiZ xqhpxJYiZ2 = new XqhpxJYiZ(str);
        String str6 = null;
        String str7 = null;
        int i12 = 0;
        while (xqhpxJYiZ2.hasNext()) {
            String str8 = (String) xqhpxJYiZ2.next();
            oeH2scV0n2.f6rOkeW();
            String obj3 = FrFCZD.KGq6Kc274(FrFCZD.RB9Whqf(str8, '#', str8)).toString();
            Pattern compile = Pattern.compile("\\s+");
            compile.getClass();
            obj3.getClass();
            Matcher matcher = compile.matcher(obj3);
            if (matcher.find()) {
                xqhpxJYiZ = xqhpxJYiZ2;
                ArrayList arrayList19 = new ArrayList(10);
                i10 = i12;
                int i13 = 0;
                while (true) {
                    arrayList19.add(obj3.subSequence(i13, matcher.start()).toString());
                    i13 = matcher.end();
                    if (!matcher.find()) {
                        break;
                    }
                    oeH2scV0n2 = oeH2scV0n;
                }
                arrayList19.add(obj3.subSequence(i13, obj3.length()).toString());
                list = arrayList19;
            } else {
                list = Timeline_xc1.LjzdkTaiR(obj3.toString());
                xqhpxJYiZ = xqhpxJYiZ2;
                i10 = i12;
            }
            String str9 = (String) list.get(0);
            int hashCode = str9.hashCode();
            if (hashCode != -1063936832) {
                if (hashCode != -836034370) {
                    if (hashCode != 0) {
                        if (hashCode != 111) {
                            if (hashCode != 115) {
                                if (hashCode != 118) {
                                    if (hashCode != 3768) {
                                        if (hashCode != 3774) {
                                            if (hashCode != 102) {
                                                if (hashCode == 103) {
                                                    if (!str9.equals("g")) {
                                                    }
                                                }
                                            } else if (str9.equals("f")) {
                                                int size2 = list.size();
                                                if (4 > size2 || size2 >= 4098) {
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                    return null;
                                                }
                                                int i14 = 1;
                                                List ICM9sxe = BVWVeKmIb.ICM9sxe(list, 1);
                                                ArrayList arrayList20 = new ArrayList(vughN.nRQYckxJL(ICM9sxe, 10));
                                                Iterator it4 = ICM9sxe.iterator();
                                                while (it4.hasNext()) {
                                                    String str10 = (String) it4.next();
                                                    char[] cArr = new char[i14];
                                                    cArr[0] = '/';
                                                    List vMWSEP5G = FrFCZD.vMWSEP5G(str10, cArr);
                                                    int size3 = vMWSEP5G.size();
                                                    if (1 > size3 || size3 >= 4) {
                                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                        return null;
                                                    }
                                                    int rDKpR1 = rDKpR1(arrayList15.size(), (String) vMWSEP5G.get(0));
                                                    String str11 = (String) BVWVeKmIb.rhcemTaC(vMWSEP5G, 1);
                                                    if (str11 != null) {
                                                        if (str11.length() <= 0) {
                                                            str11 = null;
                                                        }
                                                        if (str11 != null) {
                                                            it3 = it4;
                                                            num = Integer.valueOf(rDKpR1(arrayList17.size(), str11));
                                                            str5 = (String) BVWVeKmIb.rhcemTaC(vMWSEP5G, 2);
                                                            if (str5 != null) {
                                                                if (str5.length() <= 0) {
                                                                    str5 = null;
                                                                }
                                                                if (str5 != null) {
                                                                    num2 = Integer.valueOf(rDKpR1(arrayList16.size(), str5));
                                                                    arrayList20.add(new hbHet(rDKpR1, num, num2));
                                                                    it4 = it3;
                                                                    i14 = 1;
                                                                }
                                                            }
                                                            num2 = null;
                                                            arrayList20.add(new hbHet(rDKpR1, num, num2));
                                                            it4 = it3;
                                                            i14 = 1;
                                                        }
                                                    }
                                                    it3 = it4;
                                                    num = null;
                                                    str5 = (String) BVWVeKmIb.rhcemTaC(vMWSEP5G, 2);
                                                    if (str5 != null) {
                                                    }
                                                    num2 = null;
                                                    arrayList20.add(new hbHet(rDKpR1, num, num2));
                                                    it4 = it3;
                                                    i14 = 1;
                                                }
                                                ArrayList arrayList21 = new ArrayList(vughN.nRQYckxJL(arrayList20, 10));
                                                int size4 = arrayList20.size();
                                                int i15 = 0;
                                                while (i15 < size4) {
                                                    Object obj4 = arrayList20.get(i15);
                                                    i15++;
                                                    Object obj5 = arrayList15.get(((hbHet) obj4).f6rOkeW);
                                                    obj5.getClass();
                                                    arrayList21.add((H2ruV) obj5);
                                                }
                                                ArrayList M2b6zB = EffectDef_wUzRf.M2b6zB(arrayList21, oeH2scV0n2);
                                                int size5 = M2b6zB.size() + i10;
                                                rQxAQQ.f6rOkeW(size5 / 3, rqxaqq.whjgU, "triangles");
                                                arrayList18.add(new tzaMwI(arrayList20, M2b6zB, str6, str7));
                                                i10 = size5;
                                            }
                                            EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                                            throw null;
                                        }
                                        if (!str9.equals("vt")) {
                                            EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                                            throw null;
                                        }
                                        int size6 = list.size();
                                        if (2 > size6 || size6 >= 5) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                        Float valueOf = Float.valueOf(lfEweIeJ((String) list.get(1)));
                                        String str12 = (String) BVWVeKmIb.rhcemTaC(list, 2);
                                        arrayList17.add(new DataModel_yluye(valueOf, Float.valueOf(str12 != null ? lfEweIeJ(str12) : 0.0f)));
                                        String str13 = (String) BVWVeKmIb.rhcemTaC(list, 3);
                                        if (str13 != null && lfEweIeJ(str13) != TimelineKeyframeEngine.ezDzCv6) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                    } else {
                                        if (!str9.equals("Ads_vn")) {
                                            EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                                            throw null;
                                        }
                                        if (list.size() != 4) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                        float lfEweIeJ = lfEweIeJ((String) list.get(1));
                                        float lfEweIeJ2 = lfEweIeJ((String) list.get(2));
                                        float lfEweIeJ3 = lfEweIeJ((String) list.get(3));
                                        if (Math.abs(lfEweIeJ) > Float.MAX_VALUE || Math.abs(lfEweIeJ2) > Float.MAX_VALUE || Math.abs(lfEweIeJ3) > Float.MAX_VALUE) {
                                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                            return null;
                                        }
                                        float sqrt = (float) Math.sqrt((lfEweIeJ3 * lfEweIeJ3) + (lfEweIeJ2 * lfEweIeJ2) + (lfEweIeJ * lfEweIeJ));
                                        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                                            Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                            return null;
                                        }
                                        float f2 = 1.0f / sqrt;
                                        arrayList16.add(new H2ruV(lfEweIeJ * f2, lfEweIeJ2 * f2, lfEweIeJ3 * f2));
                                    }
                                } else {
                                    if (!str9.equals("v")) {
                                        EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                                        throw null;
                                    }
                                    int size7 = list.size();
                                    if (4 > size7 || size7 >= 6) {
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        return null;
                                    }
                                    if (list.size() == 5) {
                                        f = lfEweIeJ((String) list.get(4));
                                        if (f == TimelineKeyframeEngine.ezDzCv6) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return null;
                                        }
                                    } else {
                                        f = 1.0f;
                                    }
                                    arrayList15.add(new H2ruV(lfEweIeJ((String) list.get(1)) / f, lfEweIeJ((String) list.get(2)) / f, lfEweIeJ((String) list.get(3)) / f));
                                }
                            } else {
                                if (!str9.equals("s")) {
                                    EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                                    throw null;
                                }
                                if (list.size() != 2) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return null;
                                }
                                Object obj6 = list.get(1);
                                String str14 = (String) obj6;
                                if (!EffectDef_kpF3wsvz.efpUr(str14, "off")) {
                                    obj2 = obj6;
                                }
                                obj2 = null;
                                str6 = (String) obj2;
                            }
                        } else if (!str9.equals("o")) {
                            EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                            throw null;
                        }
                    } else if (!str9.equals("")) {
                        EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                        throw null;
                    }
                } else {
                    if (!str9.equals("usemtl")) {
                        EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                        throw null;
                    }
                    str7 = BVWVeKmIb.RB9Whqf(BVWVeKmIb.ICM9sxe(list, 1), " ", null, null, null, 62);
                    if (FrFCZD.M2b6zB(str7)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
                if (Math.max(arrayList15.size(), Math.max(arrayList16.size(), arrayList17.size())) <= i11) {
                    rQxAQQ.f6rOkeW(Math.max(arrayList15.size(), Math.max(arrayList16.size(), arrayList17.size())), i11, "vertices");
                }
                rQxAQQ.f6rOkeW(linkedHashSet4.size(), 32L, "MTL libraries");
                oeH2scV0n2 = oeH2scV0n;
                xqhpxJYiZ2 = xqhpxJYiZ;
                i12 = i10;
            } else {
                if (!str9.equals("mtllib")) {
                    EffectDef_mkhcLAB.Je7HgT("OBJ directive ".concat(EffectDef_mkhcLAB.VIhQS3((String) list.get(0))));
                    throw null;
                }
                List ICM9sxe2 = BVWVeKmIb.ICM9sxe(list, 1);
                ArrayList arrayList22 = new ArrayList(vughN.nRQYckxJL(ICM9sxe2, 10));
                Iterator it5 = ICM9sxe2.iterator();
                while (it5.hasNext()) {
                    arrayList22.add(EffectDef_Vc02bE4.EdgpIq(str2, (String) it5.next()));
                }
                kD6XDyk.rinpGNjq6(arrayList22, linkedHashSet4);
                if (Math.max(arrayList15.size(), Math.max(arrayList16.size(), arrayList17.size())) <= i11) {
                }
                rQxAQQ.f6rOkeW(linkedHashSet4.size(), 32L, "MTL libraries");
                oeH2scV0n2 = oeH2scV0n;
                xqhpxJYiZ2 = xqhpxJYiZ;
                i12 = i10;
            }
        }
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        ArrayList arrayList23 = new ArrayList();
        HashMap hashMap3 = new HashMap();
        ODAl9zR2E oDAl9zR2E2 = ODAl9zR2E.yzolvGg;
        if (dlg4i == null) {
            if (linkedHashSet4.isEmpty()) {
                if (!arrayList18.isEmpty()) {
                    int size8 = arrayList18.size();
                    int i16 = 0;
                    while (i16 < size8) {
                        Object obj7 = arrayList18.get(i16);
                        i16++;
                        if (((tzaMwI) obj7).ul9uLJUM != null) {
                        }
                    }
                }
            }
            linkedHashSet5.add(lEOFs2qQn.AAWjF6fH);
            break;
        } else {
            Iterator it6 = linkedHashSet4.iterator();
            it6.getClass();
            while (it6.hasNext()) {
                Object next = it6.next();
                next.getClass();
                String str15 = (String) next;
                String str16 = (String) dlg4i.invoke(str15);
                if (str16 == null) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, new VF0DVqz("MTL binding", null, null), 2);
                }
                BNXrt6Nsd ul9uLJUM2 = Model3D_UkhMl.ul9uLJUM(str16, str15);
                linkedHashSet6.add(str15);
                ArrayList arrayList24 = ul9uLJUM2.f6rOkeW;
                int size9 = arrayList24.size();
                Iterator it7 = it6;
                int i17 = 0;
                while (i17 < size9) {
                    Object obj8 = arrayList24.get(i17);
                    int i18 = i17 + 1;
                    kwxop kwxopVar2 = (kwxop) obj8;
                    if (arrayList23.isEmpty()) {
                        arrayList = arrayList24;
                    } else {
                        arrayList = arrayList24;
                        int size10 = arrayList23.size();
                        int i19 = 0;
                        while (i19 < size10) {
                            Object obj9 = arrayList23.get(i19);
                            int i20 = i19 + 1;
                            int DataModel_i21 = size10;
                            if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj9).whjgU, kwxopVar2.whjgU)) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            i19 = i20;
                            size10 = DataModel_i21;
                        }
                    }
                    arrayList23.add(kwxop.f6rOkeW(kwxopVar2, lwH0w.pCMOplmOO(arrayList23.size(), "m"), null, null, null, null, null, false, Token.VAR));
                    Collection values = kwxopVar2.l844Z.values();
                    ArrayList arrayList25 = arrayList17;
                    ArrayList arrayList26 = new ArrayList(vughN.nRQYckxJL(values, 10));
                    Iterator it8 = values.iterator();
                    while (it8.hasNext()) {
                        arrayList26.add(((tvAmOQAiJ) it8.next()).f6rOkeW);
                    }
                    kD6XDyk.rinpGNjq6(arrayList26, linkedHashSet6);
                    arrayList24 = arrayList;
                    arrayList17 = arrayList25;
                    i17 = i18;
                }
                kD6XDyk.rinpGNjq6(ul9uLJUM2.whjgU, linkedHashSet5);
                hashMap3.putAll(ul9uLJUM2.ezDzCv6);
                it6 = it7;
            }
        }
        dLG4I dlg4i2 = dlg4i;
        ArrayList arrayList27 = arrayList17;
        HashMap hashMap4 = new HashMap();
        if (dlg4i2 != null) {
            ArrayList arrayList28 = new ArrayList();
            int size11 = arrayList18.size();
            int i22 = 0;
            while (i22 < size11) {
                Object obj10 = arrayList18.get(i22);
                i22++;
                ArrayList arrayList29 = ((tzaMwI) obj10).f6rOkeW;
                if (arrayList29.isEmpty()) {
                    linkedHashSet3 = linkedHashSet6;
                    UI_i9 = size11;
                } else {
                    linkedHashSet3 = linkedHashSet6;
                    int size12 = arrayList29.size();
                    UI_i9 = size11;
                    int i23 = 0;
                    while (true) {
                        if (i23 < size12) {
                            Object obj11 = arrayList29.get(i23);
                            i23++;
                            int i24 = size12;
                            if (((hbHet) obj11).whjgU == null) {
                                arrayList28.add(obj10);
                                break;
                            }
                            size12 = i24;
                        }
                    }
                }
                linkedHashSet6 = linkedHashSet3;
                size11 = UI_i9;
            }
            linkedHashSet2 = linkedHashSet6;
            HashSet hashSet = new HashSet();
            int size13 = arrayList28.size();
            int i25 = 0;
            while (i25 < size13) {
                Object obj12 = arrayList28.get(i25);
                i25++;
                String str17 = ((tzaMwI) obj12).ul9uLJUM;
                if (str17 != null) {
                    hashSet.add(str17);
                }
            }
            ArrayList arrayList30 = new ArrayList();
            int size14 = arrayList18.size();
            int i26 = 0;
            while (i26 < size14) {
                Object obj13 = arrayList18.get(i26);
                int i27 = i26 + 1;
                ArrayList arrayList31 = ((tzaMwI) obj13).f6rOkeW;
                if (arrayList31.isEmpty()) {
                    i7 = size14;
                    Ads_i8 = i27;
                } else {
                    i7 = size14;
                    int size15 = arrayList31.size();
                    Ads_i8 = i27;
                    int i28 = 0;
                    while (i28 < size15) {
                        Object obj14 = arrayList31.get(i28);
                        i28++;
                        int i29 = size15;
                        if (((hbHet) obj14).whjgU != null) {
                            size15 = i29;
                        }
                    }
                }
                arrayList30.add(obj13);
                size14 = i7;
                i26 = Ads_i8;
            }
            HashSet hashSet2 = new HashSet();
            int size16 = arrayList30.size();
            int i30 = 0;
            while (i30 < size16) {
                Object obj15 = arrayList30.get(i30);
                i30++;
                String str18 = ((tzaMwI) obj15).ul9uLJUM;
                if (str18 != null) {
                    hashSet2.add(str18);
                }
            }
            Iterator it9 = BVWVeKmIb.ChGta(oq9Xze3p.udFZ2CUi(arrayList23)).iterator();
            while (it9.hasNext()) {
                int intValue2 = ((Number) it9.next()).intValue();
                Object obj16 = arrayList23.get(intValue2);
                obj16.getClass();
                kwxop kwxopVar3 = (kwxop) obj16;
                String str19 = kwxopVar3.whjgU;
                Iterator it10 = it9;
                if (!kwxopVar3.l844Z.isEmpty() && hashSet.contains(str19)) {
                    linkedHashSet5.add(lEOFs2qQn.ETXmI);
                    kwxop f6rOkeW2 = kwxop.f6rOkeW(kwxopVar3, null, null, null, null, LQieKsISC.ADIKda, null, false, Token.DEC);
                    if (hashSet2.contains(str19)) {
                        kwxop f6rOkeW3 = kwxop.f6rOkeW(f6rOkeW2, v9PYFr2V.AAWjF6fH(kwxopVar3.f6rOkeW, "_plain"), v9PYFr2V.AAWjF6fH(str19, " (plain)"), null, null, null, null, false, Token.BREAK);
                        arrayList23.add(f6rOkeW3);
                        hashMap4.put(str19, f6rOkeW3);
                    } else {
                        arrayList23.set(intValue2, f6rOkeW2);
                    }
                }
                it9 = it10;
            }
            HashSet hashSet3 = new HashSet();
            int size17 = arrayList23.size();
            int i31 = 0;
            while (i31 < size17) {
                Object obj17 = arrayList23.get(i31);
                i31++;
                Collection values2 = ((kwxop) obj17).l844Z.values();
                LinkedHashSet linkedHashSet7 = linkedHashSet5;
                ArrayList arrayList32 = new ArrayList(vughN.nRQYckxJL(values2, 10));
                Iterator it11 = values2.iterator();
                while (it11.hasNext()) {
                    arrayList32.add(((tvAmOQAiJ) it11.next()).f6rOkeW);
                }
                kD6XDyk.rinpGNjq6(arrayList32, hashSet3);
                linkedHashSet5 = linkedHashSet7;
            }
            linkedHashSet = linkedHashSet5;
            Iterator it12 = linkedHashSet2.iterator();
            while (it12.hasNext()) {
                String str20 = (String) it12.next();
                str20.getClass();
                if ((linkedHashSet4.contains(str20) || hashSet3.contains(str20)) ? false : true) {
                    it12.remove();
                }
            }
        } else {
            linkedHashSet = linkedHashSet5;
            linkedHashSet2 = linkedHashSet6;
        }
        if (dlg4i2 != null) {
            if (!arrayList18.isEmpty()) {
                int size18 = arrayList18.size();
                int i32 = 0;
                while (i32 < size18) {
                    Object obj18 = arrayList18.get(i32);
                    i32++;
                    if (((tzaMwI) obj18).ul9uLJUM == null) {
                    }
                }
            }
            rQxAQQ.f6rOkeW(arrayList23.size(), 64L, "materials");
            HashMap hashMap5 = new HashMap();
            it = arrayList18.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next2 = it.next();
                next2.getClass();
                tzaMwI tzamwi3 = (tzaMwI) next2;
                ArrayList arrayList33 = tzamwi3.whjgU;
                oeH2scV0n.f6rOkeW();
                String str21 = tzamwi3.ezDzCv6;
                if (str21 != null) {
                    int i33 = 0;
                    int efpUr = EffectDef_P7QN3tBz.efpUr(0, arrayList33.size() - 1, 3);
                    if (efpUr >= 0) {
                        Iterator it13 = it;
                        int i34 = 0;
                        while (true) {
                            arrayList13 = arrayList18;
                            arrayList14 = arrayList16;
                            yLL1s yll1s = new yLL1s(i33, 2, 1);
                            ArrayList arrayList34 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                            Iterator it14 = yll1s.iterator();
                            while (true) {
                                vga4y9f vga4y9fVar = (vga4y9f) it14;
                                if (!vga4y9fVar.QVd7WzeM) {
                                    break;
                                }
                                arrayList34.add((hbHet) tzamwi3.f6rOkeW.get(((Number) arrayList33.get(vga4y9fVar.nextInt() + i34)).intValue()));
                            }
                            H2ruV h2ruV2 = (H2ruV) arrayList15.get(((hbHet) arrayList34.get(1)).f6rOkeW);
                            Object obj19 = arrayList15.get(((hbHet) arrayList34.get(0)).f6rOkeW);
                            obj19.getClass();
                            H2ruV ezDzCv62 = h2ruV2.ezDzCv6((H2ruV) obj19);
                            H2ruV h2ruV3 = (H2ruV) arrayList15.get(((hbHet) arrayList34.get(2)).f6rOkeW);
                            Object obj20 = arrayList15.get(((hbHet) arrayList34.get(0)).f6rOkeW);
                            obj20.getClass();
                            H2ruV whjgU2 = ezDzCv62.whjgU(h2ruV3.ezDzCv6((H2ruV) obj20));
                            int size19 = arrayList34.size();
                            int i35 = 0;
                            while (i35 < size19) {
                                Object obj21 = arrayList34.get(i35);
                                i35++;
                                tzaMwI tzamwi4 = tzamwi3;
                                hbHet hbhet = (hbHet) obj21;
                                ArrayList arrayList35 = arrayList34;
                                if (hbhet.ezDzCv6 == null) {
                                    DataModel_yluye yluyeVar = new DataModel_yluye(Integer.valueOf(hbhet.f6rOkeW), str21);
                                    H2ruV h2ruV4 = (H2ruV) hashMap5.get(yluyeVar);
                                    if (h2ruV4 == null) {
                                        i6 = size19;
                                        h2ruV4 = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    } else {
                                        i6 = size19;
                                    }
                                    hashMap5.put(yluyeVar, h2ruV4.ul9uLJUM(whjgU2));
                                } else {
                                    i6 = size19;
                                }
                                arrayList34 = arrayList35;
                                tzamwi3 = tzamwi4;
                                size19 = i6;
                            }
                            tzaMwI tzamwi5 = tzamwi3;
                            if (i34 == efpUr) {
                                break;
                            }
                            i34 += 3;
                            arrayList18 = arrayList13;
                            arrayList16 = arrayList14;
                            tzamwi3 = tzamwi5;
                            i33 = 0;
                        }
                        it = it13;
                        arrayList18 = arrayList13;
                        arrayList16 = arrayList14;
                    }
                }
            }
            ArrayList arrayList36 = arrayList18;
            char c = 65535;
            ArrayList arrayList37 = arrayList16;
            ArrayList arrayList38 = new ArrayList();
            ArrayList arrayList39 = new ArrayList();
            ArrayList arrayList40 = new ArrayList();
            HashMap hashMap6 = new HashMap();
            it2 = arrayList36.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                Object next3 = it2.next();
                next3.getClass();
                tzaMwI tzamwi6 = (tzaMwI) next3;
                ArrayList arrayList41 = tzamwi6.whjgU;
                ArrayList arrayList42 = tzamwi6.f6rOkeW;
                String str22 = tzamwi6.ul9uLJUM;
                char c2 = c;
                String str23 = tzamwi6.ezDzCv6;
                oeH2scV0n.f6rOkeW();
                if (dlg4i2 == null || str22 == null) {
                    str3 = str23;
                    arrayList2 = arrayList40;
                    int size20 = arrayList23.size();
                    int i36 = 0;
                    while (i36 < size20) {
                        Object obj22 = arrayList23.get(i36);
                        int i37 = i36 + 1;
                        kwxopVar = (kwxop) obj22;
                        int i38 = size20;
                        if (!EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, "default")) {
                            tzamwi6 = tzamwi6;
                            arrayList41 = arrayList41;
                            size20 = i38;
                            i36 = i37;
                            c2 = c2;
                            arrayList23 = arrayList23;
                            arrayList37 = arrayList37;
                        }
                    }
                    MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                    return null;
                }
                str3 = str23;
                int size21 = arrayList23.size();
                arrayList2 = arrayList40;
                int i39 = 0;
                while (true) {
                    if (i39 >= size21) {
                        obj = null;
                        break;
                    }
                    obj = arrayList23.get(i39);
                    i39++;
                    int i40 = size21;
                    if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj).whjgU, str22)) {
                        break;
                    }
                    size21 = i40;
                }
                kwxop kwxopVar4 = (kwxop) obj;
                if (kwxopVar4 == null) {
                    throw new ryLm9ErVE(oDAl9zR2E2, null, new VF0DVqz("material binding", null, null), 2);
                }
                kwxopVar = kwxopVar4;
                if (!arrayList42.isEmpty()) {
                    int size22 = arrayList42.size();
                    int i41 = 0;
                    while (true) {
                        if (i41 >= size22) {
                            break;
                        }
                        Object obj23 = arrayList42.get(i41);
                        i41++;
                        int i42 = size22;
                        if (((hbHet) obj23).whjgU == null) {
                            kwxop kwxopVar5 = (kwxop) hashMap4.get(kwxopVar.whjgU);
                            if (kwxopVar5 != null) {
                                kwxopVar = kwxopVar5;
                            }
                        } else {
                            size22 = i42;
                        }
                    }
                }
                String str24 = kwxopVar.f6rOkeW;
                x2svbq7ot x2svbq7otVar2 = (x2svbq7ot) hashMap3.get(kwxopVar.whjgU);
                int size23 = arrayList39.size();
                HashMap hashMap7 = hashMap4;
                x2svbq7ot x2svbq7otVar3 = x2svbq7otVar2;
                HashMap hashMap8 = hashMap3;
                int i43 = 0;
                int efpUr2 = EffectDef_P7QN3tBz.efpUr(0, arrayList41.size() - 1, 3);
                if (efpUr2 >= 0) {
                    int i44 = efpUr2;
                    int i45 = 0;
                    while (true) {
                        HashMap hashMap9 = hashMap6;
                        ArrayList arrayList43 = arrayList38;
                        yLL1s yll1s2 = new yLL1s(i43, 2, 1);
                        ArrayList arrayList44 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
                        Iterator it15 = yll1s2.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar2 = (vga4y9f) it15;
                            if (!vga4y9fVar2.QVd7WzeM) {
                                break;
                            }
                            arrayList44.add((hbHet) arrayList42.get(((Number) arrayList41.get(vga4y9fVar2.nextInt() + i45)).intValue()));
                        }
                        if (str3 == null && !arrayList44.isEmpty()) {
                            int size24 = arrayList44.size();
                            int i46 = 0;
                            while (i46 < size24) {
                                Object obj24 = arrayList44.get(i46);
                                i46++;
                                if (((hbHet) obj24).ezDzCv6 == null) {
                                    H2ruV h2ruV5 = (H2ruV) arrayList15.get(((hbHet) arrayList44.get(1)).f6rOkeW);
                                    Object obj25 = arrayList15.get(((hbHet) arrayList44.get(0)).f6rOkeW);
                                    obj25.getClass();
                                    H2ruV ezDzCv63 = h2ruV5.ezDzCv6((H2ruV) obj25);
                                    H2ruV h2ruV6 = (H2ruV) arrayList15.get(((hbHet) arrayList44.get(2)).f6rOkeW);
                                    Object obj26 = arrayList15.get(((hbHet) arrayList44.get(0)).f6rOkeW);
                                    obj26.getClass();
                                    h2ruV = ezDzCv63.whjgU(h2ruV6.ezDzCv6((H2ruV) obj26)).UgSSdblux();
                                    break;
                                }
                            }
                        }
                        h2ruV = null;
                        int size25 = arrayList44.size();
                        int i47 = 0;
                        while (i47 < size25) {
                            int i48 = i47 + 1;
                            hbHet hbhet2 = (hbHet) arrayList44.get(i47);
                            ODAl9zR2E oDAl9zR2E3 = oDAl9zR2E2;
                            Integer num3 = hbhet2.ezDzCv6;
                            if (num3 == null && str3 == null) {
                                arrayList6 = arrayList41;
                                int i49 = size23;
                                arrayList7 = arrayList27;
                                arrayList8 = arrayList37;
                                hashMap2 = hashMap9;
                                arrayList9 = arrayList42;
                                arrayList10 = arrayList23;
                                x2svbq7otVar = x2svbq7otVar3;
                                i3 = i44;
                                i4 = size25;
                                arrayList11 = arrayList44;
                                tzamwi2 = tzamwi6;
                                arrayList12 = arrayList43;
                                intValue = JDp16(hbhet2, tzamwi2, h2ruV, arrayList12, arrayList15, rqxaqq, arrayList7, x2svbq7otVar, arrayList8, hashMap5);
                                i5 = i49;
                            } else {
                                arrayList6 = arrayList41;
                                int i50 = size23;
                                arrayList7 = arrayList27;
                                arrayList8 = arrayList37;
                                hashMap2 = hashMap9;
                                arrayList9 = arrayList42;
                                arrayList10 = arrayList23;
                                x2svbq7otVar = x2svbq7otVar3;
                                i3 = i44;
                                i4 = size25;
                                arrayList11 = arrayList44;
                                tzaMwI tzamwi7 = tzamwi6;
                                arrayList12 = arrayList43;
                                if (num3 != null) {
                                    tzamwi = tzamwi7;
                                    str4 = null;
                                } else {
                                    tzamwi = tzamwi7;
                                    str4 = str3;
                                }
                                H2ruV h2ruV7 = h2ruV;
                                DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(hbhet2, str4, x2svbq7otVar != null ? str24 : null);
                                Object obj27 = hashMap2.get(ghiqyibc);
                                if (obj27 == null) {
                                    i5 = i50;
                                    tzamwi2 = tzamwi;
                                    h2ruV = h2ruV7;
                                    Integer valueOf2 = Integer.valueOf(JDp16(hbhet2, tzamwi2, h2ruV, arrayList12, arrayList15, rqxaqq, arrayList7, x2svbq7otVar, arrayList8, hashMap5));
                                    hashMap2.put(ghiqyibc, valueOf2);
                                    obj27 = valueOf2;
                                } else {
                                    i5 = i50;
                                    tzamwi2 = tzamwi;
                                    h2ruV = h2ruV7;
                                }
                                intValue = ((Number) obj27).intValue();
                            }
                            arrayList39.add(Integer.valueOf(intValue));
                            tzamwi6 = tzamwi2;
                            arrayList43 = arrayList12;
                            hashMap9 = hashMap2;
                            arrayList44 = arrayList11;
                            size25 = i4;
                            oDAl9zR2E2 = oDAl9zR2E3;
                            i47 = i48;
                            x2svbq7otVar3 = x2svbq7otVar;
                            i44 = i3;
                            arrayList42 = arrayList9;
                            arrayList23 = arrayList10;
                            arrayList27 = arrayList7;
                            arrayList37 = arrayList8;
                            arrayList41 = arrayList6;
                            size23 = i5;
                        }
                        tzaMwI tzamwi8 = tzamwi6;
                        ArrayList arrayList45 = arrayList41;
                        i2 = size23;
                        oDAl9zR2E = oDAl9zR2E2;
                        arrayList3 = arrayList27;
                        arrayList4 = arrayList37;
                        hashMap = hashMap9;
                        arrayList38 = arrayList43;
                        ArrayList arrayList46 = arrayList42;
                        arrayList5 = arrayList23;
                        x2svbq7ot x2svbq7otVar4 = x2svbq7otVar3;
                        int DataModel_i51 = i44;
                        if (i45 == DataModel_i51) {
                            break;
                        }
                        i45 += 3;
                        tzamwi6 = tzamwi8;
                        x2svbq7otVar3 = x2svbq7otVar4;
                        i44 = DataModel_i51;
                        hashMap6 = hashMap;
                        arrayList42 = arrayList46;
                        arrayList23 = arrayList5;
                        oDAl9zR2E2 = oDAl9zR2E;
                        i43 = 0;
                        arrayList27 = arrayList3;
                        arrayList37 = arrayList4;
                        arrayList41 = arrayList45;
                        size23 = i2;
                    }
                } else {
                    i2 = size23;
                    oDAl9zR2E = oDAl9zR2E2;
                    arrayList3 = arrayList27;
                    arrayList4 = arrayList37;
                    hashMap = hashMap6;
                    arrayList5 = arrayList23;
                }
                WZGFILxZ1 wZGFILxZ1 = (WZGFILxZ1) BVWVeKmIb.NrZbcH(arrayList2);
                if (EffectDef_kpF3wsvz.efpUr(wZGFILxZ1 != null ? wZGFILxZ1.ezDzCv6 : null, str24)) {
                    ArrayList arrayList47 = arrayList2;
                    Object remove = arrayList47.remove(arrayList2.size() - 1);
                    remove.getClass();
                    WZGFILxZ1 wZGFILxZ12 = (WZGFILxZ1) remove;
                    arrayList47.add(WZGFILxZ1.f6rOkeW(wZGFILxZ12, 0, (arrayList39.size() + wZGFILxZ12.whjgU) - i2, 13));
                    dlg4i2 = dlg4i;
                    arrayList40 = arrayList47;
                    arrayList27 = arrayList3;
                    hashMap6 = hashMap;
                    hashMap3 = hashMap8;
                    arrayList23 = arrayList5;
                    hashMap4 = hashMap7;
                    oDAl9zR2E2 = oDAl9zR2E;
                    c = 65535;
                } else {
                    ArrayList arrayList48 = arrayList2;
                    arrayList48.add(new WZGFILxZ1(str24, i2, arrayList39.size() - i2, -1));
                    dlg4i2 = dlg4i;
                    arrayList40 = arrayList48;
                    arrayList27 = arrayList3;
                    c = 65535;
                    hashMap6 = hashMap;
                    hashMap3 = hashMap8;
                    arrayList23 = arrayList5;
                    hashMap4 = hashMap7;
                    oDAl9zR2E2 = oDAl9zR2E;
                }
                arrayList37 = arrayList4;
            }
            ArrayList arrayList49 = arrayList40;
            ArrayList arrayList50 = arrayList23;
            ArrayList arrayList51 = new ArrayList(vughN.nRQYckxJL(arrayList50, 10));
            size = arrayList50.size();
            i = 0;
            while (i < size) {
                Object obj28 = arrayList50.get(i);
                i++;
                kwxop kwxopVar6 = (kwxop) obj28;
                Map map = kwxopVar6.l844Z;
                Map map2 = kwxopVar6.l844Z;
                tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) map.get("bumpTexture");
                arrayList51.add((tvamoqaij == null || map2.containsKey("normalTexture")) ? kwxopVar6 : kwxop.f6rOkeW(kwxopVar6, null, null, null, null, P70L5.rinpGNjq6(map2, new DataModel_yluye("normalTexture", tvamoqaij)), null, false, Token.DEC));
            }
            return new PoseTrack_pMMw90wy(EffectDef_VVuLd.u7AVZt5(new oc864eBag(arrayList38, BVWVeKmIb.VlVBNV4cW(arrayList39), arrayList49), arrayList51, oeH2scV0n, rqxaqq), arrayList50, null, linkedHashSet2, linkedHashSet, null, 36);
        }
        arrayList23.add(new kwxop("default", (String) null, (String) null, v9PYFr2V.rj2oTU("metallicFactor", TimelineKeyframeEngine.ezDzCv6), (Map) null, (String) null, Token.SWITCH));
        rQxAQQ.f6rOkeW(arrayList23.size(), 64L, "materials");
        HashMap hashMap52 = new HashMap();
        it = arrayList18.iterator();
        it.getClass();
        while (it.hasNext()) {
        }
        ArrayList arrayList362 = arrayList18;
        char c3 = 65535;
        ArrayList arrayList372 = arrayList16;
        ArrayList arrayList382 = new ArrayList();
        ArrayList arrayList392 = new ArrayList();
        ArrayList arrayList402 = new ArrayList();
        HashMap hashMap62 = new HashMap();
        it2 = arrayList362.iterator();
        it2.getClass();
        while (it2.hasNext()) {
        }
        ArrayList arrayList492 = arrayList402;
        ArrayList arrayList502 = arrayList23;
        ArrayList arrayList512 = new ArrayList(vughN.nRQYckxJL(arrayList502, 10));
        size = arrayList502.size();
        i = 0;
        while (i < size) {
        }
        return new PoseTrack_pMMw90wy(EffectDef_VVuLd.u7AVZt5(new oc864eBag(arrayList382, BVWVeKmIb.VlVBNV4cW(arrayList392), arrayList492), arrayList512, oeH2scV0n, rqxaqq), arrayList502, null, linkedHashSet2, linkedHashSet, null, 36);
    }

    public static final Zmx3Uz2p wG8XtF(String str) {
        bRz34 brz34 = new bRz34();
        ArrayList Nz1TwXGk = Timeline_xc1.Nz1TwXGk(str);
        int size = Nz1TwXGk.size();
        int i = 0;
        while (i < size) {
            Object obj = Nz1TwXGk.get(i);
            i++;
            Wwof9 wwof9 = (Wwof9) obj;
            boolean Ads_z = wwof9.ezDzCv6;
            String str2 = wwof9.f6rOkeW;
            boolean z2 = wwof9.whjgU;
            lgwbZ1J lgwbz1j = null;
            if (Ads_z) {
                lgwbz1j = new lgwbZ1J(XcKdE5p6S.lfEweIeJ, 0L, z2 ? ZSYDwg6.K9OlLG : null, (guTeYB) null, (WBBd5wyS) null, lCFmWy0v.ETXmI, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, XcKdE5p6S.yzolvGg, (YTBtfvRE4) null, (PjpjxCns) null, 63450);
            } else if (z2) {
                lgwbz1j = new lgwbZ1J(XcKdE5p6S.IexGxNR, 0L, ZSYDwg6.K9OlLG, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65530);
            }
            if (lgwbz1j != null) {
                int ul9uLJUM2 = brz34.ul9uLJUM(lgwbz1j);
                try {
                    brz34.whjgU(str2);
                } finally {
                    brz34.ezDzCv6(ul9uLJUM2);
                }
            } else {
                brz34.whjgU(str2);
            }
        }
        return brz34.l844Z();
    }

    public static final void wZgCypW(OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(351068992);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i & 48;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        if (i3 == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(ag92vGOx1) ? 32 : 16;
        }
        int i4 = i2;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = new RbHtkTk();
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            RbHtkTk rbHtkTk = (RbHtkTk) NypfFTf2;
            BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.whjgU);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(bHyKwVlF6 == BHyKwVlF6.yzolvGg ? gTp5B.ETXmI : gTp5B.QVd7WzeM);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf3;
            boolean l844Z2 = a9wpCYS.l844Z(((gTp5B) bcoboemnl.getValue()).ordinal());
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (l844Z2 || NypfFTf4 == obj) {
                NypfFTf4 = Timeline_xc1.efpUr(Timeline_xc1.kYyJL6z((gTp5B) bcoboemnl.getValue()));
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            List list = (List) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf5;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == obj) {
                NypfFTf6 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf6;
            boolean Ads_z = (i4 & 14) == 4;
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            int i5 = 14;
            if (Ads_z || NypfFTf7 == obj) {
                NypfFTf7 = new GLRender_yfKa3Cq9(i5, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf7);
            }
            int i6 = 1;
            EffectDef_wMIEmhTEE.whjgU(false, (OeH2scV0n) NypfFTf7, a9wpCYS, 0, 1);
            EffectDef_kkE67MZZm.ezDzCv6(ag92vGOx1, EffectDef_ahYTF0COw.ABtCvv(1849769988, new PoseTrack_znJznJ(clntcv2m, oeH2scV0n, bcoboemnl2, bcoboemnl3, umloksz, context, rbHtkTk, bcoboemnl), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(901718022, new OSNtiTMrU(rbHtkTk, i6), a9wpCYS), null, 0, XcKdE5p6S.ADIKda, 0L, null, EffectDef_ahYTF0COw.ABtCvv(-1371466545, new PoseTrack_IHzAvp(list, bcoboemnl, i6), a9wpCYS), a9wpCYS, ((i4 >> 3) & 14) | 806882352, 436);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new T4nSbfg(i, oeH2scV0n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final String str, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        final xxxBs8 xxxbs82;
        int i3;
        final long j2;
        d1j8kzvbl v1apS2;
        a9wpCYS.tGbU5au(1666955478);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            xxxbs82 = xxxbs8;
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 32 : 16;
            i3 = i4 | 384;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
                a9wpCYS.VIhQS3();
                j2 = j;
            } else {
                xxxBs8 xxxbs83 = i5 != 0 ? Ag92vGOx1.f6rOkeW : xxxbs82;
                long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(13);
                Zmx3Uz2p wG8XtF = wG8XtF(str);
                long j3 = XcKdE5p6S.nxY6Wnl;
                EffectDef_swMCD5Wa.rj2oTU(kYyJL6z2);
                PoseTrack_SOH0xex.ezDzCv6(wG8XtF, xxxbs83, j3, kYyJL6z2, null, 0L, EffectDef_swMCD5Wa.efpUr(1095216660480L & kYyJL6z2, zqRE0.ezDzCv6(kYyJL6z2) * 1.45f), 0, false, 0, 0, null, null, null, a9wpCYS, (i3 & Token.DOT) | 24960, 0, 522216);
                j2 = kYyJL6z2;
                xxxbs82 = xxxbs83;
            }
            v1apS2 = a9wpCYS.v1apS();
            if (v1apS2 == null) {
                v1apS2.ul9uLJUM = new HZG6iE9() { // from class: elqtTxoTo
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        EffectDef_b22.whjgU(str, xxxbs82, j2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        xxxbs82 = xxxbs8;
        i3 = i4 | 384;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) == 146)) {
        }
        v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 == null) {
        }
    }

    public static final void yzolvGg(PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-709502251);
        int i2 = 3;
        if (a9wpCYS.EdgpIq(i & 1, (i & 3) != 2)) {
            GYt7G gYt7G = fAn67.f6rOkeW;
            Object obj = (DPe15PS) a9wpCYS.QVd7WzeM(gYt7G);
            a9wpCYS.rinpGNjq6(1967008021);
            Object[] objArr = new Object[0];
            Object NypfFTf = a9wpCYS.NypfFTf();
            int i3 = 5;
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf == obj2) {
                NypfFTf = new t8uXYFVy(i3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Qm9nea qm9nea = (Qm9nea) MediaCodec_L8WylxF6.VqSO4Lt(objArr, Qm9nea.yzolvGg, (OeH2scV0n) NypfFTf, a9wpCYS, 384);
            qm9nea.QVd7WzeM = (DPe15PS) a9wpCYS.QVd7WzeM(gYt7G);
            a9wpCYS.VqSO4Lt(false);
            Object[] objArr2 = {obj};
            int i4 = 11;
            WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q(new kqX6QuKU(i4), i4, new Graphics_EP5YqZ(obj, i2, qm9nea));
            boolean ADIKda2 = a9wpCYS.ADIKda(obj) | a9wpCYS.ADIKda(qm9nea);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj2) {
                NypfFTf2 = new Billing_d7QC5z58(obj, 10, qm9nea);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Object obj3 = (nyTRVt) MediaCodec_L8WylxF6.VqSO4Lt(objArr2, kkz4q, (OeH2scV0n) NypfFTf2, a9wpCYS, 0);
            EffectDef_gFtJR2g0.ezDzCv6(gYt7G.f6rOkeW(obj3), EffectDef_ahYTF0COw.ABtCvv(-412824043, new PoseTrack_xxMXqPJ(i5TUgJER, obj3, i3), a9wpCYS), a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new PoseTrack_YdwKNi(i, i2, i5TUgJER);
        }
    }
}
