package defpackage;

import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class nRb3BcSa implements dLG4I {
    public final /* synthetic */ Collection AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ nRb3BcSa(int i, Collection collection) {
        this.ADIKda = i;
        this.AAWjF6fH = collection;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean contains;
        int i = this.ADIKda;
        Collection<?> collection = this.AAWjF6fH;
        switch (i) {
            case 0:
                contains = collection.contains(obj);
                break;
            case 1:
                contains = collection.contains(obj);
                break;
            default:
                contains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
