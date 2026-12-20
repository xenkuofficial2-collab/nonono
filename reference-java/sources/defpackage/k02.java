package defpackage;

import android.media.metrics.PlaybackMetrics;
import android.util.Base64;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes2.dex */
public final class k02 {
    public static final Random pCMOplmOO = new Random();
    public String UgSSdblux;
    public MediaCodec_p02 ul9uLJUM;
    public final o7 f6rOkeW = new o7();
    public final a7 whjgU = new a7();
    public final HashMap ezDzCv6 = new HashMap();
    public g8 l844Z = g8.f6rOkeW;
    public long HFMOOd6dn = -1;

    public final void ezDzCv6(ty1 ty1Var) {
        w52 w52Var;
        boolean HFMOOd6dn = ty1Var.whjgU.HFMOOd6dn();
        String str = this.UgSSdblux;
        HashMap hashMap = this.ezDzCv6;
        if (HFMOOd6dn) {
            if (str != null) {
                j02 j02Var = (j02) hashMap.get(str);
                j02Var.getClass();
                ul9uLJUM(j02Var);
                return;
            }
            return;
        }
        j02 j02Var2 = (j02) hashMap.get(str);
        int i = ty1Var.ezDzCv6;
        w52 w52Var2 = ty1Var.ul9uLJUM;
        this.UgSSdblux = l844Z(i, w52Var2).f6rOkeW;
        whjgU(ty1Var);
        if (w52Var2 != null) {
            long j = w52Var2.ul9uLJUM;
            if (w52Var2.whjgU()) {
                if (j02Var2 != null && j02Var2.ezDzCv6 == j && (w52Var = j02Var2.ul9uLJUM) != null) {
                    if (w52Var.whjgU == w52Var2.whjgU) {
                        if (w52Var.ezDzCv6 == w52Var2.ezDzCv6) {
                            return;
                        }
                    }
                }
                l844Z(i, new w52(w52Var2.f6rOkeW, j));
            }
        }
    }

    public final synchronized String f6rOkeW(g8 g8Var, w52 w52Var) {
        return l844Z(g8Var.wZgCypW(w52Var.f6rOkeW, this.whjgU).ezDzCv6, w52Var).f6rOkeW;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j02 l844Z(int i, w52 w52Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.ezDzCv6;
        long j4 = Long.MAX_VALUE;
        j02 j02Var = null;
        for (j02 j02Var2 : hashMap.values()) {
            long j5 = j02Var2.ezDzCv6;
            w52 w52Var2 = j02Var2.ul9uLJUM;
            if (j5 == -1 && i == j02Var2.whjgU && w52Var != null) {
                k02 k02Var = j02Var2.HFMOOd6dn;
                long j6 = w52Var.ul9uLJUM;
                j = -1;
                j02 j02Var3 = (j02) k02Var.ezDzCv6.get(k02Var.UgSSdblux);
                if (j02Var3 != null) {
                    j3 = j02Var3.ezDzCv6;
                }
                j3 = 1 + k02Var.HFMOOd6dn;
                if (j6 >= j3) {
                    j02Var2.ezDzCv6 = j6;
                }
            } else {
                j = -1;
            }
            if (w52Var != null) {
                long j7 = w52Var.ul9uLJUM;
                if (j7 != j) {
                    if (w52Var2 == null) {
                        if (!w52Var.whjgU() && j7 == j02Var2.ezDzCv6) {
                            j2 = j02Var2.ezDzCv6;
                            if (j2 == j || j2 < j4) {
                                j02Var = j02Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = to0.f6rOkeW;
                                if (j02Var.ul9uLJUM != null && w52Var2 != null) {
                                    j02Var = j02Var2;
                                }
                            }
                        }
                    } else if (j7 == w52Var2.ul9uLJUM && w52Var.whjgU == w52Var2.whjgU && w52Var.ezDzCv6 == w52Var2.ezDzCv6) {
                        j2 = j02Var2.ezDzCv6;
                        if (j2 == j) {
                        }
                        j02Var = j02Var2;
                        j4 = j2;
                    }
                }
            }
            if (i == j02Var2.whjgU) {
                j2 = j02Var2.ezDzCv6;
                if (j2 == j) {
                }
                j02Var = j02Var2;
                j4 = j2;
            }
        }
        if (j02Var != null) {
            return j02Var;
        }
        byte[] bArr = new byte[12];
        pCMOplmOO.nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 10);
        j02 j02Var4 = new j02(this, encodeToString, i, w52Var);
        hashMap.put(encodeToString, j02Var4);
        return j02Var4;
    }

