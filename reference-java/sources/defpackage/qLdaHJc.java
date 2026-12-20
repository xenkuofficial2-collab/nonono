package defpackage;

/* loaded from: classes2.dex */
public final class qLdaHJc extends WuNk8 {
    public final transient WuNk8 LyrUgTu;

    public qLdaHJc(WuNk8 wuNk8) {
        super(1);
        this.LyrUgTu = wuNk8;
    }

    @Override // defpackage.WuNk8, java.util.List
    /* renamed from: O6GpiiET */
    public final WuNk8 subList(int i, int i2) {
        WuNk8 wuNk8 = this.LyrUgTu;
        PoseTrack_ATPsxy9L.w1oFEcp8(i, i2, wuNk8.size());
        return wuNk8.subList(wuNk8.size() - i2, wuNk8.size() - i).rGxYDgGQl();
    }

    @Override // defpackage.WuNk8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.LyrUgTu.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        WuNk8 wuNk8 = this.LyrUgTu;
        PoseTrack_ATPsxy9L.nxY6Wnl(i, wuNk8.size());
        return wuNk8.get((wuNk8.size() - 1) - i);
    }

    @Override // defpackage.WuNk8, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.LyrUgTu.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.WuNk8, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.LyrUgTu.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // defpackage.WuNk8
    public final WuNk8 rGxYDgGQl() {
        return this.LyrUgTu;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.LyrUgTu.size();
    }
}
