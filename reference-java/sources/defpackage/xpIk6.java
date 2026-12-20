package defpackage;

/* loaded from: classes.dex */
public final class xpIk6 {
    public final boolean ezDzCv6;
    public final PoseTrack_WS0kg f6rOkeW;
    public final int whjgU;

    public xpIk6(PoseTrack_WS0kg wS0kg, int i, boolean Ads_z) {
        wS0kg.getClass();
        this.f6rOkeW = wS0kg;
        this.whjgU = i;
        this.ezDzCv6 = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpIk6)) {
            return false;
        }
        xpIk6 xpik6 = (xpIk6) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, xpik6.f6rOkeW) && this.whjgU == xpik6.whjgU && this.ezDzCv6 == xpik6.ezDzCv6;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ezDzCv6) + lwH0w.ezDzCv6(this.whjgU, this.f6rOkeW.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(resource=");
        sb.append(this.f6rOkeW);
        sb.append(", deviceSide=");
        sb.append(this.whjgU);
        sb.append(", morph=");
        return x81uH1X.K9OlLG(sb, this.ezDzCv6, ")");
    }
}
