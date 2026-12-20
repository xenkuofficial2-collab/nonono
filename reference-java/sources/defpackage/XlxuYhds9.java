package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class XlxuYhds9 extends suym7 implements Map, ySPXLQfd {
    public static final XlxuYhds9 yzolvGg = new XlxuYhds9(QP2v47NP8.l844Z, 0);
    public final int ETXmI;
    public final QP2v47NP8 QVd7WzeM;

    public XlxuYhds9(QP2v47NP8 qP2v47NP8, int i) {
        this.QVd7WzeM = qP2v47NP8;
        this.ETXmI = i;
    }

    public final XlxuYhds9 HFMOOd6dn(Object obj, FkuvdoA fkuvdoA) {
        pv O6GpiiET = this.QVd7WzeM.O6GpiiET(obj != null ? obj.hashCode() : 0, obj, fkuvdoA, 0);
        return O6GpiiET == null ? this : new XlxuYhds9((QP2v47NP8) O6GpiiET.QVd7WzeM, this.ETXmI + O6GpiiET.AAWjF6fH);
    }

    public /* bridge */ dfMed UgSSdblux() {
        return l844Z();
    }

    @Override // defpackage.suym7, java.util.Map
    public boolean containsKey(Object obj) {
        return this.QVd7WzeM.ul9uLJUM(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.suym7
    public final int ezDzCv6() {
        return this.ETXmI;
    }

    @Override // defpackage.suym7
    public final Set f6rOkeW() {
        return new nwHDQQer(this, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.QVd7WzeM.HFMOOd6dn(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public dfMed l844Z() {
        return new dfMed(this);
    }

    @Override // defpackage.suym7
    public final Collection ul9uLJUM() {
        return new KKRmelS6(this, 1);
    }

    @Override // defpackage.suym7
    public final Set whjgU() {
        return new nwHDQQer(this, 1);
    }
}
