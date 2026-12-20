package defpackage;

/* loaded from: classes2.dex */
public final class hl extends km {
    public final transient int ETXmI;
    public final transient int QVd7WzeM;
    public final /* synthetic */ km yzolvGg;

    public hl(km kmVar, int i, int i2) {
        this.yzolvGg = kmVar;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
    }

    @Override // defpackage.DataModel_dk
    public final Object[] LyrUgTu() {
        return this.yzolvGg.LyrUgTu();
    }

    @Override // defpackage.DataModel_dk
    public final int UgSSdblux() {
        return this.yzolvGg.pCMOplmOO() + this.QVd7WzeM + this.ETXmI;
    }

    @Override // java.util.List
    public final Object get(int i) {
        PoseTrack_qaKvrPKX.JDp16(i, this.ETXmI);
        return this.yzolvGg.get(i + this.QVd7WzeM);
    }

    @Override // defpackage.DataModel_dk
    public final int pCMOplmOO() {
        return this.yzolvGg.pCMOplmOO() + this.QVd7WzeM;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ETXmI;
    }

    @Override // defpackage.km, java.util.List
    /* renamed from: wZgCypW, reason: merged with bridge method [inline-methods] */
    public final km subList(int i, int i2) {
        PoseTrack_qaKvrPKX.jFnKp(i, i2, this.ETXmI);
        int i3 = this.QVd7WzeM;
        return this.yzolvGg.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.DataModel_dk
    public final boolean yzolvGg() {
        return true;
    }
}
