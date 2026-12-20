package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class EpZui6E extends WuNk8 {
    public static final EpZui6E K9OlLG = new EpZui6E(new Object[0], 0);
    public final transient Object[] LyrUgTu;
    public final transient int wZgCypW;

    public EpZui6E(Object[] objArr, int i) {
        super(1);
        this.LyrUgTu = objArr;
        this.wZgCypW = i;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final int K9OlLG() {
        return 0;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final int VqSO4Lt() {
        return this.wZgCypW;
    }

    @Override // java.util.List
    public final Object get(int i) {
        PoseTrack_ATPsxy9L.nxY6Wnl(i, this.wZgCypW);
        Object obj = this.LyrUgTu[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.WuNk8, defpackage.DataModel_NoQRLUKIE
    public final int rj2oTU(Object[] objArr) {
        Object[] objArr2 = this.LyrUgTu;
        int i = this.wZgCypW;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.wZgCypW;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final Object[] wZgCypW() {
        return this.LyrUgTu;
    }
}
