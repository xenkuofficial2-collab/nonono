package androidx.compose.foundation.layout;

import defpackage.Ag92vGOx1;
import defpackage.MPkTA3x;
import defpackage.MxOrvpb7;
import defpackage.NcUaWNd;
import defpackage.QEu4ziTZ;
import defpackage.Rn7KVJ;
import defpackage.dJrprtRJ;
import defpackage.kpF3wsvz;
import defpackage.xX1vbm;
import defpackage.xxxBs8;

/* loaded from: classes.dex */
public abstract class K1RHrz {
    public static final WrapContentElement ADIKda;
    public static final WrapContentElement HFMOOd6dn;
    public static final WrapContentElement UgSSdblux;
    public static final FillElement ezDzCv6;
    public static final FillElement f6rOkeW;
    public static final WrapContentElement l844Z;
    public static final WrapContentElement pCMOplmOO;
    public static final WrapContentElement ul9uLJUM;
    public static final FillElement whjgU;

    static {
        xX1vbm xx1vbm = xX1vbm.AAWjF6fH;
        f6rOkeW = new FillElement(xx1vbm, 1.0f);
        xX1vbm xx1vbm2 = xX1vbm.ADIKda;
        whjgU = new FillElement(xx1vbm2, 1.0f);
        xX1vbm xx1vbm3 = xX1vbm.QVd7WzeM;
        ezDzCv6 = new FillElement(xx1vbm3, 1.0f);
        NcUaWNd ncUaWNd = MxOrvpb7.kYyJL6z;
        int i = 12;
        ul9uLJUM = new WrapContentElement(xx1vbm, new QEu4ziTZ(i, ncUaWNd), ncUaWNd);
        NcUaWNd ncUaWNd2 = MxOrvpb7.LjzdkTaiR;
        l844Z = new WrapContentElement(xx1vbm, new QEu4ziTZ(i, ncUaWNd2), ncUaWNd2);
        Rn7KVJ rn7KVJ = MxOrvpb7.O6GpiiET;
        int i2 = 13;
        UgSSdblux = new WrapContentElement(xx1vbm2, new QEu4ziTZ(i2, rn7KVJ), rn7KVJ);
        Rn7KVJ rn7KVJ2 = MxOrvpb7.rGxYDgGQl;
        HFMOOd6dn = new WrapContentElement(xx1vbm2, new QEu4ziTZ(i2, rn7KVJ2), rn7KVJ2);
        dJrprtRJ djrprtrj = MxOrvpb7.wZgCypW;
        int i3 = 14;
        pCMOplmOO = new WrapContentElement(xx1vbm3, new QEu4ziTZ(i3, djrprtrj), djrprtrj);
        dJrprtRJ djrprtrj2 = MxOrvpb7.QVd7WzeM;
        ADIKda = new WrapContentElement(xx1vbm3, new QEu4ziTZ(i3, djrprtrj2), djrprtrj2);
    }

    public static /* synthetic */ xxxBs8 AAWjF6fH(xxxBs8 xxxbs8, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return ADIKda(xxxbs8, f, f2);
    }

    public static final xxxBs8 ADIKda(xxxBs8 xxxbs8, float f, float f2) {
        return xxxbs8.l844Z(new SizeElement(MPkTA3x.ezDzCv6, f, MPkTA3x.ezDzCv6, f2, true, 5));
    }

    public static final xxxBs8 ETXmI(xxxBs8 xxxbs8, float f, float f2) {
        return xxxbs8.l844Z(new SizeElement(f, f2, f, f2, false));
    }

    public static /* synthetic */ xxxBs8 HFMOOd6dn(xxxBs8 xxxbs8) {
        return UgSSdblux(xxxbs8, 1.0f);
    }

    public static final xxxBs8 K9OlLG(xxxBs8 xxxbs8, float f, float f2) {
        return xxxbs8.l844Z(new SizeElement(f, f2, f, f2, true));
    }

    public static xxxBs8 LjzdkTaiR(xxxBs8 xxxbs8) {
        WrapContentElement wrapContentElement;
        dJrprtRJ djrprtrj = MxOrvpb7.wZgCypW;
        if (djrprtrj.equals(djrprtrj)) {
            wrapContentElement = pCMOplmOO;
        } else if (djrprtrj.equals(MxOrvpb7.QVd7WzeM)) {
            wrapContentElement = ADIKda;
        } else {
            wrapContentElement = new WrapContentElement(xX1vbm.QVd7WzeM, new QEu4ziTZ(14, djrprtrj), djrprtrj);
        }
        return xxxbs8.l844Z(wrapContentElement);
    }

