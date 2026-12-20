package defpackage;

/* loaded from: classes2.dex */
public final class ow {
    public int AAWjF6fH;
    public final zv ADIKda;
    public int ETXmI;
    public final int HFMOOd6dn;
    public int K9OlLG;
    public int LyrUgTu;
    public int QVd7WzeM;
    public final int UgSSdblux;
    public double VqSO4Lt;
    public final float ezDzCv6;
    public final int f6rOkeW;
    public final float l844Z;
    public final int pCMOplmOO;
    public final float ul9uLJUM;
    public int wZgCypW;
    public final int whjgU;
    public int yzolvGg;

    public ow(int i, int i2, float f, float f2, int i3, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = i / i3;
        this.UgSSdblux = i / 400;
        int i4 = i / 65;
        this.HFMOOd6dn = i4;
        this.pCMOplmOO = i4 + i4;
        this.ADIKda = Ads_z ? new mv(this) : new hYcqyvGd(this);
    }

    public final void f6rOkeW(int i, int i2) {
        zv zvVar = this.ADIKda;
        zvVar.rj2oTU(i2);
        Object LjzdkTaiR = zvVar.LjzdkTaiR();
        Object LyrUgTu = zvVar.LyrUgTu();
        int i3 = this.QVd7WzeM;
        int i4 = this.whjgU;
        System.arraycopy(LjzdkTaiR, i * i4, LyrUgTu, i3 * i4, i2 * i4);
        this.QVd7WzeM += i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU() {
        int i;
        float f;
        int i2;
        double d;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int Ads_i8;
        long j;
        long j2;
        float f3 = this.ezDzCv6;
        float f4 = this.ul9uLJUM;
        double d2 = f3 / f4;
        int UI_i9 = this.QVd7WzeM;
        int i10 = this.f6rOkeW;
        int i11 = this.whjgU;
        zv zvVar = this.ADIKda;
        int i12 = 1;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i13 = this.AAWjF6fH;
            int i14 = this.pCMOplmOO;
            if (i13 >= i14) {
                int i15 = 0;
                while (true) {
                    int i16 = this.wZgCypW;
                    if (i16 > 0) {
                        int min = Math.min(i14, i16);
                        f6rOkeW(i15, min);
                        this.wZgCypW -= min;
                        i15 += min;
                        f = f4;
                        d = d2;
                        i3 = i14;
                    } else {
                        int i17 = i10 > 4000 ? i10 / 4000 : i12;
                        int i18 = this.HFMOOd6dn;
                        int i19 = this.UgSSdblux;
                        if (i11 != i12) {
                            i = i11;
                        } else if (i17 == i12) {
                            i2 = zvVar.ul9uLJUM(i15, i19, i18);
                            f = f4;
                            i = i12;
                            int i20 = !zvVar.UgSSdblux() ? this.K9OlLG : i2;
                            int DataModel_i21 = i15 + i20;
                            zvVar.AAWjF6fH();
                            this.K9OlLG = i2;
                            double d3 = i20;
                            d = d2;
                            int i22 = i20;
                            double d4 = this.VqSO4Lt;
                            if (d2 <= 1.0d) {
                                double d5 = d - 1.0d;
                                if (d >= 2.0d) {
                                    double d6 = (d3 / d5) + d4;
                                    i6 = (int) Math.round(d6);
                                    i5 = i22;
                                    this.VqSO4Lt = d6 - i6;
                                } else {
                                    i5 = i22;
                                    double d7 = (((2.0d - d) * d3) / d5) + d4;
                                    int round = (int) Math.round(d7);
                                    this.wZgCypW = round;
                                    this.VqSO4Lt = d7 - round;
                                    i6 = i5;
                                }
                                zvVar.rj2oTU(i6);
                                int i23 = i14;
                                int i24 = i6;
                                zvVar.QVd7WzeM(i24, i, this.QVd7WzeM, i15, DataModel_i21);
                                this.QVd7WzeM += i24;
                                i15 = i5 + i24 + i15;
                                i3 = i23;
                            } else {
                                int i25 = i14;
                                double d8 = 1.0d - d;
                                if (d < 0.5d) {
                                    double Ads_d9 = ((d3 * d) / d8) + d4;
                                    int round2 = (int) Math.round(Ads_d9);
                                    i3 = i25;
                                    this.VqSO4Lt = Ads_d9 - round2;
                                    i4 = round2;
                                } else {
                                    i3 = i25;
                                    double Graphics_d10 = ((((d + d) - 1.0d) * d3) / d8) + d4;
                                    int round3 = (int) Math.round(Graphics_d10);
                                    this.wZgCypW = round3;
                                    this.VqSO4Lt = Graphics_d10 - round3;
                                    i4 = i22;
                                }
                                int i26 = i22 + i4;
                                zvVar.rj2oTU(i26);
                                System.arraycopy(zvVar.LjzdkTaiR(), i15 * i, zvVar.LyrUgTu(), this.QVd7WzeM * i, i22 * i);
                                int i27 = i15;
                                zvVar.QVd7WzeM(i4, i, this.QVd7WzeM + i22, DataModel_i21, i27);
                                this.QVd7WzeM += i26;
                                i15 = i27 + i4;
                            }
                        } else {
                            i = i12;
                        }
                        zvVar.ETXmI(i15, i17);
                        f = f4;
                        int K9OlLG = zvVar.K9OlLG(i19 / i17, i18 / i17);
                        if (i17 != 1) {
                            int i28 = K9OlLG * i17;
                            int i29 = i17 * 4;
                            int i30 = i28 - i29;
                            if (i30 >= i19) {
                                i19 = i30;
                            }
                            int i31 = i28 + i29;
                            if (i31 <= i18) {
                                i18 = i31;
                            }
                            if (i == 1) {
                                i2 = zvVar.ul9uLJUM(i15, i19, i18);
                            } else {
                                zvVar.ETXmI(i15, 1);
                                i2 = zvVar.K9OlLG(i19, i18);
                            }
                        } else {
                            i2 = K9OlLG;
                        }
                        if (!zvVar.UgSSdblux()) {
                        }
                        int i212 = i15 + i20;
                        zvVar.AAWjF6fH();
                        this.K9OlLG = i2;
                        double d32 = i20;
                        d = d2;
                        int i222 = i20;
                        double d42 = this.VqSO4Lt;
                        if (d2 <= 1.0d) {
                        }
                    }
                    if (i15 + i3 > i13) {
                        break;
                    }
                    f4 = f;
                    d2 = d;
                    i14 = i3;
                    i12 = 1;
                }
                int i32 = this.AAWjF6fH - i15;
                System.arraycopy(zvVar.LjzdkTaiR(), i15 * i11, zvVar.LjzdkTaiR(), 0, i32 * i11);
                this.AAWjF6fH = i32;
                f2 = this.l844Z * f;
                if (f2 != 1.0f || this.QVd7WzeM == UI_i9) {
                }
                long j3 = (long) (i10 / f2);
                long j4 = i10;
                while (j3 != 0 && j4 != 0 && j3 % 2 == 0 && j4 % 2 == 0) {
                    j3 /= 2;
                    j4 /= 2;
                }
                int i33 = this.QVd7WzeM - UI_i9;
                zvVar.HFMOOd6dn(i33);
                System.arraycopy(zvVar.LyrUgTu(), UI_i9 * i11, zvVar.VqSO4Lt(), this.ETXmI * i11, i33 * i11);
                this.QVd7WzeM = UI_i9;
                this.ETXmI += i33;
                int i34 = 0;
                while (true) {
                    i7 = this.ETXmI - 1;
                    if (i34 >= i7) {
                        break;
                    }
                    while (true) {
                        Ads_i8 = this.yzolvGg + 1;
                        j = Ads_i8;
                        long j5 = j * j3;
                        j2 = this.LyrUgTu;
                        if (j5 <= j2 * j4) {
                            break;
                        }
                        zvVar.rj2oTU(1);
                        zvVar.wZgCypW(j4, j3, i34);
                        this.LyrUgTu++;
                        this.QVd7WzeM++;
                    }
                    this.yzolvGg = Ads_i8;
                    if (j == j4) {
                        this.yzolvGg = 0;
                        PoseTrack_ATPsxy9L.QsFrG(j2 == j3);
                        this.LyrUgTu = 0;
                    }
                    i34++;
                }
                if (i7 != 0) {
                    System.arraycopy(zvVar.VqSO4Lt(), i7 * i11, zvVar.VqSO4Lt(), 0, (this.ETXmI - i7) * i11);
                    this.ETXmI -= i7;
                    return;
                }
                return;
            }
        } else {
            f6rOkeW(0, this.AAWjF6fH);
            this.AAWjF6fH = 0;
        }
        f = f4;
        f2 = this.l844Z * f;
        if (f2 != 1.0f) {
        }
    }
}
