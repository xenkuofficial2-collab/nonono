package defpackage;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Graphics_negxZ5q {
    public static final Graphics_negxZ5q f6rOkeW = new Graphics_negxZ5q();

    public static boolean ezDzCv6(long j) {
        return ((j >>> 24) & 255) > 0;
    }

    public static void f6rOkeW(Path path, float[] fArr, boolean Ads_z) {
        if (fArr.length < 4) {
            return;
        }
        path.moveTo(fArr[0], fArr[1]);
        Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(2, fArr.length), 2);
        int i = QsFrG.ADIKda;
        int i2 = QsFrG.AAWjF6fH;
        int i3 = QsFrG.QVd7WzeM;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (true) {
                path.lineTo(fArr[i], fArr[i + 1]);
                if (i == i2) {
                    break;
                } else {
                    i += i3;
                }
            }
        }
        if (Ads_z) {
            path.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x032e A[LOOP:0: B:20:0x0287->B:38:0x032e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vIMA6 whjgU(BR5hKZl9 bR5hKZl9, String str, String str2, long j) {
        float f;
        float f2;
        vIMA6 vima6;
        boolean Ads_z;
        float f3;
        Path path;
        boolean z2;
        Path path2;
        boolean UI_op;
        vIMA6 vima62;
        PathMeasure pathMeasure;
        float f4;
        bR5hKZl9.getClass();
        str.getClass();
        str2.getClass();
        boolean z3 = bR5hKZl9 instanceof dqe5KkZ;
        int i = 50000;
        int i2 = 2;
        boolean Ads_z4 = false;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (!z3) {
            if (bR5hKZl9 instanceof I3SCFW) {
                I3SCFW i3scfw = (I3SCFW) bR5hKZl9;
                f = i3scfw.whjgU;
                f2 = i3scfw.ezDzCv6;
                long j2 = 0;
                while (i3scfw.f6rOkeW.iterator().hasNext()) {
                    j2 += ((TIe1hOChq) r1.next()).f6rOkeW.size();
                }
                vima6 = null;
                if (j2 > 50000) {
                    Analytics_hLre3N.wZgCypW("shape_point_limit");
                    return null;
                }
                List LjzdkTaiR = EffectDef_lpDEzQ097.LjzdkTaiR(i3scfw);
                if (ezDzCv6(i3scfw.ul9uLJUM)) {
                    ArrayList rj2oTU = EffectDef_b22.rj2oTU(LjzdkTaiR, true);
                    etFoia etfoia = i3scfw.UgSSdblux;
                    Path path3 = new Path();
                    path3.setFillType(etfoia == etFoia.EVEN_ODD ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                    int size = rj2oTU.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = rj2oTU.get(i3);
                        i3++;
                        f6rOkeW(path3, (float[]) obj, true);
                    }
                    Ads_z = false;
                    f3 = 0.0f;
                    path2 = path3;
                } else {
                    if (EffectDef_lpDEzQ097.w1oFEcp8(i3scfw) <= TimelineKeyframeEngine.ezDzCv6) {
                        return null;
                    }
                    if (EffectDef_lpDEzQ097.JDp16(i3scfw)) {
                        path = EffectDef_lpDEzQ097.UhKhm3qDn(i3scfw, LjzdkTaiR).f6rOkeW;
                        Ads_z = false;
                        f3 = 0.0f;
                    } else {
                        Path path4 = new Path();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : LjzdkTaiR) {
                            if (((TIe1hOChq) obj2).whjgU() > 0) {
                                arrayList.add(obj2);
                            }
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj3;
                            float f6 = f5;
                            float[] fArr = (float[]) BVWVeKmIb.Jtx7w0m(EffectDef_b22.rj2oTU(Timeline_xc1.LjzdkTaiR(tIe1hOChq), Ads_z4));
                            if (fArr == null) {
                                z2 = Ads_z4;
                            } else {
                                z2 = Ads_z4;
                                i4 += fArr.length / 2;
                                if (i4 > 50000) {
                                    Analytics_hLre3N.wZgCypW("shape_point_limit");
                                    return null;
                                }
                                f6rOkeW(path4, fArr, tIe1hOChq.whjgU);
                            }
                            f5 = f6;
                            Ads_z4 = z2;
                        }
                        Ads_z = Ads_z4;
                        f3 = f5;
                        Paint paint = new Paint(1);
                        paint.setStyle(Paint.Style.STROKE);
                        lzfJt10 lzfjt10 = lzfJt10.STROKE_WIDTH;
                        lzfjt10.getClass();
                        Float UI_f7 = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UI_f7 != null ? UI_f7.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
                        if (j8bBm6Bc <= f3 || (i3scfw.l844Z >>> 24) == 0) {
                            j8bBm6Bc = f3;
                        }
                        paint.setStrokeWidth(j8bBm6Bc);
                        paint.setStrokeMiter(4.0f);
                        int CaRhJh1 = (int) EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.CAP);
                        paint.setStrokeCap(CaRhJh1 != 0 ? CaRhJh1 != 2 ? Paint.Cap.ROUND : Paint.Cap.SQUARE : Paint.Cap.BUTT);
                        int CaRhJh12 = (int) EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.JOIN);
                        paint.setStrokeJoin(CaRhJh12 != 0 ? CaRhJh12 != 2 ? Paint.Join.ROUND : Paint.Join.BEVEL : Paint.Join.MITER);
                        float CaRhJh13 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH);
                        if (CaRhJh13 > f3) {
                            float CaRhJh14 = EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.GAP);
                            Float valueOf = Float.valueOf(CaRhJh14);
                            if (CaRhJh14 <= f3) {
                                valueOf = null;
                            }
                            float floatValue = valueOf != null ? valueOf.floatValue() : CaRhJh13;
                            float[] fArr2 = new float[2];
                            fArr2[Ads_z ? 1 : 0] = CaRhJh13;
                            fArr2[1] = floatValue;
                            paint.setPathEffect(new DashPathEffect(fArr2, EffectDef_AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH_OFFSET)));
                        }
                        path = new Path();
                        paint.getFillPath(path4, path);
                    }
                    path2 = path;
                }
                Path path5 = new Path();
                UI_op = path5.UI_op(path2, new Path(), Path.Op.UNION);
                vima62 = path5;
                if (!UI_op) {
                }
                if (vima62 != null) {
                }
                boolean z5 = Ads_z;
                pathMeasure = new PathMeasure(path2, z5);
                Path path6 = new Path();
                ArrayList arrayList2 = new ArrayList();
                int i6 = z5 ? 1 : 0;
                while (true) {
                    if (pathMeasure.getLength() <= f3) {
                    }
                    if (pathMeasure.nextContour()) {
                    }
                    f3 = f4;
                    i = 50000;
                    i2 = 2;
                }
            }
            return null;
        }
        dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl9;
        long j3 = dqe5kkz.whjgU;
        float f8 = dqe5kkz.ul9uLJUM;
        f = dqe5kkz.l844Z;
        f2 = dqe5kkz.UgSSdblux;
        if (dqe5kkz.f6rOkeW == yToyNaXI.LINE) {
            if (ezDzCv6(j3)) {
                Path path7 = new Path();
                float Ads_f9 = f2 / 2.0f;
                path7.moveTo(TimelineKeyframeEngine.ezDzCv6, Ads_f9);
                path7.lineTo(f, Ads_f9);
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.STROKE);
                if (f8 < 2.0f) {
                    f8 = 2.0f;
                }
                paint2.setStrokeWidth(f8);
                paint2.setStrokeCap(Paint.Cap.BUTT);
                paint2.setStrokeJoin(Paint.Join.MITER);
                paint2.setStrokeMiter(4.0f);
                path2 = new Path();
                paint2.getFillPath(path7, path2);
                Ads_z = false;
                f3 = 0.0f;
                vima6 = null;
            }
            return null;
        }
        OEaAD ul9uLJUM = EffectDef_s4NUsDJA4.ul9uLJUM(dqe5kkz, f, f2);
        if (ul9uLJUM != null) {
            Path path8 = ul9uLJUM.f6rOkeW;
            if (ezDzCv6(j3)) {
                path2 = path8;
            } else if (ezDzCv6(dqe5kkz.ezDzCv6) && f8 > TimelineKeyframeEngine.ezDzCv6) {
                Paint paint3 = new Paint(1);
                paint3.setStyle(Paint.Style.STROKE);
                paint3.setStrokeWidth(f8);
                paint3.setStrokeCap(Paint.Cap.BUTT);
                paint3.setStrokeJoin(Paint.Join.MITER);
                paint3.setStrokeMiter(4.0f);
                path2 = new Path();
                paint3.getFillPath(path8, path2);
            }
            Ads_z = false;
            f3 = 0.0f;
            vima6 = null;
        }
        return null;
        Path path52 = new Path();
        UI_op = path52.UI_op(path2, new Path(), Path.Op.UNION);
        vima62 = path52;
        if (!UI_op) {
            vima62 = vima6;
        }
        if (vima62 != null) {
            path2 = vima62;
        }
        boolean z52 = Ads_z;
        pathMeasure = new PathMeasure(path2, z52);
        Path path62 = new Path();
        ArrayList arrayList22 = new ArrayList();
        int i62 = z52 ? 1 : 0;
        while (true) {
            if (pathMeasure.getLength() <= f3) {
                path62.reset();
                f4 = f3;
                if (pathMeasure.getSegment(f4, pathMeasure.getLength(), path62, true)) {
                    float[] approximate = path62.approximate(0.25f);
                    approximate.getClass();
                    i62 += approximate.length / 3;
                    if (i62 > i) {
                        Analytics_hLre3N.wZgCypW("shape_point_limit");
                        return vima6;
                    }
                    if (approximate.length >= 9) {
                        int length = (approximate.length / 3) * i2;
                        float[] fArr3 = new float[length];
                        for (int i7 = z52 ? 1 : 0; i7 < length; i7++) {
                            fArr3[i7] = approximate[(i7 % 2) + ((i7 / 2) * 3) + 1];
                        }
                        arrayList22.add(fArr3);
                    }
                }
            } else {
                f4 = f3;
            }
            if (pathMeasure.nextContour()) {
                if (arrayList22.isEmpty()) {
                    return vima6;
                }
                JVpAf jVpAf = path2.getFillType() == Path.FillType.EVEN_ODD ? JVpAf.AAWjF6fH : JVpAf.ADIKda;
                float min = Math.min(f, f2) / 4.0f;
                return new vIMA6(arrayList22, f, f2, jVpAf, min > 4000.0f ? 4000.0f : min, TimelineKeyframeEngine.ezDzCv6, null, FrFCZD.DVehOvVpO(1024, str), FrFCZD.DVehOvVpO(256, str2), j, false, false, null, 64608);
            }
            f3 = f4;
            i = 50000;
            i2 = 2;
        }
    }
}
