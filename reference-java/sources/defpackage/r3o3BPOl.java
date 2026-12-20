package defpackage;

/* loaded from: classes.dex */
public final class r3o3BPOl extends ImoO6 {
    public static final Object pCMOplmOO = new Object();
    public int HFMOOd6dn;
    public Object UgSSdblux;
    public long ezDzCv6;
    public MnV6U717 l844Z;
    public int ul9uLJUM;

    public r3o3BPOl(long j) {
        super(j);
        MnV6U717 mnV6U717 = rtcsBH.f6rOkeW;
        mnV6U717.getClass();
        this.l844Z = mnV6U717;
        this.UgSSdblux = pCMOplmOO;
    }

    public final boolean ezDzCv6(RYpepIW rYpepIW, pXEiAqk pxeiaqk) {
        boolean Ads_z;
        boolean z2;
        Object obj = PoseTrack_ZdhyOTyW9.ezDzCv6;
        synchronized (obj) {
            Ads_z = true;
            if (this.ezDzCv6 == pxeiaqk.HFMOOd6dn()) {
                if (this.ul9uLJUM == pxeiaqk.pCMOplmOO()) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        if (this.UgSSdblux == pCMOplmOO || (z2 && this.HFMOOd6dn != ul9uLJUM(rYpepIW, pxeiaqk))) {
            Ads_z = false;
        }
        if (!Ads_z || !z2) {
            return Ads_z;
        }
        synchronized (obj) {
            this.ezDzCv6 = pxeiaqk.HFMOOd6dn();
            this.ul9uLJUM = pxeiaqk.pCMOplmOO();
        }
        return Ads_z;
    }

    @Override // defpackage.ImoO6
    public final void f6rOkeW(ImoO6 imoO6) {
        imoO6.getClass();
        r3o3BPOl r3o3bpol = (r3o3BPOl) imoO6;
        this.l844Z = r3o3bpol.l844Z;
        this.UgSSdblux = r3o3bpol.UgSSdblux;
        this.HFMOOd6dn = r3o3bpol.HFMOOd6dn;
    }

    public final int ul9uLJUM(RYpepIW rYpepIW, pXEiAqk pxeiaqk) {
        MnV6U717 mnV6U717;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ImoO6 AAWjF6fH;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            mnV6U717 = this.l844Z;
        }
        int i7 = 7;
        if (mnV6U717.l844Z == 0) {
            return 7;
        }
        vu2EyTO qLct9R1Ik = EffectDef_lpDEzQ097.qLct9R1Ik();
        Object[] objArr = qLct9R1Ik.ADIKda;
        int Ads_i8 = qLct9R1Ik.QVd7WzeM;
        boolean Ads_z = false;
        for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
            ((sIBPr) objArr[UI_i9]).whjgU();
        }
        try {
            Object[] objArr2 = mnV6U717.whjgU;
            int[] iArr = mnV6U717.ezDzCv6;
            long[] jArr = mnV6U717.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                i = 7;
                int i10 = 0;
                while (true) {
                    long j = jArr[i10];
                    if ((((~j) << i7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        int i13 = Ads_z ? 1 : 0;
                        while (i13 < i12) {
                            if ((255 & j) < 128) {
                                int i14 = (i10 << 3) + i13;
                                i4 = i7;
                                SyU8I syU8I = (SyU8I) objArr2[i14];
                                i6 = i11;
                                if (iArr[i14] != 1) {
                                    i5 = length;
                                } else {
                                    if (syU8I instanceof RYpepIW) {
                                        RYpepIW rYpepIW2 = (RYpepIW) syU8I;
                                        AAWjF6fH = rYpepIW2.HFMOOd6dn((r3o3BPOl) PoseTrack_ZdhyOTyW9.AAWjF6fH(rYpepIW2.ETXmI, pxeiaqk), pxeiaqk, Ads_z, rYpepIW2.AAWjF6fH);
                                    } else {
                                        AAWjF6fH = PoseTrack_ZdhyOTyW9.AAWjF6fH(syU8I.l844Z(), pxeiaqk);
                                    }
                                    i5 = length;
                                    i = (((i * 31) + System.identityHashCode(AAWjF6fH)) * 31) + Long.hashCode(AAWjF6fH.f6rOkeW);
                                }
                            } else {
                                i4 = i7;
                                i5 = length;
                                i6 = i11;
                            }
                            j >>= i6;
                            i13++;
                            i7 = i4;
                            i11 = i6;
                            length = i5;
                            Ads_z = false;
                        }
                        i2 = i7;
                        i3 = length;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        i2 = i7;
                        i3 = length;
                    }
                    if (i10 == i3) {
                        i7 = i;
                        break;
                    }
                    i10++;
                    i7 = i2;
                    length = i3;
                    Ads_z = false;
                }
            }
            i = i7;
            Object[] objArr3 = qLct9R1Ik.ADIKda;
            int i15 = qLct9R1Ik.QVd7WzeM;
            for (int i16 = 0; i16 < i15; i16++) {
                ((sIBPr) objArr3[i16]).f6rOkeW();
            }
            return i;
        } catch (Throwable th) {
            Object[] objArr4 = qLct9R1Ik.ADIKda;
            int i17 = qLct9R1Ik.QVd7WzeM;
            for (int i18 = 0; i18 < i17; i18++) {
                ((sIBPr) objArr4[i18]).f6rOkeW();
            }
            throw th;
        }
    }

    @Override // defpackage.ImoO6
    public final ImoO6 whjgU(long j) {
        return new r3o3BPOl(j);
    }
}
