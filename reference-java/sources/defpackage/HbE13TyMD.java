package defpackage;

import android.content.Context;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class HbE13TyMD {
    public Object HFMOOd6dn;
    public final Object UgSSdblux;
    public final Object ezDzCv6;
    public int f6rOkeW;
    public final Object l844Z;
    public final Serializable ul9uLJUM;
    public final Object whjgU;

    /* JADX WARN: Multi-variable type inference failed */
    public HbE13TyMD(ArrayList arrayList, float[] fArr, b70gUx b70gux, int i) {
        Integer num = 6;
        Integer num2 = 5;
        boolean Ads_z = true;
        int i2 = 0;
        int i3 = 3;
        this.whjgU = arrayList;
        this.ul9uLJUM = fArr;
        this.UgSSdblux = b70gux;
        this.f6rOkeW = i;
        if (arrayList.size() == 8) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    boolean z2 = Ads_z;
                    float[] fArr2 = (float[]) obj;
                    int i5 = i2;
                    if (fArr2.length == 3) {
                        int length = fArr2.length;
                        for (int i6 = i5; i6 < length; i6++) {
                            if (Math.abs(fArr2[i6]) <= Float.MAX_VALUE) {
                            }
                        }
                        i2 = i5;
                        Ads_z = z2;
                    }
                }
            }
            boolean z3 = Ads_z;
            int i7 = i2;
            float[] fArr3 = new float[3];
            int Ads_i8 = i7;
            while (Ads_i8 < i3) {
                ArrayList arrayList2 = (ArrayList) this.whjgU;
                int size2 = arrayList2.size();
                int UI_i9 = Ads_i8;
                Integer num3 = num;
                double d = 0.0d;
                int i10 = i3;
                int i11 = i7;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    ArrayList arrayList3 = arrayList2;
                    d += ((float[]) obj2)[UI_i9];
                    arrayList2 = arrayList3;
                    num2 = num2;
                }
                fArr3[UI_i9] = ((float) d) / 8.0f;
                Ads_i8 = UI_i9 + 1;
                num = num3;
                i3 = i10;
            }
            Integer num4 = num;
            Integer num5 = num2;
            this.l844Z = fArr3;
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(0, 2, 3, 1);
            List w1oFEcp82 = oq9Xze3p.w1oFEcp8(4, num5, 7, num4);
            List w1oFEcp83 = oq9Xze3p.w1oFEcp8(0, 1, num5, 4);
            List w1oFEcp84 = oq9Xze3p.w1oFEcp8(2, num4, 7, 3);
            List w1oFEcp85 = oq9Xze3p.w1oFEcp8(0, 4, num4, 2);
            List w1oFEcp86 = oq9Xze3p.w1oFEcp8(1, 3, 7, num5);
            List[] listArr = new List[6];
            listArr[i7] = w1oFEcp8;
            listArr[z3 ? 1 : 0] = w1oFEcp82;
            listArr[2] = w1oFEcp83;
            listArr[i3] = w1oFEcp84;
            listArr[4] = w1oFEcp85;
            listArr[5] = w1oFEcp86;
            List<List> w1oFEcp87 = oq9Xze3p.w1oFEcp8(listArr);
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(w1oFEcp87, 10));
            for (List list : w1oFEcp87) {
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList5.add((float[]) ((ArrayList) this.whjgU).get(((Number) it.next()).intValue()));
                }
                arrayList4.add(arrayList5);
            }
            this.ezDzCv6 = arrayList4;
            this.HFMOOd6dn = DepthMeshTextureRenderer.AAWjF6fH((ArrayList) this.whjgU, (float[]) this.ul9uLJUM);
            return;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public vi ezDzCv6() {
        s90.f6rOkeW("getEngine: Trying to acquire lock");
        Object obj = this.whjgU;
        synchronized (obj) {
            try {
                s90.f6rOkeW("getEngine: Lock acquired");
                s90.f6rOkeW("refreshIfDestroyed: Trying to acquire lock");
                synchronized (obj) {
                    try {
                        s90.f6rOkeW("refreshIfDestroyed: Lock acquired");
                        wi wiVar = (wi) this.HFMOOd6dn;
                        if (wiVar != null && this.f6rOkeW == 0) {
                            wiVar.QVd7WzeM(new UI_uv0(28, this), Graphics_gYOzq72AO.QVd7WzeM);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s90.f6rOkeW("refreshIfDestroyed: Lock released");
        wi wiVar2 = (wi) this.HFMOOd6dn;
        if (wiVar2 != null && ((AtomicInteger) wiVar2.ezDzCv6).get() != -1) {
            int i = this.f6rOkeW;
            if (i == 0) {
                s90.f6rOkeW("getEngine (NO_UPDATE): Lock released");
                return ((wi) this.HFMOOd6dn).VqSO4Lt();
            }
            if (i != 1) {
                s90.f6rOkeW("getEngine (UPDATING): Lock released");
                return ((wi) this.HFMOOd6dn).VqSO4Lt();
            }
            this.f6rOkeW = 2;
            whjgU();
            s90.f6rOkeW("getEngine (PENDING_UPDATE): Lock released");
            return ((wi) this.HFMOOd6dn).VqSO4Lt();
        }
        this.f6rOkeW = 2;
        this.HFMOOd6dn = whjgU();
        s90.f6rOkeW("getEngine (NULL or REJECTED): Lock released");
        return ((wi) this.HFMOOd6dn).VqSO4Lt();
    }

    public List f6rOkeW(ArrayList arrayList) {
        int i;
        int i2;
        List list;
        char c;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char c2 = 1;
            if (i4 >= size) {
                int i5 = i3;
                List<Uyu850x6> pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList2, new pLeqNID(13, new pLeqNID(14, new pLeqNID(12, this))));
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                for (Uyu850x6 uyu850x6 : pKfbhz1) {
                    uyu850x6.getClass();
                    float[] fArr = uyu850x6.pCMOplmOO;
                    arrayList3.add(new mrI7fr(fArr[i5], fArr[1], fArr[2], uyu850x6.ADIKda));
                }
                return BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3));
            }
            Object obj = arrayList.get(i4);
            i4++;
            Uyu850x6 uyu850x62 = (Uyu850x6) obj;
            uyu850x62.getClass();
            float[] fArr2 = uyu850x62.pCMOplmOO;
            mrI7fr mri7fr = new mrI7fr(fArr2[i3], fArr2[1], fArr2[2], uyu850x62.ADIKda);
            if (uyu850x62.HFMOOd6dn && DepthMeshTextureRenderer.ABtCvv((ArrayList) this.whjgU, mri7fr)) {
                List list2 = (List) this.HFMOOd6dn;
                ArrayList krCyMP = BVWVeKmIb.krCyMP(vgE25n5N.Wfzx5PyIL(uyu850x62.UgSSdblux), 2);
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(krCyMP, 10));
                int size2 = krCyMP.size();
                int i6 = i3;
                while (i6 < size2) {
                    Object obj2 = krCyMP.get(i6);
                    i6++;
                    List list3 = (List) obj2;
                    arrayList4.add(uyu850x62.whjgU(((Number) list3.get(i3)).floatValue(), ((Number) list3.get(1)).floatValue()));
                    i3 = i3;
                }
                i2 = i3;
                List AAWjF6fH = DepthMeshTextureRenderer.AAWjF6fH(arrayList4, (float[]) this.ul9uLJUM);
                if (list2.isEmpty() || AAWjF6fH.isEmpty()) {
                    i = size;
                } else {
                    List[] listArr = new List[2];
                    listArr[i2] = list2;
                    listArr[1] = AAWjF6fH;
                    for (List list4 : oq9Xze3p.w1oFEcp8(listArr)) {
                        int size3 = list4.size();
                        for (int i7 = i2; i7 < size3; i7++) {
                            int Ads_i8 = i2;
                            while (Ads_i8 < i7) {
                                float f = ((float[]) list4.get(Ads_i8))[c2] - ((float[]) list4.get(i7))[c2];
                                float f2 = ((float[]) list4.get(i7))[i2] - ((float[]) list4.get(Ads_i8))[i2];
                                if (Math.abs(f2) + Math.abs(f) >= 1.0E-9f) {
                                    Iterator it = list2.iterator();
                                    if (!it.hasNext()) {
                                        Analytics_hLre3N.yzolvGg();
                                        return null;
                                    }
                                    c = c2;
                                    float HyZdy = DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it.next());
                                    while (it.hasNext()) {
                                        HyZdy = Math.max(HyZdy, DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it.next()));
                                        size = size;
                                    }
                                    i = size;
                                    Iterator it2 = AAWjF6fH.iterator();
                                    if (!it2.hasNext()) {
                                        Analytics_hLre3N.yzolvGg();
                                        return null;
                                    }
                                    float HyZdy2 = DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it2.next());
                                    while (it2.hasNext()) {
                                        HyZdy2 = Math.min(HyZdy2, DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it2.next()));
                                        AAWjF6fH = AAWjF6fH;
                                    }
                                    list = AAWjF6fH;
                                    if (HyZdy > HyZdy2) {
                                        Iterator it3 = list.iterator();
                                        if (!it3.hasNext()) {
                                            Analytics_hLre3N.yzolvGg();
                                            return null;
                                        }
                                        float HyZdy3 = DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it3.next());
                                        while (it3.hasNext()) {
                                            HyZdy3 = Math.max(HyZdy3, DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it3.next()));
                                        }
                                        Iterator it4 = list2.iterator();
                                        if (!it4.hasNext()) {
                                            Analytics_hLre3N.yzolvGg();
                                            return null;
                                        }
                                        float HyZdy4 = DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it4.next());
                                        while (it4.hasNext()) {
                                            HyZdy4 = Math.min(HyZdy4, DepthMeshTextureRenderer.HyZdy(f, f2, (float[]) it4.next()));
                                            it4 = it4;
                                        }
                                        if (HyZdy3 <= HyZdy4) {
                                        }
                                    }
                                } else {
                                    i = size;
                                    list = AAWjF6fH;
                                    c = c2;
                                }
                                Ads_i8++;
                                c2 = c;
                                size = i;
                                AAWjF6fH = list;
                            }
                        }
                    }
                    arrayList2.add(obj);
                    i3 = i2;
                }
            } else {
                i = size;
                i2 = i3;
            }
            i3 = i2;
            size = i;
        }
    }

    public wi whjgU() {
        hp0 pCMOplmOO = hp0.pCMOplmOO((Context) this.ezDzCv6, 6);
        pCMOplmOO.f6rOkeW();
        wi wiVar = new wi();
        s90.f6rOkeW("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        kq.UgSSdblux.execute(new Graphics_d10(this, 25, wiVar));
        s90.f6rOkeW("loadNewJavascriptEngine: Promise created");
        wiVar.QVd7WzeM(new UI_SfPYoFu(6, this, wiVar, pCMOplmOO, false), new Net_M1A8Hm7(6, this, wiVar, pCMOplmOO));
        return wiVar;
    }

    public HbE13TyMD(Context context, vQk05GH vqk05gh, String str, lp0 lp0Var) {
        this.whjgU = new Object();
        this.f6rOkeW = 1;
        this.ul9uLJUM = str;
        this.ezDzCv6 = context.getApplicationContext();
        this.l844Z = vqk05gh;
        this.UgSSdblux = lp0Var;
    }
}
