package defpackage;

import java.util.AbstractMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class bj implements ji, xi {
    public final HashSet AAWjF6fH = new HashSet();
    public final xi ADIKda;

    public bj(oi oiVar) {
        this.ADIKda = oiVar;
    }

    @Override // defpackage.xi
    public final void UgSSdblux(String str, yg ygVar) {
        this.ADIKda.UgSSdblux(str, ygVar);
        this.AAWjF6fH.add(new AbstractMap.SimpleEntry(str, ygVar));
    }

    @Override // defpackage.xi
    public final void l844Z(String str, yg ygVar) {
        this.ADIKda.l844Z(str, ygVar);
        this.AAWjF6fH.remove(new AbstractMap.SimpleEntry(str, ygVar));
    }

    @Override // defpackage.ji, defpackage.pi
    public final void rj2oTU(String str) {
        this.ADIKda.rj2oTU(str);
    }
}
