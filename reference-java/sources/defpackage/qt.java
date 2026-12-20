package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class qt extends km {
    public final transient int ETXmI;
    public final transient Object[] QVd7WzeM;
    public final transient int yzolvGg;

    public qt(Object[] objArr, int i, int i2) {
        this.QVd7WzeM = objArr;
        this.ETXmI = i;
        this.yzolvGg = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        PoseTrack_qaKvrPKX.JDp16(i, this.yzolvGg);
        Object obj = this.QVd7WzeM[i + i + this.ETXmI];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.yzolvGg;
    }

    @Override // defpackage.DataModel_dk
    public final boolean yzolvGg() {
        return true;
    }
}
