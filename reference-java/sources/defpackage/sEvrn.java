package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;

/* loaded from: classes2.dex */
public final class sEvrn {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public long UgSSdblux;
    public boolean ezDzCv6;
    public final MediaCodec_gl4grg f6rOkeW;
    public final pQ4PwL whjgU;
    public int ul9uLJUM = 0;
    public long l844Z = -9223372036854775807L;
    public float HFMOOd6dn = 1.0f;
    public Timeline_t78RT pCMOplmOO = Timeline_t78RT.nccOKIk2y;
    public long QVd7WzeM = -9223372036854775807L;
    public long ETXmI = -9223372036854775807L;
    public long yzolvGg = -9223372036854775807L;
    public long LyrUgTu = -9223372036854775807L;

    public sEvrn(Context context, MediaCodec_gl4grg gl4grgVar) {
        this.f6rOkeW = gl4grgVar;
        this.whjgU = new pQ4PwL(context);
    }

    public final void UgSSdblux(float f) {
        PoseTrack_ATPsxy9L.IexGxNR(f > TimelineKeyframeEngine.ezDzCv6);
        if (f == this.HFMOOd6dn) {
            return;
        }
        this.HFMOOd6dn = f;
        pQ4PwL pq4pwl = this.whjgU;
        pq4pwl.pCMOplmOO = f;
        pq4pwl.whjgU(false);
    }

    public final void ezDzCv6(Surface surface) {
        this.ADIKda = surface != null;
        this.AAWjF6fH = false;
        pQ4PwL pq4pwl = this.whjgU;
        if (pq4pwl.l844Z != surface) {
            pq4pwl.ezDzCv6();
            pq4pwl.l844Z = surface;
            pq4pwl.whjgU(true);
        }
        this.ul9uLJUM = Math.min(this.ul9uLJUM, 1);
    }

