package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract class tZL2OfSd {
    public static final long HFMOOd6dn;
    public static final long UgSSdblux;
    public static final kafUJK ezDzCv6;
    public static final Unsafe f6rOkeW;
    public static final boolean l844Z;
    public static final boolean pCMOplmOO;
    public static final boolean ul9uLJUM;
    public static final Class whjgU;

    static {
        Unsafe AAWjF6fH = AAWjF6fH();
        f6rOkeW = AAWjF6fH;
        whjgU = Y4MgIugk.f6rOkeW;
        boolean UgSSdblux2 = UgSSdblux(Long.TYPE);
        boolean UgSSdblux3 = UgSSdblux(Integer.TYPE);
        char c = 1;
        int i = 0;
        kafUJK kafujk = null;
        if (AAWjF6fH != null) {
            if (!Y4MgIugk.f6rOkeW()) {
                kafujk = new Aw5MDZQE(AAWjF6fH);
            } else if (UgSSdblux2) {
                kafujk = new IF32kb(AAWjF6fH, c == true ? 1 : 0);
            } else if (UgSSdblux3) {
                kafujk = new IF32kb(AAWjF6fH, i);
            }
        }
        ezDzCv6 = kafujk;
        ul9uLJUM = kafujk == null ? false : kafujk.O6GpiiET();
        l844Z = kafujk == null ? false : kafujk.rGxYDgGQl();
        UgSSdblux = ezDzCv6(byte[].class);
        ezDzCv6(boolean[].class);
        ul9uLJUM(boolean[].class);
        ezDzCv6(int[].class);
        ul9uLJUM(int[].class);
        ezDzCv6(long[].class);
        ul9uLJUM(long[].class);
        ezDzCv6(float[].class);
        ul9uLJUM(float[].class);
        ezDzCv6(double[].class);
        ul9uLJUM(double[].class);
        ezDzCv6(Object[].class);
        ul9uLJUM(Object[].class);
        Field l844Z2 = l844Z();
        HFMOOd6dn = (l844Z2 == null || kafujk == null) ? -1L : kafujk.ETXmI(l844Z2);
        pCMOplmOO = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Unsafe AAWjF6fH() {
        try {
            return (Unsafe) AccessController.doPrivileged(new yBDx3K());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte ADIKda(long j, Object obj) {
        return (byte) ((ezDzCv6.ADIKda((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static void ETXmI(Object obj, long j, byte Ads_b) {
        long j2 = (-4) & j;
        int ADIKda = ezDzCv6.ADIKda(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        LyrUgTu(j2, obj, ((255 & Ads_b) << i) | (ADIKda & (~(255 << i))));
    }

    public static byte HFMOOd6dn(long j, byte[] bArr) {
        return ezDzCv6.UgSSdblux(UgSSdblux + j, bArr);
    }

    public static void K9OlLG(Object obj, long j, Object obj2) {
        ezDzCv6.rj2oTU(obj, j, obj2);
    }

    public static void LyrUgTu(long j, Object obj, int i) {
        ezDzCv6.VqSO4Lt(j, obj, i);
    }

    public static void QVd7WzeM(byte[] bArr, long j, byte Ads_b) {
        ezDzCv6.LyrUgTu(bArr, UgSSdblux + j, Ads_b);
    }

    public static boolean UgSSdblux(Class cls) {
        if (!Y4MgIugk.f6rOkeW()) {
            return false;
        }
        try {
            Class cls2 = whjgU;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int ezDzCv6(Class cls) {
        if (l844Z) {
            return ezDzCv6.f6rOkeW(cls);
        }
        return -1;
    }

    public static void f6rOkeW(Throwable th) {
        Logger.getLogger(tZL2OfSd.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Field l844Z() {
        Field field;
        Field field2;
        if (Y4MgIugk.f6rOkeW()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static byte pCMOplmOO(long j, Object obj) {
        return (byte) ((ezDzCv6.ADIKda((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static void ul9uLJUM(Class cls) {
        if (l844Z) {
            ezDzCv6.whjgU(cls);
        }
    }

    public static void wZgCypW(long j, long j2, Object obj) {
        ezDzCv6.qLct9R1Ik(j, j2, obj);
    }

    public static Object whjgU(Class cls) {
        try {
            return f6rOkeW.allocateInstance(cls);
        } catch (InstantiationException e) {
            Analytics_BvM6dqV.ADIKda(e);
            return null;
        }
    }

    public static void yzolvGg(Object obj, long j, byte Ads_b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        LyrUgTu(j2, obj, ((255 & Ads_b) << i) | (ezDzCv6.ADIKda(j2, obj) & (~(255 << i))));
    }
}
