package defpackage;

import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public final class oy0 extends sy0 {
    public static volatile Long HFMOOd6dn;
    public static final Object pCMOplmOO = new Object();
    public final /* synthetic */ int UgSSdblux;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ oy0(String str, String str2, p3 p3Var, dy0 dy0Var, pfhQSRUnJ pfhqsrunj, int i) {
        super(str, str2, p3Var, dy0Var, pfhqsrunj);
        this.UgSSdblux = i;
    }

    @Override // defpackage.sy0
    public final void f6rOkeW(Method method, p3 p3Var) {
        switch (this.UgSSdblux) {
            case 0:
                if (HFMOOd6dn == null) {
                    synchronized (pCMOplmOO) {
                        try {
                            if (HFMOOd6dn == null) {
                                Long l = (Long) method.invoke("", null);
                                if (l == null) {
                                    throw null;
                                }
                                HFMOOd6dn = l;
                            }
                        } finally {
                        }
                    }
                }
                synchronized (p3Var) {
                    try {
                        if (HFMOOd6dn != null) {
                            long longValue = HFMOOd6dn.longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).SVzd8(longValue);
                        }
                    } finally {
                    }
                }
                return;
            default:
                synchronized (p3Var) {
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).Wfzx5PyIL("E");
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).DeqBrqJkz(0L);
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).krCyMP("D");
                }
                Object[] objArr = (Object[]) method.invoke("", null);
                objArr.getClass();
                synchronized (p3Var) {
                    String str = (String) objArr[0];
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).Wfzx5PyIL(str);
                    long longValue2 = ((Long) objArr[1]).longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).DeqBrqJkz(longValue2);
                    String str2 = (String) objArr[2];
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).krCyMP(str2);
                }
                return;
        }
    }
}
