package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class rKDzJOU {
    public int AAWjF6fH;
    public MnV6U717 ezDzCv6;
    public final dLG4I f6rOkeW;
    public Object whjgU;
    public int ul9uLJUM = -1;
    public final J0ipPBO l844Z = UI_s6jImW7A.pCMOplmOO();
    public final J0ipPBO UgSSdblux = new J0ipPBO();
    public final Kbp5XgXS7 HFMOOd6dn = new Kbp5XgXS7();
    public final vu2EyTO pCMOplmOO = new vu2EyTO(new RYpepIW[16]);
    public final sIBPr ADIKda = new sIBPr(1, this);
    public final J0ipPBO QVd7WzeM = UI_s6jImW7A.pCMOplmOO();
    public final HashMap ETXmI = new HashMap();

    public rKDzJOU(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    public final void ezDzCv6(Object obj, int i, Object obj2, MnV6U717 mnV6U717) {
        int i2;
        if (this.AAWjF6fH > 0) {
            return;
        }
        int ezDzCv6 = mnV6U717.ezDzCv6(obj);
        if (ezDzCv6 < 0) {
            ezDzCv6 = ~ezDzCv6;
            i2 = -1;
        } else {
            i2 = mnV6U717.ezDzCv6[ezDzCv6];
        }
        mnV6U717.whjgU[ezDzCv6] = obj;
        mnV6U717.ezDzCv6[ezDzCv6] = i;
        if ((obj instanceof RYpepIW) && i2 != i) {
            r3o3BPOl ADIKda = ((RYpepIW) obj).ADIKda();
            this.ETXmI.put(obj, ADIKda.UgSSdblux);
            MnV6U717 mnV6U7172 = ADIKda.l844Z;
            J0ipPBO j0ipPBO = this.QVd7WzeM;
            UI_s6jImW7A.VqSO4Lt(j0ipPBO, obj);
            Object[] objArr = mnV6U7172.whjgU;
            long[] jArr = mnV6U7172.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                SyU8I syU8I = (SyU8I) objArr[(i3 << 3) + i5];
                                if (syU8I instanceof DjU2dy5) {
                                    ((DjU2dy5) syU8I).ul9uLJUM(2);
                                }
                                UI_s6jImW7A.UgSSdblux(j0ipPBO, syU8I, obj);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        }
                    }
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof DjU2dy5) {
                ((DjU2dy5) obj).ul9uLJUM(2);
            }
            UI_s6jImW7A.UgSSdblux(this.l844Z, obj, obj2);
        }
    }

    public final void f6rOkeW(Object obj, PoseTrack_XWtVkYo xWtVkYo, OeH2scV0n oeH2scV0n) {
        boolean Ads_z;
        int i;
        int i2;
        Object obj2 = this.whjgU;
        MnV6U717 mnV6U717 = this.ezDzCv6;
        int i3 = this.ul9uLJUM;
        this.whjgU = obj;
        this.ezDzCv6 = (MnV6U717) this.UgSSdblux.HFMOOd6dn(obj);
        if (this.ul9uLJUM == -1) {
            this.ul9uLJUM = Long.hashCode(PoseTrack_ZdhyOTyW9.QVd7WzeM().HFMOOd6dn());
        }
        sIBPr sibpr = this.ADIKda;
        vu2EyTO qLct9R1Ik = EffectDef_lpDEzQ097.qLct9R1Ik();
        boolean z2 = true;
        try {
            qLct9R1Ik.ezDzCv6(sibpr);
            Graphics_eUIIUBuip.nccOKIk2y(oeH2scV0n, xWtVkYo);
            qLct9R1Ik.yzolvGg(qLct9R1Ik.QVd7WzeM - 1);
            Object obj3 = this.whjgU;
            obj3.getClass();
            int i4 = this.ul9uLJUM;
            MnV6U717 mnV6U7172 = this.ezDzCv6;
            if (mnV6U7172 != null) {
                long[] jArr = mnV6U7172.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            Ads_z = z2;
                            int Ads_i8 = 0;
                            while (Ads_i8 < i7) {
                                if ((j & 255) < 128) {
                                    int UI_i9 = (i5 << 3) + Ads_i8;
                                    i2 = i6;
                                    Object obj4 = mnV6U7172.whjgU[UI_i9];
                                    i = Ads_i8;
                                    boolean z3 = mnV6U7172.ezDzCv6[UI_i9] != i4 ? Ads_z : false;
                                    if (z3) {
                                        ul9uLJUM(obj3, obj4);
                                    }
                                    if (z3) {
                                        mnV6U7172.HFMOOd6dn(UI_i9);
                                    }
                                } else {
                                    i = Ads_i8;
                                    i2 = i6;
                                }
                                j >>= i2;
                                Ads_i8 = i + 1;
                                i6 = i2;
                            }
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            Ads_z = z2;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        z2 = Ads_z;
                    }
                }
            }
            this.whjgU = obj2;
            this.ezDzCv6 = mnV6U717;
            this.ul9uLJUM = i3;
        } catch (Throwable th) {
            qLct9R1Ik.yzolvGg(qLct9R1Ik.QVd7WzeM - 1);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l844Z() {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        boolean Ads_z;
        long j3;
        J0ipPBO j0ipPBO = this.UgSSdblux;
        long[] jArr3 = j0ipPBO.f6rOkeW;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j4 = jArr3[i2];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j4 & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        c = c2;
                        Object obj = j0ipPBO.whjgU[i6];
                        j2 = j5;
                        MnV6U717 mnV6U717 = (MnV6U717) j0ipPBO.ezDzCv6[i6];
                        obj.getClass();
                        boolean LjzdkTaiR = ((bbtW6mww) obj).LjzdkTaiR();
                        if (!LjzdkTaiR) {
                            Object[] objArr = mnV6U717.whjgU;
                            int[] iArr = mnV6U717.ezDzCv6;
                            long[] jArr4 = mnV6U717.f6rOkeW;
                            int i7 = i3;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j4;
                                int Ads_i8 = 0;
                                while (true) {
                                    long j6 = jArr4[Ads_i8];
                                    long[] jArr5 = jArr4;
                                    Ads_z = LjzdkTaiR;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int UI_i9 = 8 - ((~(Ads_i8 - length2)) >>> 31);
                                        for (int i10 = 0; i10 < UI_i9; i10++) {
                                            if ((j6 & 255) < 128) {
                                                int i11 = (Ads_i8 << 3) + i10;
                                                j3 = j6;
                                                Object obj2 = objArr[i11];
                                                int i12 = iArr[i11];
                                                ul9uLJUM(obj, obj2);
                                            } else {
                                                j3 = j6;
                                            }
                                            j6 = j3 >> i7;
                                        }
                                        if (UI_i9 != i7) {
                                            break;
                                        }
                                    }
                                    if (Ads_i8 == length2) {
                                        break;
                                    }
                                    Ads_i8++;
                                    LjzdkTaiR = Ads_z;
                                    jArr4 = jArr5;
                                    i7 = 8;
                                }
                                if (!Ads_z) {
                                    j0ipPBO.ETXmI(i6);
                                }
                                i = 8;
                            }
                        }
                        jArr2 = jArr3;
                        j = j4;
                        Ads_z = LjzdkTaiR;
                        if (!Ads_z) {
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i3;
                    }
                    i5++;
                    i3 = i;
                    j4 = j >> i;
                    c2 = c;
                    j5 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i4 != i3) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            jArr3 = jArr;
        }
    }

    public final void ul9uLJUM(Object obj, Object obj2) {
        J0ipPBO j0ipPBO = this.l844Z;
        UI_s6jImW7A.K9OlLG(j0ipPBO, obj2, obj);
        if (!(obj2 instanceof RYpepIW) || j0ipPBO.ezDzCv6(obj2)) {
            return;
        }
        UI_s6jImW7A.VqSO4Lt(this.QVd7WzeM, obj2);
        this.ETXmI.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:273:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x053f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean whjgU(Set set) {
        char c;
        long j;
        boolean Ads_z;
        Iterator it;
        Object HFMOOd6dn;
        int i;
        Object HFMOOd6dn2;
        Object[] objArr;
        long[] jArr;
        Iterator it2;
        int i2;
        Object[] objArr2;
        long j2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i3;
        Object[] objArr5;
        int i4;
        int i5;
        int i6;
        MnV6U717 mnV6U717;
        long[] jArr3;
        Graphics_yhKfRoIU yhkfroiu;
        Object[] objArr6;
        J0ipPBO j0ipPBO;
        HashMap hashMap;
        long[] jArr4;
        Graphics_yhKfRoIU yhkfroiu2;
        Object[] objArr7;
        J0ipPBO j0ipPBO2;
        HashMap hashMap2;
        int i7;
        int Ads_i8;
        int UI_i9;
        long j3;
        int i10;
        Object HFMOOd6dn3;
        HashMap hashMap3;
        Object[] objArr8;
        J0ipPBO j0ipPBO3;
        HashMap hashMap4;
        int i11;
        int i12;
        long j4;
        int i13;
        long[] jArr5;
        long[] jArr6;
        Graphics_yhKfRoIU yhkfroiu3 = Graphics_yhKfRoIU.nccOKIk2y;
        boolean z2 = set instanceof VBnGb;
        vu2EyTO vu2eyto = this.pCMOplmOO;
        int i14 = 8;
        J0ipPBO j0ipPBO4 = this.QVd7WzeM;
        HashMap hashMap5 = this.ETXmI;
        J0ipPBO j0ipPBO5 = this.l844Z;
        Kbp5XgXS7 kbp5XgXS7 = this.HFMOOd6dn;
        if (z2) {
            Kbp5XgXS7 kbp5XgXS72 = ((VBnGb) set).ADIKda;
            Object[] objArr9 = kbp5XgXS72.whjgU;
            long[] jArr7 = kbp5XgXS72.f6rOkeW;
            c = 7;
            int length = jArr7.length - 2;
            if (length >= 0) {
                int i15 = 0;
                Ads_z = false;
                j = -9187201950435737472L;
                while (true) {
                    long j5 = jArr7[i15];
                    int i16 = i15;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j5 & 255) < 128) {
                                int i19 = i14;
                                Object obj = objArr9[(i16 << 3) + i18];
                                jArr4 = jArr7;
                                if (obj instanceof DjU2dy5) {
                                    yhkfroiu2 = yhkfroiu3;
                                    if (!((DjU2dy5) obj).ezDzCv6(2)) {
                                        objArr7 = objArr9;
                                        j0ipPBO2 = j0ipPBO4;
                                        hashMap2 = hashMap5;
                                        i7 = length;
                                        Ads_i8 = i17;
                                        UI_i9 = i18;
                                        j3 = j5;
                                        i10 = 8;
                                    }
                                } else {
                                    yhkfroiu2 = yhkfroiu3;
                                }
                                if (!j0ipPBO4.ezDzCv6(obj) || (HFMOOd6dn3 = j0ipPBO4.HFMOOd6dn(obj)) == null) {
                                    objArr7 = objArr9;
                                    j0ipPBO2 = j0ipPBO4;
                                    hashMap2 = hashMap5;
                                    i7 = length;
                                    Ads_i8 = i17;
                                    UI_i9 = i18;
                                    j3 = j5;
                                } else if (HFMOOd6dn3 instanceof Kbp5XgXS7) {
                                    Kbp5XgXS7 kbp5XgXS73 = (Kbp5XgXS7) HFMOOd6dn3;
                                    Object[] objArr10 = kbp5XgXS73.whjgU;
                                    long[] jArr8 = kbp5XgXS73.f6rOkeW;
                                    int length2 = jArr8.length - 2;
                                    if (length2 >= 0) {
                                        UI_i9 = i18;
                                        boolean z3 = Ads_z;
                                        int i20 = 0;
                                        while (true) {
                                            long j6 = jArr8[i20];
                                            j3 = j5;
                                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int DataModel_i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                int i22 = 0;
                                                while (i22 < DataModel_i21) {
                                                    if ((j6 & 255) < 128) {
                                                        objArr8 = objArr9;
                                                        RYpepIW rYpepIW = (RYpepIW) objArr10[(i20 << 3) + i22];
                                                        rYpepIW.getClass();
                                                        j4 = j6;
                                                        Object obj2 = hashMap5.get(rYpepIW);
                                                        MQJI7Wx mQJI7Wx = rYpepIW.QVd7WzeM;
                                                        if (mQJI7Wx == null) {
                                                            mQJI7Wx = yhkfroiu2;
                                                        }
                                                        i13 = i22;
                                                        if (mQJI7Wx.UgSSdblux(rYpepIW.ADIKda().UgSSdblux, obj2)) {
                                                            j0ipPBO3 = j0ipPBO4;
                                                            hashMap4 = hashMap5;
                                                            i11 = length;
                                                            i12 = i17;
                                                            vu2eyto.ezDzCv6(rYpepIW);
                                                        } else {
                                                            Object HFMOOd6dn4 = j0ipPBO5.HFMOOd6dn(rYpepIW);
                                                            if (HFMOOd6dn4 != null) {
                                                                if (HFMOOd6dn4 instanceof Kbp5XgXS7) {
                                                                    Kbp5XgXS7 kbp5XgXS74 = (Kbp5XgXS7) HFMOOd6dn4;
                                                                    Object[] objArr11 = kbp5XgXS74.whjgU;
                                                                    long[] jArr9 = kbp5XgXS74.f6rOkeW;
                                                                    int length3 = jArr9.length - 2;
                                                                    if (length3 >= 0) {
                                                                        i11 = length;
                                                                        i12 = i17;
                                                                        int i23 = 0;
                                                                        while (true) {
                                                                            long j7 = jArr9[i23];
                                                                            j0ipPBO3 = j0ipPBO4;
                                                                            hashMap4 = hashMap5;
                                                                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                                                                int i25 = 0;
                                                                                while (i25 < i24) {
                                                                                    if ((j7 & 255) < 128) {
                                                                                        jArr6 = jArr9;
                                                                                        kbp5XgXS7.f6rOkeW(objArr11[(i23 << 3) + i25]);
                                                                                        z3 = true;
                                                                                    } else {
                                                                                        jArr6 = jArr9;
                                                                                    }
                                                                                    j7 >>= i19;
                                                                                    i25++;
                                                                                    jArr9 = jArr6;
                                                                                }
                                                                                jArr5 = jArr9;
                                                                                if (i24 != i19) {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                jArr5 = jArr9;
                                                                            }
                                                                            if (i23 == length3) {
                                                                                break;
                                                                            }
                                                                            i23++;
                                                                            j0ipPBO4 = j0ipPBO3;
                                                                            hashMap5 = hashMap4;
                                                                            jArr9 = jArr5;
                                                                            i19 = 8;
                                                                        }
                                                                    }
                                                                } else {
                                                                    j0ipPBO3 = j0ipPBO4;
                                                                    hashMap4 = hashMap5;
                                                                    i11 = length;
                                                                    i12 = i17;
                                                                    kbp5XgXS7.f6rOkeW(HFMOOd6dn4);
                                                                    z3 = true;
                                                                }
                                                            }
                                                            j0ipPBO3 = j0ipPBO4;
                                                            hashMap4 = hashMap5;
                                                            i11 = length;
                                                            i12 = i17;
                                                        }
                                                    } else {
                                                        objArr8 = objArr9;
                                                        j0ipPBO3 = j0ipPBO4;
                                                        hashMap4 = hashMap5;
                                                        i11 = length;
                                                        i12 = i17;
                                                        j4 = j6;
                                                        i13 = i22;
                                                    }
                                                    j6 = j4 >> 8;
                                                    i22 = i13 + 1;
                                                    i19 = 8;
                                                    objArr9 = objArr8;
                                                    length = i11;
                                                    i17 = i12;
                                                    j0ipPBO4 = j0ipPBO3;
                                                    hashMap5 = hashMap4;
                                                }
                                                objArr7 = objArr9;
                                                j0ipPBO2 = j0ipPBO4;
                                                hashMap3 = hashMap5;
                                                i7 = length;
                                                Ads_i8 = i17;
                                                if (DataModel_i21 != i19) {
                                                    break;
                                                }
                                            } else {
                                                objArr7 = objArr9;
                                                j0ipPBO2 = j0ipPBO4;
                                                hashMap3 = hashMap5;
                                                i7 = length;
                                                Ads_i8 = i17;
                                            }
                                            if (i20 == length2) {
                                                break;
                                            }
                                            i20++;
                                            j5 = j3;
                                            objArr9 = objArr7;
                                            length = i7;
                                            i17 = Ads_i8;
                                            j0ipPBO4 = j0ipPBO2;
                                            hashMap5 = hashMap3;
                                            i19 = 8;
                                        }
                                        Ads_z = z3;
                                    } else {
                                        objArr7 = objArr9;
                                        j0ipPBO2 = j0ipPBO4;
                                        hashMap3 = hashMap5;
                                        i7 = length;
                                        Ads_i8 = i17;
                                        UI_i9 = i18;
                                        j3 = j5;
                                    }
                                    hashMap2 = hashMap3;
                                } else {
                                    objArr7 = objArr9;
                                    j0ipPBO2 = j0ipPBO4;
                                    i7 = length;
                                    Ads_i8 = i17;
                                    UI_i9 = i18;
                                    j3 = j5;
                                    RYpepIW rYpepIW2 = (RYpepIW) HFMOOd6dn3;
                                    hashMap2 = hashMap5;
                                    Object obj3 = hashMap2.get(rYpepIW2);
                                    MQJI7Wx mQJI7Wx2 = rYpepIW2.QVd7WzeM;
                                    if (mQJI7Wx2 == null) {
                                        mQJI7Wx2 = yhkfroiu2;
                                    }
                                    if (mQJI7Wx2.UgSSdblux(rYpepIW2.ADIKda().UgSSdblux, obj3)) {
                                        vu2eyto.ezDzCv6(rYpepIW2);
                                    } else {
                                        Object HFMOOd6dn5 = j0ipPBO5.HFMOOd6dn(rYpepIW2);
                                        if (HFMOOd6dn5 != null) {
                                            if (HFMOOd6dn5 instanceof Kbp5XgXS7) {
                                                Kbp5XgXS7 kbp5XgXS75 = (Kbp5XgXS7) HFMOOd6dn5;
                                                Object[] objArr12 = kbp5XgXS75.whjgU;
                                                long[] jArr10 = kbp5XgXS75.f6rOkeW;
                                                int length4 = jArr10.length - 2;
                                                if (length4 >= 0) {
                                                    int i26 = 0;
                                                    while (true) {
                                                        long j8 = jArr10[i26];
                                                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                                                            for (int i28 = 0; i28 < i27; i28++) {
                                                                if ((j8 & 255) < 128) {
                                                                    kbp5XgXS7.f6rOkeW(objArr12[(i26 << 3) + i28]);
                                                                    Ads_z = true;
                                                                }
                                                                j8 >>= 8;
                                                            }
                                                            if (i27 != 8) {
                                                                break;
                                                            }
                                                        }
                                                        if (i26 == length4) {
                                                            break;
                                                        }
                                                        i26++;
                                                    }
                                                }
                                            } else {
                                                kbp5XgXS7.f6rOkeW(HFMOOd6dn5);
                                                Ads_z = true;
                                            }
                                        }
                                    }
                                }
                                Object HFMOOd6dn6 = j0ipPBO5.HFMOOd6dn(obj);
                                if (HFMOOd6dn6 != null) {
                                    if (HFMOOd6dn6 instanceof Kbp5XgXS7) {
                                        Kbp5XgXS7 kbp5XgXS76 = (Kbp5XgXS7) HFMOOd6dn6;
                                        Object[] objArr13 = kbp5XgXS76.whjgU;
                                        long[] jArr11 = kbp5XgXS76.f6rOkeW;
                                        int length5 = jArr11.length - 2;
                                        if (length5 >= 0) {
                                            int i29 = 0;
                                            while (true) {
                                                long j9 = jArr11[i29];
                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i30 = 8 - ((~(i29 - length5)) >>> 31);
                                                    for (int i31 = 0; i31 < i30; i31++) {
                                                        if ((j9 & 255) < 128) {
                                                            kbp5XgXS7.f6rOkeW(objArr13[(i29 << 3) + i31]);
                                                            Ads_z = true;
                                                        }
                                                        j9 >>= 8;
                                                    }
                                                    if (i30 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i29 == length5) {
                                                    break;
                                                }
                                                i29++;
                                            }
                                        }
                                    } else {
                                        kbp5XgXS7.f6rOkeW(HFMOOd6dn6);
                                        Ads_z = true;
                                    }
                                }
                                i10 = 8;
                            } else {
                                jArr4 = jArr7;
                                yhkfroiu2 = yhkfroiu3;
                                objArr7 = objArr9;
                                j0ipPBO2 = j0ipPBO4;
                                hashMap2 = hashMap5;
                                i7 = length;
                                Ads_i8 = i17;
                                UI_i9 = i18;
                                j3 = j5;
                                i10 = i14;
                            }
                            i18 = UI_i9 + 1;
                            i14 = i10;
                            jArr7 = jArr4;
                            objArr9 = objArr7;
                            length = i7;
                            i17 = Ads_i8;
                            j5 = j3 >> i10;
                            j0ipPBO4 = j0ipPBO2;
                            hashMap5 = hashMap2;
                            yhkfroiu3 = yhkfroiu2;
                        }
                        jArr3 = jArr7;
                        yhkfroiu = yhkfroiu3;
                        objArr6 = objArr9;
                        j0ipPBO = j0ipPBO4;
                        hashMap = hashMap5;
                        int i32 = length;
                        if (i17 != i14) {
                            break;
                        }
                        length = i32;
                    } else {
                        jArr3 = jArr7;
                        yhkfroiu = yhkfroiu3;
                        objArr6 = objArr9;
                        j0ipPBO = j0ipPBO4;
                        hashMap = hashMap5;
                    }
                    if (i16 == length) {
                        break;
                    }
                    i15 = i16 + 1;
                    hashMap5 = hashMap;
                    jArr7 = jArr3;
                    yhkfroiu3 = yhkfroiu;
                    objArr9 = objArr6;
                    j0ipPBO4 = j0ipPBO;
                    i14 = 8;
                }
            } else {
                j = -9187201950435737472L;
                Ads_z = false;
            }
        } else {
            J0ipPBO j0ipPBO6 = j0ipPBO4;
            c = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            Ads_z = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof DjU2dy5) || ((DjU2dy5) next).ezDzCv6(2)) {
                    J0ipPBO j0ipPBO7 = j0ipPBO6;
                    if (j0ipPBO7.ezDzCv6(next) && (HFMOOd6dn2 = j0ipPBO7.HFMOOd6dn(next)) != null) {
                        if (HFMOOd6dn2 instanceof Kbp5XgXS7) {
                            Kbp5XgXS7 kbp5XgXS77 = (Kbp5XgXS7) HFMOOd6dn2;
                            Object[] objArr14 = kbp5XgXS77.whjgU;
                            long[] jArr12 = kbp5XgXS77.f6rOkeW;
                            int length6 = jArr12.length - 2;
                            if (length6 >= 0) {
                                int i33 = 0;
                                while (true) {
                                    long j10 = jArr12[i33];
                                    j0ipPBO6 = j0ipPBO7;
                                    long[] jArr13 = jArr12;
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i34 = 8 - ((~(i33 - length6)) >>> 31);
                                        int i35 = 0;
                                        while (i35 < i34) {
                                            if ((j10 & 255) < 128) {
                                                it2 = it3;
                                                RYpepIW rYpepIW3 = (RYpepIW) objArr14[(i33 << 3) + i35];
                                                rYpepIW3.getClass();
                                                i2 = i35;
                                                Object obj4 = hashMap5.get(rYpepIW3);
                                                objArr2 = objArr14;
                                                MQJI7Wx mQJI7Wx3 = rYpepIW3.QVd7WzeM;
                                                if (mQJI7Wx3 == null) {
                                                    mQJI7Wx3 = yhkfroiu3;
                                                }
                                                boolean Ads_z4 = Ads_z;
                                                if (mQJI7Wx3.UgSSdblux(rYpepIW3.ADIKda().UgSSdblux, obj4)) {
                                                    j2 = j10;
                                                    jArr2 = jArr13;
                                                    vu2eyto.ezDzCv6(rYpepIW3);
                                                } else {
                                                    Object HFMOOd6dn7 = j0ipPBO5.HFMOOd6dn(rYpepIW3);
                                                    if (HFMOOd6dn7 != null) {
                                                        if (HFMOOd6dn7 instanceof Kbp5XgXS7) {
                                                            Kbp5XgXS7 kbp5XgXS78 = (Kbp5XgXS7) HFMOOd6dn7;
                                                            Object[] objArr15 = kbp5XgXS78.whjgU;
                                                            long[] jArr14 = kbp5XgXS78.f6rOkeW;
                                                            int length7 = jArr14.length - 2;
                                                            if (length7 >= 0) {
                                                                j2 = j10;
                                                                boolean z5 = Ads_z4;
                                                                int i36 = 0;
                                                                while (true) {
                                                                    long j11 = jArr14[i36];
                                                                    Ads_z4 = z5;
                                                                    jArr2 = jArr13;
                                                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i37 = 8 - ((~(i36 - length7)) >>> 31);
                                                                        int i38 = 0;
                                                                        while (i38 < i37) {
                                                                            if ((j11 & 255) < 128) {
                                                                                objArr4 = objArr15;
                                                                                kbp5XgXS7.f6rOkeW(objArr4[(i36 << 3) + i38]);
                                                                                Ads_z4 = true;
                                                                            } else {
                                                                                objArr4 = objArr15;
                                                                            }
                                                                            j11 >>= 8;
                                                                            i38++;
                                                                            objArr15 = objArr4;
                                                                        }
                                                                        objArr3 = objArr15;
                                                                        if (i37 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        objArr3 = objArr15;
                                                                    }
                                                                    z5 = Ads_z4;
                                                                    if (i36 == length7) {
                                                                        Ads_z = z5;
                                                                        break;
                                                                    }
                                                                    i36++;
                                                                    jArr13 = jArr2;
                                                                    objArr15 = objArr3;
                                                                }
                                                            }
                                                        } else {
                                                            j2 = j10;
                                                            jArr2 = jArr13;
                                                            kbp5XgXS7.f6rOkeW(HFMOOd6dn7);
                                                            Ads_z = true;
                                                        }
                                                    }
                                                    j2 = j10;
                                                    jArr2 = jArr13;
                                                }
                                                Ads_z = Ads_z4;
                                            } else {
                                                it2 = it3;
                                                i2 = i35;
                                                objArr2 = objArr14;
                                                j2 = j10;
                                                jArr2 = jArr13;
                                            }
                                            j10 = j2 >> 8;
                                            i35 = i2 + 1;
                                            it3 = it2;
                                            objArr14 = objArr2;
                                            jArr13 = jArr2;
                                        }
                                        it = it3;
                                        objArr = objArr14;
                                        jArr = jArr13;
                                        if (i34 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        objArr = objArr14;
                                        jArr = jArr13;
                                    }
                                    if (i33 == length6) {
                                        break;
                                    }
                                    i33++;
                                    it3 = it;
                                    objArr14 = objArr;
                                    jArr12 = jArr;
                                    j0ipPBO7 = j0ipPBO6;
                                }
                            }
                        } else {
                            it = it3;
                            j0ipPBO6 = j0ipPBO7;
                            RYpepIW rYpepIW4 = (RYpepIW) HFMOOd6dn2;
                            Object obj5 = hashMap5.get(rYpepIW4);
                            MQJI7Wx mQJI7Wx4 = rYpepIW4.QVd7WzeM;
                            if (mQJI7Wx4 == null) {
                                mQJI7Wx4 = yhkfroiu3;
                            }
                            if (mQJI7Wx4.UgSSdblux(rYpepIW4.ADIKda().UgSSdblux, obj5)) {
                                vu2eyto.ezDzCv6(rYpepIW4);
                            } else {
                                Object HFMOOd6dn8 = j0ipPBO5.HFMOOd6dn(rYpepIW4);
                                if (HFMOOd6dn8 != null) {
                                    if (HFMOOd6dn8 instanceof Kbp5XgXS7) {
                                        Kbp5XgXS7 kbp5XgXS79 = (Kbp5XgXS7) HFMOOd6dn8;
                                        Object[] objArr16 = kbp5XgXS79.whjgU;
                                        long[] jArr15 = kbp5XgXS79.f6rOkeW;
                                        int length8 = jArr15.length - 2;
                                        if (length8 >= 0) {
                                            int i39 = 0;
                                            while (true) {
                                                long j12 = jArr15[i39];
                                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i40 = 8 - ((~(i39 - length8)) >>> 31);
                                                    for (int i41 = 0; i41 < i40; i41++) {
                                                        if ((j12 & 255) < 128) {
                                                            kbp5XgXS7.f6rOkeW(objArr16[(i39 << 3) + i41]);
                                                            Ads_z = true;
                                                        }
                                                        j12 >>= 8;
                                                    }
                                                    if (i40 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i39 == length8) {
                                                    break;
                                                }
                                                i39++;
                                            }
                                        }
                                    } else {
                                        kbp5XgXS7.f6rOkeW(HFMOOd6dn8);
                                        Ads_z = true;
                                    }
                                }
                            }
                        }
                        HFMOOd6dn = j0ipPBO5.HFMOOd6dn(next);
                        if (HFMOOd6dn != null) {
                            if (HFMOOd6dn instanceof Kbp5XgXS7) {
                                Kbp5XgXS7 kbp5XgXS710 = (Kbp5XgXS7) HFMOOd6dn;
                                Object[] objArr17 = kbp5XgXS710.whjgU;
                                long[] jArr16 = kbp5XgXS710.f6rOkeW;
                                int length9 = jArr16.length - 2;
                                if (length9 >= 0) {
                                    while (true) {
                                        long j13 = jArr16[i];
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i42 = 8 - ((~(i - length9)) >>> 31);
                                            for (int i43 = 0; i43 < i42; i43++) {
                                                if ((j13 & 255) < 128) {
                                                    kbp5XgXS7.f6rOkeW(objArr17[(i << 3) + i43]);
                                                    Ads_z = true;
                                                }
                                                j13 >>= 8;
                                            }
                                            if (i42 != 8) {
                                                break;
                                            }
                                        }
                                        i = i != length9 ? i + 1 : 0;
                                    }
                                }
                            } else {
                                kbp5XgXS7.f6rOkeW(HFMOOd6dn);
                                Ads_z = true;
                            }
                        }
                    }
                    it = it3;
                    j0ipPBO6 = j0ipPBO7;
                    HFMOOd6dn = j0ipPBO5.HFMOOd6dn(next);
                    if (HFMOOd6dn != null) {
                    }
                } else {
                    it = it3;
                }
                it3 = it;
            }
        }
        int i44 = vu2eyto.QVd7WzeM;
        if (i44 != 0) {
            Object[] objArr18 = vu2eyto.ADIKda;
            int i45 = 0;
            while (i45 < i44) {
                RYpepIW rYpepIW5 = (RYpepIW) objArr18[i45];
                int hashCode = Long.hashCode(PoseTrack_ZdhyOTyW9.QVd7WzeM().HFMOOd6dn());
                Object HFMOOd6dn9 = j0ipPBO5.HFMOOd6dn(rYpepIW5);
                if (HFMOOd6dn9 != null) {
                    boolean z6 = HFMOOd6dn9 instanceof Kbp5XgXS7;
                    J0ipPBO j0ipPBO8 = this.UgSSdblux;
                    if (z6) {
                        Kbp5XgXS7 kbp5XgXS711 = (Kbp5XgXS7) HFMOOd6dn9;
                        Object[] objArr19 = kbp5XgXS711.whjgU;
                        long[] jArr17 = kbp5XgXS711.f6rOkeW;
                        int length10 = jArr17.length - 2;
                        if (length10 >= 0) {
                            int i46 = 0;
                            while (true) {
                                long j14 = jArr17[i46];
                                i3 = i44;
                                objArr5 = objArr18;
                                if ((((~j14) << c) & j14 & j) != j) {
                                    int i47 = 8 - ((~(i46 - length10)) >>> 31);
                                    int i48 = 0;
                                    while (i48 < i47) {
                                        if ((j14 & 255) < 128) {
                                            i5 = i48;
                                            Object obj6 = objArr19[(i46 << 3) + i48];
                                            MnV6U717 mnV6U7172 = (MnV6U717) j0ipPBO8.HFMOOd6dn(obj6);
                                            i6 = i45;
                                            if (mnV6U7172 == null) {
                                                mnV6U717 = new MnV6U717();
                                                j0ipPBO8.yzolvGg(obj6, mnV6U717);
                                            } else {
                                                mnV6U717 = mnV6U7172;
                                            }
                                            ezDzCv6(rYpepIW5, hashCode, obj6, mnV6U717);
                                        } else {
                                            i5 = i48;
                                            i6 = i45;
                                        }
                                        j14 >>= 8;
                                        i48 = i5 + 1;
                                        i45 = i6;
                                    }
                                    i4 = i45;
                                    if (i47 != 8) {
                                        break;
                                    }
                                } else {
                                    i4 = i45;
                                }
                                if (i46 != length10) {
                                    i46++;
                                    i44 = i3;
                                    objArr18 = objArr5;
                                    i45 = i4;
                                }
                            }
                        } else {
                            i3 = i44;
                            objArr5 = objArr18;
                            i4 = i45;
                        }
                    } else {
                        i3 = i44;
                        objArr5 = objArr18;
                        i4 = i45;
                        MnV6U717 mnV6U7173 = (MnV6U717) j0ipPBO8.HFMOOd6dn(HFMOOd6dn9);
                        if (mnV6U7173 == null) {
                            mnV6U7173 = new MnV6U717();
                            j0ipPBO8.yzolvGg(HFMOOd6dn9, mnV6U7173);
                        }
                        ezDzCv6(rYpepIW5, hashCode, HFMOOd6dn9, mnV6U7173);
                    }
                } else {
                    i3 = i44;
                    objArr5 = objArr18;
                    i4 = i45;
                }
                i45 = i4 + 1;
                i44 = i3;
                objArr18 = objArr5;
            }
            vu2eyto.ADIKda();
        }
        return Ads_z;
    }
}
