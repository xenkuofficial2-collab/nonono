package defpackage;

import java.Ads_io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class wl1 extends sl1 {
    public final Serializable ADIKda;

    public wl1(Boolean bool) {
        this.ADIKda = bool;
    }

    public static boolean LyrUgTu(wl1 wl1Var) {
        Serializable serializable = wl1Var.ADIKda;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final Number ETXmI() {
        Serializable serializable = this.ADIKda;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new xl1((String) serializable);
        }
        MLInfer_w0AmcI.qLct9R1Ik("Primitive Net_is neither a number nor a string");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wl1.class != obj.getClass()) {
            return false;
        }
        wl1 wl1Var = (wl1) obj;
        Serializable serializable = wl1Var.ADIKda;
        Serializable serializable2 = this.ADIKda;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (LyrUgTu(this) && LyrUgTu(wl1Var)) {
            return ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) ? yzolvGg().equals(wl1Var.yzolvGg()) : ETXmI().longValue() == wl1Var.ETXmI().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : BitmapEffectRenderer_Merged.w1oFEcp8(l844Z())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : BitmapEffectRenderer_Merged.w1oFEcp8(wl1Var.l844Z())) == 0;
        }
        double doubleValue = serializable2 instanceof Number ? ETXmI().doubleValue() : Double.parseDouble(l844Z());
        double doubleValue2 = serializable instanceof Number ? wl1Var.ETXmI().doubleValue() : Double.parseDouble(wl1Var.l844Z());
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public final int hashCode() {
        long j;
        long doubleToLongBits;
        long j2;
        Serializable serializable = this.ADIKda;
        if (serializable == null) {
            return 31;
        }
        if (LyrUgTu(this)) {
            double doubleValue = ETXmI().doubleValue();
            j = (long) doubleValue;
            if (doubleValue != j) {
                doubleToLongBits = Double.doubleToLongBits(doubleValue);
                j2 = doubleToLongBits ^ (doubleToLongBits >>> 32);
            }
            j2 = (j >>> 32) ^ j;
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            double doubleValue2 = ETXmI().doubleValue();
            j = (long) doubleValue2;
            if (doubleValue2 != j) {
                doubleToLongBits = Double.doubleToLongBits(doubleValue2);
                j2 = doubleToLongBits ^ (doubleToLongBits >>> 32);
            }
            j2 = (j >>> 32) ^ j;
        }
        return (int) j2;
    }

    @Override // defpackage.sl1
    public final String l844Z() {
        Serializable serializable = this.ADIKda;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return ETXmI().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(serializable.getClass())));
    }

    public final BigInteger yzolvGg() {
        Serializable serializable = this.ADIKda;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (LyrUgTu(this)) {
            return BigInteger.valueOf(ETXmI().longValue());
        }
        String l844Z = l844Z();
        BitmapEffectRenderer_Merged.Je7HgT(l844Z);
        return new BigInteger(l844Z);
    }

    public wl1(String str) {
        this.ADIKda = str;
    }

    public wl1(mc1 mc1Var) {
        this.ADIKda = mc1Var;
    }
}
