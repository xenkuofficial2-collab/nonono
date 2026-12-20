package defpackage;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class i7 extends s7 {
    public static volatile Long ADIKda;
    public static volatile String QVd7WzeM;
    public static volatile Long VqSO4Lt;
    public static volatile String wZgCypW;
    public static volatile Long yzolvGg;
    public final /* synthetic */ int pCMOplmOO;
    public static final Object AAWjF6fH = new Object();
    public static final Object ETXmI = new Object();
    public static final Object LyrUgTu = new Object();
    public static final Object K9OlLG = new Object();
    public static final Object qLct9R1Ik = new Object();

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public i7(v6 v6Var, p3 p3Var, int i, int i2) {
        super(v6Var, "eyBYeoGjEgfxCFt0zBq150mjeuYBZZfRFjwfGjyxK5zsnU3NgxYxzLWRWzJttpW0", "PgfPBTz/xAC8BcaE7LzXUISk9rXlu5fG+DY0yfrGG7A=", p3Var, i, 44);
        this.pCMOplmOO = i2;
        switch (i2) {
            case 2:
                super(v6Var, "/JTivgRoct9ikgssPIiQVzCI0kNPYiayO78jO5/dem1ZrF7Yt5UwETss7pIj1ois", "vigwgBhnlQhzvrsrA0nJteS1TlzLnPhKS3FDHvdvPUw=", p3Var, i, 22);
                break;
            case 3:
                super(v6Var, "2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", p3Var, i, 1);
                break;
            case 4:
                super(v6Var, "a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", p3Var, i, 33);
                break;
            case 5:
                super(v6Var, "3AhSPry/E1fYNbnF2O83WMVkZBW0B8/z3oPj99Oii/90cvunh/rZO+lax0shEYak", "OKFACVZrXxQ1sI0SAr7pfIH1wzltllJwYiKIbizZ+Ads_ng=", p3Var, i, 89);
                break;
            case 6:
                super(v6Var, "FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", p3Var, i, 49);
                break;
            case 7:
                super(v6Var, "fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", p3Var, i, 5);
                break;
            case 8:
            default:
                break;
            case 9:
                super(v6Var, "iRn9mXRBQFygYtwSEOdoYDhrSS0taZLlsRBLj4dS5mtUOXsnmQdi372xgnOVvbyG", "y6ljlrSa0fq6gt6x8YEbpSYBGVIsTMQBTIn4PX93OQU=", p3Var, i, 12);
                break;
            case 10:
                super(v6Var, "oV5C//Ksoskol477gFUb2RWueLgQXI+NjeJFuX7QNxfQYH3xMswhWcYG8FvnmINo", "Gm5Esq6QJvfaQzK+JcnYzv9G4I8+p+Ggtol6TUc2QQc=", p3Var, i, 3);
                break;
            case 11:
                super(v6Var, "jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", p3Var, i, 73);
                break;
            case 12:
                super(v6Var, "yqbsjshUWeXWCmXix2S4X8f061MbNeryT6W/PbupOEHLPKjx/EpzXhDLNyWloRp7", "cftsF+P0KaORnSr1rqTMLuenqLHeL16vZ1HXshLqxJc=", p3Var, i, 51);
                break;
            case 13:
                super(v6Var, "O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", p3Var, i, 48);
                break;
        }
    }

    private final void HFMOOd6dn() {
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            String str = (String) this.l844Z.invoke(null, null);
            s6 s6Var = new s6(11);
            HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
            if (v1apS != null) {
                s6Var.l844Z = (Long) v1apS.get(0);
                s6Var.UgSSdblux = (Long) v1apS.get(1);
            }
            long longValue = s6Var.l844Z.longValue();
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).UhKhm3qDn(longValue);
            long longValue2 = s6Var.UgSSdblux.longValue();
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).EdgpIq(longValue2);
        }
    }

    private final void UgSSdblux() {
        Boolean bool = (Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RWmEqU2p);
        bool.getClass();
        String str = (String) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW, bool);
        j6 j6Var = new j6(11);
        j6Var.l844Z = -1L;
        j6Var.UgSSdblux = -1L;
        HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
        if (v1apS != null) {
            j6Var.l844Z = ((Long) v1apS.get(0)).longValue();
            j6Var.UgSSdblux = ((Long) v1apS.get(1)).longValue();
        }
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            long j = j6Var.l844Z;
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).s58UT5AXy(j);
            long j2 = j6Var.UgSSdblux;
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).oi1me3gJ(j2);
        }
    }

    private final void ezDzCv6() {
        if (QVd7WzeM == null) {
            synchronized (ETXmI) {
                try {
                    if (QVd7WzeM == null) {
                        QVd7WzeM = (String) this.l844Z.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            String str = QVd7WzeM;
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).krCyMP(str);
        }
    }

    private final void l844Z() {
        p3 p3Var = this.ul9uLJUM;
        p3Var.whjgU();
        ((g4) p3Var.AAWjF6fH).Wfzx5PyIL("E");
        if (wZgCypW == null) {
            synchronized (K9OlLG) {
                try {
                    if (wZgCypW == null) {
                        wZgCypW = (String) this.l844Z.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        p3 p3Var2 = this.ul9uLJUM;
        synchronized (p3Var2) {
            String str = wZgCypW;
            p3Var2.whjgU();
            ((g4) p3Var2.AAWjF6fH).Wfzx5PyIL(str);
        }
    }

    private final void pCMOplmOO() {
        if (VqSO4Lt == null) {
            synchronized (qLct9R1Ik) {
                try {
                    if (VqSO4Lt == null) {
                        VqSO4Lt = (Long) this.l844Z.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            long longValue = VqSO4Lt.longValue();
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).JDp16(longValue);
        }
    }

    private final void ul9uLJUM() {
        if (yzolvGg == null) {
            synchronized (LyrUgTu) {
                try {
                    if (yzolvGg == null) {
                        yzolvGg = (Long) this.l844Z.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            long longValue = yzolvGg.longValue();
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).SVzd8(longValue);
        }
    }

    private final void whjgU() {
        p3 p3Var = this.ul9uLJUM;
        p3Var.whjgU();
        ((g4) p3Var.AAWjF6fH).f8UnRI8(-1L);
        p3Var.whjgU();
        ((g4) p3Var.AAWjF6fH).UwABhz(-1L);
        int[] iArr = (int[]) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW);
        synchronized (p3Var) {
            long j = iArr[0];
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).f8UnRI8(j);
            long j2 = iArr[1];
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).UwABhz(j2);
            int i = iArr[2];
            if (i != Integer.MIN_VALUE) {
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).rinpGNjq6(i);
            }
        }
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        int i;
        switch (this.pCMOplmOO) {
            case 0:
                if (ADIKda == null) {
                    synchronized (AAWjF6fH) {
                        try {
                            if (ADIKda == null) {
                                ADIKda = (Long) this.l844Z.invoke(null, null);
                            }
                        } finally {
                        }
                    }
                }
                p3 p3Var = this.ul9uLJUM;
                synchronized (p3Var) {
                    long longValue = ADIKda.longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).DeqBrqJkz(longValue);
                }
                return;
            case 1:
                ezDzCv6();
                return;
            case 2:
                ul9uLJUM();
                return;
            case 3:
                l844Z();
                return;
            case 4:
                pCMOplmOO();
                return;
            case 5:
                String str = (String) this.l844Z.invoke(null, null);
                p3 p3Var2 = this.ul9uLJUM;
                synchronized (p3Var2) {
                    p3Var2.whjgU();
                    ((g4) p3Var2.AAWjF6fH).y5Wb1RRUB(str);
                }
                return;
            case 6:
                p3 p3Var3 = this.ul9uLJUM;
                p3Var3.whjgU();
                ((g4) p3Var3.AAWjF6fH).w1oFEcp8(3);
                try {
                    i = ((Boolean) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW)).booleanValue() ? 2 : 1;
                    p3Var3.whjgU();
                    ((g4) p3Var3.AAWjF6fH).w1oFEcp8(i);
                    return;
                } catch (InvocationTargetException e) {
                    if (!(e.getTargetException() instanceof Settings.SettingNotFoundException)) {
                        throw e;
                    }
                    return;
                }
            case 7:
                whjgU();
                return;
            case 8:
                i = ((Boolean) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW)).booleanValue() ? 2 : 1;
                p3 p3Var4 = this.ul9uLJUM;
                p3Var4.whjgU();
                ((g4) p3Var4.AAWjF6fH).RJNeFuOXC(i);
                return;
            case 9:
                p3 p3Var5 = this.ul9uLJUM;
                p3Var5.whjgU();
                ((g4) p3Var5.AAWjF6fH).jdqpC(-1L);
                long longValue2 = ((Long) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW)).longValue();
                p3Var5.whjgU();
                ((g4) p3Var5.AAWjF6fH).jdqpC(longValue2);
                return;
            case 10:
                UgSSdblux();
                return;
            case 11:
                p3 p3Var6 = this.ul9uLJUM;
                try {
                    i = ((Boolean) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW)).booleanValue() ? 2 : 1;
                    p3Var6.whjgU();
                    ((g4) p3Var6.AAWjF6fH).JYycKj(i);
                    return;
                } catch (InvocationTargetException unused) {
                    p3Var6.whjgU();
                    ((g4) p3Var6.AAWjF6fH).JYycKj(3);
                    return;
                }
            case 12:
                HFMOOd6dn();
                return;
            default:
                p3 p3Var7 = this.ul9uLJUM;
                p3Var7.UgSSdblux(3);
                boolean booleanValue = ((Boolean) this.l844Z.invoke(null, this.f6rOkeW.f6rOkeW)).booleanValue();
                synchronized (p3Var7) {
                    try {
                        if (booleanValue) {
                            p3Var7.UgSSdblux(2);
                        } else {
                            p3Var7.UgSSdblux(1);
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ i7(v6 v6Var, String str, String str2, p3 p3Var, int i, int i2, int i3) {
        super(v6Var, str, str2, p3Var, i, i2);
        this.pCMOplmOO = i3;
    }
}
