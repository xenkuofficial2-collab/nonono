package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class pKCruI0N implements dLG4I {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ pKCruI0N(int i, long j, String str) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        long j = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                dqe5KkZ dqe5kkz = (dqe5KkZ) obj;
                dqe5kkz.getClass();
                boolean equals = str.equals("fill");
                long j2 = this.QVd7WzeM;
                if (equals) {
                    return dqe5KkZ.f6rOkeW(dqe5kkz, null, j2, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8189);
                }
                if (!str.equals("stroke")) {
                    p6aM5 p6am5 = dqe5kkz.yzolvGg;
                    return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, p6am5 != null ? EffectDef_a21.RJNeFuOXC(p6am5, str, j2) : null, 4095);
                }
                float f = dqe5kkz.ul9uLJUM;
                if (f <= TimelineKeyframeEngine.ezDzCv6) {
                    f = 4.0f;
                }
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, j2, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8179);
            case 1:
                p6aM5 p6am52 = (p6aM5) obj;
                if (p6am52 != null) {
                    return EffectDef_a21.RJNeFuOXC(p6am52, str, j);
                }
                return null;
            default:
                p6aM5 p6am53 = (p6aM5) obj;
                if (p6am53 != null) {
                    return EffectDef_a21.RJNeFuOXC(p6am53, str, j);
                }
                return null;
        }
    }
}
