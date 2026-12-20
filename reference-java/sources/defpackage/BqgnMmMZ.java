package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class BqgnMmMZ extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ BqgnMmMZ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
        this.wZgCypW = obj6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.ETXmI;
        Object obj6 = this.QVd7WzeM;
        switch (i) {
            case 0:
                BqgnMmMZ bqgnMmMZ = new BqgnMmMZ((VyuNBw) obj6, (PoseTrack_gUo9vfan) obj5, (AQxJ86p36) obj4, (dLG4I) obj3, (ArrayList) obj2, skjdi);
                bqgnMmMZ.AAWjF6fH = obj;
                return bqgnMmMZ;
            case 1:
                return new BqgnMmMZ((String) this.AAWjF6fH, (List) obj6, (List) obj5, (List) obj4, (List) obj3, (Context) obj2, skjdi, 1);
            case 2:
                return new BqgnMmMZ((List) this.AAWjF6fH, (utsFAYc) obj6, (bfH7b6) obj5, (ib3rYY) obj4, (Float) obj3, (Float) obj2, skjdi, 2);
            default:
                return new BqgnMmMZ((String) this.AAWjF6fH, (DhbmbeV) obj6, (U9XepNgT) obj5, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 3);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                return ((BqgnMmMZ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            case 1:
                ((BqgnMmMZ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
            case 2:
                return ((BqgnMmMZ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            default:
                ((BqgnMmMZ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e2 A[LOOP:4: B:57:0x01e0->B:58:0x01e2, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v17, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.ArrayList] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        ?? r0;
        int size;
        int i;
        int i2 = this.ADIKda;
        int i3 = 10;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        char c = 4;
        int i4 = 0;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        switch (i2) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj6;
                dLG4I dlg4i = (dLG4I) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                try {
                    Map AAWjF6fH = ((VyuNBw) obj3).AAWjF6fH((PoseTrack_gUo9vfan) obj2);
                    qTFpCLH = AAWjF6fH != null ? EffectDef_r20.rGxYDgGQl(aQxJ86p36, AAWjF6fH, dlg4i, arrayList) : null;
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH;
            case 1:
                List list = (List) obj6;
                List list2 = (List) obj5;
                UI_s6jImW7A.rGxYDgGQl(obj);
                String str = (String) this.AAWjF6fH;
                int hashCode = str.hashCode();
                if (hashCode == 0) {
                    if (str.equals("")) {
                        ArrayList UwABhz = BVWVeKmIb.UwABhz(list2, BVWVeKmIb.UwABhz(list, BVWVeKmIb.UwABhz((List) obj2, (List) obj3)));
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
                        int size2 = UwABhz.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj7 = UwABhz.get(i5);
                            i5++;
                            arrayList2.add(((yJVlCeuoc) obj7).f6rOkeW);
                        }
                        r0 = arrayList2;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    r0 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                    size = arrayList3.size();
                    i = 0;
                    while (i < size) {
                    }
                } else if (hashCode != 82801103) {
                    if (hashCode == 991194915 && str.equals("plugin:shelf")) {
                        r0 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            r0.add(((yJVlCeuoc) it.next()).f6rOkeW);
                        }
                    }
                    ArrayList arrayList32 = new ArrayList();
                    for (Object obj8 : list) {
                        if (EffectDef_kpF3wsvz.efpUr(((yJVlCeuoc) obj8).ezDzCv6, str)) {
                            arrayList32.add(obj8);
                        }
                    }
                    r0 = new ArrayList(vughN.nRQYckxJL(arrayList32, 10));
                    size = arrayList32.size();
                    i = 0;
                    while (i < size) {
                        Object obj9 = arrayList32.get(i);
                        i++;
                        r0.add(((yJVlCeuoc) obj9).f6rOkeW);
                    }
                } else {
                    if (str.equals("preset:shelf")) {
                        r0 = iSrlW8ZYG.ADIKda;
                    }
                    ArrayList arrayList322 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    r0 = new ArrayList(vughN.nRQYckxJL(arrayList322, 10));
                    size = arrayList322.size();
                    i = 0;
                    while (i < size) {
                    }
                }
                if (!r0.isEmpty()) {
                    MevgZs4ba.f6rOkeW((Context) obj4, tq7Hefm.QVd7WzeM, r0);
                }
                return rHta768t;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                List list3 = (List) this.AAWjF6fH;
                ArrayList arrayList4 = new ArrayList(list3.size());
                HashMap hashMap = new HashMap();
                utsFAYc utsfayc = (utsFAYc) obj3;
                float[] fArr = new float[utsfayc.whjgU() * 2];
                bfH7b6 bfh7b6 = (bfH7b6) obj2;
                ib3rYY ib3ryy = (ib3rYY) obj6;
                Float f = (Float) obj5;
                Float f2 = (Float) obj4;
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    long longValue = ((Number) it2.next()).longValue();
                    RVPYx rVPYx = bfh7b6.whjgU;
                    char c2 = c;
                    ib3rYY rhcemTaC = Graphics_yhKfRoIU.rhcemTaC(rVPYx.f6rOkeW, bfh7b6.f6rOkeW, ib3ryy, longValue, rVPYx.whjgU, null, null, rVPYx.ezDzCv6(), null, 704);
                    ArrayList O6GpiiET = DepthMeshTextureRenderer.O6GpiiET(rhcemTaC);
                    int i6 = i4;
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(O6GpiiET, i3));
                    int size3 = O6GpiiET.size();
                    int i7 = i6;
                    while (i7 < size3) {
                        Object obj10 = O6GpiiET.get(i7);
                        i7++;
                        arrayList5.add(((pZqXG) obj10).f6rOkeW);
                        it2 = it2;
                    }
                    Iterator it3 = it2;
                    Object obj11 = hashMap.get(arrayList5);
                    if (obj11 == null) {
                        String str2 = ib3ryy.whjgU;
                        str2.getClass();
                        cOQBi ADIKda = EffectDef_bapWYK.ADIKda(str2, utsfayc, O6GpiiET);
                        DataModel_yluye yluyeVar = new DataModel_yluye(ADIKda, new senvlkI(ADIKda.ul9uLJUM, ADIKda.whjgU.size()));
                        hashMap.put(arrayList5, yluyeVar);
                        obj11 = yluyeVar;
                    }
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) obj11;
                    cOQBi coqbi = (cOQBi) yluyeVar2.ADIKda;
                    senvlkI senvlki = (senvlkI) yluyeVar2.AAWjF6fH;
                    double[] dArr = new double[coqbi.whjgU.size() * 4];
                    DepthMeshTextureRenderer.VIhQS3(rhcemTaC, coqbi, dArr);
                    coqbi.whjgU(dArr, senvlki, fArr);
                    float[] NypfFTf = EffectDef_ts0.NypfFTf(utsfayc, fArr, f.floatValue(), f2.floatValue());
                    if (NypfFTf != null) {
                        arrayList4.add(new DataModel_ghIqyIBc(new Long(longValue), new Float(NypfFTf[i6]), new Float(NypfFTf[1])));
                    }
                    it2 = it3;
                    i4 = i6;
                    c = c2;
                    i3 = 10;
                }
                return arrayList4;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                DataModel_eQlr9C eqlr9c = PoseTrack_iXdhs7R.f6rOkeW;
                if (((Boolean) ((bcOBOeMNL) obj6).getValue()).booleanValue()) {
                    String str3 = (String) this.AAWjF6fH;
                    ((bcOBOeMNL) obj5).setValue(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(0, str3.length()), str3));
                    ((bcOBOeMNL) obj4).setValue(Boolean.FALSE);
                    DhbmbeV.whjgU((DhbmbeV) obj3);
                    U9XepNgT u9XepNgT = (U9XepNgT) obj2;
                    if (u9XepNgT != null) {
                        ((Lig4Y) u9XepNgT).whjgU();
                    }
                }
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public BqgnMmMZ(VyuNBw vyuNBw, PoseTrack_gUo9vfan guo9vfan, AQxJ86p36 aQxJ86p36, dLG4I dlg4i, ArrayList arrayList, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 0;
        this.QVd7WzeM = vyuNBw;
        this.ETXmI = guo9vfan;
        this.yzolvGg = aQxJ86p36;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = arrayList;
    }
}
