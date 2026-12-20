package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class zl1 extends AbstractSet {
    public final /* synthetic */ DataModel_bm1 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ zl1(DataModel_bm1 bm1Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bm1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.ADIKda) {
            case 0:
                this.AAWjF6fH.clear();
                break;
            default:
                this.AAWjF6fH.clear();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        am1 f6rOkeW;
        int i = this.ADIKda;
        DataModel_bm1 bm1Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                bm1Var.getClass();
                Object key = entry.getKey();
                am1 am1Var = null;
                if (key != null) {
                    try {
                        f6rOkeW = bm1Var.f6rOkeW(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (f6rOkeW != null && Objects.equals(f6rOkeW.wZgCypW, entry.getValue())) {
                        am1Var = f6rOkeW;
                    }
                    return am1Var == null;
                }
                f6rOkeW = null;
                if (f6rOkeW != null) {
                    am1Var = f6rOkeW;
                }
                if (am1Var == null) {
                }
            default:
                return bm1Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.ADIKda) {
            case 0:
                return new yl1(this.AAWjF6fH, 0);
            default:
                return new yl1(this.AAWjF6fH, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        am1 f6rOkeW;
        int i = this.ADIKda;
        am1 am1Var = null;
        DataModel_bm1 bm1Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    bm1Var.getClass();
                    Object key = entry.getKey();
                    if (key != null) {
                        try {
                            f6rOkeW = bm1Var.f6rOkeW(key, false);
                        } catch (ClassCastException unused) {
                        }
                        if (f6rOkeW != null && Objects.equals(f6rOkeW.wZgCypW, entry.getValue())) {
                            am1Var = f6rOkeW;
                        }
                        if (am1Var == null) {
                            bm1Var.whjgU(am1Var, true);
                            break;
                        }
                    }
                    f6rOkeW = null;
                    if (f6rOkeW != null) {
                        am1Var = f6rOkeW;
                    }
                    if (am1Var == null) {
                    }
                }
                break;
            default:
                bm1Var.getClass();
                if (obj != null) {
                    try {
                        am1Var = bm1Var.f6rOkeW(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (am1Var != null) {
                    bm1Var.whjgU(am1Var, true);
                }
                if (am1Var != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.ADIKda) {
        }
        return this.AAWjF6fH.AAWjF6fH;
    }
}