    public final void ul9uLJUM(j02 j02Var) {
        long j = j02Var.ezDzCv6;
        if (j != -1 && j02Var.l844Z) {
            this.HFMOOd6dn = j;
        }
        this.UgSSdblux = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        if (UI_r6 < r10) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void whjgU(ty1 ty1Var) {
        PlaybackMetrics.Builder playerName;
        PlaybackMetrics.Builder playerVersion;
        long j;
        long rGxYDgGQl = to0.rGxYDgGQl(0L);
        synchronized (this) {
            try {
                if (this.ul9uLJUM == null) {
                    throw null;
                }
                g8 g8Var = ty1Var.whjgU;
                if (!g8Var.HFMOOd6dn()) {
                    w52 w52Var = ty1Var.ul9uLJUM;
                    if (w52Var != null) {
                        long j2 = w52Var.ul9uLJUM;
                        if (j2 != -1) {
                            j02 j02Var = (j02) this.ezDzCv6.get(this.UgSSdblux);
                            if (j02Var != null) {
                                j = j02Var.ezDzCv6;
                                if (j != -1) {
                                }
                            }
                            j = this.HFMOOd6dn + 1;
                        }
                        j02 j02Var2 = (j02) this.ezDzCv6.get(this.UgSSdblux);
                        if (j02Var2 != null) {
                            if (j02Var2.ezDzCv6 == -1) {
                                if (j02Var2.whjgU == ty1Var.ezDzCv6) {
                                }
                            }
                        }
                    }
                    int i = ty1Var.ezDzCv6;
                    j02 l844Z = l844Z(i, w52Var);
                    if (this.UgSSdblux == null) {
                        this.UgSSdblux = l844Z.f6rOkeW;
                    }
                    if (w52Var != null && w52Var.whjgU()) {
                        Object obj = w52Var.f6rOkeW;
                        long j3 = w52Var.ul9uLJUM;
                        int i2 = w52Var.whjgU;
                        j02 l844Z2 = l844Z(i, new w52(obj, j3, i2));
                        if (!l844Z2.l844Z) {
                            l844Z2.l844Z = true;
                            a7 a7Var = this.whjgU;
                            g8Var.wZgCypW(obj, a7Var);
                            a7Var.UgSSdblux.f6rOkeW(i2).getClass();
                            Math.max(0L, rGxYDgGQl + rGxYDgGQl);
                        }
                    }
                    if (!l844Z.l844Z) {
                        l844Z.l844Z = true;
                    }
                    if (l844Z.f6rOkeW.equals(this.UgSSdblux) && !l844Z.UgSSdblux) {
                        l844Z.UgSSdblux = true;
                        MediaCodec_p02 p02Var = this.ul9uLJUM;
                        String str = l844Z.f6rOkeW;
                        p02Var.getClass();
                        w52 w52Var2 = ty1Var.ul9uLJUM;
                        if (w52Var2 == null || !w52Var2.whjgU()) {
                            p02Var.ETXmI();
                            p02Var.qLct9R1Ik = str;
                            playerName = drwz0HZ.ETXmI().setPlayerName("AndroidXMedia3");
                            playerVersion = playerName.setPlayerVersion("1.11.0");
                            p02Var.rj2oTU = playerVersion;
                            p02Var.AAWjF6fH(ty1Var.whjgU, w52Var2);
                        }
                    }
                }
            } finally {
            }
        }
    }
}
