package defpackage;

/* loaded from: classes2.dex */
public final class DcK009 extends L79aD8 {
    public final transient L79aD8 LyrUgTu;

    public DcK009(L79aD8 l79aD8) {
        super(0);
        this.LyrUgTu = l79aD8;
    }

    @Override // defpackage.L79aD8, java.util.List
    /* renamed from: O6GpiiET */
    public final L79aD8 subList(int i, int i2) {
        L79aD8 l79aD8 = this.LyrUgTu;
        EffectDef_lpDEzQ097.K9OlLG(i, i2, l79aD8.size());
        return l79aD8.subList(l79aD8.size() - i2, l79aD8.size() - i).rGxYDgGQl();
    }

    @Override // defpackage.L79aD8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.LyrUgTu.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        L79aD8 l79aD8 = this.LyrUgTu;
        EffectDef_lpDEzQ097.pCMOplmOO(i, l79aD8.size());
        return l79aD8.get((l79aD8.size() - 1) - i);
    }

    @Override // defpackage.L79aD8, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.LyrUgTu.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.L79aD8, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.LyrUgTu.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // defpackage.L79aD8
    public final L79aD8 rGxYDgGQl() {
        return this.LyrUgTu;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.LyrUgTu.size();
    }
}
