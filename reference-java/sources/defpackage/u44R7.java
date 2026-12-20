package defpackage;

import java.Ads_io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class u44R7 implements VNma8S, qrBxFI {
    public static final String K9OlLG = new String();
    public final long AAWjF6fH;
    public final Level ADIKda;
    public iXm0KhPt ETXmI;
    public Object[] LyrUgTu;
    public tOQ1FY8 QVd7WzeM;
    public final /* synthetic */ jEN8HHPr9 wZgCypW;
    public u54skNWn yzolvGg;

    public u44R7(jEN8HHPr9 jen8hhpr9, Level level) {
        this.wZgCypW = jen8hhpr9;
        mmfWpf.f6rOkeW.ezDzCv6.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.QVd7WzeM = null;
        this.ETXmI = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        EffectDef_merbN6e.O6GpiiET(level, "level");
        this.ADIKda = level;
        this.AAWjF6fH = nanos;
    }

    @Override // defpackage.qrBxFI
    public final void AAWjF6fH(Object obj, String str) {
        if (UgSSdblux()) {
            l844Z("AddPacket for stream: %s failed: %s.", obj, str);
        }
    }

    @Override // defpackage.qrBxFI
    public final void HFMOOd6dn(int i) {
        if (UgSSdblux()) {
            l844Z("Current app version code: %d", Integer.valueOf(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean UgSSdblux() {
        boolean Ads_z;
        iwwRHjW iwwrhjw;
        int intValue;
        StackTraceElement[] stackTraceElementArr;
        int QsFrG;
        int i;
        iXm0KhPt ixm0khpt = this.ETXmI;
        lFn7h lfn7h = iXm0KhPt.f6rOkeW;
        if (ixm0khpt == null) {
            mmfWpf.f6rOkeW.ul9uLJUM.getClass();
            StackTraceElement f6rOkeW = I9BRxdFp.f6rOkeW(u44R7.class, new Throwable(), 2);
            this.ETXmI = f6rOkeW != null ? new irVruYb(f6rOkeW) : lfn7h;
        }
        iXm0KhPt ixm0khpt2 = this.ETXmI;
        StackTraceElement[] stackTraceElementArr2 = null;
        if (ixm0khpt2 == lfn7h) {
            ixm0khpt2 = null;
        }
        tOQ1FY8 toq1fy8 = this.QVd7WzeM;
        boolean z2 = true;
        if (toq1fy8 != null) {
            if (ixm0khpt2 != null) {
                Integer num = (Integer) toq1fy8.efpUr(lRAn8.whjgU);
                if (this.QVd7WzeM.efpUr(lRAn8.ezDzCv6) != null) {
                    Analytics_hLre3N.K9OlLG();
                    return false;
                }
                tOQ1FY8 toq1fy82 = this.QVd7WzeM;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) iHJ78TCa.whjgU.AAWjF6fH;
                Object obj = concurrentHashMap.get(ixm0khpt2);
                if (obj == null) {
                    obj = new iHJ78TCa();
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(ixm0khpt2, obj);
                    if (putIfAbsent != null) {
                        obj = putIfAbsent;
                    } else {
                        int i2 = toq1fy82.udFZ2CUi;
                        for (int i3 = 0; i3 < i2; i3++) {
                            DDnoX dDnoX = lRAn8.ul9uLJUM;
                            N1Z5V JDp16 = toq1fy82.JDp16(i3);
                            dDnoX.getClass();
                            if (dDnoX == JDp16) {
                                toq1fy82.j8bBm6Bc(i3);
                            }
                        }
                    }
                }
                iHJ78TCa ihj78tca = (iHJ78TCa) obj;
                if (num != null) {
                    if (ihj78tca.f6rOkeW.getAndIncrement() % num.intValue() != 0) {
                        return false;
                    }
                }
            }
            tOQ1FY8 toq1fy83 = this.QVd7WzeM;
            N1Z5V n1z5v = lRAn8.HFMOOd6dn;
            tU7Xl tu7xl = (tU7Xl) toq1fy83.efpUr(n1z5v);
            if (tu7xl != null) {
                tOQ1FY8 toq1fy84 = this.QVd7WzeM;
                if (toq1fy84 != null && (QsFrG = toq1fy84.QsFrG(n1z5v)) >= 0) {
                    int i4 = QsFrG * 2;
                    int i5 = i4 + 2;
                    while (true) {
                        i = toq1fy84.udFZ2CUi;
                        if (i5 >= i * 2) {
                            break;
                        }
                        Object obj2 = toq1fy84.vnhhF08tq[i5];
                        if (!obj2.equals(n1z5v)) {
                            Object[] objArr = toq1fy84.vnhhF08tq;
                            objArr[i4] = obj2;
                            objArr[i4 + 1] = objArr[i5 + 1];
                            i4 += 2;
                        }
                        i5 += 2;
                    }
                    toq1fy84.udFZ2CUi = i - ((i5 - i4) >> 1);
                    while (i4 < i5) {
                        toq1fy84.vnhhF08tq[i4] = null;
                        i4++;
                    }
                }
                EffectDef_merbN6e merbn6e = this.QVd7WzeM;
                if (merbn6e == null) {
                    merbn6e = nWkrPF.vnhhF08tq;
                }
                Throwable th = (Throwable) merbn6e.efpUr(lRAn8.f6rOkeW);
                Throwable th2 = new Throwable();
                int i6 = tu7xl.ADIKda;
                GLRender_lv1 lv1Var = I9BRxdFp.f6rOkeW;
                if (i6 <= 0 && i6 != -1) {
                    Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i6, "invalid maximum depth: "));
                    return false;
                }
                if (lv1Var != null) {
                    try {
                        intValue = ((Integer) ((Method) lv1Var.ETXmI).invoke(lv1Var.AAWjF6fH, th2)).intValue();
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InvocationTargetException e2) {
                        if (e2.getCause() instanceof RuntimeException) {
                            throw ((RuntimeException) e2.getCause());
                        }
                        if (e2.getCause() instanceof Error) {
                            throw ((Error) e2.getCause());
                        }
                        MLInfer_w0AmcI.wZgCypW(e2.getCause());
                        return false;
                    }
                } else {
                    stackTraceElementArr2 = th2.getStackTrace();
                    intValue = stackTraceElementArr2.length;
                }
                int i7 = 1;
                boolean z3 = false;
                while (true) {
                    if (i7 >= intValue) {
                        Ads_z = z2;
                        stackTraceElementArr = new StackTraceElement[0];
                        break;
                    }
                    StackTraceElement O6GpiiET = lv1Var != null ? lv1Var.O6GpiiET(i7, th2) : stackTraceElementArr2[i7];
                    Ads_z = z2;
                    if (u44R7.class.getName().equals(O6GpiiET.getClassName())) {
                        z3 = Ads_z ? 1 : 0;
                    } else if (z3) {
                        int Ads_i8 = intValue - i7;
                        if (i6 <= 0 || i6 >= Ads_i8) {
                            i6 = Ads_i8;
                        }
                        stackTraceElementArr = new StackTraceElement[i6];
                        stackTraceElementArr[0] = O6GpiiET;
                        for (int UI_i9 = Ads_z ? 1 : 0; UI_i9 < i6; UI_i9++) {
                            stackTraceElementArr[UI_i9] = lv1Var != null ? lv1Var.O6GpiiET(i7 + UI_i9, th2) : stackTraceElementArr2[i7 + UI_i9];
                        }
                    }
                    i7++;
                    z2 = Ads_z ? 1 : 0;
                    z3 = z3;
                }
                GWv0u gWv0u = new GWv0u(tu7xl.toString(), th);
                gWv0u.setStackTrace(stackTraceElementArr);
                f6rOkeW(lRAn8.f6rOkeW, gWv0u);
                mmfWpf.f6rOkeW.whjgU.getClass();
                iwwrhjw = iwwRHjW.ezDzCv6;
                if (!iwwrhjw.f6rOkeW.isEmpty()) {
                    f6rOkeW(lRAn8.UgSSdblux, iwwrhjw);
                }
                return Ads_z;
            }
        }
        Ads_z = true;
        mmfWpf.f6rOkeW.whjgU.getClass();
        iwwrhjw = iwwRHjW.ezDzCv6;
        if (!iwwrhjw.f6rOkeW.isEmpty()) {
        }
        return Ads_z;
    }

    @Override // defpackage.qrBxFI
    public final void ezDzCv6(String str, Object obj) {
        if (UgSSdblux()) {
            l844Z(str, obj);
        }
    }

    public final void f6rOkeW(N1Z5V n1z5v, Object obj) {
        int QsFrG;
        if (this.QVd7WzeM == null) {
            tOQ1FY8 toq1fy8 = new tOQ1FY8();
            toq1fy8.vnhhF08tq = new Object[8];
            toq1fy8.udFZ2CUi = 0;
            this.QVd7WzeM = toq1fy8;
        }
        tOQ1FY8 toq1fy82 = this.QVd7WzeM;
        toq1fy82.getClass();
        if (!n1z5v.ezDzCv6 && (QsFrG = toq1fy82.QsFrG(n1z5v)) != -1) {
            EffectDef_merbN6e.O6GpiiET(obj, "metadata value");
            toq1fy82.vnhhF08tq[(QsFrG * 2) + 1] = obj;
            return;
        }
        int i = (toq1fy82.udFZ2CUi + 1) * 2;
        Object[] objArr = toq1fy82.vnhhF08tq;
        if (i > objArr.length) {
            toq1fy82.vnhhF08tq = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = toq1fy82.vnhhF08tq;
        int i2 = toq1fy82.udFZ2CUi * 2;
        objArr2[i2] = n1z5v;
        EffectDef_merbN6e.O6GpiiET(obj, "metadata value");
        objArr2[i2 + 1] = obj;
        toq1fy82.udFZ2CUi++;
    }

    public final void l844Z(String str, Object... objArr) {
        this.LyrUgTu = objArr;
        boolean Ads_z = false;
        for (Object obj : objArr) {
        }
        if (str != K9OlLG) {
            IzuQ5 izuQ5 = IzuQ5.whjgU;
            this.yzolvGg = new u54skNWn(str);
        }
        Ads_rg0 rg0Var = this.wZgCypW.f6rOkeW;
        try {
            rg0Var.getClass();
            mmfWpf.f6rOkeW.whjgU.getClass();
            H5TLQQfrr h5TLQQfrr = new H5TLQQfrr(this);
            h5TLQQfrr.setThrown((Throwable) h5TLQQfrr.AAWjF6fH.f6rOkeW(lRAn8.f6rOkeW));
            h5TLQQfrr.getMessage();
            tOQ1FY8 toq1fy8 = this.QVd7WzeM;
            rg0Var.VqSO4Lt(h5TLQQfrr, toq1fy8 != null && Boolean.TRUE.equals(toq1fy8.efpUr(lRAn8.l844Z)));
        } catch (RuntimeException e) {
            try {
                rg0Var.getClass();
                mmfWpf.f6rOkeW.whjgU.getClass();
                H5TLQQfrr f6rOkeW = H5TLQQfrr.f6rOkeW(e, this);
                tOQ1FY8 toq1fy82 = this.QVd7WzeM;
                if (toq1fy82 != null && Boolean.TRUE.equals(toq1fy82.efpUr(lRAn8.l844Z))) {
                    Ads_z = true;
                }
                rg0Var.VqSO4Lt(f6rOkeW, Ads_z);
            } catch (RuntimeException e2) {
                System.err.println("logging error: " + e2.getMessage());
                e2.printStackTrace(System.err);
            }
        }
    }

    @Override // defpackage.qrBxFI
    public final void pCMOplmOO(String str) {
        if (UgSSdblux()) {
            l844Z(K9OlLG, str);
        }
    }

    public final Object ul9uLJUM() {
        if (this.yzolvGg == null) {
            return this.LyrUgTu[0];
        }
        Analytics_xd5R7wH.UgSSdblux("cannot get literal argument if a template context exists");
        return null;
    }

    @Override // defpackage.qrBxFI
    public final qrBxFI whjgU(IOException iOException) {
        f6rOkeW(lRAn8.f6rOkeW, iOException);
        return this;
    }
}
