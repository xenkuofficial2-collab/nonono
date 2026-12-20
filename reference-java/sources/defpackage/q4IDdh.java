package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes2.dex */
public final class q4IDdh extends RqOq5ph {
    @Override // defpackage.JBbjfPGY0
    public final int ezDzCv6(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // defpackage.RqOq5ph
    public final Random ul9uLJUM() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        current.getClass();
        return current;
    }
}
