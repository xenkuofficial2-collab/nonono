package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Undefined;

/* loaded from: classes.dex */
public final /* synthetic */ class fUD4UI implements dLG4I {
    public final /* synthetic */ nmrKhv7X2 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_fWKegs ETXmI;
    public final /* synthetic */ PtqBrJ LyrUgTu;
    public final /* synthetic */ mahuQU2fQ QVd7WzeM;
    public final /* synthetic */ DataModel_EyVXRY wZgCypW;
    public final /* synthetic */ Context yzolvGg;

    public /* synthetic */ fUD4UI(nmrKhv7X2 nmrkhv7x2, mahuQU2fQ mahuqu2fq, DataModel_fWKegs fwkegs, Context context, PtqBrJ ptqBrJ, DataModel_EyVXRY eyVXRY) {
        this.ADIKda = 1;
        this.AAWjF6fH = nmrkhv7x2;
        this.QVd7WzeM = mahuqu2fq;
        this.ETXmI = fwkegs;
        this.yzolvGg = context;
        this.LyrUgTu = ptqBrJ;
        this.wZgCypW = eyVXRY;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00b4, code lost:
    
        if (r1.equals("rotation") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00cb, code lost:
    
        r11 = 0.06d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00bd, code lost:
    
        if (r1.equals("rotationY") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00c6, code lost:
    
        if (r1.equals("rotationX") == false) goto L40;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015e A[LOOP:7: B:89:0x015c->B:90:0x015e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c8  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        double d;
        double d2;
        double d3;
        ArrayList arrayList;
        int i;
        Iterator it;
        double d4;
        Iterator it2;
        ArrayList arrayList2;
        double d5;
        int i2 = this.ADIKda;
        double d6 = 0.0d;
        DataModel_fWKegs fwkegs = this.ETXmI;
        DataModel_EyVXRY eyVXRY = this.wZgCypW;
        PtqBrJ ptqBrJ = this.LyrUgTu;
        Context context = this.yzolvGg;
        mahuQU2fQ mahuqu2fq = this.QVd7WzeM;
        nmrKhv7X2 nmrkhv7x2 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                nmrkhv7x2.getClass();
                double yzolvGg = nmrKhv7X2.yzolvGg(objArr, 0, 2.0d);
                double yzolvGg2 = nmrKhv7X2.yzolvGg(objArr, 1, 10.0d);
                int yzolvGg3 = (int) nmrKhv7X2.yzolvGg(objArr, 2, 1.0d);
                double yzolvGg4 = nmrKhv7X2.yzolvGg(objArr, 3, 0.5d);
                double yzolvGg5 = nmrKhv7X2.yzolvGg(objArr, 4, nmrKhv7X2.rj2oTU(eyVXRY, mahuqu2fq));
                List list = mahuqu2fq.f6rOkeW;
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    double doubleValue = ((Number) obj2).doubleValue();
                    double d7 = yzolvGg5;
                    long j = (i3 * 7919) + mahuqu2fq.UgSSdblux + fwkegs.ADIKda;
                    if (yzolvGg == 0.0d || yzolvGg2 == 0.0d) {
                        d = 0.0d;
                    } else {
                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(yzolvGg3, 1, 8);
                        double d8 = yzolvGg2;
                        double Ads_d9 = yzolvGg;
                        d = 0.0d;
                        int i5 = 0;
                        while (i5 < Nz1TwXGk) {
                            d = (EffectDef_t4.O6GpiiET(d7 * Ads_d9, (i5 * 349985421095L) + j) * d8) + d;
                            Ads_d9 *= 2.0d;
                            d8 *= yzolvGg4;
                            i5++;
                            Nz1TwXGk = Nz1TwXGk;
                            yzolvGg2 = yzolvGg2;
                        }
                    }
                    double Graphics_d10 = yzolvGg2;
                    arrayList3.add(Double.valueOf(doubleValue + d));
                    yzolvGg5 = d7;
                    i3 = i4;
                    yzolvGg2 = Graphics_d10;
                }
                return nmrKhv7X2.LjzdkTaiR(arrayList3, context, ptqBrJ);
            case 1:
                double UI_d11 = 0.0d;
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                nmrkhv7x2.getClass();
                double yzolvGg6 = nmrKhv7X2.yzolvGg(objArr2, 0, 2.0d);
                double yzolvGg7 = nmrKhv7X2.yzolvGg(objArr2, 1, 1.0d);
                int yzolvGg8 = (int) nmrKhv7X2.yzolvGg(objArr2, 2, 1.0d);
                double yzolvGg9 = nmrKhv7X2.yzolvGg(objArr2, 3, 0.5d);
                double yzolvGg10 = nmrKhv7X2.yzolvGg(objArr2, 4, nmrKhv7X2.rj2oTU(eyVXRY, mahuqu2fq));
                long j2 = mahuqu2fq.UgSSdblux + fwkegs.ADIKda;
                if (yzolvGg6 != 0.0d && yzolvGg7 != 0.0d) {
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(yzolvGg8, 1, 8);
                    int i6 = 0;
                    while (i6 < Nz1TwXGk2) {
                        long j3 = j2;
                        double d12 = yzolvGg10;
                        UI_d11 = (EffectDef_t4.O6GpiiET(d12 * yzolvGg6, (i6 * 349985421095L) + j3) * yzolvGg7) + UI_d11;
                        yzolvGg6 *= 2.0d;
                        yzolvGg7 *= yzolvGg9;
                        i6++;
                        j2 = j3;
                        yzolvGg10 = d12;
                    }
                }
                return nmrKhv7X2.LjzdkTaiR((List) mahuqu2fq.AAWjF6fH.invoke(Long.valueOf((long) ((yzolvGg10 + UI_d11) * 1000.0d))), context, ptqBrJ);
            default:
                String str = mahuqu2fq.HFMOOd6dn;
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                nmrkhv7x2.getClass();
                double yzolvGg11 = nmrKhv7X2.yzolvGg(objArr3, 0, 30.0d);
                double yzolvGg12 = nmrKhv7X2.yzolvGg(objArr3, 1, 8.0d);
                double yzolvGg13 = nmrKhv7X2.yzolvGg(objArr3, 2, 0.4d);
                double yzolvGg14 = nmrKhv7X2.yzolvGg(objArr3, 3, 0.0d);
                Object K54fJgGL = vgE25n5N.K54fJgGL(4, objArr3);
                if (K54fJgGL != null) {
                    if (K54fJgGL instanceof Undefined) {
                        K54fJgGL = null;
                    }
                    if (K54fJgGL != null) {
                        double number = Context.toNumber(K54fJgGL);
                        Double valueOf = Double.valueOf(number);
                        if (Double.isNaN(number)) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            d2 = valueOf.doubleValue();
                            double rj2oTU = nmrKhv7X2.rj2oTU(eyVXRY, mahuqu2fq);
                            double d13 = rj2oTU - d2;
                            double exp = yzolvGg11 * (yzolvGg14 > 0.0d ? 1.0d : d13 < 0.0d ? 0.0d : Math.exp((d13 * (-3.0d)) / yzolvGg14));
                            List list2 = mahuqu2fq.f6rOkeW;
                            switch (str.hashCode()) {
                                case -1249320806:
                                    break;
                                case -1249320805:
                                    break;
                                case -40300674:
                                    break;
                                case 109250890:
                                    if (str.equals("scale")) {
                                        d3 = 0.1d;
                                        break;
                                    }
                                    d3 = 1.0d;
                                    break;
                                default:
                                    d3 = 1.0d;
                                    break;
                            }
                            double d14 = exp * d3;
                            int size = list2.size();
                            switch (str.hashCode()) {
                                case -1333721663:
                                    if (str.equals("xPosition")) {
                                        arrayList = new ArrayList(size);
                                        for (int i7 = 0; i7 < size; i7++) {
                                            arrayList.add(0);
                                        }
                                        break;
                                    }
                                    arrayList = new ArrayList(size);
                                    for (i = 0; i < size; i++) {
                                        arrayList.add(Integer.valueOf(i));
                                    }
                                    break;
                                case -653663293:
                                    if (str.equals("zPosition")) {
                                        arrayList = new ArrayList(size);
                                        for (int Ads_i8 = 0; Ads_i8 < size; Ads_i8++) {
                                            arrayList.add(null);
                                        }
                                        break;
                                    }
                                    arrayList = new ArrayList(size);
                                    while (i < size) {
                                    }
                                    break;
                                case 109250890:
                                    if (str.equals("scale")) {
                                        arrayList = new ArrayList(size);
                                        for (int UI_i9 = 0; UI_i9 < size; UI_i9++) {
                                            arrayList.add(0);
                                        }
                                        break;
                                    }
                                    arrayList = new ArrayList(size);
                                    while (i < size) {
                                    }
                                    break;
                                case 747804969:
                                    if (str.equals("position")) {
                                        arrayList = new ArrayList(size);
                                        int i10 = 0;
                                        while (i10 < size) {
                                            arrayList.add(i10 >= 2 ? null : Integer.valueOf(i10));
                                            i10++;
                                        }
                                        break;
                                    }
                                    arrayList = new ArrayList(size);
                                    while (i < size) {
                                    }
                                    break;
                                case 1153791170:
                                    if (str.equals("yPosition")) {
                                        arrayList = new ArrayList(size);
                                        for (int i11 = 0; i11 < size; i11++) {
                                            arrayList.add(1);
                                        }
                                        break;
                                    }
                                    arrayList = new ArrayList(size);
                                    while (i < size) {
                                    }
                                    break;
                                default:
                                    arrayList = new ArrayList(size);
                                    while (i < size) {
                                    }
                                    break;
                            }
                            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                            it = list2.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i13 = i12 + 1;
                                if (i12 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                double doubleValue2 = ((Number) next).doubleValue();
                                if (((Integer) BVWVeKmIb.rhcemTaC(arrayList, i12)) == null) {
                                    it2 = it;
                                    arrayList2 = arrayList;
                                    d4 = d6;
                                } else {
                                    d4 = d6;
                                    it2 = it;
                                    ArrayList arrayList5 = arrayList;
                                    long intValue = (r5.intValue() * 7919) + mahuqu2fq.UgSSdblux + fwkegs.ADIKda;
                                    if (yzolvGg12 == d4 || d14 == d4) {
                                        arrayList2 = arrayList5;
                                        d5 = d4;
                                    } else {
                                        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(yzolvGg13, 0.0d, 1.0d);
                                        double d15 = (lfEweIeJ * 0.39999999999999997d) + 0.3d;
                                        double d16 = yzolvGg12;
                                        int i14 = 0;
                                        double d17 = d4;
                                        double d18 = d17;
                                        double d19 = 1.0d;
                                        for (int round = ((int) Math.round(3.0d * lfEweIeJ)) + 1; i14 < round; round = round) {
                                            d17 = (EffectDef_t4.O6GpiiET(rj2oTU * d16, (i14 * 349985421095L) + intValue) * d19) + d17;
                                            d18 += d19;
                                            d19 *= d15;
                                            d16 *= 2.0d;
                                            i14++;
                                            arrayList5 = arrayList5;
                                        }
                                        arrayList2 = arrayList5;
                                        d5 = (d17 * d14) / d18;
                                    }
                                    doubleValue2 += d5;
                                }
                                arrayList4.add(Double.valueOf(doubleValue2));
                                i12 = i13;
                                it = it2;
                                arrayList = arrayList2;
                                d6 = d4;
                            }
                            return nmrKhv7X2.LjzdkTaiR(arrayList4, context, ptqBrJ);
                        }
                    }
                }
                d2 = 0.0d;
                double rj2oTU2 = nmrKhv7X2.rj2oTU(eyVXRY, mahuqu2fq);
                double d132 = rj2oTU2 - d2;
                double exp2 = yzolvGg11 * (yzolvGg14 > 0.0d ? 1.0d : d132 < 0.0d ? 0.0d : Math.exp((d132 * (-3.0d)) / yzolvGg14));
                List list22 = mahuqu2fq.f6rOkeW;
                switch (str.hashCode()) {
                    case -1249320806:
                        break;
                    case -1249320805:
                        break;
                    case -40300674:
                        break;
                    case 109250890:
                        break;
                }
                double d142 = exp2 * d3;
                int size2 = list22.size();
                switch (str.hashCode()) {
                    case -1333721663:
                        break;
                    case -653663293:
                        break;
                    case 109250890:
                        break;
                    case 747804969:
                        break;
                    case 1153791170:
                        break;
                }
                ArrayList arrayList42 = new ArrayList(vughN.nRQYckxJL(list22, 10));
                it = list22.iterator();
                int i122 = 0;
                while (it.hasNext()) {
                }
                return nmrKhv7X2.LjzdkTaiR(arrayList42, context, ptqBrJ);
        }
    }

    public /* synthetic */ fUD4UI(nmrKhv7X2 nmrkhv7x2, mahuQU2fQ mahuqu2fq, Context context, PtqBrJ ptqBrJ, DataModel_EyVXRY eyVXRY, DataModel_fWKegs fwkegs, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = nmrkhv7x2;
        this.QVd7WzeM = mahuqu2fq;
        this.yzolvGg = context;
        this.LyrUgTu = ptqBrJ;
        this.wZgCypW = eyVXRY;
        this.ETXmI = fwkegs;
    }
}
