package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ccO9W {
    public static final pv f6rOkeW = new pv(16, 3);
    public static final gUgBW1mY whjgU = new gUgBW1mY(7);

    public static float AAWjF6fH(FvyDl fvyDl) {
        fvyDl.getClass();
        int i = stNx1MzJ.f6rOkeW[fvyDl.ordinal()];
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2 || i == 3) {
            return 1.0f;
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static bVWC7MU ADIKda(String str, int[] iArr) {
        str.getClass();
        if (iArr == null || iArr.length == 0) {
            return pCMOplmOO(str);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (int i2 : iArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ",");
            }
            sb.append((CharSequence) String.valueOf(i2));
        }
        sb.append((CharSequence) "");
        String ETXmI = v9PYFr2V.ETXmI(str, "\u0000", sb.toString());
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            pv pvVar = f6rOkeW;
            bVWC7MU bvwc7mu = (bVWC7MU) pvVar.ul9uLJUM(ETXmI);
            if (bvwc7mu != null) {
                return bvwc7mu;
            }
            bVWC7MU bvwc7mu2 = new bVWC7MU(str, iArr);
            gugbw1my.DeqBrqJkz();
            try {
                pvVar.UgSSdblux(ETXmI, bvwc7mu2);
                return bvwc7mu2;
            } finally {
            }
        } finally {
        }
    }

    public static void ETXmI(bVWC7MU bvwc7mu, dsyn3n dsyn3nVar, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, boolean[] zArr, float[] fArr5, float[] fArr6, float[] fArr7, float[] fArr8, float[] fArr9) {
        dsyn3nVar.getClass();
        int i = bvwc7mu.f6rOkeW;
        int i2 = 0;
        if (dsyn3nVar == dsyn3n.PER_CHARACTER) {
            while (i2 < i) {
                int i3 = ((int[]) bvwc7mu.whjgU.QVd7WzeM)[i2];
                fArr5[i2] = (fArr[i3] + fArr3[i3]) / 2.0f;
                fArr6[i2] = fArr7 != null ? fArr7[i3] : (fArr2[i3] + fArr4[i3]) / 2.0f;
                fArr8[i2] = fArr3[i3] - fArr[i3];
                fArr9[i2] = fArr4[i3] - fArr2[i3];
                i2++;
            }
            return;
        }
        int i4 = stNx1MzJ.whjgU[dsyn3nVar.ordinal()];
        int i5 = i4 != 2 ? i4 != 3 ? 1 : bvwc7mu.UgSSdblux : bvwc7mu.l844Z;
        float[] fArr10 = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr10[i6] = Float.MAX_VALUE;
        }
        float[] fArr11 = new float[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            fArr11[i7] = Float.MAX_VALUE;
        }
        float[] fArr12 = new float[i5];
        for (int Ads_i8 = 0; Ads_i8 < i5; Ads_i8++) {
            fArr12[Ads_i8] = -3.4028235E38f;
        }
        float[] fArr13 = new float[i5];
        for (int UI_i9 = 0; UI_i9 < i5; UI_i9++) {
            fArr13[UI_i9] = -3.4028235E38f;
        }
        float[] fArr14 = new float[i5];
        for (int i10 = 0; i10 < i5; i10++) {
            fArr14[i10] = Float.NaN;
        }
        for (int i11 = 0; i11 < i; i11++) {
            if (zArr[i11]) {
                int QVd7WzeM = QVd7WzeM(bvwc7mu, dsyn3nVar, i11);
                float f = fArr[i11];
                if (f < fArr10[QVd7WzeM]) {
                    fArr10[QVd7WzeM] = f;
                }
                float f2 = fArr2[i11];
                if (f2 < fArr11[QVd7WzeM]) {
                    fArr11[QVd7WzeM] = f2;
                }
                float f3 = fArr3[i11];
                if (f3 > fArr12[QVd7WzeM]) {
                    fArr12[QVd7WzeM] = f3;
                }
                float f4 = fArr4[i11];
                if (f4 > fArr13[QVd7WzeM]) {
                    fArr13[QVd7WzeM] = f4;
                }
                if (fArr7 != null && Float.isNaN(fArr14[QVd7WzeM])) {
                    fArr14[QVd7WzeM] = fArr7[i11];
                }
            }
        }
        while (i2 < i) {
            int QVd7WzeM2 = QVd7WzeM(bvwc7mu, dsyn3nVar, i2);
            float f5 = fArr12[QVd7WzeM2];
            float f6 = fArr10[QVd7WzeM2];
            if (f5 < f6) {
                fArr5[i2] = (fArr[i2] + fArr3[i2]) / 2.0f;
                fArr6[i2] = fArr7 != null ? fArr7[i2] : (fArr2[i2] + fArr4[i2]) / 2.0f;
                fArr8[i2] = fArr3[i2] - fArr[i2];
                fArr9[i2] = fArr4[i2] - fArr2[i2];
            } else {
                fArr5[i2] = (f6 + f5) / 2.0f;
                fArr6[i2] = fArr7 != null ? fArr14[QVd7WzeM2] : (fArr11[QVd7WzeM2] + fArr13[QVd7WzeM2]) / 2.0f;
                fArr8[i2] = fArr12[QVd7WzeM2] - fArr10[QVd7WzeM2];
                fArr9[i2] = fArr13[QVd7WzeM2] - fArr11[QVd7WzeM2];
            }
            i2++;
        }
    }

    public static ArrayList HFMOOd6dn(List list) {
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((Timeline_xsf5Ve8AE) it.next()).ABtCvv;
            int size = list2.size();
            int i = 1;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (((All7tMVsF) list2.get(i)).whjgU < ((All7tMVsF) list2.get(i - 1)).whjgU) {
                    list2 = BVWVeKmIb.pKfbhz1(list2, new sYPHYbc(19));
                    break;
                }
                i++;
            }
            arrayList.add(list2);
        }
        return arrayList;
    }

    public static int QVd7WzeM(bVWC7MU bvwc7mu, dsyn3n dsyn3nVar, int i) {
        dsyn3nVar.getClass();
        int i2 = stNx1MzJ.whjgU[dsyn3nVar.ordinal()];
        if (i2 == 1) {
            return ((int[]) bvwc7mu.whjgU.yzolvGg)[i];
        }
        if (i2 == 2) {
            return bvwc7mu.ezDzCv6[i];
        }
        if (i2 == 3) {
            return bvwc7mu.ul9uLJUM[i];
        }
        if (i2 == 4) {
            return 0;
        }
        Analytics_hLre3N.ADIKda();
        return 0;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" Net_is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static defpackage.CxyMMlU[] UgSSdblux(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r72v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" Net_is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static float ezDzCv6(int i, int i2, int i3, float f, float f2) {
        float floor = (float) Math.floor(f);
        float f3 = f - floor;
        int i4 = (int) floor;
        float whjgU2 = whjgU(i, i2, i3, i4 - 1);
        float whjgU3 = whjgU(i, i2, i3, i4);
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        if (j8bBm6Bc >= 1.0f) {
            return whjgU3;
        }
        float whjgU4 = whjgU(i, i2, i3, i4 + 1);
        float whjgU5 = whjgU(i, i2, i3, i4 + 2);
        float f5 = 1.0f - j8bBm6Bc;
        float f6 = (f3 - j8bBm6Bc) / f5;
        if (f6 >= TimelineKeyframeEngine.ezDzCv6) {
            f4 = f6;
        }
        float UI_f7 = f5 * 0.4f;
        float f8 = (whjgU4 - whjgU2) * UI_f7;
        float Ads_f9 = (whjgU5 - whjgU3) * UI_f7;
        float f10 = f4 * f4;
        float f11 = f10 * f4;
        float f12 = 3.0f * f10;
        return v9PYFr2V.whjgU(f11, f10, Ads_f9, ((((-2.0f) * f11) + f12) * whjgU4) + (((f11 - (2.0f * f10)) + f4) * f8) + ((((f11 * 2.0f) - f12) + 1.0f) * whjgU3));
    }

    public static DataModel_yluye f6rOkeW(ArrayList arrayList, long j) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        if (!yzolvGg(arrayList)) {
            return new DataModel_yluye(valueOf, valueOf);
        }
        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) BVWVeKmIb.K54fJgGL(arrayList);
        List list = o6XZn.f6rOkeW;
        return new DataModel_yluye(Float.valueOf(o6XZn.l844Z(xsf5ve8ae, ixQaRVkBD.GROUP_ALIGN_X, j) / 100.0f), Float.valueOf(o6XZn.l844Z(xsf5ve8ae, ixQaRVkBD.GROUP_ALIGN_Y, j) / 100.0f));
    }

    public static boolean l844Z(CxyMMlU cxyMMlU, float f, float f2, float f3, float f4, float[] fArr, float f5, float f6) {
        float UI_f7 = f;
        cxyMMlU.getClass();
        float f8 = cxyMMlU.ul9uLJUM / 100.0f;
        float Ads_f9 = cxyMMlU.pCMOplmOO / 100.0f;
        float f10 = 2.1f * f2;
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        double radians = Math.toRadians(cxyMMlU.UgSSdblux);
        double radians2 = Math.toRadians(cxyMMlU.HFMOOd6dn);
        double radians3 = Math.toRadians(cxyMMlU.l844Z);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float cos2 = (float) Math.cos(radians2);
        float sin2 = (float) Math.sin(radians2);
        float cos3 = (float) Math.cos(radians3);
        float sin3 = (float) Math.sin(radians3);
        float f11 = cxyMMlU.QVd7WzeM;
        boolean Ads_z = Math.abs(f11) > 1.0E-4f;
        float tan = Ads_z ? (float) Math.tan(Math.toRadians(f11)) : TimelineKeyframeEngine.ezDzCv6;
        float f12 = f10;
        double radians4 = Math.toRadians(cxyMMlU.ETXmI);
        float cos4 = (float) Math.cos(radians4);
        float sin4 = (float) Math.sin(radians4);
        int i = 0;
        while (i < 4) {
            float f13 = ((f5 + ((i == 0 || i == 3) ? (-UI_f7) / 2.0f : UI_f7 / 2.0f)) - cxyMMlU.ADIKda) * f8;
            float f14 = ((f6 + (i < 2 ? (-f2) / 2.0f : f2 / 2.0f)) - cxyMMlU.AAWjF6fH) * Ads_f9;
            if (Ads_z) {
                float f15 = (f14 * sin4) + (f13 * cos4);
                float f16 = (f14 * cos4) + ((-f13) * sin4);
                float f17 = f15 - (tan * f16);
                f13 = (f17 * cos4) - (f16 * sin4);
                f14 = (f16 * cos4) + (f17 * sin4);
            }
            float f18 = f14 * cos;
            float f19 = f14 * sin;
            float f20 = (f19 * sin2) + (f13 * cos2);
            float f21 = (f19 * cos2) + ((-f13) * sin2);
            float f22 = (f20 * cos3) - (f18 * sin3);
            float f23 = (f18 * cos3) + (f20 * sin3);
            float f24 = 1.0f - ((f21 - cxyMMlU.yzolvGg) / f12);
            if (f24 < 0.02f) {
                return false;
            }
            int i2 = i * 2;
            fArr[i2] = (f22 / f24) + f3;
            fArr[i2 + 1] = (f23 / f24) + f4;
            i++;
            UI_f7 = f;
        }
        return true;
    }

    public static bVWC7MU pCMOplmOO(String str) {
        str.getClass();
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            pv pvVar = f6rOkeW;
            bVWC7MU bvwc7mu = (bVWC7MU) pvVar.ul9uLJUM(str);
            if (bvwc7mu != null) {
                return bvwc7mu;
            }
            bVWC7MU bvwc7mu2 = new bVWC7MU(str, null);
            gugbw1my.DeqBrqJkz();
            try {
                pvVar.UgSSdblux(str, bvwc7mu2);
                return bvwc7mu2;
            } finally {
            }
        } finally {
        }
    }

    public static dsyn3n ul9uLJUM(ArrayList arrayList) {
        dsyn3n dsyn3nVar;
        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) BVWVeKmIb.Jtx7w0m(arrayList);
        if (xsf5ve8ae == null || (dsyn3nVar = xsf5ve8ae.ezDzCv6) == null) {
            dsyn3nVar = dsyn3n.PER_CHARACTER;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((Timeline_xsf5Ve8AE) obj).ezDzCv6 != dsyn3nVar) {
                    return dsyn3n.PER_CHARACTER;
                }
            }
        }
        return dsyn3nVar;
    }

    public static float whjgU(int i, int i2, int i3, int i4) {
        int i5 = i4 * 1274126177;
        int i6 = i5 + (i3 * Integer.MAX_VALUE) + (i2 * 668265263) + (i * 374761393);
        int i7 = ((i6 >>> 13) ^ i6) * 1274126177;
        return ((((i7 >>> 16) ^ i7) & 16777215) / 8388607.5f) - 1.0f;
    }

    public static boolean yzolvGg(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                return true;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((Timeline_xsf5Ve8AE) obj).l844Z()) {
                }
            }
            return true;
        }
        return false;
    }
}
