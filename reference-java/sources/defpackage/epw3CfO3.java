package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class epw3CfO3 extends L79aD8 {
    public static final epw3CfO3 K9OlLG = new epw3CfO3(new Object[0], 0);
    public final transient Object[] LyrUgTu;
    public final transient int wZgCypW;

    public epw3CfO3(Object[] objArr, int i) {
        super(0);
        this.LyrUgTu = objArr;
        this.wZgCypW = i;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final Object[] ETXmI() {
        return this.LyrUgTu;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final int UgSSdblux() {
        return this.wZgCypW;
    }

    @Override // java.util.List
    public final Object get(int i) {
        EffectDef_lpDEzQ097.pCMOplmOO(i, this.wZgCypW);
        Object obj = this.LyrUgTu[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.L79aD8, defpackage.DataModel_NoQRLUKIE
    public final int l844Z(Object[] objArr) {
        Object[] objArr2 = this.LyrUgTu;
        int i = this.wZgCypW;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.DataModel_NoQRLUKIE
    public final int pCMOplmOO() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.wZgCypW;
    }
}
