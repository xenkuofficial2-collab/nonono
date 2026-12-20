package androidx.compose.foundation.lazy.layout;

import defpackage.BVWVeKmIb;
import defpackage.CftwEg;
import defpackage.J0ipPBO;
import defpackage.Kbp5XgXS7;
import defpackage.WPeoRG;
import defpackage.XeQ1CJr;
import defpackage.ZX2rm3VDs;
import defpackage.aJJ4oDESN;
import defpackage.djDXJgNn;
import defpackage.kpF3wsvz;
import defpackage.lwH0w;
import defpackage.pGtTvCWjs;
import defpackage.w0;
import defpackage.wm1;
import defpackage.xxxBs8;
import defpackage.yC65XAtdg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class BJ6if9D7 {
    public final xxxBs8 ADIKda;
    public final ArrayList HFMOOd6dn;
    public final ArrayList UgSSdblux;
    public final Kbp5XgXS7 ezDzCv6;
    public final J0ipPBO f6rOkeW;
    public final ArrayList l844Z;
    public final ArrayList pCMOplmOO;
    public final ArrayList ul9uLJUM;
    public w0 whjgU;

    public BJ6if9D7() {
        long[] jArr = aJJ4oDESN.f6rOkeW;
        this.f6rOkeW = new J0ipPBO();
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        this.ezDzCv6 = new Kbp5XgXS7();
        this.ul9uLJUM = new ArrayList();
        this.l844Z = new ArrayList();
        this.UgSSdblux = new ArrayList();
        this.HFMOOd6dn = new ArrayList();
        this.pCMOplmOO = new ArrayList();
        this.ADIKda = new pGtTvCWjs(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            public final BJ6if9D7 f6rOkeW;

            {
                this.f6rOkeW = this;
            }

            @Override // defpackage.pGtTvCWjs
            public final void ADIKda(WPeoRG wPeoRG) {
                yC65XAtdg yc65xatdg = (yC65XAtdg) wPeoRG;
                BJ6if9D7 bJ6if9D7 = yc65xatdg.LjzdkTaiR;
                BJ6if9D7 bJ6if9D72 = this.f6rOkeW;
                if (kpF3wsvz.efpUr(bJ6if9D7, bJ6if9D72) || !yc65xatdg.ADIKda.v1apS) {
                    return;
                }
                BJ6if9D7 bJ6if9D73 = yc65xatdg.LjzdkTaiR;
                bJ6if9D73.ul9uLJUM();
                bJ6if9D73.whjgU = null;
                yc65xatdg.LjzdkTaiR = bJ6if9D72;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && this.f6rOkeW == ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f6rOkeW;
            }

            public final int hashCode() {
                return this.f6rOkeW.hashCode();
            }

            @Override // defpackage.pGtTvCWjs
            public final WPeoRG pCMOplmOO() {
                yC65XAtdg yc65xatdg = new yC65XAtdg();
                yc65xatdg.LjzdkTaiR = this.f6rOkeW;
                return yc65xatdg;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f6rOkeW + ')';
            }
        };
    }

    public static int l844Z(int[] iArr, djDXJgNn djdxjgnn) {
        int AAWjF6fH = djdxjgnn.AAWjF6fH();
        int ul9uLJUM = djdxjgnn.ul9uLJUM() + AAWjF6fH;
        int i = 0;
        while (AAWjF6fH < ul9uLJUM) {
            int ezDzCv6 = djdxjgnn.ezDzCv6() + iArr[AAWjF6fH];
            iArr[AAWjF6fH] = ezDzCv6;
            i = Math.max(i, ezDzCv6);
            AAWjF6fH++;
        }
        return i;
    }

    public final void ezDzCv6(int i, int i2, ArrayList arrayList, w0 w0Var, wm1 wm1Var, boolean z, int i3, boolean z2, int i4, int i5) {
        Throwable th;
        Object[] objArr;
        Object[] objArr2;
        int i6;
        w0 w0Var2 = this.whjgU;
        this.whjgU = w0Var;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            djDXJgNn djdxjgnn = (djDXJgNn) arrayList.get(i7);
            int whjgU = djdxjgnn.whjgU();
            for (int i8 = 0; i8 < whjgU; i8++) {
                djdxjgnn.l844Z(i8);
            }
        }
        J0ipPBO j0ipPBO = this.f6rOkeW;
        if (j0ipPBO.ADIKda()) {
            ul9uLJUM();
            return;
        }
        boolean z3 = z || !z2;
        Object[] objArr3 = j0ipPBO.whjgU;
        long[] jArr = j0ipPBO.f6rOkeW;
        int i9 = 2;
        int length = jArr.length - 2;
        Kbp5XgXS7 kbp5XgXS7 = this.ezDzCv6;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j = jArr[i10];
                int i11 = i10;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    long j2 = j;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j2 & 255) < 128) {
                            kbp5XgXS7.f6rOkeW(objArr3[(i11 << 3) + i13]);
                        }
                        j2 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length) {
                    break;
                } else {
                    i10 = i11 + 1;
                }
            }
        }
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            djDXJgNn djdxjgnn2 = (djDXJgNn) arrayList.get(i14);
            kbp5XgXS7.ETXmI(djdxjgnn2.getKey());
            int whjgU2 = djdxjgnn2.whjgU();
            for (int i15 = 0; i15 < whjgU2; i15++) {
                djdxjgnn2.l844Z(i15);
            }
            lwH0w.kYyJL6z(j0ipPBO.QVd7WzeM(djdxjgnn2.getKey()));
        }
        int[] iArr = new int[i3];
        Throwable th2 = null;
        ArrayList arrayList2 = this.l844Z;
        ArrayList arrayList3 = this.ul9uLJUM;
        if (z3 && w0Var2 != null) {
            if (arrayList3.isEmpty()) {
                i6 = 0;
            } else {
                if (arrayList3.size() > 1) {
                    ZX2rm3VDs.CaRhJh1(arrayList3, new XeQ1CJr(w0Var2, i9));
                }
                if (arrayList3.size() > 0) {
                    djDXJgNn djdxjgnn3 = (djDXJgNn) arrayList3.get(0);
                    l844Z(iArr, djdxjgnn3);
                    Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(djdxjgnn3.getKey());
                    HFMOOd6dn.getClass();
                    lwH0w.kYyJL6z(HFMOOd6dn);
                    djdxjgnn3.ADIKda(0);
                    throw null;
                }
                i6 = 0;
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList2.isEmpty()) {
                if (arrayList2.size() > 1) {
                    ZX2rm3VDs.CaRhJh1(arrayList2, new XeQ1CJr(w0Var2, i6));
                }
                if (arrayList2.size() > 0) {
                    djDXJgNn djdxjgnn4 = (djDXJgNn) arrayList2.get(i6);
                    l844Z(iArr, djdxjgnn4);
                    Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(djdxjgnn4.getKey());
                    HFMOOd6dn2.getClass();
                    lwH0w.kYyJL6z(HFMOOd6dn2);
                    djdxjgnn4.ADIKda(i6);
                    throw null;
                }
                Arrays.fill(iArr, i6, i3, i6);
            }
        }
        Object[] objArr4 = kbp5XgXS7.whjgU;
        long[] jArr2 = kbp5XgXS7.f6rOkeW;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i16 = 0;
            while (true) {
                long j3 = jArr2[i16];
                th = th2;
                long[] jArr3 = jArr2;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr4;
                            lwH0w.kYyJL6z(j0ipPBO.HFMOOd6dn(objArr2[(i16 << 3) + i18]));
                        } else {
                            objArr2 = objArr4;
                        }
                        j3 >>= 8;
                        i18++;
                        objArr4 = objArr2;
                    }
                    objArr = objArr4;
                    if (i17 != 8) {
                        break;
                    }
                } else {
                    objArr = objArr4;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
                th2 = th;
                jArr2 = jArr3;
                objArr4 = objArr;
            }
        } else {
            th = null;
        }
        ArrayList arrayList4 = this.UgSSdblux;
        if (!arrayList4.isEmpty()) {
            if (arrayList4.size() > 1) {
                ZX2rm3VDs.CaRhJh1(arrayList4, new XeQ1CJr(w0Var, 3));
            }
            if (arrayList4.size() > 0) {
                djDXJgNn djdxjgnn5 = (djDXJgNn) arrayList4.get(0);
                Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(djdxjgnn5.getKey());
                HFMOOd6dn3.getClass();
                lwH0w.kYyJL6z(HFMOOd6dn3);
                l844Z(iArr, djdxjgnn5);
                if (!z) {
                    throw th;
                }
                ((djDXJgNn) BVWVeKmIb.K54fJgGL(arrayList)).ADIKda(0);
                throw th;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        ArrayList arrayList5 = this.HFMOOd6dn;
        if (!arrayList5.isEmpty()) {
            int i19 = 1;
            if (arrayList5.size() > 1) {
                ZX2rm3VDs.CaRhJh1(arrayList5, new XeQ1CJr(w0Var, i19));
            }
            if (arrayList5.size() > 0) {
                djDXJgNn djdxjgnn6 = (djDXJgNn) arrayList5.get(0);
                Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(djdxjgnn6.getKey());
                HFMOOd6dn4.getClass();
                lwH0w.kYyJL6z(HFMOOd6dn4);
                l844Z(iArr, djdxjgnn6);
                if (!z) {
                    throw th;
                }
                ((djDXJgNn) BVWVeKmIb.Kw4VCW3(arrayList)).ADIKda(0);
                throw th;
            }
        }
        Collections.reverse(arrayList4);
        arrayList.addAll(0, arrayList4);
        arrayList.addAll(arrayList5);
        arrayList3.clear();
        arrayList2.clear();
        arrayList4.clear();
        arrayList5.clear();
        kbp5XgXS7.whjgU();
    }

    public final void f6rOkeW(int i, Object obj) {
        lwH0w.kYyJL6z(this.f6rOkeW.HFMOOd6dn(obj));
    }

    public final void ul9uLJUM() {
        J0ipPBO j0ipPBO = this.f6rOkeW;
        if (j0ipPBO.AAWjF6fH()) {
            Object[] objArr = j0ipPBO.ezDzCv6;
            long[] jArr = j0ipPBO.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                lwH0w.kYyJL6z(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            j0ipPBO.f6rOkeW();
        }
    }

    public final long whjgU() {
        ArrayList arrayList = this.pCMOplmOO;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        lwH0w.kYyJL6z(arrayList.get(0));
        throw null;
    }
}
