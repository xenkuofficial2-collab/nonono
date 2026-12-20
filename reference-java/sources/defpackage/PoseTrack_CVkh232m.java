package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_CVkh232m extends igZqu implements OeH2scV0n {
    public final /* synthetic */ jAL4kp1Rj JDp16;
    public final /* synthetic */ jAL4kp1Rj LjzdkTaiR;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public final /* synthetic */ DataModel_ku1nCC8J VqSO4Lt;
    public final /* synthetic */ jAL4kp1Rj YjE2wtb2;
    public final /* synthetic */ jAL4kp1Rj efpUr;
    public final /* synthetic */ jAL4kp1Rj kYyJL6z;
    public final /* synthetic */ jAL4kp1Rj nccOKIk2y;
    public final /* synthetic */ Context qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rDKpR1;
    public final /* synthetic */ DataModel_ku1nCC8J rGxYDgGQl;
    public final /* synthetic */ clnTCv2M rj2oTU;
    public final /* synthetic */ jAL4kp1Rj u7AVZt5;
    public final /* synthetic */ de0C1i v1apS;
    public final /* synthetic */ BiWD0 wDcZsq;
    public final /* synthetic */ jAL4kp1Rj wG8XtF;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_CVkh232m(DataModel_ku1nCC8J ku1ncc8j, Context context, clnTCv2M clntcv2m, DataModel_ku1nCC8J ku1ncc8j2, bcOBOeMNL bcoboemnl, de0C1i de0c1i, jAL4kp1Rj jal4kp1rj, jAL4kp1Rj jal4kp1rj2, jAL4kp1Rj jal4kp1rj3, jAL4kp1Rj jal4kp1rj4, jAL4kp1Rj jal4kp1rj5, jAL4kp1Rj jal4kp1rj6, jAL4kp1Rj jal4kp1rj7, BiWD0 biWD0, jAL4kp1Rj jal4kp1rj8, bcOBOeMNL bcoboemnl2) {
        super(0, EffectDef_VVuLd.class, "groupIntoScene", "EditorScreenContent$groupIntoScene(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroid/content/Context;Lcom/angkin/keyflow/i18n/Strings;Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Lcom/angkin/keyflow/engine/KeyframeStore;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Landroidx/compose/runtime/MutableState;)V", 0);
        this.VqSO4Lt = ku1ncc8j;
        this.qLct9R1Ik = context;
        this.rj2oTU = clntcv2m;
        this.rGxYDgGQl = ku1ncc8j2;
        this.O6GpiiET = bcoboemnl;
        this.v1apS = de0c1i;
        this.LjzdkTaiR = jal4kp1rj;
        this.kYyJL6z = jal4kp1rj2;
        this.u7AVZt5 = jal4kp1rj3;
        this.nccOKIk2y = jal4kp1rj4;
        this.efpUr = jal4kp1rj5;
        this.wG8XtF = jal4kp1rj6;
        this.YjE2wtb2 = jal4kp1rj7;
        this.wDcZsq = biWD0;
        this.JDp16 = jal4kp1rj8;
        this.rDKpR1 = bcoboemnl2;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        boolean Ads_z;
        long j;
        wrznDVW wrzndvw;
        bcOBOeMNL bcoboemnl = this.O6GpiiET;
        DataModel_ku1nCC8J ku1ncc8j = this.rGxYDgGQl;
        List VqSO4Lt = Timeline_G5BExk.VqSO4Lt(bcoboemnl, ku1ncc8j);
        DataModel_ku1nCC8J ku1ncc8j2 = this.VqSO4Lt;
        ArrayList QEqajtNvz = Timeline_G5BExk.QEqajtNvz(ku1ncc8j2, this.v1apS, VqSO4Lt);
        RzOz2vrzS rzOz2vrzS = oV0rWlQ.f6rOkeW;
        VqSO4Lt.getClass();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ku1ncc8j2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        ListIterator listIterator = ku1ncc8j2.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                break;
            }
            Object next = l3yuamda6.next();
            linkedHashMap.put(((wrznDVW) next).f6rOkeW, next);
        }
        Iterator it = BVWVeKmIb.veVFw0SX(VqSO4Lt).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            Ads_z = true;
            if (!it.hasNext()) {
                break;
            }
            wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get((String) it.next());
            if (wrzndvw2 != null) {
                int i3 = HbYxei.f6rOkeW[wrzndvw2.ezDzCv6.ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    String str = wrzndvw2.AAWjF6fH;
                    if (str != null && (wrzndvw = (wrznDVW) linkedHashMap.get(str)) != null && EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                        i2++;
                    }
                } else {
                    i++;
                }
            }
        }
        Anr8HQ2Mi anr8HQ2Mi = new Anr8HQ2Mi(i, i2);
        boolean isEmpty = QEqajtNvz.isEmpty();
        Context context = this.qLct9R1Ik;
        clnTCv2M clntcv2m = this.rj2oTU;
        if (isEmpty) {
            UI_exqX7Ra.whjgU(context, i2 > 0 ? oV0rWlQ.ul9uLJUM(anr8HQ2Mi, clntcv2m) : clntcv2m.W7NT9(), i2 > 0);
        } else {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ku1ncc8j2, 10));
            ListIterator listIterator2 = ku1ncc8j2.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                if (!l3yuamda62.hasNext()) {
                    break;
                }
                wrznDVW wrzndvw3 = (wrznDVW) l3yuamda62.next();
                arrayList.add(new I4m96r(wrzndvw3.f6rOkeW, wrzndvw3.AAWjF6fH));
                Ads_z = Ads_z;
            }
            boolean z2 = Ads_z;
            HashSet hashSet = new HashSet();
            int size = QEqajtNvz.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = QEqajtNvz.get(i4);
                i4++;
                hashSet.add(((wrznDVW) obj).f6rOkeW);
            }
            List lfEweIeJ = Timeline_lEaEuxc.lfEweIeJ(arrayList, hashSet);
            ArrayList arrayList2 = new ArrayList();
            ListIterator listIterator3 = ku1ncc8j2.listIterator();
            while (true) {
                l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                if (!l3yuamda63.hasNext()) {
                    break;
                }
                Object next2 = l3yuamda63.next();
                if (lfEweIeJ.contains(((wrznDVW) next2).f6rOkeW)) {
                    arrayList2.add(next2);
                }
            }
            if (arrayList2.isEmpty()) {
                UI_exqX7Ra.whjgU(context, clntcv2m.W7NT9(), false);
            } else {
                String str2 = ((wrznDVW) BVWVeKmIb.K54fJgGL(arrayList2)).AAWjF6fH;
                Iterator it2 = arrayList2.iterator();
                if (!it2.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                long j2 = ((wrznDVW) it2.next()).pCMOplmOO;
                while (it2.hasNext()) {
                    String str3 = str2;
                    long j3 = ((wrznDVW) it2.next()).pCMOplmOO;
                    if (j2 > j3) {
                        j2 = j3;
                    }
                    str2 = str3;
                }
                String str4 = str2;
                if (!arrayList2.isEmpty()) {
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        j = 0;
                        if (((wrznDVW) obj2).ADIKda == 0) {
                            break;
                        }
                    }
                }
                Iterator it3 = arrayList2.iterator();
                if (!it3.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                long j4 = ((wrznDVW) it3.next()).ADIKda;
                loop10: while (true) {
                    j = j4;
                    while (it3.hasNext()) {
                        j4 = ((wrznDVW) it3.next()).ADIKda;
                        if (j < j4) {
                            break;
                        }
                    }
                }
                Iterator it4 = arrayList2.iterator();
                if (!it4.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                int indexOf = ku1ncc8j2.indexOf((wrznDVW) it4.next());
                while (it4.hasNext()) {
                    int indexOf2 = ku1ncc8j2.indexOf((wrznDVW) it4.next());
                    if (indexOf > indexOf2) {
                        indexOf = indexOf2;
                    }
                }
                if (indexOf < 0) {
                    indexOf = 0;
                }
                String str5 = "scene_" + System.currentTimeMillis();
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size3 = arrayList2.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList2.get(i6);
                    i6++;
                    arrayList3.add(((wrznDVW) obj3).f6rOkeW);
                }
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size4 = arrayList2.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj4 = arrayList2.get(i7);
                    i7++;
                    String str6 = str5;
                    arrayList4.add(wrznDVW.whjgU((wrznDVW) obj4, null, null, null, null, null, null, 0L, 0L, str6, null, false, false, false, null, null, null, null, null, false, null, 2096639));
                    ku1ncc8j = ku1ncc8j;
                    str5 = str6;
                }
                DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                kD6XDyk.M2b6zB(ku1ncc8j2, new pck673Gn(lfEweIeJ, 2));
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(indexOf, 0, ku1ncc8j2.size());
                ku1ncc8j2.add(Nz1TwXGk, Timeline_G5BExk.sUIDbO(ku1ncc8j2, str5, str4, arrayList3, j2, j));
                ku1ncc8j2.addAll(Nz1TwXGk + 1, arrayList4);
                Timeline_G5BExk.IiCqZky(ku1ncc8j2, str4);
                Timeline_G5BExk.aAVitH(this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, str5);
                ku1ncc8j3.clear();
                bcoboemnl.setValue(str5);
                Timeline_G5BExk.czBZ9f(this.rDKpR1);
                int Ads_i8 = anr8HQ2Mi.whjgU;
                int UI_i9 = anr8HQ2Mi.f6rOkeW;
                UI_exqX7Ra.whjgU(context, (UI_i9 > 0 || Ads_i8 > 0) ? oV0rWlQ.ul9uLJUM(anr8HQ2Mi, clntcv2m) : clntcv2m.CCFXPF0(arrayList2.size()), (UI_i9 > 0 || Ads_i8 > 0) ? z2 : false);
            }
        }
        return RHta768t.f6rOkeW;
    }
}
