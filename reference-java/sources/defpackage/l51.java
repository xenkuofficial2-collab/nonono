package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class l51 extends h41 {
    public static final l51 yzolvGg = new l51(new Object[0], 0);
    public final transient int ETXmI;
    public final transient Object[] QVd7WzeM;

    public l51(Object[] objArr, int i) {
        this.QVd7WzeM = objArr;
        this.ETXmI = i;
    }

    @Override // defpackage.DataModel_b41
    public final int ETXmI() {
        return this.ETXmI;
    }

    @Override // defpackage.DataModel_b41
    public final boolean LyrUgTu() {
        return false;
    }

    @Override // defpackage.DataModel_b41
    public final Object[] UgSSdblux() {
        return this.QVd7WzeM;
    }

    @Override // java.util.List
    public final Object get(int i) {
        PoseTrack_ATPsxy9L.WfEYtijf(i, this.ETXmI);
        Object obj = this.QVd7WzeM[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.DataModel_b41
    public final int pCMOplmOO() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ETXmI;
    }

    @Override // defpackage.h41, defpackage.DataModel_b41
    public final int wZgCypW(Object[] objArr, int i) {
        Object[] objArr2 = this.QVd7WzeM;
        int i2 = this.ETXmI;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }
}
