package defpackage;

/* loaded from: classes.dex */
public final class yhE6U {
    public final float[] HFMOOd6dn;
    public final float[] UgSSdblux;
    public final int ezDzCv6;
    public final boolean f6rOkeW;
    public int l844Z;
    public final float[] pCMOplmOO;
    public final gNyCW[] ul9uLJUM;
    public final z7KZxenp whjgU;

    public yhE6U(boolean Ads_z, z7KZxenp z7kzxenp) {
        int i;
        this.f6rOkeW = Ads_z;
        this.whjgU = z7kzxenp;
        if (Ads_z && z7kzxenp.equals(z7KZxenp.ADIKda)) {
            Analytics_xd5R7wH.UgSSdblux("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int ordinal = z7kzxenp.ordinal();
        if (ordinal == 0) {
            i = 3;
        } else {
            if (ordinal != 1) {
                Analytics_hLre3N.ADIKda();
                throw null;
            }
            i = 2;
        }
        this.ezDzCv6 = i;
        this.ul9uLJUM = new gNyCW[20];
        this.UgSSdblux = new float[20];
        this.HFMOOd6dn = new float[20];
        this.pCMOplmOO = new float[3];
    }

    public final void f6rOkeW(long j, float f) {
        int i = (this.l844Z + 1) % 20;
        this.l844Z = i;
        gNyCW[] gnycwArr = this.ul9uLJUM;
        gNyCW gnycw = gnycwArr[i];
        if (gnycw != null) {
            gnycw.f6rOkeW = j;
            gnycw.whjgU = f;
        } else {
            gNyCW gnycw2 = new gNyCW();
            gnycw2.f6rOkeW = j;
            gnycw2.whjgU = f;
            gnycwArr[i] = gnycw2;
        }
    }

    public final float whjgU(float f) {
        z7KZxenp z7kzxenp;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean Ads_z;
        int i;
        float f3;
        float f4;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            C7CkTP.whjgU("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.l844Z;
        gNyCW[] gnycwArr = this.ul9uLJUM;
        gNyCW gnycw = gnycwArr[i2];
        if (gnycw == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            gNyCW gnycw2 = gnycw;
            while (true) {
                gNyCW gnycw3 = gnycwArr[i2];
                boolean z2 = this.f6rOkeW;
                z7kzxenp = this.whjgU;
                fArr = this.UgSSdblux;
                fArr2 = this.HFMOOd6dn;
                if (gnycw3 != null) {
                    long j = gnycw.f6rOkeW;
                    f2 = f5;
                    int i4 = i2;
                    long j2 = gnycw3.f6rOkeW;
                    float f6 = j - j2;
                    Ads_z = z2;
                    i = 1;
                    float abs = Math.abs(j2 - gnycw2.f6rOkeW);
                    gnycw2 = (z7kzxenp == z7KZxenp.ADIKda || Ads_z) ? gnycw3 : gnycw;
                    if (f6 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i3] = gnycw3.whjgU;
                    fArr2[i3] = -f6;
                    i2 = (i4 == 0 ? 20 : i4) - 1;
                    i3++;
                    if (i3 >= 20) {
                        break;
                    }
                    f5 = f2;
                } else {
                    f2 = f5;
                    Ads_z = z2;
                    i = 1;
                    break;
                }
            }
            if (i3 >= this.ezDzCv6) {
                int ordinal = z7kzxenp.ordinal();
                if (ordinal == 0) {
                    try {
                        float[] fArr3 = this.pCMOplmOO;
                        PoseTrack_ATPsxy9L.wG8XtF(fArr2, fArr, i3, fArr3);
                        f4 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f4 = f2;
                    }
                } else {
                    if (ordinal != i) {
                        Analytics_hLre3N.ADIKda();
                        return f2;
                    }
                    int i5 = i3 - i;
                    float UI_f7 = fArr2[i5];
                    int i6 = i5;
                    float f8 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float Ads_f9 = fArr2[i7];
                        if (UI_f7 != Ads_f9) {
                            float f10 = (Ads_z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (UI_f7 - Ads_f9);
                            f8 += Math.abs(f10) * (f10 - (Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2.0f))));
                            if (i6 == i5) {
                                f8 *= 0.5f;
                            }
                        }
                        i6--;
                        UI_f7 = Ads_f9;
                    }
                    f4 = Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2.0f));
                }
                f3 = f4 * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f11 = -f;
            if (f3 < f11) {
                return f11;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    public /* synthetic */ yhE6U() {
        this(false, z7KZxenp.ADIKda);
    }

    public yhE6U(int i) {
        this(true, z7KZxenp.AAWjF6fH);
    }
}
