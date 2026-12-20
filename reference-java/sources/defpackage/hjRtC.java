package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class hjRtC implements Comparator {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ hjRtC(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.ADIKda;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                for (dLG4I dlg4i : (dLG4I[]) obj3) {
                    int yzolvGg = Timeline_vOY1MgJ.yzolvGg((Comparable) dlg4i.invoke(obj), (Comparable) dlg4i.invoke(obj2));
                    if (yzolvGg != 0) {
                        return yzolvGg;
                    }
                }
                return 0;
            default:
                return ((Number) ((HZG6iE9) obj3).invoke(obj, obj2)).intValue();
        }
    }
}
