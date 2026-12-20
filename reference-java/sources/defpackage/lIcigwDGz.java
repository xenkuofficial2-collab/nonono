package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class lIcigwDGz extends igZqu implements dLG4I {
    public static final lIcigwDGz VqSO4Lt = new lIcigwDGz(1, EffectDef_VVuLd.class, "fontDisplayName", "EditorScreenContent$fontDisplayName(Ljava/lang/String;)Ljava/lang/String;", 0);

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        String str = (String) obj;
        str.getClass();
        List list = Timeline_G5BExk.f6rOkeW;
        Iterator it = Y8dQu.f6rOkeW().iterator();
        while (true) {
            obj2 = null;
            if (!it.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it.next();
            if (((w0ntNMG) obj3).f6rOkeW.equals(str)) {
                break;
            }
        }
        w0ntNMG w0ntnmg = (w0ntNMG) obj3;
        if (w0ntnmg != null) {
            return w0ntnmg.whjgU;
        }
        Iterator it2 = Y8dQu.f6rOkeW.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((w0ntNMG) next).f6rOkeW.equals(str)) {
                obj2 = next;
                break;
            }
        }
        w0ntNMG w0ntnmg2 = (w0ntNMG) obj2;
        return w0ntnmg2 != null ? w0ntnmg2.whjgU : str;
    }
}
