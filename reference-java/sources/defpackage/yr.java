package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class yr extends km {
    public final /* synthetic */ ps QVd7WzeM;

    public yr(ps psVar) {
        this.QVd7WzeM = psVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        ps psVar = this.QVd7WzeM;
        PoseTrack_qaKvrPKX.JDp16(i, psVar.LyrUgTu);
        Object[] objArr = psVar.yzolvGg;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.QVd7WzeM.LyrUgTu;
    }

    @Override // defpackage.DataModel_dk
    public final boolean yzolvGg() {
        return true;
    }
}
