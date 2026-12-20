package defpackage;

/* loaded from: classes.dex */
public final class DCBStKz {
    public final Object ezDzCv6;
    public int f6rOkeW;
    public float whjgU;

    public DCBStKz(int i, NAQmzX nAQmzX, float f) {
        this.f6rOkeW = i;
        this.ezDzCv6 = nAQmzX;
        this.whjgU = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float f6rOkeW(int i, boolean Ads_z, boolean z2, boolean z3) {
        boolean Ads_z4;
        int i2;
        R6KShBp3 r6KShBp3 = (R6KShBp3) this.ezDzCv6;
        int i3 = 1;
        if (Ads_z) {
            int lfEweIeJ = EffectDef_ahYTF0COw.lfEweIeJ(r6KShBp3.UgSSdblux, i, Ads_z);
            int lineStart = r6KShBp3.UgSSdblux.getLineStart(lfEweIeJ);
            int UgSSdblux = r6KShBp3.UgSSdblux(lfEweIeJ);
            if (i == lineStart || i == UgSSdblux) {
                Ads_z4 = true;
                int i4 = i * 4;
                if (z3) {
                    i3 = Ads_z4 ? 2 : 3;
                } else if (Ads_z4) {
                    i3 = 0;
                }
                i2 = i4 + i3;
                if (this.f6rOkeW != i2) {
                    return this.whjgU;
                }
                float pCMOplmOO = z3 ? r6KShBp3.pCMOplmOO(i, Ads_z) : r6KShBp3.ADIKda(i, Ads_z);
                if (z2) {
                    this.f6rOkeW = i2;
                    this.whjgU = pCMOplmOO;
                }
                return pCMOplmOO;
            }
        }
        Ads_z4 = false;
        int i42 = i * 4;
        if (z3) {
        }
        i2 = i42 + i3;
        if (this.f6rOkeW != i2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object whjgU(float f, ZoQjxgQI zoQjxgQI) {
        c0HLsyxj8 c0hlsyxj8;
        int i;
        if (zoQjxgQI instanceof c0HLsyxj8) {
            c0hlsyxj8 = (c0HLsyxj8) zoQjxgQI;
            int i2 = c0hlsyxj8.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0hlsyxj8.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = c0hlsyxj8.ADIKda;
                i = c0hlsyxj8.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hj4jAKiC6 hj4jakic6 = (hj4jAKiC6) this.ezDzCv6;
                    Float f2 = new Float(f);
                    c0hlsyxj8.QVd7WzeM = 1;
                    obj = hj4jakic6.invoke(f2, c0hlsyxj8);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                this.whjgU += ((Number) obj).floatValue();
                return RHta768t.f6rOkeW;
            }
        }
        c0hlsyxj8 = new c0HLsyxj8(this, zoQjxgQI);
        Object obj2 = c0hlsyxj8.ADIKda;
        i = c0hlsyxj8.QVd7WzeM;
        if (i != 0) {
        }
        this.whjgU += ((Number) obj2).floatValue();
        return RHta768t.f6rOkeW;
    }

    public DCBStKz(int i, hj4jAKiC6 hj4jakic6) {
        this.f6rOkeW = i;
        this.ezDzCv6 = hj4jakic6;
    }

    public DCBStKz(R6KShBp3 r6KShBp3) {
        this.ezDzCv6 = r6KShBp3;
        this.f6rOkeW = -1;
    }
}
