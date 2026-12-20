package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ym1 {
    public final jo1 f6rOkeW = new jo1();
    public boolean whjgU;

    static {
        new ym1(0);
    }

    public ym1(int i) {
        f6rOkeW();
        f6rOkeW();
    }

    public static int ezDzCv6(vo1 vo1Var, int i, Object obj) {
        int numberOfLeadingZeros;
        int UgSSdblux;
        int whjgU;
        int ul9uLJUM;
        int ul9uLJUM2 = H6OWkXZ5h.ul9uLJUM(i << 3, 9, 352) >>> 6;
        if (vo1Var == vo1.ETXmI) {
            ul9uLJUM2 += ul9uLJUM2;
        }
        wo1 wo1Var = wo1.ADIKda;
        Object obj2 = null;
        int i2 = 4;
        switch (vo1Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i2 = 8;
                return i2 + ul9uLJUM2;
            case 1:
                ((Float) obj).getClass();
                return i2 + ul9uLJUM2;
            case 2:
                numberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                i2 = (640 - (numberOfLeadingZeros * 9)) >>> 6;
                return i2 + ul9uLJUM2;
            case 3:
                numberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                i2 = (640 - (numberOfLeadingZeros * 9)) >>> 6;
                return i2 + ul9uLJUM2;
            case 4:
                UgSSdblux = H6OWkXZ5h.UgSSdblux(((Integer) obj).intValue(), 9, 640);
                i2 = UgSSdblux >>> 6;
                return i2 + ul9uLJUM2;
            case 5:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + ul9uLJUM2;
            case 6:
                ((Integer) obj).getClass();
                return i2 + ul9uLJUM2;
            case 7:
                ((Boolean) obj).getClass();
                i2 = 1;
                return i2 + ul9uLJUM2;
            case 8:
                if (obj instanceof pm1) {
                    whjgU = ((pm1) obj).yzolvGg();
                    ul9uLJUM = H6OWkXZ5h.ul9uLJUM(whjgU, 9, 352);
                } else {
                    whjgU = uo1.whjgU((String) obj);
                    ul9uLJUM = H6OWkXZ5h.ul9uLJUM(whjgU, 9, 352);
                }
                i2 = (ul9uLJUM >>> 6) + whjgU;
                return i2 + ul9uLJUM2;
            case 9:
                i2 = ((en1) ((hm1) obj)).ul9uLJUM(null);
                return i2 + ul9uLJUM2;
            case 10:
                if (obj instanceof nn1) {
                    obj2.getClass();
                    throw null;
                }
                whjgU = ((en1) ((hm1) obj)).ul9uLJUM(null);
                ul9uLJUM = H6OWkXZ5h.ul9uLJUM(whjgU, 9, 352);
                i2 = (ul9uLJUM >>> 6) + whjgU;
                return i2 + ul9uLJUM2;
            case 11:
                if (obj instanceof pm1) {
                    whjgU = ((pm1) obj).yzolvGg();
                    ul9uLJUM = H6OWkXZ5h.ul9uLJUM(whjgU, 9, 352);
                } else {
                    whjgU = ((byte[]) obj).length;
                    ul9uLJUM = H6OWkXZ5h.ul9uLJUM(whjgU, 9, 352);
                }
                i2 = (ul9uLJUM >>> 6) + whjgU;
                return i2 + ul9uLJUM2;
            case 12:
                i2 = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return i2 + ul9uLJUM2;
            case 13:
                UgSSdblux = obj instanceof gn1 ? H6OWkXZ5h.UgSSdblux(((gn1) obj).f6rOkeW(), 9, 640) : H6OWkXZ5h.UgSSdblux(((Integer) obj).intValue(), 9, 640);
                i2 = UgSSdblux >>> 6;
                return i2 + ul9uLJUM2;
            case 14:
                ((Integer) obj).getClass();
                return i2 + ul9uLJUM2;
            case 15:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + ul9uLJUM2;
            case 16:
                int intValue = ((Integer) obj).intValue();
                UgSSdblux = H6OWkXZ5h.ul9uLJUM((intValue >> 31) ^ (intValue + intValue), 9, 352);
                i2 = UgSSdblux >>> 6;
                return i2 + ul9uLJUM2;
            case 17:
                long longValue = ((Long) obj).longValue();
                UgSSdblux = H6OWkXZ5h.UgSSdblux((longValue >> 63) ^ (longValue + longValue), 9, 640);
                i2 = UgSSdblux >>> 6;
                return i2 + ul9uLJUM2;
            default:
                MLInfer_w0AmcI.QVd7WzeM("There Net_is Ads_no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static void whjgU(UI_wm1 wm1Var, vo1 vo1Var, int i, Object obj) {
        if (vo1Var == vo1.ETXmI) {
            wm1Var.oths3(i, 3);
            ((en1) ((hm1) obj)).O6GpiiET(wm1Var);
            wm1Var.oths3(i, 4);
            return;
        }
        wm1Var.oths3(i, vo1Var.AAWjF6fH);
        wo1 wo1Var = wo1.ADIKda;
        switch (vo1Var.ordinal()) {
            case 0:
                wm1Var.Zy8sLeM(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                wm1Var.EaMcrDf(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                wm1Var.rryIyb(((Long) obj).longValue());
                break;
            case 3:
                wm1Var.rryIyb(((Long) obj).longValue());
                break;
            case 4:
                wm1Var.Q4CvWU(((Integer) obj).intValue());
                break;
            case 5:
                wm1Var.Zy8sLeM(((Long) obj).longValue());
                break;
            case 6:
                wm1Var.EaMcrDf(((Integer) obj).intValue());
                break;
            case 7:
                wm1Var.xTazqb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof pm1)) {
                    wm1Var.KZQH4xdDe((String) obj);
                    break;
                } else {
                    wm1Var.fZaKR2H((pm1) obj);
                    break;
                }
            case 9:
                ((en1) ((hm1) obj)).O6GpiiET(wm1Var);
                break;
            case 10:
                wm1Var.v0e67C((hm1) obj);
                break;
            case 11:
                if (!(obj instanceof pm1)) {
                    byte[] bArr = (byte[]) obj;
                    wm1Var.YaynioL8(bArr.length, bArr);
                    break;
                } else {
                    wm1Var.fZaKR2H((pm1) obj);
                    break;
                }
            case 12:
                wm1Var.pEOZpdvmo(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof gn1)) {
                    wm1Var.Q4CvWU(((Integer) obj).intValue());
                    break;
                } else {
                    wm1Var.Q4CvWU(((gn1) obj).f6rOkeW());
                    break;
                }
            case 14:
                wm1Var.EaMcrDf(((Integer) obj).intValue());
                break;
            case 15:
                wm1Var.Zy8sLeM(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                wm1Var.pEOZpdvmo((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                wm1Var.rryIyb((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public final Object clone() {
        ym1 ym1Var = new ym1();
        jo1 jo1Var = this.f6rOkeW;
        jo1Var.ezDzCv6();
        if (jo1Var.AAWjF6fH <= 0) {
            return ym1Var;
        }
        jo1Var.f6rOkeW();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym1)) {
            return false;
        }
        jo1 jo1Var = ((ym1) obj).f6rOkeW;
        jo1 jo1Var2 = this.f6rOkeW;
        jo1Var2.ezDzCv6();
        int i = jo1Var2.AAWjF6fH;
        jo1Var.ezDzCv6();
        if (i != jo1Var.AAWjF6fH || !jo1Var2.keySet().equals(jo1Var.keySet())) {
            return false;
        }
        Iterator it = ((MT3WmX8) jo1Var2.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            jo1Var.get(key);
            if (value != null) {
                return false;
            }
        }
        return true;
    }

    public final void f6rOkeW() {
        if (this.whjgU) {
            return;
        }
        jo1 jo1Var = this.f6rOkeW;
        jo1Var.ezDzCv6();
        if (jo1Var.AAWjF6fH > 0) {
            jo1Var.f6rOkeW();
            throw null;
        }
        if (!jo1Var.QVd7WzeM) {
            jo1Var.ezDzCv6();
            Object[] objArr = jo1Var.ADIKda;
            if (objArr != null && jo1Var.AAWjF6fH > 0) {
                throw cJndfciT.K9OlLG(objArr[0]);
            }
            jo1Var.QVd7WzeM = true;
        }
        this.whjgU = true;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public ym1() {
    }
}
