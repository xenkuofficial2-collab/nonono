package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class n32 {
    public static ScheduledExecutorService K9OlLG;
    public static int VqSO4Lt;
    public static final Object wZgCypW = new Object();
    public boolean AAWjF6fH;
    public final kc0 ADIKda = new kc0(Thread.currentThread());
    public long ETXmI;
    public final int HFMOOd6dn;
    public int LyrUgTu;
    public long QVd7WzeM;
    public final boolean UgSSdblux;
    public final UI_c30 ezDzCv6;
    public final AudioTrack f6rOkeW;
    public final q32 l844Z;
    public final Net_M1A8Hm7 pCMOplmOO;
    public UI_ktUO5n5xH ul9uLJUM;
    public final r12 whjgU;
    public int yzolvGg;

    public n32(AudioTrack audioTrack, r12 r12Var, UI_c30 c30Var, Timeline_t78RT t78rt) {
        this.f6rOkeW = audioTrack;
        this.whjgU = r12Var;
        this.ezDzCv6 = c30Var;
        int i = r12Var.f6rOkeW;
        boolean ul9uLJUM = to0.ul9uLJUM(i);
        this.UgSSdblux = ul9uLJUM;
        if (ul9uLJUM) {
            this.HFMOOd6dn = to0.UgSSdblux(i) * Integer.bitCount(r12Var.ezDzCv6);
        } else {
            this.HFMOOd6dn = -1;
        }
        this.l844Z = new q32(new z30(14, this), t78rt, audioTrack, r12Var.f6rOkeW, this.HFMOOd6dn, r12Var.ul9uLJUM);
        if (c30Var != null) {
            this.ul9uLJUM = new UI_ktUO5n5xH(audioTrack, c30Var);
        }
        this.pCMOplmOO = whjgU() ? new Net_M1A8Hm7(this) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ezDzCv6() {
        long j;
        q32 q32Var;
        int i;
        Timeline_t78RT t78rt;
        AudioTrack audioTrack;
        q22 q22Var;
        boolean Ads_z;
        q32 q32Var2;
        long whjgU;
        long v1apS;
        long j2;
        int i2;
        long j3;
        int i3;
        long j4;
        boolean z2;
        b0 b0Var;
        boolean timestamp;
        q22 q22Var2;
        boolean z3;
        AudioTimestamp audioTimestamp;
        long j5;
        int i4;
        int i5;
        Method method;
        Method method2;
        Integer num;
        long j6;
        long ul9uLJUM = ul9uLJUM();
        q32 q32Var3 = this.l844Z;
        q22 q22Var3 = q32Var3.pCMOplmOO;
        int i6 = q32Var3.l844Z;
        Timeline_t78RT t78rt2 = q32Var3.whjgU;
        float f = q32Var3.ADIKda;
        AudioTrack audioTrack2 = q32Var3.ul9uLJUM;
        if (audioTrack2.getPlayState() == 3) {
            t78rt2.getClass();
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - q32Var3.ETXmI >= 30000) {
                long v1apS2 = to0.v1apS(i6, q32Var3.ezDzCv6());
                if (v1apS2 != 0) {
                    long[] jArr = q32Var3.ezDzCv6;
                    int i7 = q32Var3.rj2oTU;
                    if (f == 1.0f) {
                        j6 = nanoTime;
                        i3 = 2;
                    } else {
                        j6 = nanoTime;
                        i3 = 2;
                        v1apS2 = Math.round(v1apS2 / f);
                    }
                    jArr[i7] = v1apS2 - j6;
                    q32Var3.rj2oTU = (q32Var3.rj2oTU + 1) % 10;
                    int Ads_i8 = q32Var3.rGxYDgGQl;
                    if (Ads_i8 < 10) {
                        q32Var3.rGxYDgGQl = Ads_i8 + 1;
                    }
                    j3 = j6;
                    q32Var3.ETXmI = j3;
                    q32Var3.QVd7WzeM = 0L;
                    int UI_i9 = 0;
                    while (true) {
                        int i10 = q32Var3.rGxYDgGQl;
                        if (UI_i9 >= i10) {
                            break;
                        }
                        q32Var3.QVd7WzeM = (jArr[UI_i9] / i10) + q32Var3.QVd7WzeM;
                        UI_i9++;
                    }
                }
            } else {
                j3 = nanoTime;
                i3 = 2;
            }
            long j7 = q32Var3.LyrUgTu;
            if (!q32Var3.HFMOOd6dn || (method = q32Var3.yzolvGg) == null) {
                audioTrack = audioTrack2;
                j4 = 500000;
            } else {
                j4 = 500000;
                if (j3 - q32Var3.wZgCypW >= 500000) {
                    try {
                        num = (Integer) method.invoke(audioTrack2, null);
                        String str = to0.f6rOkeW;
                        audioTrack = audioTrack2;
                    } catch (Exception unused) {
                        audioTrack = audioTrack2;
                        method2 = null;
                    }
                    try {
                        long intValue = (num.intValue() * 1000) - q32Var3.UgSSdblux;
                        q32Var3.LyrUgTu = intValue;
                        long max = Math.max(intValue, 0L);
                        q32Var3.LyrUgTu = max;
                        if (max > 10000000) {
                            StringBuilder sb = new StringBuilder(String.valueOf(max).length() + 41);
                            sb.append("Ignoring impossibly large audio latency: ");
                            sb.append(max);
                            EffectDef_ZbzY8.EdgpIq(sb.toString());
                            q32Var3.LyrUgTu = 0L;
                        }
                    } catch (Exception unused2) {
                        method2 = null;
                        q32Var3.yzolvGg = method2;
                        q32Var3.wZgCypW = j3;
                        if (j7 == q32Var3.LyrUgTu) {
                        }
                        long whjgU2 = q32Var3.whjgU(j3);
                        z30 z30Var = q22Var3.ezDzCv6;
                        int i11 = q22Var3.whjgU;
                        b0Var = q22Var3.f6rOkeW;
                        j = ul9uLJUM;
                        if (z2) {
                        }
                        q22Var3.HFMOOd6dn = j3;
                        AudioTrack audioTrack3 = (AudioTrack) b0Var.ul9uLJUM;
                        AudioTimestamp audioTimestamp2 = (AudioTimestamp) b0Var.l844Z;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                        if (timestamp) {
                        }
                        if (timestamp) {
                        }
                        i4 = 0;
                        i5 = q22Var.ul9uLJUM;
                        if (i5 == 0) {
                        }
                        t78rt.getClass();
                        long nanoTime2 = System.nanoTime() / 1000;
                        if (q22Var.ul9uLJUM == 2) {
                        }
                        if (Ads_z) {
                        }
                        v1apS = to0.v1apS(i, j);
                        if (whjgU >= v1apS) {
                        }
                    }
                    q32Var3.wZgCypW = j3;
                } else {
                    audioTrack = audioTrack2;
                }
            }
            z2 = j7 == q32Var3.LyrUgTu;
            long whjgU22 = q32Var3.whjgU(j3);
            z30 z30Var2 = q22Var3.ezDzCv6;
            int i112 = q22Var3.whjgU;
            b0Var = q22Var3.f6rOkeW;
            j = ul9uLJUM;
            if (!z2 || j3 - q22Var3.HFMOOd6dn >= q22Var3.UgSSdblux) {
                q22Var3.HFMOOd6dn = j3;
                AudioTrack audioTrack32 = (AudioTrack) b0Var.ul9uLJUM;
                AudioTimestamp audioTimestamp22 = (AudioTimestamp) b0Var.l844Z;
                timestamp = audioTrack32.getTimestamp(audioTimestamp22);
                if (timestamp) {
                    q32Var = q32Var3;
                    q22Var2 = q22Var3;
                    i = i6;
                    t78rt = t78rt2;
                } else {
                    i = i6;
                    t78rt = t78rt2;
                    long j8 = audioTimestamp22.framePosition;
                    q32Var = q32Var3;
                    q22Var2 = q22Var3;
                    if (b0Var.whjgU > j8) {
                        b0Var.f6rOkeW++;
                    }
                    b0Var.whjgU = j8;
                    b0Var.ezDzCv6 = j8 + (b0Var.f6rOkeW << 32);
                }
                if (timestamp) {
                    z3 = timestamp;
                    audioTimestamp = audioTimestamp22;
                    j5 = j3;
                    q22Var = q22Var2;
                } else {
                    long j9 = audioTimestamp22.nanoTime / 1000;
                    z3 = timestamp;
                    audioTimestamp = audioTimestamp22;
                    long u7AVZt5 = to0.u7AVZt5(j3 - (((AudioTimestamp) b0Var.l844Z).nanoTime / 1000), f) + to0.v1apS(i112, b0Var.ezDzCv6);
                    if (Math.abs(j9 - j3) > 5000000) {
                        long j10 = b0Var.ezDzCv6;
                        long j11 = j3;
                        long ul9uLJUM2 = ((n32) z30Var2.AAWjF6fH).ul9uLJUM();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 52 + String.valueOf(j9).length() + 2 + String.valueOf(j11).length() + 2 + String.valueOf(whjgU22).length() + 2 + String.valueOf(ul9uLJUM2).length());
                        x81uH1X.rGxYDgGQl(sb2, "Spurious audio timestamp (system clock mismatch): ", j10, ", ");
                        sb2.append(j9);
                        x81uH1X.rGxYDgGQl(sb2, ", ", j11, ", ");
                        sb2.append(whjgU22);
                        sb2.append(", ");
                        sb2.append(ul9uLJUM2);
                        String sb3 = sb2.toString();
                        HashSet hashSet = rLT2732.f6rOkeW;
                        EffectDef_ZbzY8.EdgpIq(sb3);
                        q22Var = q22Var2;
                        q22Var.f6rOkeW(4);
                        j5 = j11;
                    } else {
                        j5 = j3;
                        q22Var = q22Var2;
                        if (Math.abs(u7AVZt5 - whjgU22) > 5000000) {
                            long j12 = b0Var.ezDzCv6;
                            long ul9uLJUM3 = ((n32) z30Var2.AAWjF6fH).ul9uLJUM();
                            StringBuilder sb4 = new StringBuilder(String.valueOf(j12).length() + 54 + String.valueOf(j9).length() + 2 + String.valueOf(j5).length() + 2 + String.valueOf(whjgU22).length() + 2 + String.valueOf(ul9uLJUM3).length());
                            x81uH1X.rGxYDgGQl(sb4, "Spurious audio timestamp (frame position mismatch): ", j12, ", ");
                            sb4.append(j9);
                            x81uH1X.rGxYDgGQl(sb4, ", ", j5, ", ");
                            sb4.append(whjgU22);
                            sb4.append(", ");
                            sb4.append(ul9uLJUM3);
                            String sb5 = sb4.toString();
                            HashSet hashSet2 = rLT2732.f6rOkeW;
                            EffectDef_ZbzY8.EdgpIq(sb5);
                            q22Var.f6rOkeW(4);
                        } else if (q22Var.ul9uLJUM == 4) {
                            i4 = 0;
                            q22Var.f6rOkeW(0);
                            i5 = q22Var.ul9uLJUM;
                            if (i5 == 0) {
                                long j13 = j5;
                                AudioTimestamp audioTimestamp3 = audioTimestamp;
                                if (z3) {
                                    long j14 = audioTimestamp3.nanoTime;
                                    if (j14 / 1000 >= q22Var.l844Z) {
                                        q22Var.pCMOplmOO = b0Var.ezDzCv6;
                                        q22Var.ADIKda = j14 / 1000;
                                        q22Var.f6rOkeW(1);
                                    }
                                } else if (j13 - q22Var.l844Z > j4) {
                                    q22Var.f6rOkeW(3);
                                }
                            } else if (i5 == 1) {
                                long j15 = j5;
                                if (z3) {
                                    long j16 = b0Var.ezDzCv6;
                                    long j17 = q22Var.pCMOplmOO;
                                    if (j16 > j17) {
                                        if (Math.abs((to0.u7AVZt5(j15 - (((AudioTimestamp) b0Var.l844Z).nanoTime / 1000), f) + to0.v1apS(i112, b0Var.ezDzCv6)) - (to0.u7AVZt5(j15 - q22Var.ADIKda, f) + to0.v1apS(i112, j17))) < 1000) {
                                            q22Var.f6rOkeW(2);
                                        }
                                    }
                                    if (j15 - q22Var.l844Z > 2000000) {
                                        q22Var.f6rOkeW(3);
                                    } else {
                                        q22Var.pCMOplmOO = b0Var.ezDzCv6;
                                        q22Var.ADIKda = audioTimestamp.nanoTime / 1000;
                                    }
                                } else {
                                    q22Var.f6rOkeW(0);
                                }
                            } else if (i5 != i3) {
                                if (i5 == 3 && z3) {
                                    q22Var.f6rOkeW(i4);
                                }
                            } else if (!z3) {
                                q22Var.f6rOkeW(i4);
                            }
                            t78rt.getClass();
                            long nanoTime22 = System.nanoTime() / 1000;
                            Ads_z = q22Var.ul9uLJUM == 2;
                            if (Ads_z) {
                                b0 b0Var2 = q22Var.f6rOkeW;
                                whjgU = to0.u7AVZt5(nanoTime22 - (((AudioTimestamp) b0Var2.l844Z).nanoTime / 1000), f) + to0.v1apS(q22Var.whjgU, b0Var2.ezDzCv6);
                                q32Var2 = q32Var;
                            } else {
                                q32Var2 = q32Var;
                                whjgU = q32Var2.whjgU(nanoTime22);
                            }
                            v1apS = to0.v1apS(i, j);
                            if (whjgU >= v1apS) {
                                q32Var2.QVd7WzeM = 0L;
                                q32Var2.rGxYDgGQl = 0;
                                q32Var2.rj2oTU = 0;
                                q32Var2.ETXmI = 0L;
                                q32Var2.u7AVZt5 = -9223372036854775807L;
                                q32Var2.nccOKIk2y = -9223372036854775807L;
                                q22Var.f6rOkeW(0);
                                return v1apS;
                            }
                            long j18 = whjgU;
                            int playState = audioTrack.getPlayState();
                            if (playState != 3) {
                                if (playState != 1) {
                                    return j18;
                                }
                                q32Var2.f6rOkeW(j18);
                                return j18;
                            }
                            if (Ads_z || !((i2 = q22Var.ul9uLJUM) == 0 || i2 == 1)) {
                                j2 = j18;
                                q32Var2.f6rOkeW(j2);
                            } else {
                                j2 = j18;
                            }
                            long j19 = q32Var2.nccOKIk2y;
                            if (j19 != -9223372036854775807L) {
                                long j20 = j2 - q32Var2.u7AVZt5;
                                long u7AVZt52 = to0.u7AVZt5(nanoTime22 - j19, f);
                                long DataModel_j21 = q32Var2.u7AVZt5 + u7AVZt52;
                                long abs = Math.abs(DataModel_j21 - j2);
                                if (j20 != 0 && abs < 1000000) {
                                    long j22 = (u7AVZt52 * 10) / 100;
                                    j2 = Math.max(DataModel_j21 - j22, Math.min(j2, DataModel_j21 + j22));
                                }
                            }
                            q32Var2.nccOKIk2y = nanoTime22;
                            q32Var2.u7AVZt5 = j2;
                            return j2;
                        }
                    }
                }
                i4 = 0;
                i5 = q22Var.ul9uLJUM;
                if (i5 == 0) {
                }
                t78rt.getClass();
                long nanoTime222 = System.nanoTime() / 1000;
                if (q22Var.ul9uLJUM == 2) {
                }
                if (Ads_z) {
                }
                v1apS = to0.v1apS(i, j);
                if (whjgU >= v1apS) {
                }
            } else {
                q32Var = q32Var3;
                i = i6;
                t78rt = t78rt2;
                q22Var = q22Var3;
                t78rt.getClass();
                long nanoTime2222 = System.nanoTime() / 1000;
                if (q22Var.ul9uLJUM == 2) {
                }
                if (Ads_z) {
                }
                v1apS = to0.v1apS(i, j);
                if (whjgU >= v1apS) {
                }
            }
        }
        j = ul9uLJUM;
        q32Var = q32Var3;
        i = i6;
        t78rt = t78rt2;
        audioTrack = audioTrack2;
        q22Var = q22Var3;
        t78rt.getClass();
        long nanoTime22222 = System.nanoTime() / 1000;
        if (q22Var.ul9uLJUM == 2) {
        }
        if (Ads_z) {
        }
        v1apS = to0.v1apS(i, j);
        if (whjgU >= v1apS) {
        }
    }

    public final boolean f6rOkeW(ByteBuffer byteBuffer, int i) {
        UI_c30 c30Var;
        p32 p32Var;
        bn bnVar;
        boolean Ads_z = this.UgSSdblux;
        if (!Ads_z && this.yzolvGg == 0) {
            this.yzolvGg = x32.ezDzCv6(byteBuffer, this.whjgU.f6rOkeW);
        }
        kc0 kc0Var = this.ADIKda;
        kc0Var.getClass();
        Thread currentThread = Thread.currentThread();
        Thread thread = kc0Var.f6rOkeW;
        AudioTrack audioTrack = this.f6rOkeW;
        if (currentThread == thread) {
            ul9uLJUM();
            int underrunCount = audioTrack.getUnderrunCount();
            int i2 = this.LyrUgTu;
            this.LyrUgTu = underrunCount;
            if (underrunCount > i2) {
                kc0Var.ezDzCv6(-1, kz1.AAWjF6fH);
                kc0Var.ul9uLJUM();
            }
        }
        int remaining = byteBuffer.remaining();
        int write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        if (write >= 0) {
            r3 = write == remaining;
            if (Ads_z) {
                this.QVd7WzeM += write;
                return r3;
            }
            if (r3) {
                this.ETXmI = (this.yzolvGg * i) + this.ETXmI;
            }
            return r3;
        }
        if (write != -6 && write != -32) {
            r3 = false;
        }
        if (r3 && (c30Var = this.ezDzCv6) != null && (bnVar = (p32Var = (p32) c30Var.AAWjF6fH).UgSSdblux) != null) {
            u02 u02Var = u02.UgSSdblux;
            p32Var.l844Z = u02Var;
            bnVar.qLct9R1Ik(u02Var);
        }
        throw new h12(write, r3);
    }

    public final long ul9uLJUM() {
        if (!this.UgSSdblux) {
            return this.ETXmI;
        }
        long j = this.QVd7WzeM;
        String str = to0.f6rOkeW;
        return ((j + r2) - 1) / this.HFMOOd6dn;
    }

    public final boolean whjgU() {
        boolean isOffloadedPlayback;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        isOffloadedPlayback = this.f6rOkeW.isOffloadedPlayback();
        return isOffloadedPlayback;
    }
}
