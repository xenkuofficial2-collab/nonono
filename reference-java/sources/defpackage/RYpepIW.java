package defpackage;

/* loaded from: classes.dex */
public final class RYpepIW extends DjU2dy5 implements de0C1i {
    public final OeH2scV0n AAWjF6fH;
    public r3o3BPOl ETXmI = new r3o3BPOl(PoseTrack_ZdhyOTyW9.QVd7WzeM().HFMOOd6dn());
    public final MQJI7Wx QVd7WzeM;

    public RYpepIW(OeH2scV0n oeH2scV0n, MQJI7Wx mQJI7Wx) {
        this.AAWjF6fH = oeH2scV0n;
        this.QVd7WzeM = mQJI7Wx;
    }

    public final r3o3BPOl ADIKda() {
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        return HFMOOd6dn((r3o3BPOl) PoseTrack_ZdhyOTyW9.AAWjF6fH(this.ETXmI, QVd7WzeM), QVd7WzeM, false, this.AAWjF6fH);
    }

    public final r3o3BPOl HFMOOd6dn(r3o3BPOl r3o3bpol, pXEiAqk pxeiaqk, boolean Ads_z, OeH2scV0n oeH2scV0n) {
        vu2EyTO qLct9R1Ik;
        r3o3BPOl r3o3bpol2;
        MQJI7Wx mQJI7Wx;
        int i;
        if (r3o3bpol.ezDzCv6(this, pxeiaqk)) {
            if (Ads_z) {
                qLct9R1Ik = EffectDef_lpDEzQ097.qLct9R1Ik();
                Object[] objArr = qLct9R1Ik.ADIKda;
                int i2 = qLct9R1Ik.QVd7WzeM;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((sIBPr) objArr[i3]).whjgU();
                }
                try {
                    MnV6U717 mnV6U717 = r3o3bpol.l844Z;
                    GLRender_lv1 lv1Var = jvggMH0.f6rOkeW;
                    enDRTPl endrtpl = (enDRTPl) lv1Var.get();
                    if (endrtpl == null) {
                        endrtpl = new enDRTPl();
                        lv1Var.j8bBm6Bc(endrtpl);
                    }
                    int i4 = endrtpl.f6rOkeW;
                    Object[] objArr2 = mnV6U717.whjgU;
                    int[] iArr = mnV6U717.ezDzCv6;
                    long[] jArr = mnV6U717.f6rOkeW;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int Ads_i8 = 0;
                                while (Ads_i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int UI_i9 = (i5 << 3) + Ads_i8;
                                        SyU8I syU8I = (SyU8I) objArr2[UI_i9];
                                        i = i6;
                                        endrtpl.f6rOkeW = i4 + iArr[UI_i9];
                                        dLG4I l844Z = pxeiaqk.l844Z();
                                        if (l844Z != null) {
                                            l844Z.invoke(syU8I);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    Ads_i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                        }
                    }
                    endrtpl.f6rOkeW = i4;
                    Object[] objArr3 = qLct9R1Ik.ADIKda;
                    int i10 = qLct9R1Ik.QVd7WzeM;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((sIBPr) objArr3[i11]).f6rOkeW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return r3o3bpol;
        }
        MnV6U717 mnV6U7172 = new MnV6U717();
        GLRender_lv1 lv1Var2 = jvggMH0.f6rOkeW;
        enDRTPl endrtpl2 = (enDRTPl) lv1Var2.get();
        if (endrtpl2 == null) {
            endrtpl2 = new enDRTPl();
            lv1Var2.j8bBm6Bc(endrtpl2);
        }
        int i12 = endrtpl2.f6rOkeW;
        qLct9R1Ik = EffectDef_lpDEzQ097.qLct9R1Ik();
        Object[] objArr4 = qLct9R1Ik.ADIKda;
        int i13 = qLct9R1Ik.QVd7WzeM;
        for (int i14 = 0; i14 < i13; i14++) {
            ((sIBPr) objArr4[i14]).whjgU();
        }
        try {
            endrtpl2.f6rOkeW = i12 + 1;
            Object nccOKIk2y = Graphics_eUIIUBuip.nccOKIk2y(oeH2scV0n, new fnXdGT(this, endrtpl2, mnV6U7172, i12, 1));
            endrtpl2.f6rOkeW = i12;
            Object[] objArr5 = qLct9R1Ik.ADIKda;
            int i15 = qLct9R1Ik.QVd7WzeM;
            for (int i16 = 0; i16 < i15; i16++) {
                ((sIBPr) objArr5[i16]).f6rOkeW();
            }
            Object obj = PoseTrack_ZdhyOTyW9.ezDzCv6;
            synchronized (obj) {
                try {
                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                    Object obj2 = r3o3bpol.UgSSdblux;
                    if (obj2 == r3o3BPOl.pCMOplmOO || (mQJI7Wx = this.QVd7WzeM) == null || !mQJI7Wx.UgSSdblux(nccOKIk2y, obj2)) {
                        r3o3BPOl r3o3bpol3 = this.ETXmI;
                        synchronized (obj) {
                            ImoO6 yzolvGg = PoseTrack_ZdhyOTyW9.yzolvGg(r3o3bpol3, this);
                            yzolvGg.f6rOkeW(r3o3bpol3);
                            yzolvGg.f6rOkeW = QVd7WzeM.HFMOOd6dn();
                            r3o3bpol2 = (r3o3BPOl) yzolvGg;
                            r3o3bpol2.l844Z = mnV6U7172;
                            r3o3bpol2.HFMOOd6dn = r3o3bpol2.ul9uLJUM(this, QVd7WzeM);
                            r3o3bpol2.UgSSdblux = nccOKIk2y;
                        }
                        return r3o3bpol2;
                    }
                    r3o3bpol.l844Z = mnV6U7172;
                    r3o3bpol.HFMOOd6dn = r3o3bpol.ul9uLJUM(this, QVd7WzeM);
                    r3o3bpol2 = r3o3bpol;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            enDRTPl endrtpl3 = (enDRTPl) jvggMH0.f6rOkeW.get();
            if (endrtpl3 == null || endrtpl3.f6rOkeW != 0) {
                return r3o3bpol2;
            }
            PoseTrack_ZdhyOTyW9.QVd7WzeM().yzolvGg();
            synchronized (obj) {
                pXEiAqk QVd7WzeM2 = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                r3o3bpol2.ezDzCv6 = QVd7WzeM2.HFMOOd6dn();
                r3o3bpol2.ul9uLJUM = QVd7WzeM2.pCMOplmOO();
                return r3o3bpol2;
            }
        } finally {
            Object[] objArr6 = qLct9R1Ik.ADIKda;
            int i17 = qLct9R1Ik.QVd7WzeM;
            for (int i18 = 0; i18 < i17; i18++) {
                ((sIBPr) objArr6[i18]).f6rOkeW();
            }
        }
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        dLG4I l844Z = PoseTrack_ZdhyOTyW9.QVd7WzeM().l844Z();
        if (l844Z != null) {
            l844Z.invoke(this);
        }
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        return HFMOOd6dn((r3o3BPOl) PoseTrack_ZdhyOTyW9.AAWjF6fH(this.ETXmI, QVd7WzeM), QVd7WzeM, true, this.AAWjF6fH).UgSSdblux;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.ETXmI;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.ETXmI = (r3o3BPOl) imoO6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        r3o3BPOl r3o3bpol = (r3o3BPOl) PoseTrack_ZdhyOTyW9.ADIKda(this.ETXmI);
        sb.append(r3o3bpol.ezDzCv6(this, PoseTrack_ZdhyOTyW9.QVd7WzeM()) ? String.valueOf(r3o3bpol.UgSSdblux) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
