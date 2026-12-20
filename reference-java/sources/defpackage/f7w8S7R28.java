package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class f7w8S7R28 extends L79aD8 {
    public final /* synthetic */ iQ991Kkd9 LyrUgTu;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public f7w8S7R28(iQ991Kkd9 iq991kkd9) {
        super(0);
        this.LyrUgTu = iq991kkd9;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        iQ991Kkd9 iq991kkd9 = this.LyrUgTu;
        EffectDef_lpDEzQ097.pCMOplmOO(i, iq991kkd9.K9OlLG);
        Object[] objArr = iq991kkd9.wZgCypW;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.LyrUgTu.K9OlLG;
    }
}
