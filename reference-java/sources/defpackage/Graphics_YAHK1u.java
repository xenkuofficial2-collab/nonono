package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes2.dex */
public final class Graphics_YAHK1u {
    public Object UgSSdblux;
    public Object ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public Object ul9uLJUM;
    public Object whjgU;

    public Graphics_YAHK1u(Gs0LuPN gs0LuPN, byte[] bArr, int i, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        this.whjgU = bArr;
        this.f6rOkeW = i;
        this.ezDzCv6 = oeH2scV0n;
        this.ul9uLJUM = rqxaqq;
        this.l844Z = gs0LuPN.l844Z("bufferViews");
        this.UgSSdblux = gs0LuPN.l844Z("accessors");
    }

    public static ArrayList LjzdkTaiR(Graphics_YAHK1u yAHK1u, int i, String str, int i2, int i3) {
        boolean Ads_z;
        boolean z2;
        long j;
        int i4;
        int i5;
        boolean z3;
        Integer num;
        Gs0LuPN gs0LuPN;
        int i6;
        int i7;
        String str2;
        ArrayList arrayList;
        int l844Z;
        long j2;
        Graphics_YAHK1u yAHK1u2 = yAHK1u;
        boolean Ads_z4 = (i3 & 8) == 0;
        boolean z5 = (i3 & 16) == 0;
        OeH2scV0n oeH2scV0n = (OeH2scV0n) yAHK1u2.ezDzCv6;
        Gs0LuPN VqSO4Lt = yAHK1u.VqSO4Lt(i);
        LinkedHashMap linkedHashMap = VqSO4Lt.f6rOkeW;
        if (!VqSO4Lt.pCMOplmOO("type").equals(str)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int efpUr = EffectDef_Vc02bE4.efpUr(VqSO4Lt, "count", null);
        if (efpUr <= 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        rQxAQQ rqxaqq = (rQxAQQ) yAHK1u2.ul9uLJUM;
        String str3 = Ads_z4 ? "triangles" : "accessor elements";
        long j3 = efpUr;
        if (Ads_z4) {
            j3 = (j3 + 2) / 3;
        }
        if (Ads_z4) {
            Ads_z = Ads_z4;
            z2 = z5;
            j = rqxaqq.whjgU;
        } else {
            Ads_z = Ads_z4;
            z2 = z5;
            j = rqxaqq.ezDzCv6;
        }
        rqxaqq.getClass();
        rQxAQQ.f6rOkeW(j3, j, str3);
        int efpUr2 = EffectDef_Vc02bE4.efpUr(VqSO4Lt, "componentType", null);
        boolean QVd7WzeM = VqSO4Lt.QVd7WzeM("normalized", false);
        if (!z2 ? !(!Ads_z ? !((efpUr2 != 5126 || QVd7WzeM) && !(oq9Xze3p.w1oFEcp8(5120, 5121, 5122, 5123).contains(Integer.valueOf(efpUr2)) && QVd7WzeM)) : !(!oq9Xze3p.w1oFEcp8(5121, 5123, 5125).contains(Integer.valueOf(efpUr2)) || QVd7WzeM)) : !(!oq9Xze3p.w1oFEcp8(5121, 5123).contains(Integer.valueOf(efpUr2)) || QVd7WzeM)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        switch (efpUr2) {
            case 5120:
            case 5121:
                i4 = efpUr2;
                i5 = 1;
                break;
            case 5122:
            case 5123:
                i4 = efpUr2;
                i5 = 2;
                break;
            default:
                i4 = efpUr2;
                i5 = 4;
                break;
        }
        if (linkedHashMap.containsKey("bufferView")) {
            Gs0LuPN YjE2wtb2 = yAHK1u2.YjE2wtb2(EffectDef_Vc02bE4.efpUr(VqSO4Lt, "bufferView", null));
            LinkedHashMap linkedHashMap2 = YjE2wtb2.f6rOkeW;
            int efpUr3 = EffectDef_Vc02bE4.efpUr(VqSO4Lt, "byteOffset", 0);
            z3 = QVd7WzeM;
            int Ads_i8 = i5 * i2;
            int efpUr4 = EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteStride", Integer.valueOf(Ads_i8));
            int efpUr5 = EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteOffset", 0);
            if (efpUr3 >= 0 && efpUr3 % i5 == 0) {
                num = 5121;
                gs0LuPN = VqSO4Lt;
                long j4 = efpUr5;
                long j5 = efpUr3;
                if ((j4 + j5) % i5 == 0) {
                    if (efpUr4 < Ads_i8 || efpUr4 % i5 != 0) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (linkedHashMap2.containsKey("byteStride") && (Ads_z || 4 > efpUr4 || efpUr4 >= 253 || efpUr4 % 4 != 0)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (linkedHashMap2.containsKey("byteStride") && (efpUr3 % efpUr4) + Ads_i8 > efpUr4) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (((efpUr - 1) * efpUr4) + j5 + Ads_i8 > EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteLength", null)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    arrayList = new ArrayList(efpUr);
                    int UI_i9 = 0;
                    while (UI_i9 < efpUr) {
                        if (UI_i9 % 1024 == 0) {
                            oeH2scV0n.f6rOkeW();
                        }
                        arrayList.add(u7AVZt5(i2, i5, i4, yAHK1u, z3, (UI_i9 * efpUr4) + efpUr5 + efpUr3));
                        UI_i9++;
                        efpUr4 = efpUr4;
                    }
                    yAHK1u2 = yAHK1u;
                    i7 = i2;
                    i6 = i4;
                    str2 = "count";
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        z3 = QVd7WzeM;
        num = 5121;
        gs0LuPN = VqSO4Lt;
        i6 = i4;
        i7 = i2;
        str2 = "count";
        if (linkedHashMap.containsKey("byteOffset")) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        arrayList = new ArrayList(efpUr);
        for (int i10 = 0; i10 < efpUr; i10++) {
            arrayList.add(new float[i7]);
        }
        Gs0LuPN wZgCypW = gs0LuPN.wZgCypW("sparse");
        if (wZgCypW != null) {
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(str2, "indices", "values");
            if (!w1oFEcp8.isEmpty()) {
                Iterator it = w1oFEcp8.iterator();
                while (it.hasNext()) {
                    if (!wZgCypW.f6rOkeW.containsKey((String) it.next())) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
            }
            int efpUr6 = EffectDef_Vc02bE4.efpUr(wZgCypW, str2, null);
            if (1 > efpUr6 || efpUr6 > efpUr) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            Gs0LuPN UgSSdblux = wZgCypW.UgSSdblux("indices");
            Gs0LuPN UgSSdblux2 = wZgCypW.UgSSdblux("values");
            int efpUr7 = EffectDef_Vc02bE4.efpUr(UgSSdblux, "componentType", null);
            if (!oq9Xze3p.w1oFEcp8(num, 5123, 5125).contains(Integer.valueOf(efpUr7))) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            int i11 = efpUr7 != 5121 ? efpUr7 != 5123 ? 4 : 2 : 1;
            int kYyJL6z = kYyJL6z(yAHK1u2, efpUr6, UgSSdblux, i11, i11);
            int kYyJL6z2 = kYyJL6z(yAHK1u2, efpUr6, UgSSdblux2, i5, i5 * i7);
            long j6 = -1;
            int i12 = 0;
            while (i12 < efpUr6) {
                if (i12 % 1024 == 0) {
                    oeH2scV0n.f6rOkeW();
                }
                int i13 = (i12 * i11) + kYyJL6z;
                if (i11 == 1) {
                    l844Z = yAHK1u2.l844Z(i13);
                } else if (i11 != 2) {
                    j2 = yAHK1u2.efpUr(i13);
                    if (j2 > j6 || j2 >= efpUr) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    arrayList.set((int) j2, u7AVZt5(i7, i5, i6, yAHK1u2, z3, (i12 * i5 * i7) + kYyJL6z2));
                    i12++;
                    yAHK1u2 = yAHK1u;
                    i7 = i2;
                    j6 = j2;
                } else {
                    l844Z = yAHK1u2.wG8XtF(i13);
                }
                j2 = l844Z;
                if (j2 > j6) {
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
        }
        return arrayList;
    }

    public static final int kYyJL6z(Graphics_YAHK1u yAHK1u, int i, Gs0LuPN gs0LuPN, int i2, int i3) {
        Gs0LuPN YjE2wtb2 = yAHK1u.YjE2wtb2(EffectDef_Vc02bE4.efpUr(gs0LuPN, "bufferView", null));
        LinkedHashMap linkedHashMap = YjE2wtb2.f6rOkeW;
        if (linkedHashMap.containsKey("byteStride") || linkedHashMap.containsKey("target")) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return 0;
        }
        int efpUr = EffectDef_Vc02bE4.efpUr(gs0LuPN, "byteOffset", 0);
        int efpUr2 = EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteOffset", 0);
        if (efpUr >= 0) {
            long j = efpUr;
            if ((efpUr2 + j) % i2 == 0) {
                if ((i * i3) + j <= EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteLength", null)) {
                    return efpUr2 + efpUr;
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return 0;
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return 0;
    }

    public static Graphics_o35Jb rj2oTU(Graphics_YAHK1u yAHK1u) {
        double[] dArr = (double[]) yAHK1u.UgSSdblux;
        int[] iArr = (int[]) yAHK1u.ul9uLJUM;
        int[] iArr2 = (int[]) yAHK1u.l844Z;
        int i = yAHK1u.f6rOkeW;
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            double d2 = dArr[(i2 - iArr[i2]) + iArr2[i2]];
            if (d2 > d) {
                d = d2;
            }
        }
        if (d <= 0.0d || Math.abs(d) > Double.MAX_VALUE) {
            return null;
        }
        double d3 = 1.0E-12d * d;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            int i5 = iArr2[i3] - i4;
            for (int i6 = i4; i6 < i3; i6++) {
                int i7 = iArr[i6];
                int Ads_i8 = iArr2[i6] - i7;
                if (i4 > i7) {
                    i7 = i4;
                }
                int UI_i9 = i5 + i6;
                double d4 = dArr[UI_i9];
                while (i7 < i6) {
                    d4 -= dArr[i5 + i7] * dArr[Ads_i8 + i7];
                    i7++;
                }
                dArr[UI_i9] = d4 / dArr[Ads_i8 + i6];
            }
            int i10 = i5 + i3;
            double d5 = dArr[i10];
            while (i4 < i3) {
                double d6 = dArr[i5 + i4];
                d5 -= d6 * d6;
                i4++;
            }
            if (d5 <= d3 || Math.abs(d5) > Double.MAX_VALUE) {
                return null;
            }
            dArr[i10] = Math.sqrt(d5);
        }
        return new Graphics_o35Jb(yAHK1u.f6rOkeW, (int[]) yAHK1u.whjgU, iArr, iArr2, dArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x006e A[LOOP:0: B:2:0x0003->B:8:0x006e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float[] u7AVZt5(int i, int i2, int i3, Graphics_YAHK1u yAHK1u, boolean Ads_z, int i4) {
        float max;
        float l844Z;
        float[] fArr = new float[i];
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = (i5 * i2) + i4;
            float f = 1.0f;
            switch (i3) {
                case 5120:
                    max = Math.max(((byte) yAHK1u.l844Z(i6)) / 127.0f, -1.0f);
                    if (Math.abs(max) <= Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        break;
                    } else {
                        fArr[i5] = max;
                    }
                case 5121:
                    l844Z = yAHK1u.l844Z(i6);
                    if (Ads_z) {
                        f = 255.0f;
                    }
                    max = l844Z / f;
                    if (Math.abs(max) <= Float.MAX_VALUE) {
                    }
                    break;
                case 5122:
                    max = Math.max(((short) yAHK1u.wG8XtF(i6)) / 32767.0f, -1.0f);
                    if (Math.abs(max) <= Float.MAX_VALUE) {
                    }
                    break;
                case 5123:
                    l844Z = yAHK1u.wG8XtF(i6);
                    if (Ads_z) {
                        f = 65535.0f;
                    }
                    max = l844Z / f;
                    if (Math.abs(max) <= Float.MAX_VALUE) {
                    }
                    break;
                case 5124:
                default:
                    max = Float.intBitsToFloat((int) yAHK1u.efpUr(i6));
                    if (Math.abs(max) <= Float.MAX_VALUE) {
                    }
                    break;
                case 5125:
                    long efpUr = yAHK1u.efpUr(i6);
                    if (efpUr >= ((rQxAQQ) yAHK1u.ul9uLJUM).ezDzCv6) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        break;
                    } else {
                        max = efpUr;
                        if (Math.abs(max) <= Float.MAX_VALUE) {
                        }
                    }
                    break;
            }
            return null;
        }
        return fArr;
    }

    public long AAWjF6fH(f84bunf f84bunfVar, int i) {
        f84bunfVar.getClass();
        return ADIKda();
    }

    public long ADIKda() {
        return ((Graphics_o35Jb) this.ul9uLJUM).pCMOplmOO();
    }

    public Object ETXmI(f84bunf f84bunfVar, int i, mcuUQ mcuuq, Object obj) {
        f84bunfVar.getClass();
        mcuuq.getClass();
        if (mcuuq.ul9uLJUM().ezDzCv6() || QVd7WzeM()) {
            return LyrUgTu(mcuuq);
        }
        return null;
    }

    public int HFMOOd6dn() {
        Graphics_o35Jb o35jb = (Graphics_o35Jb) this.ul9uLJUM;
        long pCMOplmOO = o35jb.pCMOplmOO();
        int i = (int) pCMOplmOO;
        if (pCMOplmOO == i) {
            return i;
        }
        Graphics_o35Jb.ETXmI(o35jb, "Failed to parse int for input '" + pCMOplmOO + '\'', 0, 6);
        throw null;
    }

    public float JDp16(int i) {
        float[] wDcZsq = wDcZsq(i, 0);
        float f = 0.0f;
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = i2 * 4;
            float f2 = wDcZsq[i3];
            float f3 = wDcZsq[i3 + 1];
            float f4 = wDcZsq[i3 + 2];
            float f5 = f4 * f4;
            f += (float) Math.sqrt(f5 + (f3 * f3) + (f2 * f2));
        }
        Float valueOf = Float.valueOf(f / 3.0f);
        float floatValue = valueOf.floatValue();
        if (Math.abs(floatValue) > Float.MAX_VALUE || floatValue <= TimelineKeyframeEngine.ezDzCv6) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.floatValue();
        }
        return 1.0f;
    }

    public String K9OlLG(f84bunf f84bunfVar, int i) {
        f84bunfVar.getClass();
        return wZgCypW();
    }

    public Object LyrUgTu(mcuUQ mcuuq) {
        mcuuq.getClass();
        try {
            return mcuuq.f6rOkeW(this);
        } catch (QwQMzMC6 e) {
            String message = e.getMessage();
            message.getClass();
            if (FrFCZD.UhKhm3qDn(message, "at path", false)) {
                throw e;
            }
            throw new QwQMzMC6(e.ADIKda, e.getMessage() + " at path: " + ((WorkMgr_w0) ((Graphics_o35Jb) this.ul9uLJUM).QVd7WzeM).rj2oTU(), e);
        }
    }

    public void Nz1TwXGk(Object obj) {
        Object obj2 = this.l844Z;
        this.l844Z = obj;
        if (obj2.equals(obj)) {
            return;
        }
        zk zkVar = (zk) this.ul9uLJUM;
        zkVar.getClass();
        int intValue = ((Integer) obj).intValue();
        MLInfer_gw1 gw1Var = (MLInfer_gw1) zkVar.AAWjF6fH;
        gw1Var.QEqajtNvz();
        Handler handler = gw1Var.rGxYDgGQl.wZgCypW.f6rOkeW;
        nm0 ADIKda = rm0.ADIKda();
        ADIKda.f6rOkeW = handler.obtainMessage(40, intValue, 0);
        ADIKda.f6rOkeW();
        bb1 bb1Var = new bb1(intValue);
        kc0 kc0Var = gw1Var.O6GpiiET;
        kc0Var.ezDzCv6(21, bb1Var);
        kc0Var.ul9uLJUM();
    }

    public double O6GpiiET() {
        int i = this.f6rOkeW;
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d += ((double[]) this.UgSSdblux)[(i2 - ((int[]) this.ul9uLJUM)[i2]) + ((int[]) this.l844Z)[i2]];
        }
        return d / i;
    }

    public boolean QVd7WzeM() {
        boolean Ads_z;
        u1ovPfS u1ovpfs = (u1ovPfS) this.UgSSdblux;
        if (!(u1ovpfs != null ? u1ovpfs.whjgU : false)) {
            Graphics_o35Jb o35jb = (Graphics_o35Jb) this.ul9uLJUM;
            int qLct9R1Ik = o35jb.qLct9R1Ik(o35jb.wDcZsq());
            String str = (String) o35jb.LyrUgTu;
            int length = str.length() - qLct9R1Ik;
            if (length >= 4 && qLct9R1Ik != -1) {
                int i = 0;
                while (true) {
                    if (i < 4) {
                        if ("null".charAt(i) != str.charAt(qLct9R1Ik + i)) {
                            break;
                        }
                        i++;
                    } else if (length <= 4 || EffectDef_merbN6e.rGxYDgGQl(str.charAt(qLct9R1Ik + 4)) != 0) {
                        o35jb.AAWjF6fH = qLct9R1Ik + 4;
                        Ads_z = true;
                    }
                }
            }
            Ads_z = false;
            if (!Ads_z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int UgSSdblux(f84bunf f84bunfVar) {
        BIDjF bIDjF = (BIDjF) this.whjgU;
        ss89Nh ss89nh = bIDjF.f6rOkeW;
        Graphics_o35Jb o35jb = (Graphics_o35Jb) this.ul9uLJUM;
        f84bunfVar.getClass();
        mD2eyLa0 md2eyla0 = (mD2eyLa0) this.ezDzCv6;
        int ordinal = md2eyla0.ordinal();
        int i = 0;
        r10 = false;
        boolean Ads_z = false;
        int i2 = -1;
        if (ordinal == 0) {
            u1ovPfS u1ovpfs = (u1ovPfS) this.UgSSdblux;
            ss89Nh ss89nh2 = (ss89Nh) this.l844Z;
            boolean rDKpR1 = o35jb.rDKpR1();
            if (o35jb.ezDzCv6()) {
                ss89nh2.getClass();
                String UgSSdblux = o35jb.UgSSdblux();
                o35jb.HFMOOd6dn(':');
                i2 = Timeline_lw0.rDKpR1(f84bunfVar, bIDjF, UgSSdblux);
                if (i2 == -3) {
                    o35jb.QVd7WzeM(FrFCZD.nATouEU(6, ((String) o35jb.LyrUgTu).subSequence(0, o35jb.AAWjF6fH).toString(), UgSSdblux), "Encountered an unknown key '" + UgSSdblux + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
                if (u1ovpfs != null) {
                    PquFic3D pquFic3D = u1ovpfs.f6rOkeW;
                    if (i2 < 64) {
                        pquFic3D.f6rOkeW |= 1 << i2;
                    } else {
                        int i3 = (i2 >>> 6) - 1;
                        long[] jArr = (long[]) pquFic3D.ul9uLJUM;
                        jArr[i3] = jArr[i3] | (1 << (i2 & 63));
                    }
                }
            } else {
                if (rDKpR1) {
                    ss89nh.getClass();
                    EffectDef_merbN6e.BeCsUfuE(o35jb, "object");
                    throw null;
                }
                if (u1ovpfs != null) {
                    PquFic3D pquFic3D2 = u1ovpfs.f6rOkeW;
                    Ww9PdhNP ww9PdhNP = (Ww9PdhNP) pquFic3D2.ezDzCv6;
                    f84bunf f84bunfVar2 = (f84bunf) pquFic3D2.whjgU;
                    int UgSSdblux2 = f84bunfVar2.UgSSdblux();
                    while (true) {
                        long j = pquFic3D2.f6rOkeW;
                        long j2 = -1;
                        if (j != -1) {
                            int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                            pquFic3D2.f6rOkeW |= 1 << numberOfTrailingZeros;
                            if (((Boolean) ww9PdhNP.invoke(f84bunfVar2, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                i2 = numberOfTrailingZeros;
                                break;
                            }
                        } else if (UgSSdblux2 > 64) {
                            long[] jArr2 = (long[]) pquFic3D2.ul9uLJUM;
                            int length = jArr2.length;
                            loop1: while (true) {
                                if (i >= length) {
                                    break;
                                }
                                int i4 = i + 1;
                                int i5 = i4 * 64;
                                long j3 = jArr2[i];
                                while (j3 != j2) {
                                    int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j3);
                                    j3 |= 1 << numberOfTrailingZeros2;
                                    int i6 = numberOfTrailingZeros2 + i5;
                                    if (((Boolean) ww9PdhNP.invoke(f84bunfVar2, Integer.valueOf(i6))).booleanValue()) {
                                        jArr2[i] = j3;
                                        i2 = i6;
                                        break loop1;
                                    }
                                    j2 = -1;
                                }
                                jArr2[i] = j3;
                                i = i4;
                                j2 = -1;
                            }
                        }
                    }
                }
            }
        } else if (ordinal != 2) {
            boolean rDKpR12 = o35jb.rDKpR1();
            if (o35jb.ezDzCv6()) {
                int i7 = this.f6rOkeW;
                if (i7 != -1 && !rDKpR12) {
                    Graphics_o35Jb.ETXmI(o35jb, "Expected end Ads_of the array or comma", 0, 6);
                    throw null;
                }
                i2 = i7 + 1;
                this.f6rOkeW = i2;
            } else if (rDKpR12) {
                ss89nh.getClass();
                EffectDef_merbN6e.BeCsUfuE(o35jb, "array");
                throw null;
            }
        } else {
            int Ads_i8 = this.f6rOkeW;
            Object[] objArr = Ads_i8 % 2 != 0;
            if (objArr != true) {
                o35jb.HFMOOd6dn(':');
            } else if (Ads_i8 != -1) {
                Ads_z = o35jb.rDKpR1();
            }
            if (o35jb.ezDzCv6()) {
                if (objArr != false) {
                    int UI_i9 = this.f6rOkeW;
                    int i10 = o35jb.AAWjF6fH;
                    if (UI_i9 == -1) {
                        if (Ads_z) {
                            Graphics_o35Jb.ETXmI(o35jb, "Unexpected leading comma", i10, 4);
                            throw null;
                        }
                    } else if (!Ads_z) {
                        Graphics_o35Jb.ETXmI(o35jb, "Expected comma after the key-value pair", i10, 4);
                        throw null;
                    }
                }
                i2 = this.f6rOkeW + 1;
                this.f6rOkeW = i2;
            } else if (Ads_z) {
                ss89nh.getClass();
                EffectDef_merbN6e.BeCsUfuE(o35jb, "object");
                throw null;
            }
        }
        if (md2eyla0 != mD2eyLa0.yzolvGg) {
            WorkMgr_w0 w0Var = (WorkMgr_w0) o35jb.QVd7WzeM;
            ((int[]) w0Var.ETXmI)[w0Var.AAWjF6fH] = i2;
        }
        return i2;
    }

    public Gs0LuPN VqSO4Lt(int i) {
        owCtUf owctuf = (owCtUf) this.UgSSdblux;
        if (i >= 0 && i < owctuf.f6rOkeW.size()) {
            return owctuf.ul9uLJUM(i);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public Gs0LuPN YjE2wtb2(int i) {
        owCtUf owctuf = (owCtUf) this.l844Z;
        if (i < 0 || i >= owctuf.f6rOkeW.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Gs0LuPN ul9uLJUM = owctuf.ul9uLJUM(i);
        if (EffectDef_Vc02bE4.efpUr(ul9uLJUM, "buffer", null) != 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM, "byteOffset", 0);
        int efpUr2 = EffectDef_Vc02bE4.efpUr(ul9uLJUM, "byteLength", null);
        if (efpUr < 0 || efpUr2 <= 0 || efpUr + efpUr2 > this.f6rOkeW) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Gs0LuPN wZgCypW = ul9uLJUM.wZgCypW("extensions");
        if (wZgCypW == null || !wZgCypW.f6rOkeW.containsKey("EXT_meshopt_compression")) {
            return ul9uLJUM;
        }
        EffectDef_mkhcLAB.Je7HgT("EXT_meshopt_compression");
        throw null;
    }

    public long efpUr(int i) {
        Iterator it = new yLL1s(0, 3, 1).iterator();
        long j = 0;
        while (it.hasNext()) {
            j |= l844Z(i + r3) << (((vga4y9f) it).nextInt() * 8);
        }
        return j;
    }

    public void ezDzCv6() {
        TextView textView = (TextView) this.whjgU;
        Drawable background = textView.getBackground();
        if (background != null) {
            if (((cs0) this.ul9uLJUM) != null) {
                if (((cs0) this.UgSSdblux) == null) {
                    this.UgSSdblux = new cs0();
                }
                cs0 cs0Var = (cs0) this.UgSSdblux;
                cs0Var.ezDzCv6 = null;
                cs0Var.whjgU = false;
                cs0Var.ul9uLJUM = null;
                cs0Var.f6rOkeW = false;
                Field field = UI_YLklNBk9A.f6rOkeW;
                ColorStateList whjgU = Graphics_fW5TN4.whjgU(textView);
                if (whjgU != null) {
                    cs0Var.whjgU = true;
                    cs0Var.ezDzCv6 = whjgU;
                }
                PorterDuff.Mode ezDzCv6 = Graphics_fW5TN4.ezDzCv6(textView);
                if (ezDzCv6 != null) {
                    cs0Var.f6rOkeW = true;
                    cs0Var.ul9uLJUM = ezDzCv6;
                }
                if (cs0Var.whjgU || cs0Var.f6rOkeW) {
                    Graphics_R9YrybDi.ezDzCv6(background, cs0Var, textView.getDrawableState());
                    return;
                }
            }
            cs0 cs0Var2 = (cs0) this.l844Z;
            if (cs0Var2 != null) {
                Graphics_R9YrybDi.ezDzCv6(background, cs0Var2, textView.getDrawableState());
                return;
            }
            cs0 cs0Var3 = (cs0) this.ul9uLJUM;
            if (cs0Var3 != null) {
                Graphics_R9YrybDi.ezDzCv6(background, cs0Var3, textView.getDrawableState());
            }
        }
    }

    public void f6rOkeW(double d, int i, int i2) {
        int[] iArr = (int[]) this.ezDzCv6;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        if (i3 < i4) {
            return;
        }
        double[] dArr = (double[]) this.UgSSdblux;
        int i5 = (i4 - ((int[]) this.ul9uLJUM)[i3]) + ((int[]) this.l844Z)[i3];
        dArr[i5] = dArr[i5] + d;
    }

    public void j8bBm6Bc(int i) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = (PriorityQueue) this.l844Z;
            if (priorityQueue.size() <= i) {
                return;
            }
            x71 x71Var = (x71) priorityQueue.poll();
            String str = to0.f6rOkeW;
            int i2 = 0;
            while (true) {
                arrayList = x71Var.ADIKda;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((j81) this.whjgU).l844Z(x71Var.AAWjF6fH, (xi0) arrayList.get(i2));
                ((ArrayDeque) this.ezDzCv6).push((xi0) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            x71 x71Var2 = (x71) this.UgSSdblux;
            if (x71Var2 != null && x71Var2.AAWjF6fH == x71Var.AAWjF6fH) {
                this.UgSSdblux = null;
            }
            ((ArrayDeque) this.ul9uLJUM).push(x71Var);
        }
    }

    public int l844Z(int i) {
        if (i >= 0) {
            byte[] bArr = (byte[]) this.whjgU;
            if (i < bArr.length) {
                return bArr[i] & 255;
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r8 < r1.AAWjF6fH) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lfEweIeJ(long j, xi0 xi0Var) {
        PriorityQueue priorityQueue = (PriorityQueue) this.l844Z;
        if (j != -9223372036854775807L) {
            int i = this.f6rOkeW;
            if (i != 0) {
                if (i != -1 && priorityQueue.size() >= this.f6rOkeW) {
                    x71 x71Var = (x71) priorityQueue.peek();
                    String str = to0.f6rOkeW;
                }
                ArrayDeque arrayDeque = (ArrayDeque) this.ezDzCv6;
                xi0 xi0Var2 = arrayDeque.isEmpty() ? new xi0() : (xi0) arrayDeque.pop();
                xi0Var2.u7AVZt5(xi0Var.wG8XtF());
                System.arraycopy(xi0Var.f6rOkeW, xi0Var.whjgU, xi0Var2.f6rOkeW, 0, xi0Var2.wG8XtF());
                x71 x71Var2 = (x71) this.UgSSdblux;
                if (x71Var2 != null && j == x71Var2.AAWjF6fH) {
                    x71Var2.ADIKda.add(xi0Var2);
                    return;
                }
                ArrayDeque arrayDeque2 = (ArrayDeque) this.ul9uLJUM;
                x71 x71Var3 = arrayDeque2.isEmpty() ? new x71() : (x71) arrayDeque2.pop();
                ArrayList arrayList = x71Var3.ADIKda;
                PoseTrack_ATPsxy9L.QsFrG(arrayList.isEmpty());
                x71Var3.AAWjF6fH = j;
                arrayList.add(xi0Var2);
                priorityQueue.add(x71Var3);
                this.UgSSdblux = x71Var3;
                int i2 = this.f6rOkeW;
                if (i2 != -1) {
                    j8bBm6Bc(i2);
                    return;
                }
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        ((j81) this.whjgU).l844Z(j, xi0Var);
    }

    public void nccOKIk2y(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((cs0) this.ul9uLJUM) == null) {
                this.ul9uLJUM = new cs0();
            }
            cs0 cs0Var = (cs0) this.ul9uLJUM;
            cs0Var.ezDzCv6 = colorStateList;
            cs0Var.whjgU = true;
        } else {
            this.ul9uLJUM = null;
        }
        ezDzCv6();
    }

    public int pCMOplmOO(f84bunf f84bunfVar, int i) {
        f84bunfVar.getClass();
        return HFMOOd6dn();
    }

    public void qLct9R1Ik(f84bunf f84bunfVar) {
        Graphics_o35Jb o35jb = (Graphics_o35Jb) this.ul9uLJUM;
        f84bunfVar.getClass();
        ss89Nh ss89nh = ((BIDjF) this.whjgU).f6rOkeW;
        ss89nh.getClass();
        if (o35jb.rDKpR1()) {
            ss89nh.getClass();
            EffectDef_merbN6e.BeCsUfuE(o35jb, "");
            throw null;
        }
        o35jb.HFMOOd6dn(((mD2eyLa0) this.ezDzCv6).AAWjF6fH);
        WorkMgr_w0 w0Var = (WorkMgr_w0) o35jb.QVd7WzeM;
        int i = w0Var.AAWjF6fH;
        int[] iArr = (int[]) w0Var.ETXmI;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            w0Var.AAWjF6fH = i - 1;
        }
        int i2 = w0Var.AAWjF6fH;
        if (i2 != -1) {
            w0Var.AAWjF6fH = i2 - 1;
        }
    }

    public void rDKpR1(int i) {
        PoseTrack_ATPsxy9L.QsFrG(i >= 0);
        this.f6rOkeW = i;
        j8bBm6Bc(i);
    }

    public void rGxYDgGQl(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        int resourceId;
        ColorStateList HFMOOd6dn;
        TextView textView = (TextView) this.whjgU;
        Context context = textView.getContext();
        int[] iArr = ZsWar2N44.ADIKda;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        TextView textView2 = (TextView) this.whjgU;
        UI_YLklNBk9A.f6rOkeW(textView2, textView2.getContext(), iArr, attributeSet, obtainStyledAttributes, i);
        try {
            if (obtainStyledAttributes.hasValue(0)) {
                this.f6rOkeW = obtainStyledAttributes.getResourceId(0, -1);
                Graphics_R9YrybDi r9YrybDi = (Graphics_R9YrybDi) this.ezDzCv6;
                Context context2 = textView.getContext();
                int i2 = this.f6rOkeW;
                synchronized (r9YrybDi) {
                    HFMOOd6dn = r9YrybDi.f6rOkeW.HFMOOd6dn(context2, i2);
                }
                if (HFMOOd6dn != null) {
                    nccOKIk2y(HFMOOd6dn);
                }
            }
            if (obtainStyledAttributes.hasValue(1)) {
                if (!obtainStyledAttributes.hasValue(1) || (resourceId = obtainStyledAttributes.getResourceId(1, 0)) == 0 || (colorStateList = Timeline_an1.rDKpR1(context, resourceId)) == null) {
                    colorStateList = obtainStyledAttributes.getColorStateList(1);
                }
                Graphics_fW5TN4.ul9uLJUM(textView, colorStateList);
            }
            if (obtainStyledAttributes.hasValue(2)) {
                Graphics_fW5TN4.l844Z(textView, Graphics_PHrPX.f6rOkeW(obtainStyledAttributes.getInt(2, -1)));
            }
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public Graphics_YAHK1u ul9uLJUM(f84bunf f84bunfVar) {
        byte Ads_b;
        f84bunfVar.getClass();
        BIDjF bIDjF = (BIDjF) this.whjgU;
        mD2eyLa0 LjzdkTaiR = PoseTrack_qaKvrPKX.LjzdkTaiR(bIDjF, f84bunfVar);
        Graphics_o35Jb o35jb = (Graphics_o35Jb) this.ul9uLJUM;
        WorkMgr_w0 w0Var = (WorkMgr_w0) o35jb.QVd7WzeM;
        int i = w0Var.AAWjF6fH + 1;
        w0Var.AAWjF6fH = i;
        Object[] objArr = (Object[]) w0Var.QVd7WzeM;
        if (i == objArr.length) {
            int i2 = i * 2;
            w0Var.QVd7WzeM = Arrays.copyOf(objArr, i2);
            w0Var.ETXmI = Arrays.copyOf((int[]) w0Var.ETXmI, i2);
        }
        ((Object[]) w0Var.QVd7WzeM)[i] = f84bunfVar;
        o35jb.HFMOOd6dn(LjzdkTaiR.ADIKda);
        String str = (String) o35jb.LyrUgTu;
        int i3 = o35jb.AAWjF6fH;
        while (true) {
            int qLct9R1Ik = o35jb.qLct9R1Ik(i3);
            Ads_b = 10;
            if (qLct9R1Ik == -1) {
                o35jb.AAWjF6fH = qLct9R1Ik;
                break;
            }
            char charAt = str.charAt(qLct9R1Ik);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                o35jb.AAWjF6fH = qLct9R1Ik;
                Ads_b = EffectDef_merbN6e.rGxYDgGQl(charAt);
                break;
            }
            i3 = qLct9R1Ik + 1;
        }
        if (Ads_b != 4) {
            int ordinal = LjzdkTaiR.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new Graphics_YAHK1u(bIDjF, LjzdkTaiR, o35jb, f84bunfVar) : (((mD2eyLa0) this.ezDzCv6) == LjzdkTaiR && bIDjF.f6rOkeW.QVd7WzeM) ? this : new Graphics_YAHK1u(bIDjF, LjzdkTaiR, o35jb, f84bunfVar);
        }
        Graphics_o35Jb.ETXmI(o35jb, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public String v1apS(int i) {
        String str;
        Ary37 ary37 = (Ary37) ((LinkedHashMap) this.whjgU).get(String.valueOf(i));
        String obj = (ary37 == null || (str = ary37.whjgU) == null) ? null : FrFCZD.KGq6Kc274(NVHKIx9A.f6rOkeW(str)).toString();
        return obj == null ? "" : obj;
    }

    public float[] wDcZsq(int i, int i2) {
        float[][] fArr = (float[][]) this.l844Z;
        float[] fArr2 = fArr[i];
        if (fArr2 != null) {
            return fArr2;
        }
        if (i2 > this.f6rOkeW) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] vnhhF08tq = Timeline_t78RT.vnhhF08tq((Gs0LuPN) ((ArrayList) this.UgSSdblux).get(i), LQieKsISC.ADIKda);
        int i3 = ((int[]) this.ezDzCv6)[i];
        if (i3 >= 0) {
            vnhhF08tq = DepthMeshTextureRenderer.BeCsUfuE(wDcZsq(i3, i2 + 1), vnhhF08tq);
        }
        fArr[i] = vnhhF08tq;
        return vnhhF08tq;
    }

    public int wG8XtF(int i) {
        return (l844Z(i + 1) << 8) | l844Z(i);
    }

    public String wZgCypW() {
        ((ss89Nh) this.l844Z).getClass();
        return ((Graphics_o35Jb) this.ul9uLJUM).ADIKda();
    }

    public boolean whjgU(int i, int i2) {
        int[] iArr = (int[]) this.ezDzCv6;
        int i3 = (i2 < 0 || i2 >= iArr.length) ? -1 : iArr[i2];
        int i4 = 0;
        while (i3 >= 0) {
            int i5 = i4 + 1;
            if (i4 > this.f6rOkeW) {
                break;
            }
            if (i3 == i) {
                return true;
            }
            i3 = iArr[i3];
            i4 = i5;
        }
        return false;
    }

    public Object yzolvGg(f84bunf f84bunfVar, int i, mcuUQ mcuuq, Object obj) {
        WorkMgr_w0 w0Var = (WorkMgr_w0) ((Graphics_o35Jb) this.ul9uLJUM).QVd7WzeM;
        f84bunfVar.getClass();
        mcuuq.getClass();
        boolean Ads_z = ((mD2eyLa0) this.ezDzCv6) == mD2eyLa0.yzolvGg && (i & 1) == 0;
        if (Ads_z) {
            int[] iArr = (int[]) w0Var.ETXmI;
            int i2 = w0Var.AAWjF6fH;
            if (iArr[i2] == -2) {
                ((Object[]) w0Var.QVd7WzeM)[i2] = Graphics_yhKfRoIU.K9OlLG;
            }
        }
        Object LyrUgTu = LyrUgTu(mcuuq);
        if (Ads_z) {
            int[] iArr2 = (int[]) w0Var.ETXmI;
            int i3 = w0Var.AAWjF6fH;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                w0Var.AAWjF6fH = i4;
                Object[] objArr = (Object[]) w0Var.QVd7WzeM;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    w0Var.QVd7WzeM = Arrays.copyOf(objArr, i5);
                    w0Var.ETXmI = Arrays.copyOf((int[]) w0Var.ETXmI, i5);
                }
            }
            Object[] objArr2 = (Object[]) w0Var.QVd7WzeM;
            int i6 = w0Var.AAWjF6fH;
            objArr2[i6] = LyrUgTu;
            ((int[]) w0Var.ETXmI)[i6] = -2;
        }
        return LyrUgTu;
    }

    public Graphics_YAHK1u(j81 j81Var) {
        this.whjgU = j81Var;
        this.ezDzCv6 = new ArrayDeque();
        this.ul9uLJUM = new ArrayDeque();
        this.l844Z = new PriorityQueue();
        this.f6rOkeW = -1;
    }

    public Graphics_YAHK1u(BIDjF bIDjF, mD2eyLa0 md2eyla0, Graphics_o35Jb o35jb, f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        this.whjgU = bIDjF;
        this.ezDzCv6 = md2eyla0;
        this.ul9uLJUM = o35jb;
        this.f6rOkeW = -1;
        ss89Nh ss89nh = bIDjF.f6rOkeW;
        this.l844Z = ss89nh;
        this.UgSSdblux = ss89nh.QVd7WzeM ? null : new u1ovPfS(f84bunfVar);
    }

    public Graphics_YAHK1u(TextView textView) {
        Graphics_R9YrybDi r9YrybDi;
        this.f6rOkeW = -1;
        this.whjgU = textView;
        PorterDuff.Mode mode = Graphics_R9YrybDi.whjgU;
        synchronized (Graphics_R9YrybDi.class) {
            try {
                if (Graphics_R9YrybDi.ezDzCv6 == null) {
                    Graphics_R9YrybDi.whjgU();
                }
                r9YrybDi = Graphics_R9YrybDi.ezDzCv6;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ezDzCv6 = r9YrybDi;
    }

    public Graphics_YAHK1u(int i, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        this.f6rOkeW = i;
        this.whjgU = iArr;
        this.ezDzCv6 = iArr2;
        this.ul9uLJUM = iArr3;
        this.l844Z = iArr4;
        this.UgSSdblux = new double[iArr4[i]];
    }

    public Graphics_YAHK1u() {
        this.whjgU = new BlRTkdT[32];
        this.ezDzCv6 = new float[32];
        this.ul9uLJUM = new byte[32];
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        this.l844Z = new Kbp5XgXS7();
        this.UgSSdblux = new Kbp5XgXS7();
    }
}
