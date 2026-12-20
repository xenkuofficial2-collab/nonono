package defpackage;

/* loaded from: classes.dex */
public final class ruXOOo extends EffectDef_ZbzY8 {
    public final Rn7KVJ LyrUgTu;

    public ruXOOo(Rn7KVJ rn7KVJ) {
        this.LyrUgTu = rn7KVJ;
    }

    @Override // defpackage.EffectDef_ZbzY8
    public final int UgSSdblux(int i, bf7HG bf7hg) {
        return this.LyrUgTu.f6rOkeW(0, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ruXOOo) && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, ((ruXOOo) obj).LyrUgTu);
    }

    public final int hashCode() {
        return Float.hashCode(this.LyrUgTu.f6rOkeW);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.LyrUgTu + ')';
    }
}
