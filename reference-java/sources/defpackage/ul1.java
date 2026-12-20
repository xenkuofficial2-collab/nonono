package defpackage;

/* loaded from: classes2.dex */
public final class ul1 extends sl1 {
    public final DataModel_bm1 ADIKda = new DataModel_bm1();

    public final sl1 ETXmI(String str) {
        return (sl1) this.ADIKda.get(str);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof ul1) && ((ul1) obj).ADIKda.equals(this.ADIKda);
        }
        return true;
    }

    public final int hashCode() {
        return this.ADIKda.hashCode();
    }
}
