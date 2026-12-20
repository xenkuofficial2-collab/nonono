package defpackage;

/* loaded from: classes.dex */
public final class OO6ss extends Pmd0mgK {
    public final int AAWjF6fH;
    public final int ADIKda;
    public int ETXmI;
    public boolean QVd7WzeM;

    public OO6ss(char c, char c2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = c2;
        boolean Ads_z = false;
        if (i <= 0 ? EffectDef_kpF3wsvz.rDKpR1(c, c2) >= 0 : EffectDef_kpF3wsvz.rDKpR1(c, c2) <= 0) {
            Ads_z = true;
        }
        this.QVd7WzeM = Ads_z;
        this.ETXmI = Ads_z ? c : c2;
    }

    @Override // defpackage.Pmd0mgK
    public final char f6rOkeW() {
        int i = this.ETXmI;
        if (i != this.AAWjF6fH) {
            this.ETXmI = this.ADIKda + i;
        } else {
            if (!this.QVd7WzeM) {
                Analytics_hLre3N.yzolvGg();
                return (char) 0;
            }
            this.QVd7WzeM = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.QVd7WzeM;
    }
}
