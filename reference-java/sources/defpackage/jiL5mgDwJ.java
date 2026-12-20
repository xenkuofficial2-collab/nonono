package defpackage;

import java.util.HashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class jiL5mgDwJ implements dLG4I {
    public final /* synthetic */ HashSet AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ jiL5mgDwJ(HashSet hashSet, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = hashSet;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean contains;
        int i = this.ADIKda;
        HashSet hashSet = this.AAWjF6fH;
        wrznDVW wrzndvw = (wrznDVW) obj;
        switch (i) {
            case 0:
                wrzndvw.getClass();
                contains = hashSet.contains(wrzndvw.f6rOkeW);
                break;
            default:
                wrzndvw.getClass();
                contains = hashSet.contains(wrzndvw.f6rOkeW);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
