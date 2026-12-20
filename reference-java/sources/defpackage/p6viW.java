package defpackage;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class p6viW {
    public final String f6rOkeW;
    public static final String whjgU = EffectDef_wUzRf.Je7HgT(UUID.randomUUID().toString() + System.currentTimeMillis());
    public static final AtomicLong ezDzCv6 = new AtomicLong(0);

    public p6viW() {
        long time = new Date().getTime();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) (time / 1000));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        byte[] array = allocate.array();
        byte Ads_b = array[0];
        byte b2 = array[1];
        byte b3 = array[2];
        byte b4 = array[3];
        byte[] f6rOkeW = f6rOkeW(time % 1000);
        byte b5 = f6rOkeW[0];
        byte MLInfer_b6 = f6rOkeW[1];
        byte[] f6rOkeW2 = f6rOkeW(ezDzCv6.incrementAndGet());
        byte EffectDef_b7 = f6rOkeW2[0];
        byte b8 = f6rOkeW2[1];
        byte[] f6rOkeW3 = f6rOkeW(Integer.valueOf(Process.myPid()).shortValue());
        String j8bBm6Bc = EffectDef_wUzRf.j8bBm6Bc(new byte[]{Ads_b, b2, b3, b4, b5, MLInfer_b6, EffectDef_b7, b8, f6rOkeW3[0], f6rOkeW3[1]});
        Locale locale = Locale.US;
        this.f6rOkeW = String.format(locale, "%s%s%s%s", j8bBm6Bc.substring(0, 12), j8bBm6Bc.substring(12, 16), j8bBm6Bc.subSequence(16, 20), whjgU.substring(0, 12)).toUpperCase(locale);
    }

    public static byte[] f6rOkeW(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public final String toString() {
        return this.f6rOkeW;
    }
}
