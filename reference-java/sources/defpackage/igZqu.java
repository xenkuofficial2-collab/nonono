package defpackage;

/* loaded from: classes2.dex */
public class igZqu extends KEnXnDQ4 implements Dnch79Iri, QfjWaFuW1, EevsR {
    public final int K9OlLG;
    public final int wZgCypW;

    public igZqu(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.wZgCypW = i;
        this.K9OlLG = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [QfjWaFuW1] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof igZqu) {
            igZqu igzqu = (igZqu) obj;
            return this.ETXmI.equals(igzqu.ETXmI) && this.yzolvGg.equals(igzqu.yzolvGg) && this.K9OlLG == igzqu.K9OlLG && this.wZgCypW == igzqu.wZgCypW && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, igzqu.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(pCMOplmOO(), igzqu.pCMOplmOO());
        }
        if (!(obj instanceof igZqu)) {
            return false;
        }
        ?? r0 = this.ADIKda;
        if (r0 == 0) {
            ul9uLJUM();
            this.ADIKda = this;
        } else {
            this = r0;
        }
        return obj.equals(this);
    }

    @Override // defpackage.Dnch79Iri
    public final int getArity() {
        return this.wZgCypW;
    }

    public final int hashCode() {
        return this.yzolvGg.hashCode() + cJndfciT.ETXmI(pCMOplmOO() == null ? 0 : pCMOplmOO().hashCode() * 31, 31, this.ETXmI);
    }

    public final String toString() {
        QfjWaFuW1 qfjWaFuW1 = this.ADIKda;
        if (qfjWaFuW1 == null) {
            ul9uLJUM();
            this.ADIKda = this;
            qfjWaFuW1 = this;
        }
        if (qfjWaFuW1 != this) {
            return qfjWaFuW1.toString();
        }
        String str = this.ETXmI;
        return "<init>".equals(str) ? "constructor (Kotlin reflection Net_is not available)" : H6OWkXZ5h.VqSO4Lt("function ", str, " (Kotlin reflection Net_is not available)");
    }

    @Override // defpackage.KEnXnDQ4
    public final QfjWaFuW1 ul9uLJUM() {
        DHsPDwe.f6rOkeW.getClass();
        return this;
    }

    public igZqu(int i, Class cls, String str, String str2, int i2) {
        this(i, DataModel_DbhuhH.ADIKda, cls, str, str2, i2, 0);
    }
}
