package defpackage;

/* loaded from: classes.dex */
public final class EPRwcE extends ml5g8EE implements HZG6iE9 {
    public DataModel_fWKegs AAWjF6fH;
    public PoseTrack_J2kBrMUc2 ADIKda;
    public int ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ PoseTrack_J2kBrMUc2 LyrUgTu;
    public long QVd7WzeM;
    public final /* synthetic */ DataModel_fWKegs wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public EPRwcE(PoseTrack_J2kBrMUc2 j2kBrMUc2, DataModel_fWKegs fwkegs, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = j2kBrMUc2;
        this.wZgCypW = fwkegs;
        this.K9OlLG = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        EPRwcE ePRwcE = new EPRwcE(this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
        ePRwcE.yzolvGg = obj;
        return ePRwcE;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((EPRwcE) create((UI_bo0vakW6) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        PoseTrack_J2kBrMUc2 j2kBrMUc2;
        DataModel_fWKegs fwkegs;
        PoseTrack_J2kBrMUc2 j2kBrMUc22;
        long j;
        int i = this.ETXmI;
        m2OfPOg7 m2ofpog7 = m2OfPOg7.AAWjF6fH;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.yzolvGg;
            j2kBrMUc2 = this.LyrUgTu;
            vmQldi1 vmqldi1 = new vmQldi1(j2kBrMUc2, bo0vakw6);
            dM6j60 dm6j60 = j2kBrMUc2.ezDzCv6;
            DataModel_fWKegs fwkegs2 = this.wZgCypW;
            long j2 = fwkegs2.ADIKda;
            m2OfPOg7 m2ofpog72 = j2kBrMUc2.ul9uLJUM;
            long j3 = this.K9OlLG;
            float ul9uLJUM = j2kBrMUc2.ul9uLJUM(m2ofpog72 == m2ofpog7 ? zY431XXO.whjgU(j3) : zY431XXO.ezDzCv6(j3));
            this.yzolvGg = j2kBrMUc2;
            this.ADIKda = j2kBrMUc2;
            this.AAWjF6fH = fwkegs2;
            this.QVd7WzeM = j2;
            this.ETXmI = 1;
            obj = dm6j60.f6rOkeW(vmqldi1, ul9uLJUM, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
                return chvqd;
            }
            fwkegs = fwkegs2;
            j2kBrMUc22 = j2kBrMUc2;
            j = j2;
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.QVd7WzeM;
            fwkegs = this.AAWjF6fH;
            j2kBrMUc2 = this.ADIKda;
            j2kBrMUc22 = (PoseTrack_J2kBrMUc2) this.yzolvGg;
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        float ul9uLJUM2 = j2kBrMUc22.ul9uLJUM(((Number) obj).floatValue());
        fwkegs.ADIKda = j2kBrMUc2.ul9uLJUM == m2ofpog7 ? zY431XXO.f6rOkeW(j, ul9uLJUM2, TimelineKeyframeEngine.ezDzCv6, 2) : zY431XXO.f6rOkeW(j, TimelineKeyframeEngine.ezDzCv6, ul9uLJUM2, 1);
        return RHta768t.f6rOkeW;
    }
}
