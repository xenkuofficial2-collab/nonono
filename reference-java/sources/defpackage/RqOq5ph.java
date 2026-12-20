package defpackage;

import java.util.Random;

/* loaded from: classes2.dex */
public abstract class RqOq5ph extends JBbjfPGY0 {
    @Override // defpackage.JBbjfPGY0
    public final int f6rOkeW(int i) {
        return (ul9uLJUM().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    public final int l844Z(int i) {
        return ul9uLJUM().nextInt(i);
    }

    public abstract Random ul9uLJUM();

    @Override // defpackage.JBbjfPGY0
    public final int whjgU() {
        return ul9uLJUM().nextInt();
    }
}
