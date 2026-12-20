package defpackage;

/* loaded from: classes.dex */
public final class zQmQy6QAw extends ml5g8EE implements GDlMcAC {
    public /* synthetic */ QaVInR AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ hYcqyvGd ETXmI;
    public final /* synthetic */ long LyrUgTu;
    public /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ HZG6iE9 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zQmQy6QAw(hYcqyvGd hycqyvgd, HZG6iE9 hZG6iE9, long j, long j2, Skjdi skjdi) {
        super(3, skjdi);
        this.ETXmI = hycqyvgd;
        this.yzolvGg = hZG6iE9;
        this.LyrUgTu = j;
        this.wZgCypW = j2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        QaVInR qaVInR = this.AAWjF6fH;
        long j = this.QVd7WzeM;
        int i = this.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.AAWjF6fH = null;
            this.QVd7WzeM = j;
            this.ADIKda = 1;
            Object whjgU = this.ETXmI.whjgU(qaVInR, j, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (whjgU == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        this.yzolvGg.invoke(TVsYRbm.ADIKda, new Float(EffectDef_p54LN8d.j8bBm6Bc((j - this.LyrUgTu) / this.wZgCypW, TimelineKeyframeEngine.ezDzCv6, 1.0f)));
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        long j = this.LyrUgTu;
        long j2 = this.wZgCypW;
        zQmQy6QAw zqmqy6qaw = new zQmQy6QAw(this.ETXmI, this.yzolvGg, j, j2, (Skjdi) obj3);
        zqmqy6qaw.AAWjF6fH = (QaVInR) obj;
        zqmqy6qaw.QVd7WzeM = longValue;
        return zqmqy6qaw.invokeSuspend(RHta768t.f6rOkeW);
    }
}
