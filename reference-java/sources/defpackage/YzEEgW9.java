package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class YzEEgW9 {
    public final List ezDzCv6;
    public final k2fALI6 f6rOkeW;
    public final List ul9uLJUM;
    public final cXT2gRp whjgU;

    public YzEEgW9(k2fALI6 k2fali6, cXT2gRp cxt2grp, List list, List list2) {
        k2fali6.getClass();
        list.getClass();
        this.f6rOkeW = k2fali6;
        this.whjgU = cxt2grp;
        this.ezDzCv6 = list;
        this.ul9uLJUM = list2;
    }

    public final EWq0W f6rOkeW() {
        jled6n jled6nVar;
        List list = this.ul9uLJUM;
        if (list.isEmpty()) {
            jled6nVar = null;
        } else {
            cXT2gRp cxt2grp = this.whjgU;
            if (cxt2grp == null) {
                Analytics_hLre3N.wZgCypW("Required value was null.");
                return null;
            }
            jled6nVar = new jled6n(cxt2grp, list);
        }
        return new EWq0W(null, this.f6rOkeW, jled6nVar, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [iSrlW8ZYG, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ YzEEgW9(k2fALI6 k2fali6, cXT2gRp cxt2grp, ArrayList arrayList, int i) {
        this(k2fali6, cxt2grp, r5 != 0 ? r0 : arrayList, (List) r0);
        cxt2grp = (i & 2) != 0 ? null : cxt2grp;
        int i2 = i & 4;
        ?? r0 = iSrlW8ZYG.ADIKda;
    }
}
