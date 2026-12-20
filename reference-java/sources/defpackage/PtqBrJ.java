package defpackage;

import java.util.HashMap;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/* loaded from: classes2.dex */
public final class PtqBrJ extends ScriptableObject {
    public final HashMap ADIKda = new HashMap();
    public final HashMap AAWjF6fH = new HashMap();

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public final Object get(String str, Scriptable scriptable) {
        str.getClass();
        scriptable.getClass();
        Object obj = super.get(str, scriptable);
        Object obj2 = Scriptable.NOT_FOUND;
        if (!EffectDef_kpF3wsvz.efpUr(obj, obj2)) {
            return obj;
        }
        OeH2scV0n oeH2scV0n = (OeH2scV0n) this.ADIKda.get(str);
        if (oeH2scV0n == null) {
            return obj2;
        }
        HashMap hashMap = this.AAWjF6fH;
        if (hashMap.containsKey(str)) {
            return hashMap.get(str);
        }
        Object f6rOkeW = oeH2scV0n.f6rOkeW();
        if (f6rOkeW == null) {
            f6rOkeW = Undefined.instance;
        }
        hashMap.put(str, f6rOkeW);
        return f6rOkeW;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public final String getClassName() {
        return "Object";
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public final boolean has(String str, Scriptable scriptable) {
        str.getClass();
        scriptable.getClass();
        return this.ADIKda.containsKey(str) || super.has(str, scriptable);
    }

    public final void l844Z(OeH2scV0n oeH2scV0n, String str) {
        str.getClass();
        this.ADIKda.put(str, oeH2scV0n);
    }
}
