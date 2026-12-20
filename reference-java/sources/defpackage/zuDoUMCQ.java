package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class zuDoUMCQ implements Iterator, btPX4QfKz {
    public int CGCJaHsiIM;
    public int GNJJJSAf;
    public final /* synthetic */ UI_dHa60aAs UHRdfFZU;
    public int VjuiSz15 = -1;
    public XrL5nsSubK gF9zmS4;

    public zuDoUMCQ(UI_dHa60aAs dha60aas) {
        this.UHRdfFZU = dha60aas;
        int UHRdfFZU = MLInfer_YEM40JkT.UHRdfFZU(0, 0, ((String) dha60aas.VjuiSz15).length());
        this.GNJJJSAf = UHRdfFZU;
        this.CGCJaHsiIM = UHRdfFZU;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void VjuiSz15() {
        Object obj;
        DataModel_GSG0QUafy gSG0QUafy;
        DataModel_GSG0QUafy gSG0QUafy2;
        int i = this.CGCJaHsiIM;
        if (i < 0) {
            this.VjuiSz15 = 0;
            this.gF9zmS4 = null;
            return;
        }
        UI_dHa60aAs dha60aas = this.UHRdfFZU;
        String str = (String) dha60aas.VjuiSz15;
        if (i > str.length()) {
            this.gF9zmS4 = new XrL5nsSubK(this.GNJJJSAf, str.length() - 1, 1);
            this.CGCJaHsiIM = -1;
        } else {
            lcgGOGoPf lcggogopf = (lcgGOGoPf) dha60aas.GNJJJSAf;
            int i2 = this.CGCJaHsiIM;
            List list = (List) lcggogopf.GNJJJSAf;
            if (list.size() == 1) {
                int size = list.size();
                if (size == 0) {
                    throw new NoSuchElementException("List Net_is empty.");
                }
                if (size != 1) {
                    throw new IllegalArgumentException("List has more than one element.");
                }
                String str2 = (String) list.get(0);
                int b41aE3Xw6x = DtCPkAhvHS.b41aE3Xw6x(str, str2, i2, false);
                if (b41aE3Xw6x >= 0) {
                    gSG0QUafy = new DataModel_GSG0QUafy(Integer.valueOf(b41aE3Xw6x), str2);
                    gSG0QUafy2 = gSG0QUafy != null ? new DataModel_GSG0QUafy(gSG0QUafy.VjuiSz15, Integer.valueOf(((String) gSG0QUafy.GNJJJSAf).length())) : null;
                    if (gSG0QUafy2 != null) {
                        this.gF9zmS4 = new XrL5nsSubK(this.GNJJJSAf, str.length() - 1, 1);
                        this.CGCJaHsiIM = -1;
                    } else {
                        int intValue = ((Number) gSG0QUafy2.VjuiSz15).intValue();
                        int intValue2 = ((Number) gSG0QUafy2.GNJJJSAf).intValue();
                        this.gF9zmS4 = intValue <= Integer.MIN_VALUE ? XrL5nsSubK.gF9zmS4 : new XrL5nsSubK(this.GNJJJSAf, intValue - 1, 1);
                        int i3 = intValue + intValue2;
                        this.GNJJJSAf = i3;
                        this.CGCJaHsiIM = i3 + (intValue2 == 0 ? 1 : 0);
                    }
                }
                gSG0QUafy = null;
                if (gSG0QUafy != null) {
                }
                if (gSG0QUafy2 != null) {
                }
            } else {
                if (i2 < 0) {
                    i2 = 0;
                }
                int i4 = new XrL5nsSubK(i2, str.length(), 1).GNJJJSAf;
                if (i2 <= i4) {
                    int i5 = i2;
                    while (true) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            String str3 = (String) obj;
                            if (DtCPkAhvHS.Pklcmu2(str3, 0, str, i5, str3.length(), false)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (i5 == i4) {
                                break;
                            } else {
                                i5++;
                            }
                        } else {
                            gSG0QUafy = new DataModel_GSG0QUafy(Integer.valueOf(i5), str4);
                            break;
                        }
                    }
                    if (gSG0QUafy != null) {
                    }
                    if (gSG0QUafy2 != null) {
                    }
                }
                gSG0QUafy = null;
                if (gSG0QUafy != null) {
                }
                if (gSG0QUafy2 != null) {
                }
            }
        }
        this.VjuiSz15 = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.VjuiSz15 == -1) {
            VjuiSz15();
        }
        return this.VjuiSz15 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.VjuiSz15 == -1) {
            VjuiSz15();
        }
        if (this.VjuiSz15 == 0) {
            throw new NoSuchElementException();
        }
        XrL5nsSubK xrL5nsSubK = this.gF9zmS4;
        SpeIa36AK.gF9zmS4(xrL5nsSubK, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.gF9zmS4 = null;
        this.VjuiSz15 = -1;
        return xrL5nsSubK;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation Net_is not supported for read-only collection");
    }
}
