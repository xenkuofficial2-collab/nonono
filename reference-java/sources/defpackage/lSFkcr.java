package defpackage;

/* loaded from: classes.dex */
public final class lSFkcr extends EffectDef_ZbzY8 {
    public final Z0dd3U1Ur LyrUgTu;

    public lSFkcr(NcUaWNd ncUaWNd) {
        this.LyrUgTu = ncUaWNd;
    }

    @Override // defpackage.EffectDef_ZbzY8
    public final int UgSSdblux(int i, bf7HG bf7hg) {
        return this.LyrUgTu.f6rOkeW(0, i, bf7hg);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lSFkcr) && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, ((lSFkcr) obj).LyrUgTu);
    }

    public final int hashCode() {
        return this.LyrUgTu.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.LyrUgTu + ')';
    }
}
