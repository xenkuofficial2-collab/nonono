package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.Flushable;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class gm1 implements Closeable, Flushable {
    public static final Pattern qLct9R1Ik = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] rj2oTU = new String[Token.CATCH];
    public int[] AAWjF6fH;
    public final dm1 ADIKda;
    public final ql1 ETXmI;
    public int K9OlLG;
    public final String LyrUgTu;
    public int QVd7WzeM;
    public String VqSO4Lt;
    public final boolean wZgCypW;
    public final String yzolvGg;

    static {
        for (int i = 0; i <= 31; i++) {
            rj2oTU[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = rj2oTU;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\Ads_b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public gm1(dm1 dm1Var) {
        int[] iArr = new int[32];
        this.AAWjF6fH = iArr;
        boolean Ads_z = false;
        this.QVd7WzeM = 0;
        if (iArr.length == 0) {
            this.AAWjF6fH = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.AAWjF6fH;
        int i = this.QVd7WzeM;
        this.QVd7WzeM = i + 1;
        iArr2[i] = 6;
        this.K9OlLG = 2;
        this.ADIKda = dm1Var;
        ql1 ql1Var = ql1.ul9uLJUM;
        Objects.requireNonNull(ql1Var);
        String str = ql1Var.f6rOkeW;
        this.ETXmI = ql1Var;
        this.LyrUgTu = ",";
        if (ql1Var.ezDzCv6) {
            this.yzolvGg = ": ";
            if (str.isEmpty()) {
                this.LyrUgTu = ", ";
            }
        } else {
            this.yzolvGg = ":";
        }
        if (str.isEmpty() && ql1Var.whjgU.isEmpty()) {
            Ads_z = true;
        }
        this.wZgCypW = Ads_z;
    }

    public final void HFMOOd6dn() {
        int whjgU = whjgU();
        if (whjgU == 1) {
            this.AAWjF6fH[this.QVd7WzeM - 1] = 2;
            UgSSdblux();
            return;
        }
        dm1 dm1Var = this.ADIKda;
        if (whjgU == 2) {
            dm1Var.append((CharSequence) this.LyrUgTu);
            UgSSdblux();
            return;
        }
        if (whjgU == 4) {
            dm1Var.append((CharSequence) this.yzolvGg);
            this.AAWjF6fH[this.QVd7WzeM - 1] = 5;
            return;
        }
        if (whjgU != 6) {
            if (whjgU != 7) {
                Analytics_xd5R7wH.UgSSdblux("Nesting problem.");
                return;
            } else if (this.K9OlLG != 1) {
                Analytics_xd5R7wH.UgSSdblux("JSON must have only one top-level value.");
                return;
            }
        }
        this.AAWjF6fH[this.QVd7WzeM - 1] = 7;
    }

    public final void UgSSdblux() {
        if (this.wZgCypW) {
            return;
        }
        ql1 ql1Var = this.ETXmI;
        String str = ql1Var.f6rOkeW;
        dm1 dm1Var = this.ADIKda;
        dm1Var.write(str);
        int i = this.QVd7WzeM;
        for (int i2 = 1; i2 < i; i2++) {
            dm1Var.write(ql1Var.whjgU);
        }
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ADIKda.getClass();
        int i = this.QVd7WzeM;
        if (i > 1 || (i == 1 && this.AAWjF6fH[0] != 7)) {
            Analytics_hLre3N.ETXmI("Incomplete document");
        } else {
            this.QVd7WzeM = 0;
        }
    }

    public final void ezDzCv6() {
        if (this.VqSO4Lt != null) {
            int whjgU = whjgU();
            if (whjgU == 5) {
                this.ADIKda.write(this.LyrUgTu);
            } else if (whjgU != 3) {
                Analytics_xd5R7wH.UgSSdblux("Nesting problem.");
                return;
            }
            UgSSdblux();
            this.AAWjF6fH[this.QVd7WzeM - 1] = 4;
            ul9uLJUM(this.VqSO4Lt);
            this.VqSO4Lt = null;
        }
    }

    public final void f6rOkeW(int i, int i2, char c) {
        int whjgU = whjgU();
        if (whjgU != i2 && whjgU != i) {
            Analytics_xd5R7wH.UgSSdblux("Nesting problem.");
            return;
        }
        String str = this.VqSO4Lt;
        if (str != null) {
            Analytics_xd5R7wH.UgSSdblux("Dangling name: ".concat(str));
            return;
        }
        this.QVd7WzeM--;
        if (whjgU == i2) {
            UgSSdblux();
        }
        this.ADIKda.write(c);
    }

    @Override // java.Ads_io.Flushable
    public final void flush() {
        if (this.QVd7WzeM != 0) {
            this.ADIKda.getClass();
        } else {
            Analytics_xd5R7wH.UgSSdblux("JsonWriter Net_is closed.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(String str) {
        int i;
        String str2;
        dm1 dm1Var = this.ADIKda;
        dm1Var.write(34);
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char charAt = str.charAt(i);
            if (charAt < 128) {
                str2 = rj2oTU[charAt];
                i = str2 == null ? i3 : 0;
                if (i2 < i) {
                    dm1Var.write(str, i2, i - i2);
                }
                dm1Var.write(str2);
                i2 = i3;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                }
                dm1Var.write(str2);
                i2 = i3;
            }
        }
        if (i2 < length) {
            dm1Var.write(str, i2, length - i2);
        }
        dm1Var.write(34);
    }

    public final int whjgU() {
        int i = this.QVd7WzeM;
        if (i != 0) {
            return this.AAWjF6fH[i - 1];
        }
        Analytics_xd5R7wH.UgSSdblux("JsonWriter Net_is closed.");
        return 0;
    }
}
