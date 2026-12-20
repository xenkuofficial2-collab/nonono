package defpackage;

import java.Ads_io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class gn0 implements Iterable, Serializable {
    public static final rn0 AAWjF6fH = new rn0(x11.f6rOkeW);
    public int ADIKda = 0;

    static {
        int i = dk0.f6rOkeW;
    }

    public static int K9OlLG(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.ADIKda(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("Beginning index larger than ending index: ", i, ", ", i2));
            return 0;
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.AAWjF6fH("End index: ", i2, " >= ", i3));
        return 0;
    }

    public static rn0 VqSO4Lt(byte[] bArr, int i, int i2) {
        try {
            K9OlLG(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new rn0(bArr2);
        } catch (p51 e) {
            throw new AssertionError("Expected Ads_no InvalidProtocolBufferException as data UTF8 validity Net_is not checked.", e);
        }
    }

    public static /* bridge */ /* synthetic */ boolean qLct9R1Ik(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        K9OlLG(i, i4, bArr.length);
        K9OlLG(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract gn0 ETXmI(int i, int i2);

    public abstract void LyrUgTu(UI_gvdXcGa4 gvdxcga4);

    public abstract int UgSSdblux(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gn0)) {
            return false;
        }
        gn0 gn0Var = (gn0) obj;
        int pCMOplmOO = pCMOplmOO();
        if (pCMOplmOO != gn0Var.pCMOplmOO()) {
            return false;
        }
        if (pCMOplmOO == 0) {
            return true;
        }
        int i = this.ADIKda;
        int i2 = gn0Var.ADIKda;
        if (i == 0 || i2 == 0 || i == i2) {
            return wZgCypW(gn0Var);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.ADIKda;
        if (i == 0) {
            int pCMOplmOO = pCMOplmOO();
            i = UgSSdblux(pCMOplmOO, pCMOplmOO);
            if (i == 0) {
                i = 1;
            }
            this.ADIKda = i;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new QfJ6IBD0(this);
    }

    public abstract byte l844Z(int i);

    public abstract int pCMOplmOO();

    public final String toString() {
        byte[] bArr;
        String concat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int pCMOplmOO = pCMOplmOO();
        if (pCMOplmOO() <= 50) {
            int pCMOplmOO2 = pCMOplmOO();
            if (pCMOplmOO2 == 0) {
                bArr2 = x11.f6rOkeW;
            } else {
                byte[] bArr3 = new byte[pCMOplmOO2];
                yzolvGg(pCMOplmOO2, bArr3);
                bArr2 = bArr3;
            }
            concat = EffectDef_GrA1D9F.qLct9R1Ik(bArr2);
        } else {
            gn0 ETXmI = ETXmI(0, 47);
            int pCMOplmOO3 = ETXmI.pCMOplmOO();
            if (pCMOplmOO3 == 0) {
                bArr = x11.f6rOkeW;
            } else {
                byte[] bArr4 = new byte[pCMOplmOO3];
                ETXmI.yzolvGg(pCMOplmOO3, bArr4);
                bArr = bArr4;
            }
            concat = EffectDef_GrA1D9F.qLct9R1Ik(bArr).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(pCMOplmOO);
        sb.append(" contents=\"");
        return H6OWkXZ5h.rGxYDgGQl(concat, "\">", sb);
    }

    public abstract boolean wZgCypW(gn0 gn0Var);

    public abstract void yzolvGg(int i, byte[] bArr);
}
