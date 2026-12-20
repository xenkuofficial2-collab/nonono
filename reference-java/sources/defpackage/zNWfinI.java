package defpackage;

/* loaded from: classes2.dex */
public abstract class zNWfinI extends KEnXnDQ4 implements VI0YGtRVO {
    public final boolean wZgCypW;

    public zNWfinI(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.wZgCypW = (i & 2) == 2;
    }

    public final QfjWaFuW1 QVd7WzeM() {
        if (this.wZgCypW) {
            return this;
        }
        QfjWaFuW1 qfjWaFuW1 = this.ADIKda;
        if (qfjWaFuW1 != null) {
            return qfjWaFuW1;
        }
        QfjWaFuW1 ul9uLJUM = ul9uLJUM();
        this.ADIKda = ul9uLJUM;
        return ul9uLJUM;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zNWfinI) {
            zNWfinI znwfini = (zNWfinI) obj;
            return pCMOplmOO().equals(znwfini.pCMOplmOO()) && this.ETXmI.equals(znwfini.ETXmI) && this.yzolvGg.equals(znwfini.yzolvGg) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, znwfini.AAWjF6fH);
        }
        if (obj instanceof VI0YGtRVO) {
            return obj.equals(QVd7WzeM());
        }
        return false;
    }

    public final int hashCode() {
        return this.yzolvGg.hashCode() + cJndfciT.ETXmI(pCMOplmOO().hashCode() * 31, 31, this.ETXmI);
    }

    public final String toString() {
        QfjWaFuW1 QVd7WzeM = QVd7WzeM();
        if (QVd7WzeM != this) {
            return QVd7WzeM.toString();
        }
        return H6OWkXZ5h.rGxYDgGQl(this.ETXmI, " (Kotlin reflection Net_is not available)", new StringBuilder("property "));
    }
}
