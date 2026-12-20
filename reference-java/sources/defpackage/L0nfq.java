package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class L0nfq {
    public static final Comparator[] f6rOkeW;
    public static final uVTyZFHP whjgU;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new pLeqNID(19, new pLeqNID(i == 0 ? Z7Ehm3.yzolvGg : Z7Ehm3.QVd7WzeM));
            i++;
        }
        f6rOkeW = comparatorArr;
        whjgU = uVTyZFHP.K9OlLG;
    }

    public static final void f6rOkeW(fREUByvd freubyvd, ArrayList arrayList, PoseTrack_mJxlXbh mjxlxbh, PoseTrack_mJxlXbh mjxlxbh2, Gd97N gd97N) {
        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
        Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(bY4lO.yzolvGg);
        if (HFMOOd6dn == null) {
            HFMOOd6dn = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) HFMOOd6dn).booleanValue();
        if ((booleanValue || ((Boolean) mjxlxbh2.invoke(freubyvd)).booleanValue()) && ((Boolean) mjxlxbh.invoke(freubyvd)).booleanValue()) {
            arrayList.add(freubyvd);
        }
        if (booleanValue) {
            gd97N.pCMOplmOO(freubyvd.HFMOOd6dn, whjgU(freubyvd, mjxlxbh, mjxlxbh2, fREUByvd.AAWjF6fH(7, freubyvd)));
            return;
        }
        List AAWjF6fH = fREUByvd.AAWjF6fH(7, freubyvd);
        int size = AAWjF6fH.size();
        for (int i = 0; i < size; i++) {
            f6rOkeW((fREUByvd) AAWjF6fH.get(i), arrayList, mjxlxbh, mjxlxbh2, gd97N);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[LOOP:1: B:11:0x0046->B:29:0x00ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[EDGE_INSN: B:30:0x00f5->B:31:0x00f5 BREAK  A[LOOP:1: B:11:0x0046->B:29:0x00ed], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList whjgU(fREUByvd freubyvd, PoseTrack_mJxlXbh mjxlxbh, PoseTrack_mJxlXbh mjxlxbh2, List list) {
        int i;
        Gd97N gd97N = hr146OA9.f6rOkeW;
        Gd97N gd97N2 = new Gd97N();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            f6rOkeW((fREUByvd) list.get(i2), arrayList, mjxlxbh, mjxlxbh2, gd97N2);
        }
        int i3 = 1;
        char c = freubyvd.ezDzCv6.lfEweIeJ == bf7HG.AAWjF6fH ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                fREUByvd freubyvd2 = (fREUByvd) arrayList.get(i4);
                if (i4 != 0) {
                    float f = freubyvd2.pCMOplmOO().whjgU;
                    float f2 = freubyvd2.pCMOplmOO().ul9uLJUM;
                    int i5 = f >= f2 ? i3 : 0;
                    int size3 = arrayList2.size() - i3;
                    if (size3 >= 0) {
                        int i6 = 0;
                        while (true) {
                            G47j96X g47j96X = (G47j96X) ((DataModel_yluye) arrayList2.get(i6)).ADIKda;
                            float f3 = g47j96X.whjgU;
                            i = i3;
                            float f4 = g47j96X.ul9uLJUM;
                            int i7 = f3 >= f4 ? i : 0;
                            if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                                arrayList2.set(i6, new DataModel_yluye(new G47j96X(Math.max(g47j96X.f6rOkeW, TimelineKeyframeEngine.ezDzCv6), Math.max(g47j96X.whjgU, f), Math.min(g47j96X.ezDzCv6, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((DataModel_yluye) arrayList2.get(i6)).AAWjF6fH));
                                ((List) ((DataModel_yluye) arrayList2.get(i6)).AAWjF6fH).add(freubyvd2);
                                break;
                            }
                            if (i6 == size3) {
                                break;
                            }
                            i6++;
                            i3 = i;
                        }
                        arrayList2.add(new DataModel_yluye(freubyvd2.pCMOplmOO(), oq9Xze3p.EdgpIq(freubyvd2)));
                        if (i4 != size2) {
                            break;
                        }
                        i4++;
                        i3 = i;
                    }
                }
                i = i3;
                arrayList2.add(new DataModel_yluye(freubyvd2.pCMOplmOO(), oq9Xze3p.EdgpIq(freubyvd2)));
                if (i4 != size2) {
                }
            }
        } else {
            i = 1;
        }
        ZX2rm3VDs.CaRhJh1(arrayList2, Z7Ehm3.LyrUgTu);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = f6rOkeW[c ^ 1];
        int size4 = arrayList2.size();
        for (int Ads_i8 = 0; Ads_i8 < size4; Ads_i8++) {
            DataModel_yluye yluyeVar = (DataModel_yluye) arrayList2.get(Ads_i8);
            ZX2rm3VDs.CaRhJh1((List) yluyeVar.AAWjF6fH, comparator);
            arrayList3.addAll((Collection) yluyeVar.AAWjF6fH);
        }
        int UI_i9 = i;
        ZX2rm3VDs.CaRhJh1(arrayList3, new hjRtC(UI_i9, whjgU));
        int i10 = 0;
        while (i10 <= arrayList3.size() - UI_i9) {
            List list2 = (List) gd97N2.whjgU(((fREUByvd) arrayList3.get(i10)).HFMOOd6dn);
            if (list2 != null) {
                if (((Boolean) mjxlxbh2.invoke(arrayList3.get(i10))).booleanValue()) {
                    i10++;
                } else {
                    arrayList3.remove(i10);
                }
                arrayList3.addAll(i10, list2);
                i10 += list2.size();
            } else {
                i10++;
            }
        }
        return arrayList3;
    }
}
