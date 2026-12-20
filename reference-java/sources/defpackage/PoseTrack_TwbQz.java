package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_TwbQz extends igZqu implements dLG4I {
    public final /* synthetic */ DataModel_ku1nCC8J VqSO4Lt;
    public final /* synthetic */ BiWD0 qLct9R1Ik;
    public final /* synthetic */ clnTCv2M rGxYDgGQl;
    public final /* synthetic */ Context rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_TwbQz(DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, Context context, clnTCv2M clntcv2m) {
        super(1, EffectDef_VVuLd.class, "deleteLaneKeyframes", "EditorScreenContent$deleteLaneKeyframes(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/angkin/keyflow/engine/KeyframeStore;Landroid/content/Context;Lcom/angkin/keyflow/i18n/Strings;Ljava/util/List;)V", 0);
        this.VqSO4Lt = ku1ncc8j;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = context;
        this.rGxYDgGQl = clntcv2m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Iterator it;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        Object obj2;
        List UgSSdblux;
        BR5hKZl9 bR5hKZl9;
        Iterator it2;
        String str;
        long j;
        List list = (List) obj;
        list.getClass();
        Iterator it3 = list.iterator();
        int i = 0;
        while (it3.hasNext()) {
            xb1SeqG xb1seqg = (xb1SeqG) it3.next();
            String str2 = xb1seqg.whjgU;
            long j2 = xb1seqg.ezDzCv6;
            String str3 = xb1seqg.f6rOkeW;
            DataModel_yluye DeqBrqJkz = DepthMeshTextureRenderer.DeqBrqJkz(str2);
            if (DeqBrqJkz != null) {
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) DeqBrqJkz.ADIKda;
                String str4 = (String) DeqBrqJkz.AAWjF6fH;
                DataModel_ku1nCC8J ku1ncc8j = this.VqSO4Lt;
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    xsf5ve8ae = null;
                    if (!l3yuamda6.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = l3yuamda6.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str3)) {
                        break;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj2;
                if (wrzndvw != null) {
                    List rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(wrzndvw.ul9uLJUM);
                    if (rGxYDgGQl != null) {
                        Iterator it4 = rGxYDgGQl.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            Object next = it4.next();
                            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, str4)) {
                                xsf5ve8ae = next;
                                break;
                            }
                        }
                        xsf5ve8ae = xsf5ve8ae;
                    }
                    if (xsf5ve8ae != null && (UgSSdblux = xsf5ve8ae.UgSSdblux(ixqarvkbd)) != null && !UgSSdblux.isEmpty()) {
                        Iterator it5 = UgSSdblux.iterator();
                        while (it5.hasNext()) {
                            if (((AXn6vn2N) it5.next()).AAWjF6fH == j2) {
                                ListIterator listIterator2 = ku1ncc8j.listIterator();
                                int i2 = 0;
                                while (true) {
                                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                    if (!l3yuamda62.hasNext()) {
                                        i2 = -1;
                                        break;
                                    }
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str3)) {
                                        break;
                                    }
                                    i2++;
                                }
                                wrznDVW wrzndvw2 = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i2);
                                if (wrzndvw2 == null || (bR5hKZl9 = wrzndvw2.ul9uLJUM) == null) {
                                    it = it3;
                                } else {
                                    List<Timeline_xsf5Ve8AE> rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                                    List list2 = iSrlW8ZYG.ADIKda;
                                    if (rGxYDgGQl2 == null) {
                                        rGxYDgGQl2 = list2;
                                    }
                                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rGxYDgGQl2, 10));
                                    for (Timeline_xsf5Ve8AE xsf5ve8ae2 : rGxYDgGQl2) {
                                        if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae2.f6rOkeW, str4)) {
                                            List UgSSdblux2 = xsf5ve8ae2.UgSSdblux(ixqarvkbd);
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj3 : UgSSdblux2) {
                                                Iterator it6 = it3;
                                                String str5 = str4;
                                                long j3 = j2;
                                                if (((AXn6vn2N) obj3).AAWjF6fH != j3) {
                                                    arrayList2.add(obj3);
                                                }
                                                it3 = it6;
                                                str4 = str5;
                                                j2 = j3;
                                            }
                                            it2 = it3;
                                            str = str4;
                                            j = j2;
                                            xsf5ve8ae2 = xsf5ve8ae2.AAWjF6fH(ixqarvkbd, arrayList2);
                                        } else {
                                            it2 = it3;
                                            str = str4;
                                            j = j2;
                                        }
                                        arrayList.add(xsf5ve8ae2);
                                        it3 = it2;
                                        str4 = str;
                                        j2 = j;
                                    }
                                    it = it3;
                                    List rGxYDgGQl3 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                                    if (rGxYDgGQl3 != null) {
                                        list2 = rGxYDgGQl3;
                                    }
                                    if (!arrayList.equals(list2)) {
                                        ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, EffectDef_kg2B870dM.udFZ2CUi(bR5hKZl9, arrayList), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                                    }
                                }
                                i++;
                                it3 = it;
                            }
                        }
                    }
                }
                it = it3;
                it3 = it;
            } else {
                it = it3;
                String str6 = xb1seqg.whjgU;
                str6.getClass();
                hdYbi.QVd7WzeM.getClass();
                List<String> rj2oTU = Model3D_ts1.rj2oTU(str6);
                if (rj2oTU == null) {
                    rj2oTU = Timeline_xc1.LjzdkTaiR(str6);
                }
                boolean Ads_z = false;
                for (String str7 : rj2oTU) {
                    BiWD0 biWD0 = this.qLct9R1Ik;
                    List ADIKda = biWD0.ADIKda(str3, str7);
                    if (!ADIKda.isEmpty()) {
                        Iterator it7 = ADIKda.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                break;
                            }
                            if (((AXn6vn2N) it7.next()).AAWjF6fH == j2) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : ADIKda) {
                                    if (((AXn6vn2N) obj4).AAWjF6fH != j2) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                biWD0.UgSSdblux(str3, str7, arrayList3);
                                Ads_z = true;
                            }
                        }
                    }
                }
                if (!Ads_z) {
                    it3 = it;
                }
                i++;
                it3 = it;
            }
        }
        if (i > 0) {
            UI_exqX7Ra.whjgU(this.rj2oTU, this.rGxYDgGQl.bbpV7(i), false);
        }
        return RHta768t.f6rOkeW;
    }
}