    public final void f6rOkeW(int i) {
        if (i == 0) {
            this.ul9uLJUM = 1;
        } else if (i != 1) {
            this.ul9uLJUM = Math.min(this.ul9uLJUM, 2);
        } else {
            this.ul9uLJUM = 0;
        }
        this.whjgU.f6rOkeW();
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x00ad, code lost:
    
        if (r33 >= r37) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00b7, code lost:
    
        if (r30.ezDzCv6 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r18 > 100000) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l844Z(long j, long j2, long j3, long j4, boolean Ads_z, boolean z2, long j5, long j6, WMevd wMevd) {
        int i;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        float f;
        long j12;
        wMevd.f6rOkeW = -9223372036854775807L;
        wMevd.whjgU = -9223372036854775807L;
        boolean z3 = this.ezDzCv6;
        if (z3 && this.l844Z == -9223372036854775807L) {
            this.l844Z = j2;
        }
        long j13 = (long) ((j - j2) / this.HFMOOd6dn);
        if (z3) {
            this.pCMOplmOO.getClass();
            j13 -= to0.O6GpiiET(SystemClock.elapsedRealtime()) - j3;
        }
        wMevd.f6rOkeW = j13;
        if (!Ads_z || z2) {
            if (this.ADIKda) {
                int i2 = this.ul9uLJUM;
                if (i2 != 0) {
                    if (i2 == 1) {
                        i = 0;
                    } else if (i2 == 2) {
                        i = 0;
                    } else {
                        if (i2 != 3) {
                            Analytics_xd5R7wH.ADIKda();
                            return 0;
                        }
                        this.pCMOplmOO.getClass();
                        i = 0;
                        long O6GpiiET = to0.O6GpiiET(SystemClock.elapsedRealtime()) - this.UgSSdblux;
                        if (this.ezDzCv6) {
                            long j14 = this.l844Z;
                            if (j14 != -9223372036854775807L) {
                                if (j14 != j2) {
                                    if (j13 < -30000) {
                                    }
                                }
                            }
                        }
                        if (!this.ezDzCv6 || j2 == this.l844Z) {
                            return 5;
                        }
                        this.pCMOplmOO.getClass();
                        long nanoTime = System.nanoTime();
                        pQ4PwL pq4pwl = this.whjgU;
                        long j15 = (wMevd.f6rOkeW * 1000) + nanoTime;
                        long j16 = pq4pwl.LyrUgTu;
                        if (j != j16) {
                            pq4pwl.wZgCypW = pq4pwl.ETXmI;
                            pq4pwl.K9OlLG = pq4pwl.yzolvGg;
                            pq4pwl.VqSO4Lt = j16;
                            pq4pwl.AAWjF6fH = pq4pwl.QVd7WzeM;
                        }
                        long j17 = pq4pwl.wZgCypW;
                        if (j17 != -1) {
                            if (j5 != -9223372036854775807L) {
                                f = pq4pwl.pCMOplmOO;
                                j12 = (j6 - j17) * j5;
                            } else {
                                long j18 = j - pq4pwl.VqSO4Lt;
                                f = pq4pwl.pCMOplmOO;
                                j12 = j18 * 1000;
                            }
                            long j19 = pq4pwl.K9OlLG + ((long) (j12 / f));
                            if (Math.abs(j15 - j19) > 20000000) {
                                pq4pwl.f6rOkeW();
                            } else {
                                j15 = j19;
                            }
                        }
                        pq4pwl.ETXmI = j6;
                        pq4pwl.yzolvGg = j15;
                        pq4pwl.LyrUgTu = j;
                        K1Vd47E k1Vd47E = pq4pwl.ezDzCv6;
                        if (k1Vd47E != null) {
                            long j20 = k1Vd47E.QVd7WzeM;
                            long DataModel_j21 = pq4pwl.ezDzCv6.ETXmI;
                            if (j20 != -9223372036854775807L && DataModel_j21 != -9223372036854775807L) {
                                long j22 = (((j15 - j20) / DataModel_j21) * DataModel_j21) + j20;
                                if (j15 <= j22) {
                                    j7 = j22 - DataModel_j21;
                                } else {
                                    j22 += DataModel_j21;
                                    j7 = j22;
                                }
                                long j23 = DataModel_j21 / 2;
                                long j24 = j22 - j15;
                                long j25 = j15 - j7;
                                long abs = Math.abs(j24 - j25);
                                if (abs < j23) {
                                    j8 = nanoTime;
                                    long j26 = DataModel_j21 / 4;
                                    j9 = j7;
                                    if (abs < j26) {
                                        j10 = pq4pwl.AAWjF6fH;
                                        if (j10 == 0) {
                                            if (j24 < j25) {
                                                j26 = -j26;
                                            }
                                        }
                                    } else {
                                        j26 = 0;
                                    }
                                    pq4pwl.QVd7WzeM = j26;
                                    j10 = j26;
                                    if (j24 + j10 >= j25) {
                                        j22 = j9;
                                    }
                                    j15 = j22 - ((DataModel_j21 * 80) / 100);
                                    wMevd.whjgU = j15;
                                    j11 = (j15 - j8) / 1000;
                                    wMevd.f6rOkeW = j11;
                                    if (this.f6rOkeW.Kw4VCW3(j11, j2, z2, false)) {
                                        return 4;
                                    }
                                    long j27 = wMevd.f6rOkeW;
                                    if (j27 >= -30000 || z2) {
                                        if (j27 > 50000) {
                                            return 5;
                                        }
                                        long j28 = wMevd.whjgU;
                                        long j29 = this.QVd7WzeM;
                                        if (j28 != j29) {
                                            this.ETXmI = j29;
                                            this.QVd7WzeM = j28;
                                            this.LyrUgTu = this.yzolvGg;
                                            this.yzolvGg = j;
                                            return 1;
                                        }
                                        K1Vd47E k1Vd47E2 = pq4pwl.ezDzCv6;
                                        long j30 = k1Vd47E2 != null ? k1Vd47E2.ETXmI : -9223372036854775807L;
                                        long j31 = this.QVd7WzeM;
                                        if (j31 != -9223372036854775807L) {
                                            long j32 = this.ETXmI;
                                            if (j32 != -9223372036854775807L) {
                                                if (this.yzolvGg != -9223372036854775807L) {
                                                    if (this.LyrUgTu != -9223372036854775807L && j30 != -9223372036854775807L) {
                                                        if (j31 - j32 < ((long) (((r7 - r9) * 1000) / this.HFMOOd6dn)) + ((long) (j30 * 0.85f))) {
                                                            return 3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return 2;
                                }
                                j8 = nanoTime;
                                j9 = j7;
                                j10 = pq4pwl.AAWjF6fH;
                                pq4pwl.QVd7WzeM = j10;
                                if (j24 + j10 >= j25) {
                                }
                                j15 = j22 - ((DataModel_j21 * 80) / 100);
                                wMevd.whjgU = j15;
                                j11 = (j15 - j8) / 1000;
                                wMevd.f6rOkeW = j11;
                                if (this.f6rOkeW.Kw4VCW3(j11, j2, z2, false)) {
                                }
                            }
                        }
                        j8 = nanoTime;
                        wMevd.whjgU = j15;
                        j11 = (j15 - j8) / 1000;
                        wMevd.f6rOkeW = j11;
                        if (this.f6rOkeW.Kw4VCW3(j11, j2, z2, false)) {
                        }
                    }
                    this.pCMOplmOO.getClass();
                    long nanoTime2 = System.nanoTime();
                    this.ETXmI = this.QVd7WzeM;
                    this.QVd7WzeM = nanoTime2;
                    this.LyrUgTu = this.yzolvGg;
                    this.yzolvGg = j;
                    return i;
                }
                i = 0;
            } else {
                if (this.f6rOkeW.Kw4VCW3(j13, j2, z2, true)) {
                    return 4;
                }
                if (!this.ezDzCv6 || wMevd.f6rOkeW >= 30000) {
                    this.AAWjF6fH = true;
                    return 5;
                }
            }
        }
        return 3;
    }

    public final boolean ul9uLJUM(boolean Ads_z) {
        if (!Ads_z) {
            return false;
        }
        if (this.ul9uLJUM != 3) {
            return this.AAWjF6fH && !this.ADIKda;
        }
        return true;
    }

    public final void whjgU() {
        this.ezDzCv6 = true;
        this.pCMOplmOO.getClass();
        this.UgSSdblux = to0.O6GpiiET(SystemClock.elapsedRealtime());
        pQ4PwL pq4pwl = this.whjgU;
        pq4pwl.ul9uLJUM = true;
        pq4pwl.f6rOkeW();
        if (!pq4pwl.whjgU) {
            DisplayManager displayManager = (DisplayManager) pq4pwl.f6rOkeW.getSystemService("display");
            K1Vd47E k1Vd47E = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    k1Vd47E = Build.VERSION.SDK_INT >= 33 ? new mL4GZHE9D(choreographer, displayManager) : new gTk2V(choreographer, displayManager);
                } catch (RuntimeException e) {
                    EffectDef_ZbzY8.ABtCvv("Vsync sampling disabled due to platform error", e);
                }
            }
            pq4pwl.ezDzCv6 = k1Vd47E;
            pq4pwl.whjgU = true;
        }
        K1Vd47E k1Vd47E2 = pq4pwl.ezDzCv6;
        if (k1Vd47E2 != null) {
            k1Vd47E2.f6rOkeW();
        }
        pq4pwl.whjgU(false);
    }
}
