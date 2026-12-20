package defpackage;

import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class HSF4q {
    public static BHyKwVlF6 f6rOkeW() {
        String str;
        String languageTag = Locale.getDefault().toLanguageTag();
        Object obj = null;
        if (languageTag != null) {
            String RB9Whqf = FrFCZD.RB9Whqf(languageTag, '-', languageTag);
            str = FrFCZD.RB9Whqf(RB9Whqf, '_', RB9Whqf).toLowerCase(Locale.ROOT);
            str.getClass();
        } else {
            str = null;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "in")) {
            str = "id";
        }
        Iterator it = BHyKwVlF6.wZgCypW.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((BHyKwVlF6) next).ADIKda.equals(str)) {
                obj = next;
                break;
            }
        }
        BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) obj;
        return bHyKwVlF6 == null ? BHyKwVlF6.ETXmI : bHyKwVlF6;
    }
}
