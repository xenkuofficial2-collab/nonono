package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class hr1 extends AbstractList {
    public static final PoseTrack_fr1 QVd7WzeM = PoseTrack_fr1.lfEweIeJ(hr1.class);
    public final er1 AAWjF6fH;
    public final List ADIKda;

    public hr1(ArrayList arrayList, er1 er1Var) {
        this.ADIKda = arrayList;
        this.AAWjF6fH = er1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.ADIKda;
        if (list.size() > i) {
            return list.get(i);
        }
        er1 er1Var = this.AAWjF6fH;
        if (er1Var.hasNext()) {
            list.add(er1Var.next());
            return get(i);
        }
        Analytics_hLre3N.yzolvGg();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new gr1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        PoseTrack_fr1 fr1Var = QVd7WzeM;
        fr1Var.JDp16("potentially expensive size() call");
        fr1Var.JDp16("blowup running");
        while (true) {
            er1 er1Var = this.AAWjF6fH;
            boolean hasNext = er1Var.hasNext();
            List list = this.ADIKda;
            if (!hasNext) {
                return list.size();
            }
            list.add(er1Var.next());
        }
    }
}
