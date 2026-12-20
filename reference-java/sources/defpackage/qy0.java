package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.lang.reflect.Method;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class qy0 extends sy0 {
    public final Object ADIKda;
    public final Map HFMOOd6dn;
    public final /* synthetic */ int UgSSdblux = 0;
    public final Object pCMOplmOO;

    public qy0(p3 p3Var, dy0 dy0Var, Map map, DisplayMetrics displayMetrics, f11 f11Var) {
        super("c0TU4lHC6C/bYaxtEE8QAGFBQIOX7tyE0z3SjGdPT1bW1Qfj9M5EcfzuP8CVO/cl", "GjUHf8W4qgMpLi/PmWNPmz4KkSyD9W0awPw3Lg5XxT0=", p3Var, dy0Var, f11Var.f6rOkeW(Token.FOR));
        this.pCMOplmOO = dy0Var;
        this.HFMOOd6dn = map;
        this.ADIKda = displayMetrics;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x02ed  */
    @Override // defpackage.sy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(Method method, p3 p3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        qx0[] qx0VarArr;
        switch (this.UgSSdblux) {
            case 0:
                iw0 iw0Var = (iw0) this.pCMOplmOO;
                Integer valueOf = Integer.valueOf(iw0Var.ordinal());
                Context context = (Context) this.ADIKda;
                Object obj = this.HFMOOd6dn.get("Ads_up");
                Boolean bool = Boolean.TRUE;
                if (obj == null) {
                    obj = bool;
                }
                Object[] objArr = (Object[]) method.invoke("", valueOf, context, obj);
                objArr.getClass();
                synchronized (p3Var) {
                    try {
                        if (iw0Var == iw0.ADIKda) {
                            Object obj2 = objArr[0];
                            if (obj2 == null) {
                                obj2 = r3;
                            }
                            long longValue = ((Long) obj2).longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).YjE2wtb2(longValue);
                            Object obj3 = objArr[1];
                            long longValue2 = ((Long) (obj3 != null ? obj3 : -1L)).longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).wDcZsq(longValue2);
                        }
                        long longValue3 = ((Long) objArr[2]).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).jdqpC(longValue3);
                        long longValue4 = ((Long) objArr[3]).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).tGbU5au(longValue4);
                    } finally {
                    }
                }
                return;
            default:
                Map map = this.HFMOOd6dn;
                MotionEvent motionEvent = (MotionEvent) map.get("Ads_nv");
                try {
                    DisplayMetrics displayMetrics = (DisplayMetrics) this.ADIKda;
                    Object[] objArr2 = (Object[]) method.invoke("", motionEvent, displayMetrics);
                    if (objArr2 == null) {
                        throw null;
                    }
                    c4 nccOKIk2y = d4.nccOKIk2y();
                    Object obj4 = objArr2[0];
                    if (obj4 != null && objArr2[1] != null) {
                        long longValue5 = ((Long) obj4).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).efpUr(longValue5);
                        long longValue6 = ((Long) objArr2[1]).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).wG8XtF(longValue6);
                    }
                    Object obj5 = objArr2[2];
                    if (obj5 != null) {
                        long longValue7 = ((Long) obj5).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).Nz1TwXGk(longValue7);
                    }
                    Object obj6 = objArr2[3];
                    if (obj6 != null) {
                        long longValue8 = ((Long) obj6).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).rDKpR1(longValue8);
                    }
                    Object obj7 = objArr2[4];
                    if (obj7 != null) {
                        long longValue9 = ((Long) obj7).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).YjE2wtb2(longValue9);
                    }
                    Object obj8 = objArr2[5];
                    if (obj8 != null) {
                        int i5 = ((Long) obj8).longValue() != 0 ? 2 : 1;
                        nccOKIk2y.whjgU();
                        i = 1;
                        ((d4) nccOKIk2y.AAWjF6fH).j8bBm6Bc(i5);
                    } else {
                        i = 1;
                    }
                    Object obj9 = objArr2[6];
                    if (obj9 != null) {
                        i2 = 0;
                        i3 = 2;
                        long longValue10 = ((Long) obj9).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).BeCsUfuE(longValue10);
                    } else {
                        i2 = 0;
                        i3 = 2;
                    }
                    Object obj10 = objArr2[7];
                    if (obj10 != null) {
                        long longValue11 = ((Long) obj10).longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).IexGxNR(longValue11);
                    }
                    Object obj11 = objArr2[8];
                    if (obj11 != null) {
                        int i6 = ((Long) obj11).longValue() != 0 ? i3 : i;
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).jFnKp(i6);
                    }
                    synchronized (p3Var) {
                        try {
                            Method whjgU = ((dy0) this.pCMOplmOO).whjgU("pDhnvyaBDukinBXEI62QosMjGrhZA5oC5BLbshq7BPBaZdUQ+Zk6vmntKPHVJRvU", "qKXwzXGF9Ij9Y7Vc/UEAIoTV3WJcIgBae3Cihs9xPIc=");
                            if (whjgU == null) {
                                throw null;
                            }
                            Object[] objArr3 = (Object[]) whjgU.invoke("", (MotionEvent) map.get("Ads_nv"), displayMetrics);
                            if (objArr3 == null) {
                                throw null;
                            }
                            Object obj12 = objArr3[i2];
                            if (obj12 != null) {
                                long longValue12 = ((Long) obj12).longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).xBmcM(longValue12);
                            }
                            Object obj13 = objArr3[i];
                            if (obj13 != null) {
                                long longValue13 = ((Long) obj13).longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).WAs82OgJ(longValue13);
                            }
                            Object obj14 = objArr3[i3];
                            if (obj14 != null) {
                                long longValue14 = ((Long) obj14).longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).mGCpGuKJ(longValue14);
                            }
                            Object obj15 = objArr3[3];
                            if (obj15 != null) {
                                long longValue15 = ((Long) obj15).longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).j8bBm6Bc(longValue15);
                            }
                            Object obj16 = objArr3[4];
                            if (obj16 != null) {
                                long longValue16 = ((Long) obj16).longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).Nz1TwXGk(longValue16);
                            }
                            px0 px0Var = (px0) map.get("oe");
                            if (px0Var != null) {
                                long j = px0Var.f6rOkeW;
                                if (j > 0) {
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).jFnKp(j);
                                }
                                long j2 = px0Var.whjgU;
                                if (j2 > 0) {
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).BeCsUfuE(j2);
                                }
                                long j3 = px0Var.ezDzCv6;
                                if (j3 > 0) {
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).IexGxNR(j3);
                                }
                                long j4 = px0Var.ul9uLJUM;
                                if (j4 > 0) {
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).HyZdy(j4);
                                }
                            }
                            px0 px0Var2 = (px0) map.get("oe");
                            if (px0Var2 != null && px0Var2.f6rOkeW != 0) {
                                if (((displayMetrics == null || displayMetrics.density == TimelineKeyframeEngine.ezDzCv6) ? i2 : i) != 0) {
                                    double d = px0Var2.HFMOOd6dn;
                                    if (displayMetrics == null) {
                                        throw null;
                                    }
                                    long round = Math.round(d / displayMetrics.density);
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).DeqBrqJkz(round);
                                    long round2 = Math.round((px0Var2.AAWjF6fH - px0Var2.pCMOplmOO) / displayMetrics.density);
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).nxY6Wnl(round2);
                                    long round3 = Math.round((px0Var2.QVd7WzeM - px0Var2.ADIKda) / displayMetrics.density);
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).vnhhF08tq(round3);
                                    long round4 = Math.round(px0Var2.pCMOplmOO / displayMetrics.density);
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).w1oFEcp8(round4);
                                    long round5 = Math.round(px0Var2.ADIKda / displayMetrics.density);
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).UhKhm3qDn(round5);
                                    if (((MotionEvent) map.get("Ads_nv")) != null) {
                                        i4 = i2;
                                        long round6 = Math.round((((px0Var2.pCMOplmOO - px0Var2.AAWjF6fH) + r4.getRawX()) - r4.getX()) / displayMetrics.density);
                                        if (round6 != 0) {
                                            nccOKIk2y.whjgU();
                                            ((d4) nccOKIk2y.AAWjF6fH).udFZ2CUi(round6);
                                        }
                                        long round7 = Math.round((((px0Var2.ADIKda - px0Var2.QVd7WzeM) + r4.getRawY()) - r4.getY()) / displayMetrics.density);
                                        if (round7 != 0) {
                                            nccOKIk2y.whjgU();
                                            ((d4) nccOKIk2y.AAWjF6fH).NypfFTf(round7);
                                        }
                                        p3Var.whjgU();
                                        ((g4) p3Var.AAWjF6fH).VIhQS3((d4) nccOKIk2y.ezDzCv6());
                                        qx0VarArr = (qx0[]) map.get("ro");
                                        if (qx0VarArr != null) {
                                            if (((displayMetrics == null || displayMetrics.density == TimelineKeyframeEngine.ezDzCv6) ? i4 : i) != 0) {
                                                for (int i7 = i4; i7 <= qx0VarArr.length - 2; i7++) {
                                                    qx0 qx0Var = qx0VarArr[i7];
                                                    c4 nccOKIk2y2 = d4.nccOKIk2y();
                                                    double d2 = qx0Var.f6rOkeW;
                                                    if (displayMetrics == null) {
                                                        throw null;
                                                    }
                                                    long round8 = Math.round(d2 / displayMetrics.density);
                                                    nccOKIk2y2.whjgU();
                                                    ((d4) nccOKIk2y2.AAWjF6fH).efpUr(round8);
                                                    long round9 = Math.round(qx0Var.whjgU / displayMetrics.density);
                                                    nccOKIk2y2.whjgU();
                                                    ((d4) nccOKIk2y2.AAWjF6fH).wG8XtF(round9);
                                                    d4 d4Var = (d4) nccOKIk2y2.ezDzCv6();
                                                    p3Var.whjgU();
                                                    ((g4) p3Var.AAWjF6fH).Je7HgT(d4Var);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i4 = i2;
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).VIhQS3((d4) nccOKIk2y.ezDzCv6());
                            qx0VarArr = (qx0[]) map.get("ro");
                            if (qx0VarArr != null) {
                            }
                        } finally {
                        }
                    }
                    if (motionEvent != null) {
                        motionEvent.recycle();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (motionEvent != null) {
                        motionEvent.recycle();
                    }
                    throw th;
                }
        }
    }

    public qy0(p3 p3Var, dy0 dy0Var, iw0 iw0Var, Context context, Map map, f11 f11Var) {
        super("QC2inX2rVYlLyAvYmAXGTvbmRz6tw3/Dxo4VAeyxBtKEa41CBMsNZzZtM5Qczqdz", "65AIbr2mG+cwymkto1zLryK4Ep8XjueiX2SWmLe4Cqg=", p3Var, dy0Var, f11Var.f6rOkeW(Token.WHILE));
        this.pCMOplmOO = iw0Var;
        this.ADIKda = context;
        this.HFMOOd6dn = map;
    }
}
