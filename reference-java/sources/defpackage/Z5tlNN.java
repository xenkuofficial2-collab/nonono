package defpackage;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Z5tlNN implements Iterator, Map.Entry {
    public int AAWjF6fH = -1;
    public int ADIKda;
    public final /* synthetic */ KSuEbfVb ETXmI;
    public boolean QVd7WzeM;

    public Z5tlNN(KSuEbfVb kSuEbfVb) {
        this.ETXmI = kSuEbfVb;
        this.ADIKda = kSuEbfVb.QVd7WzeM - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.QVd7WzeM) {
            Analytics_xd5R7wH.UgSSdblux("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.AAWjF6fH;
            KSuEbfVb kSuEbfVb = this.ETXmI;
            if (EffectDef_kpF3wsvz.efpUr(key, kSuEbfVb.UgSSdblux(i)) && EffectDef_kpF3wsvz.efpUr(entry.getValue(), kSuEbfVb.ADIKda(this.AAWjF6fH))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.QVd7WzeM) {
            return this.ETXmI.UgSSdblux(this.AAWjF6fH);
        }
        Analytics_xd5R7wH.UgSSdblux("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.QVd7WzeM) {
            return this.ETXmI.ADIKda(this.AAWjF6fH);
        }
        Analytics_xd5R7wH.UgSSdblux("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.AAWjF6fH < this.ADIKda;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.QVd7WzeM) {
            Analytics_xd5R7wH.UgSSdblux("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.AAWjF6fH;
        KSuEbfVb kSuEbfVb = this.ETXmI;
        Object UgSSdblux = kSuEbfVb.UgSSdblux(i);
        Object ADIKda = kSuEbfVb.ADIKda(this.AAWjF6fH);
        return (UgSSdblux == null ? 0 : UgSSdblux.hashCode()) ^ (ADIKda != null ? ADIKda.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        this.AAWjF6fH++;
        this.QVd7WzeM = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.QVd7WzeM) {
            Analytics_xd5R7wH.ADIKda();
            return;
        }
        this.ETXmI.HFMOOd6dn(this.AAWjF6fH);
        this.AAWjF6fH--;
        this.ADIKda--;
        this.QVd7WzeM = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.QVd7WzeM) {
            return this.ETXmI.pCMOplmOO(this.AAWjF6fH, obj);
        }
        Analytics_xd5R7wH.UgSSdblux("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
