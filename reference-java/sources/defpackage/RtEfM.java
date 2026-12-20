package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class RtEfM implements dLG4I {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ RtEfM(long j, int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        float f;
        long rGxYDgGQl;
        int i = this.ADIKda;
        long j = this.QVd7WzeM;
        switch (i) {
            case 0:
                p6aM5 p6am5 = (p6aM5) obj;
                boolean Ads_z = this.AAWjF6fH;
                if (p6am5 != null) {
                    return p6aM5.f6rOkeW(p6am5, Ads_z, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 510);
                }
                if (!Ads_z) {
                    return null;
                }
                long j2 = (j >>> 24) == 0 ? 4294967295L : j | 4278190080L;
                float f2 = ((j2 >>> 16) & 255) / 255.0f;
                float f3 = ((j2 >>> 8) & 255) / 255.0f;
                float f4 = (255 & j2) / 255.0f;
                float max = Math.max(f2, Math.max(f3, f4));
                float min = max - Math.min(f2, Math.min(f3, f4));
                float f5 = max <= TimelineKeyframeEngine.ezDzCv6 ? 0.0f : min / max;
                if (f5 < 0.15f) {
                    rGxYDgGQl = Timeline_xc1.rGxYDgGQl(215.0f, 0.85f, 0.95f);
                } else {
                    if (max == f2) {
                        float f6 = ((f3 - f4) / min) % 6.0f;
                        if (f6 != TimelineKeyframeEngine.ezDzCv6 && Math.signum(f6) != Math.signum(6.0f)) {
                            f6 += 6.0f;
                        }
                        f = f6 * 60.0f;
                    } else {
                        f = max == f3 ? (((f4 - f2) / min) + 2.0f) * 60.0f : (((f2 - f3) / min) + 4.0f) * 60.0f;
                    }
                    float UI_f7 = (f + 60.0f) % 360.0f;
                    if (UI_f7 != TimelineKeyframeEngine.ezDzCv6 && Math.signum(UI_f7) != Math.signum(360.0f)) {
                        UI_f7 += 360.0f;
                    }
                    rGxYDgGQl = Timeline_xc1.rGxYDgGQl(UI_f7, f5, Math.max(max, 0.6f));
                }
                return new p6aM5(true, wq66Q3m.LINEAR, j2, rGxYDgGQl, TimelineKeyframeEngine.ezDzCv6, 50.0f, 50.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f);
            default:
                dqe5KkZ dqe5kkz = (dqe5KkZ) obj;
                dqe5kkz.getClass();
                long j3 = dqe5kkz.ezDzCv6;
                if (!this.AAWjF6fH) {
                    return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, j3 & 16777215, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8187);
                }
                long j4 = j3 & 16777215;
                if (j3 == 0) {
                    j4 = EffectDef_naDfNLY.wZgCypW(dqe5kkz.whjgU, j);
                }
                long j5 = j4 | 4278190080L;
                float f8 = dqe5kkz.ul9uLJUM;
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, j5, f8 <= TimelineKeyframeEngine.ezDzCv6 ? 4.0f : f8, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8179);
        }
    }
}
