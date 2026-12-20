package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class p61 {
    public static final byte[] f6rOkeW;

    static {
        byte[] bArr = new byte[Token.CATCH];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < 10; i++) {
            bArr[i + 48] = (byte) i;
        }
        for (int i2 = 0; i2 < 26; i2++) {
            byte Ads_b = (byte) (i2 + 10);
            bArr[i2 + 65] = Ads_b;
            bArr[i2 + 97] = Ads_b;
        }
        f6rOkeW = bArr;
    }
}
