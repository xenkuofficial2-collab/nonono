package defpackage;

/* loaded from: classes.dex */
public final class kau4Asvdv {
    public final PwOUBh f6rOkeW;

    public kau4Asvdv(PwOUBh pwOUBh) {
        this.f6rOkeW = pwOUBh;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kau4Asvdv) {
            return Float.compare(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) == 0 && EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((kau4Asvdv) obj).f6rOkeW);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() + (Float.hashCode(TimelineKeyframeEngine.ezDzCv6) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f6rOkeW + ')';
    }
}
