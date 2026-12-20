package defpackage;

import android.content.Context;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class QXMmNJcxw implements dLG4I {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ NVU1I76T ETXmI;
    public final /* synthetic */ HZG6iE9 JDp16;
    public final /* synthetic */ DataModel_ku1nCC8J K9OlLG;
    public final /* synthetic */ jAL4kp1Rj LjzdkTaiR;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ jAL4kp1Rj O6GpiiET;
    public final /* synthetic */ clnTCv2M QVd7WzeM;
    public final /* synthetic */ t5tKsKVF0 VqSO4Lt;
    public final /* synthetic */ jAL4kp1Rj YjE2wtb2;
    public final /* synthetic */ xIoW1C efpUr;
    public final /* synthetic */ jAL4kp1Rj kYyJL6z;
    public final /* synthetic */ long lfEweIeJ;
    public final /* synthetic */ de0C1i nccOKIk2y;
    public final /* synthetic */ BiWD0 qLct9R1Ik;
    public final /* synthetic */ de0C1i rDKpR1;
    public final /* synthetic */ LeA3oG rGxYDgGQl;
    public final /* synthetic */ N1fObMQ rj2oTU;
    public final /* synthetic */ VflyhM u7AVZt5;
    public final /* synthetic */ jAL4kp1Rj v1apS;
    public final /* synthetic */ HZG6iE9 wDcZsq;
    public final /* synthetic */ long wG8XtF;
    public final /* synthetic */ de0C1i wZgCypW;
    public final /* synthetic */ DataModel_ku1nCC8J yzolvGg;

    public /* synthetic */ QXMmNJcxw(bcOBOeMNL bcoboemnl, Context context, clnTCv2M clntcv2m, NVU1I76T nvu1i76t, DataModel_ku1nCC8J ku1ncc8j, bcOBOeMNL bcoboemnl2, de0C1i de0c1i, DataModel_ku1nCC8J ku1ncc8j2, t5tKsKVF0 t5tkskvf0, BiWD0 biWD0, N1fObMQ n1fObMQ, LeA3oG leA3oG, jAL4kp1Rj jal4kp1rj, jAL4kp1Rj jal4kp1rj2, jAL4kp1Rj jal4kp1rj3, jAL4kp1Rj jal4kp1rj4, VflyhM vflyhM, de0C1i de0c1i2, xIoW1C xiow1c, long j, jAL4kp1Rj jal4kp1rj5, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, de0C1i de0c1i3, long j2) {
        this.ADIKda = bcoboemnl;
        this.AAWjF6fH = context;
        this.QVd7WzeM = clntcv2m;
        this.ETXmI = nvu1i76t;
        this.yzolvGg = ku1ncc8j;
        this.LyrUgTu = bcoboemnl2;
        this.wZgCypW = de0c1i;
        this.K9OlLG = ku1ncc8j2;
        this.VqSO4Lt = t5tkskvf0;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = n1fObMQ;
        this.rGxYDgGQl = leA3oG;
        this.O6GpiiET = jal4kp1rj;
        this.v1apS = jal4kp1rj2;
        this.LjzdkTaiR = jal4kp1rj3;
        this.kYyJL6z = jal4kp1rj4;
        this.u7AVZt5 = vflyhM;
        this.nccOKIk2y = de0c1i2;
        this.efpUr = xiow1c;
        this.wG8XtF = j;
        this.YjE2wtb2 = jal4kp1rj5;
        this.wDcZsq = hZG6iE9;
        this.JDp16 = hZG6iE92;
        this.rDKpR1 = de0c1i3;
        this.lfEweIeJ = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x02bd, code lost:
    
        if (UI_r6 == null) goto L56;
     */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        de0C1i de0c1i;
        String str;
        String RrZNvaJgJ;
        String str2;
        Object obj2;
        de0C1i de0c1i2;
        DataModel_ku1nCC8J ku1ncc8j;
        String str3;
        INj0gv iNj0gv;
        ArrayList arrayList;
        boolean Ads_z;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        qR9uKQjPj qr9ukqjpj;
        ajrZqa8t5 ajrzqa8t5;
        MLInfer_uJAF4F ujaf4f;
        PoseTrack_nzA5YC nza5yc;
        INj0gv iNj0gv2 = (INj0gv) obj;
        iNj0gv2.getClass();
        this.ADIKda.setValue(Boolean.FALSE);
        List VqSO4Lt = Timeline_G5BExk.VqSO4Lt(this.LyrUgTu, this.yzolvGg);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = VqSO4Lt.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            de0c1i = this.wZgCypW;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            if (((Map) de0c1i.getValue()).get((String) next) != null) {
                arrayList3.add(next);
            }
        }
        boolean isEmpty = arrayList3.isEmpty();
        Context context = this.AAWjF6fH;
        clnTCv2M clntcv2m = this.QVd7WzeM;
        if (isEmpty) {
            UI_exqX7Ra.whjgU(context, clntcv2m.vUcOKr(), false);
        } else {
            DataModel_ku1nCC8J ku1ncc8j2 = this.K9OlLG;
            t5tKsKVF0 t5tkskvf0 = this.VqSO4Lt;
            BiWD0 biWD0 = this.qLct9R1Ik;
            N1fObMQ n1fObMQ = this.rj2oTU;
            LeA3oG leA3oG = this.rGxYDgGQl;
            jAL4kp1Rj jal4kp1rj = this.O6GpiiET;
            jAL4kp1Rj jal4kp1rj2 = this.v1apS;
            jAL4kp1Rj jal4kp1rj3 = this.LjzdkTaiR;
            jAL4kp1Rj jal4kp1rj4 = this.kYyJL6z;
            MLInfer_uJAF4F ujaf4f2 = new MLInfer_uJAF4F(ku1ncc8j2, t5tkskvf0, biWD0, n1fObMQ, leA3oG, jal4kp1rj, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4);
            NVU1I76T nvu1i76t = this.ETXmI;
            long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
            PoseTrack_nzA5YC nza5yc2 = new PoseTrack_nzA5YC(ku1ncc8j2, this.u7AVZt5, t5tkskvf0, biWD0, 1);
            de0C1i de0c1i3 = this.nccOKIk2y;
            xIoW1C xiow1c = this.efpUr;
            long j = this.wG8XtF;
            PoseTrack_Fwi2yi fwi2yi = new PoseTrack_Fwi2yi(de0c1i3, ku1ncc8j2, de0c1i, xiow1c, nvu1i76t, j, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, jal4kp1rj4, t5tkskvf0, biWD0, n1fObMQ, this.lfEweIeJ, 1);
            DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j2;
            de0C1i de0c1i4 = de0c1i;
            ajrZqa8t5 ajrzqa8t52 = new ajrZqa8t5(29);
            String str4 = iNj0gv2.whjgU;
            ArrayList arrayList4 = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList5 = new ArrayList();
            LinkedHashSet UgSSdblux = MediaCodec_L8WylxF6.UgSSdblux(iNj0gv2.ezDzCv6, oppTp4jub.rj2oTU);
            boolean z2 = iNj0gv2.ul9uLJUM;
            qR9uKQjPj qr9ukqjpj2 = new qR9uKQjPj(UgSSdblux, false, z2);
            Iterator it2 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str5 = (String) it2.next();
                ListIterator listIterator = ((DataModel_ku1nCC8J) ujaf4f2.AAWjF6fH).listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = l3yuamda6.next();
                    ListIterator listIterator2 = listIterator;
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str5)) {
                        break;
                    }
                    listIterator = listIterator2;
                }
                wrznDVW wrzndvw = (wrznDVW) obj2;
                if (wrzndvw == null) {
                    ujaf4f = ujaf4f2;
                    de0c1i2 = de0c1i4;
                    ku1ncc8j = ku1ncc8j3;
                    str3 = str4;
                    arrayList2 = arrayList4;
                    linkedHashMap = linkedHashMap2;
                    qr9ukqjpj = qr9ukqjpj2;
                    hashMap = hashMap2;
                    Ads_z = z2;
                    ajrzqa8t5 = ajrzqa8t52;
                    nza5yc = nza5yc2;
                    iNj0gv = iNj0gv2;
                    arrayList = arrayList5;
                } else {
                    MLInfer_uJAF4F ujaf4f3 = ujaf4f2;
                    ArrayList ezDzCv6 = iNj0gv2.ezDzCv6();
                    de0c1i2 = de0c1i4;
                    ArrayList arrayList6 = new ArrayList();
                    ku1ncc8j = ku1ncc8j3;
                    int size = ezDzCv6.size();
                    ajrZqa8t5 ajrzqa8t53 = ajrzqa8t52;
                    int i = 0;
                    while (i < size) {
                        int i2 = size;
                        Object obj3 = ezDzCv6.get(i);
                        i++;
                        ArrayList arrayList7 = ezDzCv6;
                        Map map = lIfAVD.f6rOkeW;
                        if (!lIfAVD.f6rOkeW((oppTp4jub) obj3, wrzndvw)) {
                            arrayList6.add(obj3);
                        }
                        size = i2;
                        ezDzCv6 = arrayList7;
                    }
                    if (arrayList6.isEmpty()) {
                        arrayList6 = null;
                    }
                    if (arrayList6 != null) {
                        linkedHashMap2.put(str5, arrayList6);
                    }
                    Timeline_vJWZdu vjwzdu = iNj0gv2.pCMOplmOO;
                    wrznDVW wrzndvw2 = vjwzdu.f6rOkeW;
                    KeyflawPresetEffectsHelper.onPresetApplyStart(iNj0gv2, vjwzdu, z2);
                    Timeline_vJWZdu f6rOkeW = z2 ? Timeline_vJWZdu.f6rOkeW(vjwzdu, wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, wrzndvw.pCMOplmOO - HFMOOd6dn, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097023), null, null, null, 4094) : Timeline_vJWZdu.f6rOkeW(vjwzdu, wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, wrzndvw.pCMOplmOO, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097023), null, null, null, 4094);
                    long j2 = z2 ? HFMOOd6dn : iNj0gv2.l844Z;
                    Map map2 = lIfAVD.f6rOkeW;
                    String str6 = str4;
                    Timeline_vJWZdu vjwzdu2 = f6rOkeW;
                    str3 = str6;
                    PoseTrack_nzA5YC nza5yc3 = nza5yc2;
                    iNj0gv = iNj0gv2;
                    arrayList = arrayList5;
                    Ads_z = z2;
                    arrayList2 = arrayList4;
                    long j3 = j2;
                    linkedHashMap = linkedHashMap2;
                    hashMap = hashMap2;
                    g414i4Hq ezDzCv62 = lIfAVD.ezDzCv6(ujaf4f3, vjwzdu2, null, Timeline_xc1.LjzdkTaiR(str5), qr9ukqjpj2, j3, Long.MAX_VALUE, nza5yc3, fwi2yi, ajrzqa8t53);
                    qr9ukqjpj = qr9ukqjpj2;
                    ajrzqa8t5 = ajrzqa8t53;
                    ujaf4f = ujaf4f3;
                    nza5yc = nza5yc3;
                    kD6XDyk.rinpGNjq6(ezDzCv62.f6rOkeW, arrayList2);
                    hashMap.putAll(ezDzCv62.whjgU);
                    kD6XDyk.rinpGNjq6(ezDzCv62.ezDzCv6, arrayList);
                }
                str4 = str3;
                arrayList5 = arrayList;
                arrayList4 = arrayList2;
                linkedHashMap2 = linkedHashMap;
                hashMap2 = hashMap;
                ujaf4f2 = ujaf4f;
                ku1ncc8j3 = ku1ncc8j;
                iNj0gv2 = iNj0gv;
                qr9ukqjpj2 = qr9ukqjpj;
                de0c1i4 = de0c1i2;
                nza5yc2 = nza5yc;
                ajrzqa8t52 = ajrzqa8t5;
                z2 = Ads_z;
            }
            de0C1i de0c1i5 = de0c1i4;
            String str7 = str4;
            ArrayList arrayList8 = arrayList4;
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            Timeline_G5BExk.qLct9R1Ik(ku1ncc8j3, biWD0, j, hashMap2, arrayList5);
            if (arrayList8.isEmpty()) {
                UI_exqX7Ra.whjgU(context, clntcv2m.of1LO(str7), false);
            } else {
                String str8 = (String) BVWVeKmIb.mGCpGuKJ(arrayList8);
                if (str8 != null) {
                    wrznDVW wrzndvw3 = (wrznDVW) ((Map) de0c1i5.getValue()).get(str8);
                    RrZNvaJgJ = wrzndvw3 != null ? pE6DD.ul9uLJUM(wrzndvw3) : null;
                }
                RrZNvaJgJ = clntcv2m.RrZNvaJgJ(arrayList8.size());
                Map.Entry entry = (Map.Entry) BVWVeKmIb.fOimT(linkedHashMap3.entrySet());
                if (entry != null) {
                    String str9 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (linkedHashMap3.size() == 1) {
                        wrznDVW wrzndvw4 = (wrznDVW) ((Map) de0c1i5.getValue()).get(str9);
                        str = wrzndvw4 != null ? pE6DD.ul9uLJUM(wrzndvw4) : null;
                        if (str == null) {
                            str2 = "";
                            str = clntcv2m.VEUll6t1(BVWVeKmIb.RB9Whqf(list, ", ", null, null, new ROs9uS2J(23, clntcv2m), 30), str2);
                        }
                    } else {
                        str = clntcv2m.RrZNvaJgJ(linkedHashMap3.size());
                    }
                    str2 = str;
                    str = clntcv2m.VEUll6t1(BVWVeKmIb.RB9Whqf(list, ", ", null, null, new ROs9uS2J(23, clntcv2m), 30), str2);
                }
                String str10 = str;
                UI_exqX7Ra.whjgU(context, clntcv2m.zPZfl(str7, RrZNvaJgJ).concat(str10 != null ? "\n".concat(str10) : ""), str10 != null);
            }
        }
        KeyflawPresetEffectsHelper.endLayerKeyframeMapping();
        return RHta768t.f6rOkeW;
    }
}
