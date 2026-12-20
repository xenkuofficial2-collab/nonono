package defpackage;

/* loaded from: classes2.dex */
public final class g implements p {
    public int AAWjF6fH;
    public int ADIKda;
    public boolean HFMOOd6dn;
    public boolean QVd7WzeM;
    public boolean UgSSdblux;
    public final SEyNH f6rOkeW;
    public sn0 l844Z;
    public boolean pCMOplmOO;
    public int ul9uLJUM;
    public final tg0 whjgU = new tg0(10, new byte[10]);
    public int ezDzCv6 = 0;

    public g(SEyNH sEyNH) {
        this.f6rOkeW = sEyNH;
    }

    public final boolean ezDzCv6(xi0 xi0Var, byte[] bArr, int i) {
        int min = Math.min(xi0Var.wG8XtF(), i - this.ul9uLJUM);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            xi0Var.lfEweIeJ(min);
        } else {
            xi0Var.j8bBm6Bc(bArr, this.ul9uLJUM, min);
        }
        int i2 = this.ul9uLJUM + min;
        this.ul9uLJUM = i2;
        return i2 == i;
    }

    @Override // defpackage.p
    public final void f6rOkeW(sn0 sn0Var, eDfWaj edfwaj, SkK71T skK71T) {
        this.l844Z = sn0Var;
        this.f6rOkeW.l844Z(edfwaj, skK71T);
    }

    @Override // defpackage.p
    public final void ul9uLJUM() {
        this.ezDzCv6 = 0;
        this.ul9uLJUM = 0;
        this.pCMOplmOO = false;
        this.f6rOkeW.f6rOkeW();
    }

    @Override // defpackage.p
    public final void whjgU(int i, xi0 xi0Var) {
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        long j3;
        this.l844Z.getClass();
        int i5 = i & 1;
        SEyNH sEyNH = this.f6rOkeW;
        int i6 = 0;
        int i7 = -1;
        int Ads_i8 = 2;
        if (i5 != 0) {
            int UI_i9 = this.ezDzCv6;
            if (UI_i9 != 0 && UI_i9 != 1) {
                if (UI_i9 != 2) {
                    int i10 = this.AAWjF6fH;
                    if (i10 != -1) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 48);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i10);
                        sb.append(" more bytes");
                        EffectDef_ZbzY8.EdgpIq(sb.toString());
                    }
                    sEyNH.ezDzCv6();
                } else {
                    EffectDef_ZbzY8.EdgpIq("Unexpected start indicator reading extended header");
                }
            }
            if (xi0Var.ezDzCv6 == 0) {
                sEyNH.yzolvGg();
            }
            this.ezDzCv6 = 1;
            this.ul9uLJUM = 0;
        }
        int i11 = i;
        while (xi0Var.wG8XtF() > 0) {
            int i12 = this.ezDzCv6;
            if (i12 != 0) {
                tg0 tg0Var = this.whjgU;
                if (i12 != 1) {
                    if (i12 != Ads_i8) {
                        int wG8XtF = xi0Var.wG8XtF();
                        int i13 = this.AAWjF6fH;
                        int i14 = i13 == i7 ? i6 : wG8XtF - i13;
                        if (i14 > 0) {
                            wG8XtF -= i14;
                            xi0Var.YjE2wtb2(xi0Var.whjgU + wG8XtF);
                        }
                        sEyNH.whjgU(xi0Var);
                        int i15 = this.AAWjF6fH;
                        if (i15 != i7) {
                            int i16 = i15 - wG8XtF;
                            this.AAWjF6fH = i16;
                            if (i16 == 0) {
                                sEyNH.ezDzCv6();
                                this.ezDzCv6 = 1;
                                this.ul9uLJUM = i6;
                            }
                        }
                    } else {
                        if (ezDzCv6(xi0Var, tg0Var.f6rOkeW, Math.min(10, this.ADIKda)) && ezDzCv6(xi0Var, null, this.ADIKda)) {
                            tg0Var.ul9uLJUM(i6);
                            if (this.UgSSdblux) {
                                tg0Var.UgSSdblux(4);
                                long pCMOplmOO = tg0Var.pCMOplmOO(3);
                                tg0Var.UgSSdblux(1);
                                int pCMOplmOO2 = tg0Var.pCMOplmOO(15) << 15;
                                tg0Var.UgSSdblux(1);
                                long pCMOplmOO3 = tg0Var.pCMOplmOO(15);
                                tg0Var.UgSSdblux(1);
                                if (this.pCMOplmOO || !this.HFMOOd6dn) {
                                    j2 = pCMOplmOO3;
                                    j3 = pCMOplmOO;
                                } else {
                                    tg0Var.UgSSdblux(4);
                                    j3 = pCMOplmOO;
                                    tg0Var.UgSSdblux(1);
                                    int pCMOplmOO4 = tg0Var.pCMOplmOO(15) << 15;
                                    tg0Var.UgSSdblux(1);
                                    j2 = pCMOplmOO3;
                                    long pCMOplmOO5 = tg0Var.pCMOplmOO(15);
                                    tg0Var.UgSSdblux(1);
                                    this.l844Z.ezDzCv6(pCMOplmOO5 | pCMOplmOO4 | (tg0Var.pCMOplmOO(3) << 30));
                                    this.pCMOplmOO = true;
                                }
                                j = this.l844Z.ezDzCv6((j3 << 30) | pCMOplmOO2 | j2);
                            } else {
                                j = -9223372036854775807L;
                            }
                            i11 |= true != this.QVd7WzeM ? 0 : 4;
                            sEyNH.ul9uLJUM(i11, j);
                            this.ezDzCv6 = 3;
                            this.ul9uLJUM = 0;
                            i6 = 0;
                            i7 = -1;
                            Ads_i8 = 2;
                        }
                    }
                    i2 = i6;
                    i3 = i7;
                } else {
                    i2 = i6;
                    if (ezDzCv6(xi0Var, tg0Var.f6rOkeW, 9)) {
                        tg0Var.ul9uLJUM(i2);
                        int pCMOplmOO6 = tg0Var.pCMOplmOO(24);
                        if (pCMOplmOO6 != 1) {
                            cJndfciT.u7AVZt5("Unexpected start code prefix: ", pCMOplmOO6, new StringBuilder(String.valueOf(pCMOplmOO6).length() + 30));
                            i3 = -1;
                            this.AAWjF6fH = -1;
                            i4 = 0;
                            Ads_i8 = 2;
                        } else {
                            tg0Var.UgSSdblux(8);
                            int pCMOplmOO7 = tg0Var.pCMOplmOO(16);
                            tg0Var.UgSSdblux(5);
                            this.QVd7WzeM = tg0Var.HFMOOd6dn();
                            Ads_i8 = 2;
                            tg0Var.UgSSdblux(2);
                            this.UgSSdblux = tg0Var.HFMOOd6dn();
                            this.HFMOOd6dn = tg0Var.HFMOOd6dn();
                            tg0Var.UgSSdblux(6);
                            int pCMOplmOO8 = tg0Var.pCMOplmOO(8);
                            this.ADIKda = pCMOplmOO8;
                            if (pCMOplmOO7 == 0) {
                                this.AAWjF6fH = -1;
                                i4 = 2;
                                i3 = -1;
                            } else {
                                int i17 = (pCMOplmOO7 - 3) - pCMOplmOO8;
                                this.AAWjF6fH = i17;
                                if (i17 < 0) {
                                    cJndfciT.u7AVZt5("Found negative packet payload size: ", i17, new StringBuilder(String.valueOf(i17).length() + 36));
                                    i3 = -1;
                                    this.AAWjF6fH = -1;
                                } else {
                                    i3 = -1;
                                }
                                i4 = 2;
                            }
                        }
                        this.ezDzCv6 = i4;
                        i2 = 0;
                        this.ul9uLJUM = 0;
                    } else {
                        i3 = -1;
                        Ads_i8 = 2;
                    }
                }
            } else {
                i2 = i6;
                i3 = i7;
                xi0Var.lfEweIeJ(xi0Var.wG8XtF());
            }
            i7 = i3;
            i6 = i2;
        }
    }
}
