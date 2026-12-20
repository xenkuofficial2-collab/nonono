package defpackage;

import java.security.SecureRandom;

/* loaded from: classes2.dex */
public abstract class td1 {
    public static final fhuwURNv f6rOkeW = new fhuwURNv(7);

    public static byte[] f6rOkeW(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) f6rOkeW.get()).nextBytes(bArr);
        return bArr;
    }
}