    public static final xxxBs8 LyrUgTu(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(new SizeElement(f, MPkTA3x.ezDzCv6, f, MPkTA3x.ezDzCv6, false, 10));
    }

    public static /* synthetic */ xxxBs8 O6GpiiET(xxxBs8 xxxbs8, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return rGxYDgGQl(xxxbs8, f, f2);
    }

    public static final xxxBs8 QVd7WzeM(xxxBs8 xxxbs8) {
        return xxxbs8.l844Z(new SizeElement(20.0f, 20.0f, 20.0f, 20.0f, false));
    }

    public static final xxxBs8 UgSSdblux(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(f == 1.0f ? f6rOkeW : new FillElement(xX1vbm.AAWjF6fH, f));
    }

    public static final xxxBs8 VqSO4Lt(xxxBs8 xxxbs8, float f, float f2, float f3, float f4) {
        return xxxbs8.l844Z(new SizeElement(f, f2, f3, f4, true));
    }

    public static final xxxBs8 ezDzCv6(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(f == 1.0f ? whjgU : new FillElement(xX1vbm.ADIKda, f));
    }

    public static final xxxBs8 f6rOkeW(xxxBs8 xxxbs8, float f, float f2) {
        return xxxbs8.l844Z(new UnspecifiedConstraintsElement(f, f2));
    }

    public static xxxBs8 kYyJL6z(xxxBs8 xxxbs8) {
        WrapContentElement wrapContentElement;
        NcUaWNd ncUaWNd = MxOrvpb7.kYyJL6z;
        if (kpF3wsvz.efpUr(ncUaWNd, ncUaWNd)) {
            wrapContentElement = ul9uLJUM;
        } else if (kpF3wsvz.efpUr(ncUaWNd, MxOrvpb7.LjzdkTaiR)) {
            wrapContentElement = l844Z;
        } else {
            wrapContentElement = new WrapContentElement(xX1vbm.AAWjF6fH, new QEu4ziTZ(12, ncUaWNd), ncUaWNd);
        }
        return xxxbs8.l844Z(wrapContentElement);
    }

    public static xxxBs8 l844Z(xxxBs8 xxxbs8) {
        return xxxbs8.l844Z(ezDzCv6);
    }

    public static final xxxBs8 pCMOplmOO(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(new SizeElement(MPkTA3x.ezDzCv6, f, MPkTA3x.ezDzCv6, f, true, 5));
    }

    public static /* synthetic */ xxxBs8 qLct9R1Ik(xxxBs8 xxxbs8, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        if ((i & 4) != 0) {
            f3 = Float.NaN;
        }
        return VqSO4Lt(xxxbs8, f, f2, f3, (i & 8) == 0 ? 170.0f : Float.NaN);
    }

    public static final xxxBs8 rGxYDgGQl(xxxBs8 xxxbs8, float f, float f2) {
        return xxxbs8.l844Z(new SizeElement(f, MPkTA3x.ezDzCv6, f2, MPkTA3x.ezDzCv6, true, 10));
    }

    public static final xxxBs8 rj2oTU(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(new SizeElement(f, MPkTA3x.ezDzCv6, f, MPkTA3x.ezDzCv6, true, 10));
    }

    public static xxxBs8 v1apS(xxxBs8 xxxbs8, int i) {
        WrapContentElement wrapContentElement;
        Rn7KVJ rn7KVJ = MxOrvpb7.O6GpiiET;
        if (rn7KVJ.equals(rn7KVJ)) {
            wrapContentElement = UgSSdblux;
        } else if (rn7KVJ.equals(MxOrvpb7.rGxYDgGQl)) {
            wrapContentElement = HFMOOd6dn;
        } else {
            wrapContentElement = new WrapContentElement(xX1vbm.ADIKda, new QEu4ziTZ(13, rn7KVJ), rn7KVJ);
        }
        return xxxbs8.l844Z(wrapContentElement);
    }

    public static final xxxBs8 wZgCypW(xxxBs8 xxxbs8, float f) {
        return xxxbs8.l844Z(new SizeElement(f, f, f, f, true));
    }

    public static /* synthetic */ xxxBs8 whjgU(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return f6rOkeW(Ag92vGOx1.f6rOkeW, f, f2);
    }

    public static xxxBs8 yzolvGg(xxxBs8 xxxbs8, float f, float f2, float f3, float f4, int i) {
        return xxxbs8.l844Z(new SizeElement(f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, false));
    }
}
