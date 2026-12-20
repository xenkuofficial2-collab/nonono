package defpackage;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class T0rY95Q9t implements dLG4I {
    public final /* synthetic */ LinkedHashSet AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ T0rY95Q9t(LinkedHashSet linkedHashSet, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = linkedHashSet;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean contains;
        int i = this.ADIKda;
        LinkedHashSet linkedHashSet = this.AAWjF6fH;
        wrznDVW wrzndvw = (wrznDVW) obj;
        switch (i) {
            case 0:
                wrzndvw.getClass();
                contains = linkedHashSet.contains(wrzndvw.f6rOkeW);
                break;
            default:
                wrzndvw.getClass();
                contains = linkedHashSet.contains(wrzndvw.f6rOkeW);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
