package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class n2CaYEPnS {
    public static pbcfT f6rOkeW(String str) {
        Object obj;
        Iterator<E> it = pbcfT.f6rOkeW().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((pbcfT) obj).name(), str)) {
                break;
            }
        }
        pbcfT pbcft = (pbcfT) obj;
        return pbcft == null ? pbcfT.NONE : pbcft;
    }
}
