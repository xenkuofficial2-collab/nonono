package defpackage;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class lEbGzP implements Comparator {
    public final /* synthetic */ double AAWjF6fH;
    public final /* synthetic */ elzyV ADIKda;

    public lEbGzP(elzyV elzyv, double d) {
        this.ADIKda = elzyv;
        this.AAWjF6fH = d;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        DataModel_yluye yluyeVar = (DataModel_yluye) obj;
        IT7vTij4 iT7vTij4 = (IT7vTij4) yluyeVar.ADIKda;
        IT7vTij4 iT7vTij42 = (IT7vTij4) yluyeVar.AAWjF6fH;
        double d = this.AAWjF6fH;
        elzyV elzyv = this.ADIKda;
        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj2;
        return Timeline_vOY1MgJ.yzolvGg(Double.valueOf(EffectDef_p54LN8d.LjzdkTaiR(d, elzyv, iT7vTij4, iT7vTij42)), Double.valueOf(EffectDef_p54LN8d.LjzdkTaiR(d, elzyv, (IT7vTij4) yluyeVar2.ADIKda, (IT7vTij4) yluyeVar2.AAWjF6fH)));
    }
}
