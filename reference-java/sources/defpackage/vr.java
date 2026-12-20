package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class vr implements Iterable {
    public final ArrayList ADIKda = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.ADIKda.iterator();
    }

    public final boolean l844Z(UI_zs zsVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.ADIKda;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ur urVar = (ur) obj;
            if (urVar.AAWjF6fH == zsVar) {
                arrayList.add(urVar);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((ur) obj2).QVd7WzeM.VqSO4Lt();
        }
        return true;
    }
}
