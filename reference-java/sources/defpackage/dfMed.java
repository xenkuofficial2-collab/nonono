package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class dfMed extends AbstractMap implements Map, NmmK3C {
    public QU1NFV AAWjF6fH = new QU1NFV(1);
    public XlxuYhds9 ADIKda;
    public Object ETXmI;
    public int LyrUgTu;
    public QP2v47NP8 QVd7WzeM;
    public int yzolvGg;

    public dfMed(XlxuYhds9 xlxuYhds9) {
        this.ADIKda = xlxuYhds9;
        this.QVd7WzeM = xlxuYhds9.QVd7WzeM;
        this.LyrUgTu = xlxuYhds9.ETXmI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.QVd7WzeM = QP2v47NP8.l844Z;
        ezDzCv6(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.QVd7WzeM.ul9uLJUM(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new Qza0OVQ(0, this);
    }

    public final void ezDzCv6(int i) {
        this.LyrUgTu = i;
        this.yzolvGg++;
    }

    /* renamed from: f6rOkeW */
    public XlxuYhds9 whjgU() {
        QP2v47NP8 qP2v47NP8 = this.QVd7WzeM;
        XlxuYhds9 xlxuYhds9 = this.ADIKda;
        if (qP2v47NP8 != xlxuYhds9.QVd7WzeM) {
            this.AAWjF6fH = new QU1NFV(1);
            xlxuYhds9 = new XlxuYhds9(this.QVd7WzeM, this.LyrUgTu);
        }
        this.ADIKda = xlxuYhds9;
        return xlxuYhds9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.QVd7WzeM.HFMOOd6dn(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new Qza0OVQ(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.ETXmI = null;
        this.QVd7WzeM = this.QVd7WzeM.ETXmI(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.ETXmI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        XlxuYhds9 xlxuYhds9 = null;
        XlxuYhds9 xlxuYhds92 = map instanceof XlxuYhds9 ? (XlxuYhds9) map : null;
        if (xlxuYhds92 == null) {
            dfMed dfmed = map instanceof dfMed ? (dfMed) map : null;
            if (dfmed != null) {
                xlxuYhds9 = dfmed.whjgU();
            }
        } else {
            xlxuYhds9 = xlxuYhds92;
        }
        if (xlxuYhds9 == null) {
            super.putAll(map);
            return;
        }
        CF1gB cF1gB = new CF1gB();
        cF1gB.f6rOkeW = 0;
        int i = this.LyrUgTu;
        QP2v47NP8 qP2v47NP8 = this.QVd7WzeM;
        QP2v47NP8 qP2v47NP82 = xlxuYhds9.QVd7WzeM;
        qP2v47NP82.getClass();
        this.QVd7WzeM = qP2v47NP8.yzolvGg(qP2v47NP82, 0, cF1gB, this);
        int i2 = (xlxuYhds9.ETXmI + i) - cF1gB.f6rOkeW;
        if (i != i2) {
            ezDzCv6(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.LyrUgTu;
        QP2v47NP8 wZgCypW = this.QVd7WzeM.wZgCypW(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (wZgCypW == null) {
            wZgCypW = QP2v47NP8.l844Z;
        }
        this.QVd7WzeM = wZgCypW;
        return i != this.LyrUgTu;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.LyrUgTu;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new unUAI(1, this);
    }

    public /* bridge */ XlxuYhds9 whjgU() {
        return whjgU();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.ETXmI = null;
        QP2v47NP8 LyrUgTu = this.QVd7WzeM.LyrUgTu(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (LyrUgTu == null) {
            LyrUgTu = QP2v47NP8.l844Z;
        }
        this.QVd7WzeM = LyrUgTu;
        return this.ETXmI;
    }
}
