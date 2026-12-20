package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class rr1 extends nr1 {
    public static final /* synthetic */ int whjgU = 0;

    static {
        qr1.f6rOkeW(Collections.EMPTY_MAP);
    }

    public static taSWezs7g f6rOkeW(int i) {
        return new taSWezs7g(i);
    }

    @Override // defpackage.tr1
    /* renamed from: whjgU, reason: merged with bridge method [inline-methods] */
    public final Map ul9uLJUM() {
        Map map = this.f6rOkeW;
        LinkedHashMap v1apS = EffectDef_bapWYK.v1apS(map.size());
        for (Map.Entry entry : map.entrySet()) {
            v1apS.put(entry.getKey(), ((tr1) entry.getValue()).ul9uLJUM());
        }
        return Collections.unmodifiableMap(v1apS);
    }
}
