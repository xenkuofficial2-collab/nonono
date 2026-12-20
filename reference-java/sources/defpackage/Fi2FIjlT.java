package defpackage;

/* loaded from: classes.dex */
public final class Fi2FIjlT implements myIlNXjX8 {
    public boolean AAWjF6fH;
    public final PoseTrack_J2kBrMUc2 ADIKda;

    public Fi2FIjlT(PoseTrack_J2kBrMUc2 j2kBrMUc2, boolean Ads_z) {
        this.ADIKda = j2kBrMUc2;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.myIlNXjX8
    public final long qKXwb9(long j, long j2, int i) {
        if (!this.AAWjF6fH) {
            return 0L;
        }
        PoseTrack_J2kBrMUc2 j2kBrMUc2 = this.ADIKda;
        if (j2kBrMUc2.f6rOkeW.f6rOkeW()) {
            return 0L;
        }
        return j2kBrMUc2.pCMOplmOO(j2kBrMUc2.ul9uLJUM(j2kBrMUc2.f6rOkeW.l844Z(j2kBrMUc2.ul9uLJUM(j2kBrMUc2.HFMOOd6dn(j2)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.myIlNXjX8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object wDcZsq(long j, long j2, Skjdi skjdi) {
        Uh30M uh30M;
        int i;
        long j3;
        if (skjdi instanceof Uh30M) {
            uh30M = (Uh30M) skjdi;
            int i2 = uh30M.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uh30M.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = uh30M.AAWjF6fH;
                i = uh30M.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j3 = 0;
                    if (this.AAWjF6fH) {
                        PoseTrack_J2kBrMUc2 j2kBrMUc2 = this.ADIKda;
                        if (!j2kBrMUc2.ADIKda) {
                            uh30M.ADIKda = j2;
                            uh30M.ETXmI = 1;
                            obj = j2kBrMUc2.f6rOkeW(j2, uh30M);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (obj == chvqd) {
                                return chvqd;
                            }
                        }
                        j3 = zY431XXO.ul9uLJUM(j2, j3);
                    }
                    return new zY431XXO(j3);
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = uh30M.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                j3 = ((zY431XXO) obj).f6rOkeW;
                j3 = zY431XXO.ul9uLJUM(j2, j3);
                return new zY431XXO(j3);
            }
        }
        uh30M = new Uh30M(this, (ZoQjxgQI) skjdi);
        Object obj2 = uh30M.AAWjF6fH;
        i = uh30M.ETXmI;
        if (i != 0) {
        }
        j3 = ((zY431XXO) obj2).f6rOkeW;
        j3 = zY431XXO.ul9uLJUM(j2, j3);
        return new zY431XXO(j3);
    }
}
