package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class hx1 {
    public final MediaCodec_z42[] AAWjF6fH;
    public final boolean[] ADIKda;
    public final Ads_WhJm0pmzs ETXmI;
    public jx1 HFMOOd6dn;
    public long K9OlLG;
    public b72 LyrUgTu;
    public final nMQlWfB QVd7WzeM;
    public boolean UgSSdblux;
    public final u62[] ezDzCv6;
    public final q52 f6rOkeW;
    public boolean l844Z;
    public final boolean[] pCMOplmOO;
    public boolean ul9uLJUM;
    public Graphics_o35Jb wZgCypW;
    public final Object whjgU;
    public hx1 yzolvGg;

    public hx1(MediaCodec_z42[] z42VarArr, long j, nMQlWfB nmqlwfb, mbcmDHmU mbcmdhmu, Ads_WhJm0pmzs whJm0pmzs, jx1 jx1Var, Graphics_o35Jb o35jb) {
        this.AAWjF6fH = z42VarArr;
        this.K9OlLG = j;
        this.QVd7WzeM = nmqlwfb;
        this.ETXmI = whJm0pmzs;
        w52 w52Var = jx1Var.f6rOkeW;
        this.whjgU = w52Var.f6rOkeW;
        this.HFMOOd6dn = jx1Var;
        this.LyrUgTu = b72.ul9uLJUM;
        this.wZgCypW = o35jb;
        this.ezDzCv6 = new u62[2];
        this.pCMOplmOO = new boolean[2];
        this.ADIKda = new boolean[2];
        long j2 = jx1Var.whjgU;
        whJm0pmzs.getClass();
        int i = iy1.QVd7WzeM;
        Pair pair = (Pair) w52Var.f6rOkeW;
        Object obj = pair.first;
        w52 f6rOkeW = w52Var.f6rOkeW(pair.second);
        tx1 tx1Var = (tx1) ((HashMap) whJm0pmzs.LyrUgTu).get(obj);
        tx1Var.getClass();
        ((HashSet) whJm0pmzs.VqSO4Lt).add(tx1Var);
        sx1 sx1Var = (sx1) ((HashMap) whJm0pmzs.K9OlLG).get(tx1Var);
        if (sx1Var != null) {
            sx1Var.f6rOkeW.wZgCypW(sx1Var.whjgU);
        }
        tx1Var.ezDzCv6.add(f6rOkeW);
        q52 ezDzCv6 = tx1Var.f6rOkeW.ezDzCv6(f6rOkeW, mbcmdhmu, j2);
        ((IdentityHashMap) whJm0pmzs.yzolvGg).put(ezDzCv6, tx1Var);
        whJm0pmzs.ETXmI();
        this.f6rOkeW = ezDzCv6;
    }

    public final Graphics_o35Jb AAWjF6fH() {
        return this.wZgCypW;
    }

    public final b72 ADIKda() {
        return this.LyrUgTu;
    }

    public final long HFMOOd6dn(Graphics_o35Jb o35jb, long j, boolean Ads_z, boolean[] zArr) {
        MediaCodec_z42[] z42VarArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= o35jb.AAWjF6fH) {
                break;
            }
            if (Ads_z || !o35jb.IexGxNR(this.wZgCypW, i)) {
                z2 = false;
            }
            this.ADIKda[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            z42VarArr = this.AAWjF6fH;
            if (i2 >= 2) {
                break;
            }
            z42VarArr[i2].getClass();
            i2++;
        }
        QVd7WzeM();
        this.wZgCypW = o35jb;
        if (this.yzolvGg == null) {
            int i3 = 0;
            while (true) {
                Graphics_o35Jb o35jb2 = this.wZgCypW;
                if (i3 >= o35jb2.AAWjF6fH) {
                    break;
                }
                o35jb2.Nz1TwXGk(i3);
                LyWrbTPVj lyWrbTPVj = ((LyWrbTPVj[]) this.wZgCypW.ETXmI)[i3];
                i3++;
            }
        }
        LyWrbTPVj[] lyWrbTPVjArr = (LyWrbTPVj[]) o35jb.ETXmI;
        q52 q52Var = this.f6rOkeW;
        boolean[] zArr2 = this.ADIKda;
        u62[] u62VarArr = this.ezDzCv6;
        long pCMOplmOO = q52Var.pCMOplmOO(lyWrbTPVjArr, zArr2, u62VarArr, zArr, j);
        for (int i4 = 0; i4 < 2; i4++) {
            z42VarArr[i4].getClass();
        }
        this.UgSSdblux = false;
        for (int i5 = 0; i5 < 2; i5++) {
            if (u62VarArr[i5] != null) {
                PoseTrack_ATPsxy9L.QsFrG(o35jb.Nz1TwXGk(i5));
                z42VarArr[i5].getClass();
                this.UgSSdblux = true;
            } else {
                PoseTrack_ATPsxy9L.QsFrG(lyWrbTPVjArr[i5] == null);
            }
        }
        return pCMOplmOO;
    }

    public final void QVd7WzeM() {
        if (this.yzolvGg != null) {
            return;
        }
        int i = 0;
        while (true) {
            Graphics_o35Jb o35jb = this.wZgCypW;
            if (i >= o35jb.AAWjF6fH) {
                return;
            }
            o35jb.Nz1TwXGk(i);
            LyWrbTPVj lyWrbTPVj = ((LyWrbTPVj[]) this.wZgCypW.ETXmI)[i];
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0465  */
    /* JADX WARN: Type inference failed for: r9v0, types: [int[], java.Ads_io.Serializable, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x0462 -> B:193:0x0436). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Graphics_o35Jb UgSSdblux(g8 g8Var) {
        String str;
        int i;
        int i2;
        long j;
        boolean Ads_z;
        int[] iArr;
        int length;
        PEWGpsR pEWGpsR;
        long j2;
        fLjBIi[] fljbiiArr;
        int[] iArr2;
        long[][] jArr;
        int i3;
        String str2;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Point point;
        Pair pair;
        Context context2;
        boolean z2;
        Context context3;
        int[] iArr3;
        b72 b72Var = this.LyrUgTu;
        nMQlWfB nmqlwfb = this.QVd7WzeM;
        MediaCodec_z42[] z42VarArr = this.AAWjF6fH;
        nmqlwfb.getClass();
        int[] iArr4 = new int[3];
        b9[][] b9VarArr = new b9[3][];
        int[][][] iArr5 = new int[3][][];
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = b72Var.f6rOkeW;
            b9VarArr[i4] = new b9[i5];
            iArr5[i4] = new int[i5][];
        }
        int i6 = 2;
        ?? r9 = new int[2];
        for (int i7 = 0; i7 < 2; i7++) {
            z42VarArr[i7].getClass();
            r9[i7] = 8;
        }
        int Ads_i8 = 0;
        while (Ads_i8 < b72Var.f6rOkeW) {
            b9 f6rOkeW = b72Var.f6rOkeW(Ads_i8);
            int UI_i9 = f6rOkeW.ezDzCv6;
            i42[] i42VarArr = f6rOkeW.ul9uLJUM;
            int i10 = f6rOkeW.f6rOkeW;
            int i11 = i6;
            int i12 = 0;
            int i13 = 0;
            boolean z3 = true;
            while (i12 < i6) {
                MediaCodec_z42 z42Var = z42VarArr[i12];
                int i14 = 0;
                MediaCodec_z42[] z42VarArr2 = z42VarArr;
                int i15 = 0;
                while (i14 < i10) {
                    i15 = Math.max(i15, z42Var.jFnKp(i42VarArr[i14]) & 7);
                    i14++;
                    b72Var = b72Var;
                }
                b72 b72Var2 = b72Var;
                boolean Ads_z4 = iArr4[i12] == 0;
                if (i15 > i13) {
                    i13 = i15;
                    z3 = Ads_z4;
                    i11 = i12;
                } else if (i15 == i13 && UI_i9 == 5 && !z3 && Ads_z4) {
                    i13 = i15;
                    i11 = i12;
                    z3 = true;
                }
                i12++;
                z42VarArr = z42VarArr2;
                b72Var = b72Var2;
                i6 = 2;
            }
            MediaCodec_z42[] z42VarArr3 = z42VarArr;
            b72 b72Var3 = b72Var;
            int i16 = i6;
            int i17 = i11;
            if (i17 == i16) {
                iArr3 = new int[i10];
            } else {
                MediaCodec_z42 z42Var2 = z42VarArr3[i17];
                int[] iArr6 = new int[i10];
                for (int i18 = 0; i18 < i10; i18++) {
                    iArr6[i18] = z42Var2.jFnKp(i42VarArr[i18]);
                }
                iArr3 = iArr6;
            }
            int i19 = iArr4[i17];
            b9VarArr[i17][i19] = f6rOkeW;
            iArr5[i17][i19] = iArr3;
            iArr4[i17] = i19 + 1;
            Ads_i8++;
            z42VarArr = z42VarArr3;
            b72Var = b72Var3;
            i6 = 2;
        }
        MediaCodec_z42[] z42VarArr4 = z42VarArr;
        int i20 = i6;
        b72[] b72VarArr = new b72[i20];
        String[] strArr = new String[i20];
        int[] iArr7 = new int[i20];
        int DataModel_i21 = 0;
        while (DataModel_i21 < i20) {
            int i22 = iArr4[DataModel_i21];
            b72VarArr[DataModel_i21] = new b72((b9[]) to0.wZgCypW(i22, b9VarArr[DataModel_i21]));
            iArr5[DataModel_i21] = (int[][]) to0.wZgCypW(i22, iArr5[DataModel_i21]);
            strArr[DataModel_i21] = z42VarArr4[DataModel_i21].K9OlLG();
            iArr7[DataModel_i21] = z42VarArr4[DataModel_i21].AAWjF6fH;
            DataModel_i21++;
            i20 = 2;
        }
        int i23 = i20;
        R5URuM3l r5URuM3l = new R5URuM3l(iArr7, b72VarArr, r9, iArr5, new b72((b9[]) to0.wZgCypW(iArr4[i23], b9VarArr[i23])));
        nmqlwfb.UgSSdblux = Thread.currentThread();
        if (nmqlwfb.ADIKda == null && (context3 = nmqlwfb.ezDzCv6) != null) {
            nmqlwfb.ADIKda = Boolean.valueOf(to0.AAWjF6fH(context3));
        }
        if (nmqlwfb.l844Z.efpUr && Build.VERSION.SDK_INT >= 32 && nmqlwfb.HFMOOd6dn == null) {
            nmqlwfb.HFMOOd6dn = new dFMsijD(nmqlwfb.ezDzCv6, new UI_Q0IZm(15, nmqlwfb), nmqlwfb.ADIKda);
        }
        int i24 = 2;
        fLjBIi[] fljbiiArr2 = new fLjBIi[2];
        nMQlWfB.QVd7WzeM(r5URuM3l, nmqlwfb.l844Z);
        nMQlWfB.ETXmI(r5URuM3l, nmqlwfb.l844Z, fljbiiArr2);
        nMQlWfB.f6rOkeW(r5URuM3l, nmqlwfb.l844Z, fljbiiArr2);
        MLInfer_Ov0u16d9 ov0u16d9 = nmqlwfb.l844Z;
        Pair whjgU = nMQlWfB.whjgU(fljbiiArr2, 1);
        if (whjgU == null) {
            int i25 = 0;
            while (true) {
                if (i25 >= i24) {
                    z2 = false;
                    break;
                }
                if (r5URuM3l.f6rOkeW[i25] == i24 && r5URuM3l.whjgU[i25].f6rOkeW > 0) {
                    z2 = true;
                    break;
                }
                i25++;
                i24 = 2;
            }
            Pair ezDzCv6 = nMQlWfB.ezDzCv6(1, r5URuM3l, iArr5, new dFMsijD(nmqlwfb, ov0u16d9, z2, r9), fLotV250.QVd7WzeM);
            if (ezDzCv6 != null) {
                fljbiiArr2[((Integer) ezDzCv6.second).intValue()] = (fLjBIi) ezDzCv6.first;
            }
            whjgU = ezDzCv6;
        }
        if (whjgU == null) {
            str = null;
        } else {
            fLjBIi fljbii = (fLjBIi) whjgU.first;
            str = fljbii.f6rOkeW.ul9uLJUM[fljbii.whjgU[0]].ul9uLJUM;
        }
        Pair whjgU2 = nMQlWfB.whjgU(fljbiiArr2, 2);
        Pair whjgU3 = nMQlWfB.whjgU(fljbiiArr2, 4);
        if (whjgU2 == null && whjgU3 == null) {
            ov0u16d9.VqSO4Lt.getClass();
            if (!ov0u16d9.HFMOOd6dn || (context2 = nmqlwfb.ezDzCv6) == null) {
                point = null;
            } else {
                String str3 = to0.f6rOkeW;
                DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && to0.AAWjF6fH(context2)) {
                    String yzolvGg = Build.VERSION.SDK_INT < 28 ? to0.yzolvGg("sys.display-size") : to0.yzolvGg("vendor.display-size");
                    if (!TextUtils.isEmpty(yzolvGg)) {
                        try {
                            String[] split = yzolvGg.trim().split("x", -1);
                            if (split.length == 2) {
                                int parseInt = Integer.parseInt(split[0]);
                                int parseInt2 = Integer.parseInt(split[1]);
                                if (parseInt > 0 && parseInt2 > 0) {
                                    point = new Point(parseInt, parseInt2);
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                        EffectDef_ZbzY8.A05T2PMh("Invalid display size: ".concat(String.valueOf(yzolvGg)));
                    }
                    if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context2.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                    }
                }
                point = new Point();
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            Pair ezDzCv62 = nMQlWfB.ezDzCv6(2, r5URuM3l, iArr5, new PoseTrack_BwRocq(ov0u16d9, str, (Object) r9, point), fLotV250.LyrUgTu);
            if (ezDzCv62 == null) {
                ov0u16d9.VqSO4Lt.getClass();
                pair = nMQlWfB.ezDzCv6(4, r5URuM3l, iArr5, new WorkMgr_ODfsaj(21, ov0u16d9), fLotV250.ETXmI);
            } else {
                pair = null;
            }
            if (pair != null) {
                fljbiiArr2[((Integer) pair.second).intValue()] = (fLjBIi) pair.first;
            } else if (ezDzCv62 != null) {
                fljbiiArr2[((Integer) ezDzCv62.second).intValue()] = (fLjBIi) ezDzCv62.first;
            }
        }
        if (nMQlWfB.whjgU(fljbiiArr2, 3) == null) {
            ov0u16d9.VqSO4Lt.getClass();
            if (!ov0u16d9.rGxYDgGQl || (context = nmqlwfb.ezDzCv6) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                str2 = null;
            } else {
                String str4 = to0.f6rOkeW;
                str2 = locale.toLanguageTag();
            }
            Pair ezDzCv63 = nMQlWfB.ezDzCv6(3, r5URuM3l, iArr5, new UI_SfPYoFu(0, ov0u16d9, str, str2), fLotV250.yzolvGg);
            if (ezDzCv63 != null) {
                fljbiiArr2[((Integer) ezDzCv63.second).intValue()] = (fLjBIi) ezDzCv63.first;
            }
        }
        ov0u16d9.VqSO4Lt.getClass();
        m41 m41Var = new m41(4);
        for (int i26 = 0; i26 < 2; i26++) {
            fLjBIi fljbii2 = fljbiiArr2[i26];
            if (fljbii2 != null && !ov0u16d9.JDp16.get(i26)) {
                n41 n41Var = ov0u16d9.v1apS;
                b9 b9Var = fljbii2.f6rOkeW;
                if (!n41Var.contains(Integer.valueOf(b9Var.ezDzCv6))) {
                    m41Var.UgSSdblux(b9Var.whjgU);
                    int i27 = 0;
                    while (true) {
                        int[] iArr8 = fljbii2.whjgU;
                        if (i27 < iArr8.length) {
                            String str5 = b9Var.ul9uLJUM[iArr8[i27]].yzolvGg;
                            if (str5 != null) {
                                m41Var.UgSSdblux(str5);
                            }
                            i27++;
                        }
                    }
                }
            }
        }
        n41 pCMOplmOO = m41Var.pCMOplmOO();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i28 = 0; i28 < 2; i28++) {
            if (r5URuM3l.f6rOkeW[i28] == 5) {
                b72 b72Var4 = r5URuM3l.whjgU[i28];
                for (int i29 = 0; i29 < b72Var4.f6rOkeW; i29++) {
                    b9 f6rOkeW2 = b72Var4.f6rOkeW(i29);
                    arrayList.add(f6rOkeW2);
                    int[] iArr9 = (int[]) iArr5[i28][i29].clone();
                    for (int i30 = 0; i30 < iArr9.length; i30++) {
                        String str6 = f6rOkeW2.ul9uLJUM[i30].yzolvGg;
                        if (str6 != null && !pCMOplmOO.contains(str6)) {
                            iArr9[i30] = 128;
                        }
                    }
                    arrayList2.add(iArr9);
                }
            }
        }
        int i31 = Token.CATCH;
        int size = arrayList.size();
        b9[] b9VarArr2 = new b9[size];
        String str7 = to0.f6rOkeW;
        PoseTrack_ATPsxy9L.QsFrG(arrayList.size() == size);
        arrayList.toArray(b9VarArr2);
        b72 b72Var5 = new b72(b9VarArr2);
        int size2 = arrayList2.size();
        int[][] iArr10 = new int[size2][];
        PoseTrack_ATPsxy9L.QsFrG(arrayList2.size() == size2);
        arrayList2.toArray(iArr10);
        int i32 = 0;
        while (true) {
            i = 2;
            if (i32 >= 2) {
                i2 = 0;
                break;
            }
            if (r5URuM3l.f6rOkeW[i32] == 5) {
                fLjBIi AAWjF6fH = nMQlWfB.AAWjF6fH(b72Var5, iArr10, ov0u16d9);
                fljbiiArr2[i32] = AAWjF6fH;
                if (AAWjF6fH == null) {
                    i2 = 0;
                    break;
                }
                int indexOf = b72Var5.whjgU.indexOf(AAWjF6fH.f6rOkeW);
                if (indexOf < 0) {
                    indexOf = -1;
                }
                i3 = i31;
                Arrays.fill(iArr10[indexOf], i3);
            } else {
                i3 = i31;
            }
            i32++;
            i31 = i3;
        }
        i = 2;
        if (i2 >= i) {
            nMQlWfB.QVd7WzeM(r5URuM3l, nmqlwfb.l844Z);
            nMQlWfB.ETXmI(r5URuM3l, nmqlwfb.l844Z, fljbiiArr2);
            nMQlWfB.f6rOkeW(r5URuM3l, nmqlwfb.l844Z, fljbiiArr2);
            gUgBW1mY gugbw1my = nmqlwfb.AAWjF6fH;
            nmqlwfb.whjgU.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (int i33 = 0; i33 < 2; i33++) {
                fLjBIi fljbii3 = fljbiiArr2[i33];
                if (fljbii3 == null || fljbii3.whjgU.length <= 1) {
                    arrayList3.add(null);
                } else {
                    d41 d41Var = h41.AAWjF6fH;
                    c41 c41Var = new c41(4);
                    c41Var.f6rOkeW(new fSsNh(0L, 0L));
                    arrayList3.add(c41Var);
                }
            }
            int i34 = 2;
            long[][] jArr2 = new long[2][];
            int i35 = 0;
            while (true) {
                j = -1;
                if (i35 >= i34) {
                    break;
                }
                fLjBIi fljbii4 = fljbiiArr2[i35];
                if (fljbii4 == null) {
                    jArr2[i35] = new long[0];
                } else {
                    int[] iArr11 = fljbii4.whjgU;
                    jArr2[i35] = new long[iArr11.length];
                    for (int i36 = 0; i36 < iArr11.length; i36++) {
                        long j3 = fljbii4.f6rOkeW.ul9uLJUM[iArr11[i36]].AAWjF6fH;
                        long[] jArr3 = jArr2[i35];
                        if (j3 == -1) {
                            j3 = 0;
                        }
                        jArr3[i36] = j3;
                    }
                    Arrays.sort(jArr2[i35]);
                }
                i35++;
                i34 = 2;
            }
            int i37 = i34;
            int[] iArr12 = new int[i37];
            long[] jArr4 = new long[i37];
            int i38 = 0;
            while (i38 < i37) {
                long[] jArr5 = jArr2[i38];
                jArr4[i38] = jArr5.length == 0 ? 0L : jArr5[0];
                i38++;
                i37 = 2;
            }
            PEWGpsR.ezDzCv6(arrayList3, jArr4);
            DataModel_i51 i51Var = new DataModel_i51(new TreeMap(DataModel_k51.AAWjF6fH), new DataModel_DbhuhH());
            int i39 = 0;
            while (i39 < 2) {
                int length2 = jArr2[i39].length;
                if (length2 <= 1) {
                    fljbiiArr = fljbiiArr2;
                    jArr = jArr2;
                    iArr2 = iArr12;
                    j2 = j;
                } else {
                    double[] dArr = new double[length2];
                    j2 = j;
                    int i40 = 0;
                    while (true) {
                        long[] jArr6 = jArr2[i39];
                        fljbiiArr = fljbiiArr2;
                        double d = 0.0d;
                        if (i40 >= jArr6.length) {
                            break;
                        }
                        long[][] jArr7 = jArr2;
                        int[] iArr13 = iArr12;
                        long j4 = jArr6[i40];
                        if (j4 != j2) {
                            d = Math.log(j4);
                        }
                        dArr[i40] = d;
                        i40++;
                        iArr12 = iArr13;
                        jArr2 = jArr7;
                        fljbiiArr2 = fljbiiArr;
                    }
                    long[][] jArr8 = jArr2;
                    iArr2 = iArr12;
                    int i41 = length2 - 1;
                    double d2 = dArr[i41] - dArr[0];
                    int i42 = 0;
                    while (i42 < i41) {
                        double d3 = dArr[i42];
                        i42++;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i42]) * 0.5d) - dArr[0]) / d2);
                        long[][] jArr9 = jArr8;
                        Integer valueOf2 = Integer.valueOf(i39);
                        double d4 = d2;
                        Map map = i51Var.ETXmI;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            List list = (List) i51Var.LyrUgTu.mo308f6rOkeW();
                            if (!list.add(valueOf2)) {
                                throw new AssertionError("New Collection violated the Collection spec");
                            }
                            i51Var.yzolvGg++;
                            map.put(valueOf, list);
                        } else if (collection.add(valueOf2)) {
                            i51Var.yzolvGg++;
                        }
                        jArr8 = jArr9;
                        d2 = d4;
                    }
                    jArr = jArr8;
                }
                i39++;
                iArr12 = iArr2;
                fljbiiArr2 = fljbiiArr;
                j = j2;
                jArr2 = jArr;
            }
            fLjBIi[] fljbiiArr3 = fljbiiArr2;
            long[][] jArr10 = jArr2;
            int[] iArr14 = iArr12;
            Collection collection2 = i51Var.AAWjF6fH;
            if (collection2 == null) {
                collection2 = i51Var.f6rOkeW();
                i51Var.AAWjF6fH = collection2;
            }
            h41 O6GpiiET = h41.O6GpiiET(collection2);
            for (int i43 = 0; i43 < O6GpiiET.size(); i43++) {
                int intValue = ((Integer) O6GpiiET.get(i43)).intValue();
                int i44 = iArr14[intValue] + 1;
                iArr14[intValue] = i44;
                jArr4[intValue] = jArr10[intValue][i44];
                PEWGpsR.ezDzCv6(arrayList3, jArr4);
            }
            for (int i45 = 0; i45 < 2; i45++) {
                if (arrayList3.get(i45) != null) {
                    long j5 = jArr4[i45];
                    jArr4[i45] = j5 + j5;
                }
            }
            PEWGpsR.ezDzCv6(arrayList3, jArr4);
            PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i46 = 0;
            int i47 = 0;
            while (i46 < arrayList3.size()) {
                c41 c41Var2 = (c41) arrayList3.get(i46);
                l51 UgSSdblux = c41Var2 == null ? l51.yzolvGg : c41Var2.UgSSdblux();
                UgSSdblux.getClass();
                int length3 = objArr.length;
                int i48 = i47 + 1;
                int ul9uLJUM = a41.ul9uLJUM(length3, i48);
                if (ul9uLJUM > length3) {
                    objArr = Arrays.copyOf(objArr, ul9uLJUM);
                }
                objArr[i47] = UgSSdblux;
                i46++;
                i47 = i48;
            }
            l51 LjzdkTaiR = h41.LjzdkTaiR(i47, objArr);
            int i49 = 2;
            LyWrbTPVj[] lyWrbTPVjArr = new LyWrbTPVj[2];
            int i50 = 0;
            while (i50 < i49) {
                fLjBIi fljbii5 = fljbiiArr3[i50];
                if (fljbii5 != null && (length = (iArr = fljbii5.whjgU).length) != 0) {
                    b9 b9Var2 = fljbii5.f6rOkeW;
                    if (length == 1) {
                        pEWGpsR = new PEWGpsR(b9Var2, new int[]{iArr[0]}, fLotV250.AAWjF6fH);
                    } else {
                        h41 h41Var = (h41) LjzdkTaiR.get(i50);
                        gugbw1my.getClass();
                        PEWGpsR pEWGpsR2 = new PEWGpsR(b9Var2, iArr, (fLotV250) gugbw1my.AAWjF6fH);
                        h41.O6GpiiET(h41Var);
                        pEWGpsR = pEWGpsR2;
                    }
                    lyWrbTPVjArr[i50] = pEWGpsR;
                }
                i50++;
                i49 = 2;
            }
            ly1[] ly1VarArr = new ly1[i49];
            int DataModel_i51 = 0;
            while (DataModel_i51 < i49) {
                ly1VarArr[DataModel_i51] = (nmqlwfb.l844Z.JDp16.get(DataModel_i51) || nmqlwfb.l844Z.v1apS.contains(Integer.valueOf(r5URuM3l.f6rOkeW[DataModel_i51])) || (r5URuM3l.f6rOkeW[DataModel_i51] != -2 && lyWrbTPVjArr[DataModel_i51] == null)) ? null : ly1.f6rOkeW;
                DataModel_i51++;
                i49 = 2;
            }
            MLInfer_Ov0u16d9 ov0u16d92 = nmqlwfb.l844Z;
            ov0u16d92.getClass();
            ov0u16d92.VqSO4Lt.getClass();
            Pair create = Pair.create(ly1VarArr, lyWrbTPVjArr);
            LyWrbTPVj[] lyWrbTPVjArr2 = (LyWrbTPVj[]) create.second;
            int length4 = lyWrbTPVjArr2.length;
            List[] listArr = new List[length4];
            for (int UI_i52 = 0; UI_i52 < lyWrbTPVjArr2.length; UI_i52++) {
                LyWrbTPVj lyWrbTPVj = lyWrbTPVjArr2[UI_i52];
                listArr[UI_i52] = lyWrbTPVj != null ? h41.VqSO4Lt(lyWrbTPVj) : l51.yzolvGg;
            }
            c41 c41Var3 = new c41(4);
            for (int i53 = 0; i53 < 2; i53++) {
                b72 b72Var6 = b72VarArr[i53];
                int i54 = 0;
                while (i54 < b72Var6.f6rOkeW) {
                    b9 f6rOkeW3 = b72Var6.f6rOkeW(i54);
                    int i55 = b72VarArr[i53].f6rOkeW(i54).f6rOkeW;
                    int[] iArr15 = new int[i55];
                    int i56 = 0;
                    int i57 = 0;
                    while (i56 < i55) {
                        List[] listArr2 = listArr;
                        if ((iArr5[i53][i54][i56] & 7) == 4) {
                            iArr15[i57] = i56;
                            i57++;
                        }
                        i56++;
                        listArr = listArr2;
                    }
                    List[] listArr3 = listArr;
                    int[] copyOf = Arrays.copyOf(iArr15, i57);
                    int i58 = 16;
                    b72 b72Var7 = b72Var6;
                    String str8 = null;
                    int i59 = 0;
                    boolean z5 = false;
                    int i60 = 0;
                    while (i59 < copyOf.length) {
                        String str9 = b72VarArr[i53].f6rOkeW(i54).ul9uLJUM[copyOf[i59]].wZgCypW;
                        int i61 = i60 + 1;
                        if (i60 == 0) {
                            str8 = str9;
                        } else {
                            z5 = (!Objects.equals(str8, str9)) | z5;
                        }
                        i58 = Math.min(i58, iArr5[i53][i54][i59] & 24);
                        i59++;
                        i60 = i61;
                    }
                    if (z5) {
                        i58 = Math.min(i58, r5URuM3l.ezDzCv6[i53]);
                    }
                    boolean z6 = i58 != 0;
                    int i62 = f6rOkeW3.f6rOkeW;
                    int[] iArr16 = new int[i62];
                    boolean[] zArr = new boolean[i62];
                    int i63 = 0;
                    while (i63 < i62) {
                        iArr16[i63] = iArr5[i53][i54][i63] & 7;
                        boolean z7 = false;
                        int i64 = 0;
                        while (i64 < length4) {
                            int i65 = length4;
                            List list2 = listArr3[i64];
                            int i66 = i62;
                            int i67 = i54;
                            int i68 = 0;
                            while (true) {
                                if (i68 < list2.size()) {
                                    LyWrbTPVj lyWrbTPVj2 = (LyWrbTPVj) list2.get(i68);
                                    List list3 = list2;
                                    if (lyWrbTPVj2.f6rOkeW().equals(f6rOkeW3) && lyWrbTPVj2.JYycKj(i63) != -1) {
                                        z7 = true;
                                        break;
                                    }
                                    i68++;
                                    list2 = list3;
                                }
                            }
                            i64++;
                            length4 = i65;
                            i62 = i66;
                            i54 = i67;
                        }
                        zArr[i63] = z7;
                        i63++;
                        i54 = i54;
                    }
                    c41Var3.f6rOkeW(new je(f6rOkeW3, z6, iArr16, zArr));
                    b72Var6 = b72Var7;
                    i54++;
                    listArr = listArr3;
                    length4 = length4;
                }
            }
            b72 b72Var8 = r5URuM3l.ul9uLJUM;
            for (int i69 = 0; i69 < b72Var8.f6rOkeW; i69++) {
                b9 f6rOkeW4 = b72Var8.f6rOkeW(i69);
                int i70 = f6rOkeW4.f6rOkeW;
                int[] iArr17 = new int[i70];
                Arrays.fill(iArr17, 0);
                c41Var3.f6rOkeW(new je(f6rOkeW4, false, iArr17, new boolean[i70]));
            }
            Graphics_o35Jb o35jb = new Graphics_o35Jb((ly1[]) create.first, (LyWrbTPVj[]) create.second, new cf(c41Var3.UgSSdblux()), r5URuM3l);
            LyWrbTPVj[] lyWrbTPVjArr3 = (LyWrbTPVj[]) o35jb.ETXmI;
            for (int i71 = 0; i71 < o35jb.AAWjF6fH; i71++) {
                if (o35jb.Nz1TwXGk(i71)) {
                    if (lyWrbTPVjArr3[i71] == null) {
                        z42VarArr4[i71].getClass();
                        Ads_z = false;
                    } else {
                        Ads_z = true;
                    }
                    PoseTrack_ATPsxy9L.QsFrG(Ads_z);
                } else {
                    PoseTrack_ATPsxy9L.QsFrG(lyWrbTPVjArr3[i71] == null);
                }
            }
            for (LyWrbTPVj lyWrbTPVj3 : lyWrbTPVjArr3) {
            }
            return o35jb;
        }
        int i72 = r5URuM3l.f6rOkeW[i2];
        if (i72 != i && i72 != 1) {
            if (i72 != 3 && i72 != 4) {
                if (i72 != 5 && fljbiiArr2[i2] == null) {
                    fljbiiArr2[i2] = nMQlWfB.AAWjF6fH(r5URuM3l.whjgU[i2], iArr5[i2], ov0u16d9);
                }
                i2++;
                i = 2;
                if (i2 >= i) {
                }
            }
        }
        i2++;
        i = 2;
        if (i2 >= i) {
        }
    }

    public final boolean ezDzCv6() {
        if (this.l844Z) {
            return whjgU() || ul9uLJUM() - this.HFMOOd6dn.whjgU >= -9223372036854775807L;
        }
        return false;
    }

    public final long f6rOkeW() {
        return this.HFMOOd6dn.whjgU + this.K9OlLG;
    }

    public final void l844Z(g8 g8Var) {
        this.l844Z = true;
        this.LyrUgTu = this.f6rOkeW.K9OlLG();
        Graphics_o35Jb UgSSdblux = UgSSdblux(g8Var);
        jx1 jx1Var = this.HFMOOd6dn;
        long j = jx1Var.whjgU;
        long j2 = jx1Var.l844Z;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long HFMOOd6dn = HFMOOd6dn(UgSSdblux, j, false, new boolean[2]);
        long j3 = this.K9OlLG;
        jx1 jx1Var2 = this.HFMOOd6dn;
        this.K9OlLG = (jx1Var2.whjgU - HFMOOd6dn) + j3;
        this.HFMOOd6dn = jx1Var2.f6rOkeW(HFMOOd6dn, jx1Var2.ezDzCv6);
    }

    public final void pCMOplmOO() {
        QVd7WzeM();
        Ads_WhJm0pmzs whJm0pmzs = this.ETXmI;
        q52 q52Var = this.f6rOkeW;
        try {
            IdentityHashMap identityHashMap = (IdentityHashMap) whJm0pmzs.yzolvGg;
            tx1 tx1Var = (tx1) identityHashMap.remove(q52Var);
            tx1Var.getClass();
            tx1Var.f6rOkeW.whjgU(q52Var);
            tx1Var.ezDzCv6.remove(q52Var.ADIKda);
            if (!identityHashMap.isEmpty()) {
                whJm0pmzs.ETXmI();
            }
            whJm0pmzs.wZgCypW(tx1Var);
        } catch (RuntimeException e) {
            EffectDef_ZbzY8.VIhQS3("Period release failed.", e);
        }
    }

    public final long ul9uLJUM() {
        if (!this.l844Z) {
            return this.HFMOOd6dn.whjgU;
        }
        long ul9uLJUM = this.UgSSdblux ? this.f6rOkeW.ul9uLJUM() : Long.MIN_VALUE;
        return ul9uLJUM == Long.MIN_VALUE ? this.HFMOOd6dn.l844Z : ul9uLJUM;
    }

    public final boolean whjgU() {
        if (this.l844Z) {
            return !this.UgSSdblux || this.f6rOkeW.ul9uLJUM() == Long.MIN_VALUE;
        }
        return false;
    }
}
