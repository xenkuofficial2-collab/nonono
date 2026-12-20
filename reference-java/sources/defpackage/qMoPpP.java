package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class qMoPpP implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ qMoPpP(long j, DataModel_ku1nCC8J ku1ncc8j, String str, String str2, ixQaRVkBD ixqarvkbd) {
        this.ADIKda = 1;
        this.AAWjF6fH = j;
        this.QVd7WzeM = ku1ncc8j;
        this.ETXmI = str;
        this.yzolvGg = str2;
        this.LyrUgTu = ixqarvkbd;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        switch (i) {
            case 0:
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) obj2;
                long longValue = ((Long) obj).longValue();
                String str = ((Model3D_eCfmV) obj4).whjgU;
                return ss1.yzolvGg(longValue, this.AAWjF6fH, dk9qfo, (PoseTrack_gUo9vfan) obj5, (UI_un0) obj3, str).f6rOkeW;
            case 1:
                jpJVk jpjvk = (jpJVk) obj;
                jpjvk.getClass();
                Timeline_lEaEuxc.yzolvGg((DataModel_ku1nCC8J) obj5, (String) obj4, (String) obj3, (ixQaRVkBD) obj2, new wBMUm(this.AAWjF6fH, jpjvk, 6));
                return rHta768t;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                PiPCnBQ piPCnBQ = PiPCnBQ.OPACITY;
                long j = this.AAWjF6fH;
                Timeline_G5BExk.WNWt17i((NVU1I76T) obj4, (BiWD0) obj3, j, (t5tKsKVF0) obj2, (String) obj5, piPCnBQ, floatValue);
                return rHta768t;
            default:
                hykPaUvU hykpauvu = (hykPaUvU) obj3;
                Timeline_DK9QFO dk9qfo2 = (Timeline_DK9QFO) obj2;
                return ss1.yzolvGg(((Long) obj).longValue(), this.AAWjF6fH, dk9qfo2, (PoseTrack_gUo9vfan) obj5, hykpauvu, (String) obj4).f6rOkeW;
        }
    }

    public /* synthetic */ qMoPpP(PoseTrack_gUo9vfan guo9vfan, Object obj, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo, long j, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = guo9vfan;
        this.ETXmI = obj;
        this.yzolvGg = hykpauvu;
        this.LyrUgTu = dk9qfo;
        this.AAWjF6fH = j;
    }

    public /* synthetic */ qMoPpP(String str, NVU1I76T nvu1i76t, BiWD0 biWD0, long j, t5tKsKVF0 t5tkskvf0) {
        this.ADIKda = 2;
        this.QVd7WzeM = str;
        this.ETXmI = nvu1i76t;
        this.yzolvGg = biWD0;
        this.AAWjF6fH = j;
        this.LyrUgTu = t5tkskvf0;
    }
}
