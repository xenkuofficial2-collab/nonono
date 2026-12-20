package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class K4SMN7X implements MXY7djyM {
    public final mxGS9MdWo f6rOkeW;

    public K4SMN7X(mxGS9MdWo mxgs9mdwo) {
        this.f6rOkeW = mxgs9mdwo;
    }

    @Override // defpackage.OKFRHO
    /* renamed from: UgSSdblux, reason: merged with bridge method [inline-methods] */
    public final GLRender_Cttwo f6rOkeW(UXKMcjV uXKMcjV) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i;
        mxGS9MdWo mxgs9mdwo = this.f6rOkeW;
        Gd97N gd97N = mxgs9mdwo.whjgU;
        qBgseOMd qbgseomd = new qBgseOMd(gd97N.l844Z + 2);
        Gd97N gd97N2 = new Gd97N(gd97N.l844Z);
        int[] iArr3 = gd97N.whjgU;
        Object[] objArr3 = gd97N.ezDzCv6;
        long[] jArr = gd97N.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            ZoL1zjUz zoL1zjUz = (ZoL1zjUz) objArr3[i6];
                            qbgseomd.f6rOkeW(i7);
                            i = i3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            gd97N2.pCMOplmOO(i7, new mhhsCNCpe((Dr4CJZP) uXKMcjV.f6rOkeW.invoke(zoL1zjUz.f6rOkeW), zoL1zjUz.whjgU));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!gd97N.f6rOkeW(0)) {
            int Ads_i8 = qbgseomd.whjgU;
            if (Ads_i8 < 0) {
                Analytics_xd5R7wH.pCMOplmOO("Index must be between 0 and size");
                return null;
            }
            qbgseomd.whjgU(Ads_i8 + 1);
            int[] iArr4 = qbgseomd.f6rOkeW;
            int UI_i9 = qbgseomd.whjgU;
            if (UI_i9 != 0) {
                vgE25n5N.EdgpIq(1, 0, UI_i9, iArr4, iArr4);
            }
            iArr4[0] = 0;
            qbgseomd.whjgU++;
        }
        if (!gd97N.f6rOkeW(mxgs9mdwo.f6rOkeW)) {
            qbgseomd.f6rOkeW(mxgs9mdwo.f6rOkeW);
        }
        int i10 = qbgseomd.whjgU;
        if (i10 != 0) {
            int[] iArr5 = qbgseomd.f6rOkeW;
            iArr5.getClass();
            Arrays.sort(iArr5, 0, i10);
        }
        return new GLRender_Cttwo(qbgseomd, gd97N2, mxgs9mdwo.f6rOkeW, LYqOGN.ezDzCv6);
    }
}
