package defpackage;

import java.Ads_io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class g61 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        new v3Vcxy4y(1);
    }

    public static byte[] f6rOkeW(InputStream inputStream) {
        inputStream.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int highestOneBit = Integer.highestOneBit(0);
        int min = Math.min(8192, Math.max(Token.CATCH, highestOneBit + highestOneBit));
        int i = 0;
        while (i < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i2 = 0;
            while (i2 < min2) {
                int read = inputStream.read(bArr, i2, min2 - i2);
                if (read == -1) {
                    return whjgU(arrayDeque, i);
                }
                i2 += read;
                i += read;
            }
            min = EffectDef_QiFiuoIc.yzolvGg(min * (min < 4096 ? 4 : 2));
        }
        if (inputStream.read() == -1) {
            return whjgU(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input Net_is too large to fit in a byte array");
    }

    public static byte[] whjgU(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        int length = bArr.length;
        if (length == i) {
            return bArr;
        }
        byte[] copyOf = Arrays.copyOf(bArr, i);
        int i2 = i - length;
        while (i2 > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(i2, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i - i2, min);
            i2 -= min;
        }
        return copyOf;
    }
}
