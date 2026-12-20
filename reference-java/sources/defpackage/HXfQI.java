package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class HXfQI {
    public static final boolean HFMOOd6dn;
    public static final long UgSSdblux;
    public static final hO6b4 ezDzCv6;
    public static final Unsafe f6rOkeW;
    public static final boolean l844Z;
    public static final boolean ul9uLJUM;
    public static final Class whjgU;

    static {
        Unsafe ADIKda = ADIKda();
        f6rOkeW = ADIKda;
        whjgU = A3ZunM1Ae.f6rOkeW;
        boolean pCMOplmOO = pCMOplmOO(Long.TYPE);
        boolean pCMOplmOO2 = pCMOplmOO(Integer.TYPE);
        char c = 1;
        int i = 0;
        hO6b4 ho6b4 = null;
        if (ADIKda != null) {
            if (!A3ZunM1Ae.f6rOkeW()) {
                ho6b4 = new gPIm3Q(ADIKda);
            } else if (pCMOplmOO) {
                ho6b4 = new wfmBB(ADIKda, c == true ? 1 : 0);
            } else if (pCMOplmOO2) {
                ho6b4 = new wfmBB(ADIKda, i);
            }
        }
        ezDzCv6 = ho6b4;
        ul9uLJUM = ho6b4 == null ? false : ho6b4.qLct9R1Ik();
        l844Z = ho6b4 == null ? false : ho6b4.VqSO4Lt();
        UgSSdblux = l844Z(byte[].class);
        l844Z(boolean[].class);
        UgSSdblux(boolean[].class);
        l844Z(int[].class);
        UgSSdblux(int[].class);
        l844Z(long[].class);
        UgSSdblux(long[].class);
        l844Z(float[].class);
        UgSSdblux(float[].class);
        l844Z(double[].class);
        UgSSdblux(double[].class);
        l844Z(Object[].class);
        UgSSdblux(Object[].class);
        Field HFMOOd6dn2 = HFMOOd6dn();
        if (HFMOOd6dn2 != null && ho6b4 != null) {
            ho6b4.ADIKda(HFMOOd6dn2);
        }
        HFMOOd6dn = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void AAWjF6fH(byte[] bArr, long j, byte Ads_b) {
        ezDzCv6.QVd7WzeM(bArr, UgSSdblux + j, Ads_b);
    }

    public static Unsafe ADIKda() {
        try {
            return (Unsafe) AccessController.doPrivileged(new upuZeBcS());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ETXmI(Object obj, long j, byte Ads_b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        yzolvGg(j2, obj, ((255 & Ads_b) << i) | (ezDzCv6.UgSSdblux(j2, obj) & (~(255 << i))));
    }

    public static Field HFMOOd6dn() {
        Field field;
        Field field2;
        if (A3ZunM1Ae.f6rOkeW()) {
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

    public static void LyrUgTu(long j, long j2, Object obj) {
        ezDzCv6.wZgCypW(j, j2, obj);
    }

    public static void QVd7WzeM(Object obj, long j, byte Ads_b) {
        long j2 = (-4) & j;
        int UgSSdblux2 = ezDzCv6.UgSSdblux(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        yzolvGg(j2, obj, ((255 & Ads_b) << i) | (UgSSdblux2 & (~(255 << i))));
    }

    public static void UgSSdblux(Class cls) {
        if (l844Z) {
            ezDzCv6.whjgU(cls);
        }
    }

    public static boolean ezDzCv6(long j, Object obj) {
        return ((byte) ((ezDzCv6.UgSSdblux((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static void f6rOkeW(Throwable th) {
        Logger.getLogger(HXfQI.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static int l844Z(Class cls) {
        if (l844Z) {
            return ezDzCv6.f6rOkeW(cls);
        }
        return -1;
    }

    public static boolean pCMOplmOO(Class cls) {
        if (!A3ZunM1Ae.f6rOkeW()) {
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

    public static Object ul9uLJUM(Class cls) {
        try {
            return f6rOkeW.allocateInstance(cls);
        } catch (InstantiationException e) {
            Analytics_BvM6dqV.ADIKda(e);
            return null;
        }
    }

    public static void wZgCypW(Object obj, long j, Object obj2) {
        ezDzCv6.K9OlLG(obj, j, obj2);
    }

    public static boolean whjgU(long j, Object obj) {
        return ((byte) ((ezDzCv6.UgSSdblux((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static void yzolvGg(long j, Object obj, int i) {
        ezDzCv6.LyrUgTu(j, obj, i);
    }
}
