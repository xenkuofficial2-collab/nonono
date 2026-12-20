package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class mr extends km {
    public static final mr yzolvGg = new mr(new Object[0], 0);
    public final transient int ETXmI;
    public final transient Object[] QVd7WzeM;

    public mr(Object[] objArr, int i) {
        this.QVd7WzeM = objArr;
        this.ETXmI = i;
    }

    @Override // defpackage.DataModel_dk
    public final Object[] LyrUgTu() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.DataModel_dk
    public final int UgSSdblux() {
        return this.ETXmI;
    }

    @Override // java.util.List
    public final Object get(int i) {
        PoseTrack_qaKvrPKX.JDp16(i, this.ETXmI);
        Object obj = this.QVd7WzeM[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.km, defpackage.DataModel_dk
    public final int l844Z(Object[] objArr) {
        Object[] objArr2 = this.QVd7WzeM;
        int i = this.ETXmI;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.DataModel_dk
    public final int pCMOplmOO() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ETXmI;
    }

    @Override // defpackage.DataModel_dk
    public final boolean yzolvGg() {
        return false;
    }
}
