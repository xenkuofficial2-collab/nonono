package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class taSWezs7g {
    public final LinkedHashMap f6rOkeW;

    public taSWezs7g() {
        this.f6rOkeW = new LinkedHashMap();
    }

    public void ezDzCv6(String str, tr1 tr1Var) {
        if (tr1Var != null) {
            this.f6rOkeW.put(str, tr1Var);
        } else {
            Analytics_hLre3N.HFMOOd6dn("provider");
        }
    }

    public void f6rOkeW(zSwqAfXe zswqafxe, dLG4I dlg4i) {
        dlg4i.getClass();
        LinkedHashMap linkedHashMap = this.f6rOkeW;
        if (!linkedHashMap.containsKey(zswqafxe)) {
            linkedHashMap.put(zswqafxe, new chAES(zswqafxe, dlg4i));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + Timeline_lw0.YjE2wtb2(zswqafxe) + '.').toString());
    }

    public rr1 l844Z() {
        return new rr1(this.f6rOkeW);
    }

    public void ul9uLJUM(String str, tr1 tr1Var) {
        ezDzCv6(str, tr1Var);
    }

    public UI_uv0 whjgU() {
        Collection values = this.f6rOkeW.values();
        values.getClass();
        chAES[] chaesArr = (chAES[]) values.toArray(new chAES[0]);
        return new UI_uv0(8, (chAES[]) Arrays.copyOf(chaesArr, chaesArr.length));
    }

    public taSWezs7g(int i) {
        this.f6rOkeW = EffectDef_bapWYK.v1apS(i);
    }
}
