package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class Y6xjphrm implements Iterator, ySPXLQfd {
    public int AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ int ETXmI;
    public boolean QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Y6xjphrm(KSuEbfVb kSuEbfVb, int i) {
        this(kSuEbfVb.QVd7WzeM);
        this.ETXmI = i;
        switch (i) {
            case 1:
                this.yzolvGg = kSuEbfVb;
                this(kSuEbfVb.QVd7WzeM);
                break;
            default:
                this.yzolvGg = kSuEbfVb;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.AAWjF6fH < this.ADIKda;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object UgSSdblux;
        if (!hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        int i = this.AAWjF6fH;
        int i2 = this.ETXmI;
        Object obj = this.yzolvGg;
        switch (i2) {
            case 0:
                UgSSdblux = ((KSuEbfVb) obj).UgSSdblux(i);
                break;
            case 1:
                UgSSdblux = ((KSuEbfVb) obj).ADIKda(i);
                break;
            default:
                UgSSdblux = ((iCy4id) obj).AAWjF6fH[i];
                break;
        }
        this.AAWjF6fH++;
        this.QVd7WzeM = true;
        return UgSSdblux;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.QVd7WzeM) {
            Analytics_xd5R7wH.UgSSdblux("Call next() before removing an element.");
            return;
        }
        int i = this.AAWjF6fH - 1;
        this.AAWjF6fH = i;
        int i2 = this.ETXmI;
        Object obj = this.yzolvGg;
        switch (i2) {
            case 0:
                ((KSuEbfVb) obj).HFMOOd6dn(i);
                break;
            case 1:
                ((KSuEbfVb) obj).HFMOOd6dn(i);
                break;
            default:
                ((iCy4id) obj).l844Z(i);
                break;
        }
        this.ADIKda--;
        this.QVd7WzeM = false;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Y6xjphrm(iCy4id icy4id) {
        this(icy4id.QVd7WzeM);
        this.ETXmI = 2;
        this.yzolvGg = icy4id;
    }

    public Y6xjphrm(int i) {
        this.ADIKda = i;
    }
}
