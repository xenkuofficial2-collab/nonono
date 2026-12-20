package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class Klg6dD implements Iterator, ySPXLQfd {
    public int AAWjF6fH;
    public int ADIKda = -1;
    public yLL1s ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ ZkrBfa yzolvGg;

    public Klg6dD(ZkrBfa zkrBfa) {
        this.yzolvGg = zkrBfa;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(0, 0, ((CharSequence) zkrBfa.whjgU).length());
        this.AAWjF6fH = Nz1TwXGk;
        this.QVd7WzeM = Nz1TwXGk;
    }

    public final void f6rOkeW() {
        ZkrBfa zkrBfa = this.yzolvGg;
        CharSequence charSequence = (CharSequence) zkrBfa.whjgU;
        int i = this.QVd7WzeM;
        if (i < 0) {
            this.ADIKda = 0;
            this.ETXmI = null;
            return;
        }
        if (i > charSequence.length()) {
            int i2 = this.AAWjF6fH;
            charSequence.getClass();
            this.ETXmI = new yLL1s(i2, charSequence.length() - 1, 1);
            this.QVd7WzeM = -1;
        } else {
            DataModel_yluye yluyeVar = (DataModel_yluye) ((HZG6iE9) zkrBfa.ezDzCv6).invoke(charSequence, Integer.valueOf(this.QVd7WzeM));
            if (yluyeVar == null) {
                int i3 = this.AAWjF6fH;
                charSequence.getClass();
                this.ETXmI = new yLL1s(i3, charSequence.length() - 1, 1);
                this.QVd7WzeM = -1;
            } else {
                int intValue = ((Number) yluyeVar.ADIKda).intValue();
                int intValue2 = ((Number) yluyeVar.AAWjF6fH).intValue();
                this.ETXmI = EffectDef_p54LN8d.rinpGNjq6(this.AAWjF6fH, intValue);
                int i4 = intValue + intValue2;
                this.AAWjF6fH = i4;
                this.QVd7WzeM = i4 + (intValue2 == 0 ? 1 : 0);
            }
        }
        this.ADIKda = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.ADIKda == -1) {
            f6rOkeW();
        }
        return this.ADIKda == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.ADIKda == -1) {
            f6rOkeW();
        }
        if (this.ADIKda == 0) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        yLL1s yll1s = this.ETXmI;
        yll1s.getClass();
        this.ETXmI = null;
        this.ADIKda = -1;
        return yll1s;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }
}
