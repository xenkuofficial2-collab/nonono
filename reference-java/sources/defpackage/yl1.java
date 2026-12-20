package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class yl1 implements Iterator {
    public am1 AAWjF6fH;
    public am1 ADIKda;
    public final /* synthetic */ DataModel_bm1 ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ int yzolvGg;

    public yl1(DataModel_bm1 bm1Var, int i) {
        this.yzolvGg = i;
        Objects.requireNonNull(bm1Var);
        this.ETXmI = bm1Var;
        this.ADIKda = bm1Var.ETXmI.ETXmI;
        this.AAWjF6fH = null;
        this.QVd7WzeM = bm1Var.QVd7WzeM;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ADIKda != this.ETXmI.ETXmI;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.yzolvGg) {
            case 1:
                return f6rOkeW().LyrUgTu;
            default:
                return f6rOkeW();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        am1 am1Var = this.AAWjF6fH;
        if (am1Var == null) {
            Analytics_xd5R7wH.ADIKda();
            return;
        }
        DataModel_bm1 bm1Var = this.ETXmI;
        bm1Var.whjgU(am1Var, true);
        this.AAWjF6fH = null;
        this.QVd7WzeM = bm1Var.QVd7WzeM;
    }

    /* renamed from: whjgU, reason: merged with bridge method [inline-methods] */
    public final am1 f6rOkeW() {
        am1 am1Var = this.ADIKda;
        DataModel_bm1 bm1Var = this.ETXmI;
        if (am1Var == bm1Var.ETXmI) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        if (bm1Var.QVd7WzeM != this.QVd7WzeM) {
            Analytics_xd5R7wH.HFMOOd6dn();
            return null;
        }
        this.ADIKda = am1Var.ETXmI;
        this.AAWjF6fH = am1Var;
        return am1Var;
    }
}
