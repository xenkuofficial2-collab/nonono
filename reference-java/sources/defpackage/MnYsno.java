package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class MnYsno implements dLG4I {
    public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ MnYsno(DataModel_ku1nCC8J ku1ncc8j, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ku1ncc8j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        int i = this.ADIKda;
        Object obj4 = null;
        DataModel_ku1nCC8J ku1ncc8j = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (l3yuamda6.hasNext()) {
                        obj2 = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj2;
                BR5hKZl9 bR5hKZl9 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
                uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                if (upkbnef != null) {
                    return upkbnef.f6rOkeW;
                }
                return null;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                Iterator it = ku1ncc8j.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj3 = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str2)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj3;
                if (wrzndvw2 != null) {
                    return wrzndvw2.QVd7WzeM;
                }
                return null;
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                Iterator it2 = ku1ncc8j.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, str3)) {
                            obj4 = next;
                        }
                    }
                }
                return (wrznDVW) obj4;
            default:
                x1tKun x1tkun = (x1tKun) obj;
                x1tkun.getClass();
                ku1ncc8j.add(0, x1tkun);
                return RHta768t.f6rOkeW;
        }
    }
}
