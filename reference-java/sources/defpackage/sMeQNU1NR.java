package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class sMeQNU1NR implements luC5pdV {
    public final RIs4oPKOG AAWjF6fH;
    public final long ADIKda;
    public final PoseTrack_xiegq ETXmI;
    public final ecaa0 K9OlLG;
    public final AvIAoYRpB LyrUgTu;
    public final QTGT2 O6GpiiET;
    public final int QVd7WzeM;
    public final hdAhOqJsy VqSO4Lt;
    public final hdAhOqJsy qLct9R1Ik;
    public final QTGT2 rGxYDgGQl;
    public final hdAhOqJsy rj2oTU;
    public final ecaa0 wZgCypW;
    public final AvIAoYRpB yzolvGg;

    public sMeQNU1NR(long j, RIs4oPKOG rIs4oPKOG, PoseTrack_xiegq xiegqVar) {
        int tbvUv = rIs4oPKOG.tbvUv(48.0f);
        this.ADIKda = j;
        this.AAWjF6fH = rIs4oPKOG;
        this.QVd7WzeM = tbvUv;
        this.ETXmI = xiegqVar;
        int tbvUv2 = rIs4oPKOG.tbvUv(Float.intBitsToFloat((int) (j >> 32)));
        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
        this.yzolvGg = new AvIAoYRpB(ncUaWNd, ncUaWNd, tbvUv2);
        NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.u7AVZt5;
        this.LyrUgTu = new AvIAoYRpB(ncUaWNd2, ncUaWNd2, tbvUv2);
        this.wZgCypW = new ecaa0(EffectDef_wUzRf.ETXmI);
        this.K9OlLG = new ecaa0(EffectDef_wUzRf.yzolvGg);
        int tbvUv3 = rIs4oPKOG.tbvUv(Float.intBitsToFloat((int) (j & 4294967295L)));
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.v1apS;
        this.VqSO4Lt = new hdAhOqJsy(rn7KVJ, rn7KVJ2, tbvUv3);
        this.qLct9R1Ik = new hdAhOqJsy(rn7KVJ2, rn7KVJ, tbvUv3);
        this.rj2oTU = new hdAhOqJsy(DepthMeshTextureRenderer.O6GpiiET, rn7KVJ, tbvUv3);
        this.rGxYDgGQl = new QTGT2(rn7KVJ, tbvUv);
        this.O6GpiiET = new QTGT2(rn7KVJ2, tbvUv);
    }

    @Override // defpackage.luC5pdV
    public final long UgSSdblux(ulLZ5hwB ullz5hwb, long j, bf7HG bf7hg, long j2) {
        ulLZ5hwB ullz5hwb2;
        long j3;
        char c;
        int i;
        int i2;
        int i3;
        char c2 = ' ';
        int i4 = (int) (j >> 32);
        boolean Ads_z = true;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(this.yzolvGg, this.LyrUgTu, ((int) (ullz5hwb.f6rOkeW() >> 32)) < i4 / 2 ? this.wZgCypW : this.K9OlLG);
        int size = w1oFEcp8.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                ullz5hwb2 = ullz5hwb;
                j3 = j;
                c = c2;
                i = 0;
                break;
            }
            HDN5dbK hDN5dbK = (HDN5dbK) w1oFEcp8.get(i5);
            int i6 = (int) (j2 >> c2);
            int i7 = size;
            c = c2;
            j3 = j;
            int Ads_i8 = i5;
            ullz5hwb2 = ullz5hwb;
            i = hDN5dbK.f6rOkeW(ullz5hwb2, j3, i6, bf7hg);
            if (Ads_i8 == w1oFEcp8.size() - 1 || (i >= 0 && i6 + i <= i4)) {
                break;
            }
            i5 = Ads_i8 + 1;
            size = i7;
            c2 = c;
        }
        int UI_i9 = (int) (j3 & 4294967295L);
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, ((int) (ullz5hwb2.f6rOkeW() & 4294967295L)) < UI_i9 / 2 ? this.rGxYDgGQl : this.O6GpiiET);
        int size2 = w1oFEcp82.size();
        int i10 = 0;
        while (i10 < size2) {
            boolean z2 = Ads_z;
            int i11 = (int) (j2 & 4294967295L);
            int f6rOkeW = ((QMO63h) w1oFEcp82.get(i10)).f6rOkeW(ullz5hwb2, j3, i11);
            if (i10 == w1oFEcp82.size() - 1 || (f6rOkeW >= (i3 = this.QVd7WzeM) && i11 + f6rOkeW <= UI_i9 - i3)) {
                i2 = f6rOkeW;
                break;
            }
            i10++;
            Ads_z = z2;
        }
        i2 = 0;
        long j4 = (i << c) | (i2 & 4294967295L);
        this.ETXmI.invoke(ullz5hwb2, Timeline_vOY1MgJ.whjgU(j4, j2));
        return j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sMeQNU1NR)) {
            return false;
        }
        sMeQNU1NR smeqnu1nr = (sMeQNU1NR) obj;
        return this.ADIKda == smeqnu1nr.ADIKda && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, smeqnu1nr.AAWjF6fH) && this.QVd7WzeM == smeqnu1nr.QVd7WzeM && EffectDef_kpF3wsvz.efpUr(this.ETXmI, smeqnu1nr.ETXmI);
    }

    public final int hashCode() {
        return this.ETXmI.hashCode() + lwH0w.ezDzCv6(this.QVd7WzeM, (this.AAWjF6fH.hashCode() + (Long.hashCode(this.ADIKda) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) sSLkG.f6rOkeW(this.ADIKda)) + ", density=" + this.AAWjF6fH + ", verticalMargin=" + this.QVd7WzeM + ", onPositionCalculated=" + this.ETXmI + ')';
    }
}
