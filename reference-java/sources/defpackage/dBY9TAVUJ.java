package defpackage;

/* loaded from: classes.dex */
public final class dBY9TAVUJ implements myIlNXjX8 {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ dBb5moj ADIKda;

    public dBY9TAVUJ(dBb5moj dbb5moj, dLG4I dlg4i) {
        this.ADIKda = dbb5moj;
        this.AAWjF6fH = dlg4i;
    }

    public final long f6rOkeW(float f) {
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32);
    }

    @Override // defpackage.myIlNXjX8
    public final long qKXwb9(long j, long j2, int i) {
        if (i != 1) {
            return 0L;
        }
        WorkMgr_xPpWBp xppwbp = this.ADIKda.ul9uLJUM;
        float K9OlLG = xppwbp.K9OlLG(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) xppwbp.AAWjF6fH;
        float HFMOOd6dn = Float.isNaN(j7erpf.HFMOOd6dn()) ? TimelineKeyframeEngine.ezDzCv6 : j7erpf.HFMOOd6dn();
        j7erpf.ADIKda(K9OlLG);
        return f6rOkeW(K9OlLG - HFMOOd6dn);
    }

    @Override // defpackage.myIlNXjX8
    public final long udFZ2CUi(int i, long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (intBitsToFloat >= TimelineKeyframeEngine.ezDzCv6 || i != 1) {
            return 0L;
        }
        WorkMgr_xPpWBp xppwbp = this.ADIKda.ul9uLJUM;
        float K9OlLG = xppwbp.K9OlLG(intBitsToFloat);
        DataModel_j7erPF j7erpf = (DataModel_j7erPF) xppwbp.AAWjF6fH;
        if (!Float.isNaN(j7erpf.HFMOOd6dn())) {
            f = j7erpf.HFMOOd6dn();
        }
        j7erpf.ADIKda(K9OlLG);
        return f6rOkeW(K9OlLG - f);
    }

    @Override // defpackage.myIlNXjX8
    public final Object vMWSEP5G(long j, Skjdi skjdi) {
        float ezDzCv6 = zY431XXO.ezDzCv6(j);
        dBb5moj dbb5moj = this.ADIKda;
        float VqSO4Lt = dbb5moj.ul9uLJUM.VqSO4Lt();
        float ezDzCv62 = dbb5moj.ul9uLJUM.UgSSdblux().ezDzCv6();
        if (ezDzCv6 >= TimelineKeyframeEngine.ezDzCv6 || VqSO4Lt <= ezDzCv62) {
            j = 0;
        } else {
            this.AAWjF6fH.invoke(new Float(ezDzCv6));
        }
        return new zY431XXO(j);
    }

    @Override // defpackage.myIlNXjX8
    public final Object wDcZsq(long j, long j2, Skjdi skjdi) {
        this.AAWjF6fH.invoke(new Float(zY431XXO.ezDzCv6(j2)));
        return new zY431XXO(j2);
    }
}
