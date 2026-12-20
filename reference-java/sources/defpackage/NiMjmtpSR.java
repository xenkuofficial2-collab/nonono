package defpackage;

import java.Ads_io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public abstract class NiMjmtpSR implements Skjdi, zTKH9M, Serializable {
    private final Skjdi completion;

    public NiMjmtpSR(Skjdi skjdi) {
        this.completion = skjdi;
    }

    public Skjdi create(Skjdi skjdi) {
        skjdi.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.zTKH9M
    public zTKH9M getCallerFrame() {
        Skjdi skjdi = this.completion;
        if (skjdi instanceof zTKH9M) {
            return (zTKH9M) skjdi;
        }
        return null;
    }

    public final Skjdi getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        A8MsDJ a8MsDJ = (A8MsDJ) getClass().getAnnotation(A8MsDJ.class);
        String str2 = null;
        if (a8MsDJ == null) {
            return null;
        }
        int v = a8MsDJ.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? a8MsDJ.l()[i] : -1;
        GLRender_lv1 lv1Var = EffectDef_AzTh91e.AAWjF6fH;
        GLRender_lv1 lv1Var2 = EffectDef_AzTh91e.QVd7WzeM;
        if (lv1Var2 == null) {
            try {
                GLRender_lv1 lv1Var3 = new GLRender_lv1(16, Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                EffectDef_AzTh91e.QVd7WzeM = lv1Var3;
                lv1Var2 = lv1Var3;
            } catch (Exception unused2) {
                EffectDef_AzTh91e.QVd7WzeM = lv1Var;
                lv1Var2 = lv1Var;
            }
        }
        if (lv1Var2 != lv1Var && (method = (Method) lv1Var2.AAWjF6fH) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = (Method) lv1Var2.QVd7WzeM) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = (Method) lv1Var2.ETXmI;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = a8MsDJ.c();
        } else {
            str = str2 + '/' + a8MsDJ.c();
        }
        return new StackTraceElement(str, a8MsDJ.m(), a8MsDJ.f(), i2);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        while (true) {
            NiMjmtpSR niMjmtpSR = this;
            Skjdi skjdi = niMjmtpSR.completion;
            skjdi.getClass();
            try {
                obj = niMjmtpSR.invokeSuspend(obj);
                if (obj == cHVQD.ADIKda) {
                    return;
                }
            } catch (Throwable th) {
                obj = new DataModel_QTFpCLH(th);
            }
            niMjmtpSR.releaseIntercepted();
            if (!(skjdi instanceof NiMjmtpSR)) {
                skjdi.resumeWith(obj);
                return;
            }
            this = skjdi;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public Skjdi create(Object obj, Skjdi skjdi) {
        skjdi.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
