package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class Timeline_aFesU extends igZqu implements dLG4I {
    public final /* synthetic */ long O6GpiiET;
    public final /* synthetic */ DataModel_ku1nCC8J VqSO4Lt;
    public final /* synthetic */ jAL4kp1Rj qLct9R1Ik;
    public final /* synthetic */ jAL4kp1Rj rGxYDgGQl;
    public final /* synthetic */ r6tv99dhV rj2oTU;
    public final /* synthetic */ bcOBOeMNL v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_aFesU(DataModel_ku1nCC8J ku1ncc8j, jAL4kp1Rj jal4kp1rj, r6tv99dhV r6tv99dhv, jAL4kp1Rj jal4kp1rj2, long j, bcOBOeMNL bcoboemnl) {
        super(1, EffectDef_VVuLd.class, "buildAudioTracks", "EditorScreenContent$buildAudioTracks(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/snapshots/SnapshotStateMap;Lcom/angkin/keyflow/engine/StorePropertySource;Landroidx/compose/runtime/snapshots/SnapshotStateMap;JLandroidx/compose/runtime/MutableState;J)Ljava/util/List;", 0);
        this.VqSO4Lt = ku1ncc8j;
        this.qLct9R1Ik = jal4kp1rj;
        this.rj2oTU = r6tv99dhv;
        this.rGxYDgGQl = jal4kp1rj2;
        this.O6GpiiET = j;
        this.v1apS = bcoboemnl;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0159 A[SYNTHETIC] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        long j;
        DataModel_ghIqyIBc ghiqyibc;
        DataModel_ku1nCC8J ku1ncc8j;
        ListIterator listIterator;
        wGMl1V wgml1v;
        long j2;
        long max;
        long j3;
        J86R1 j86r1;
        long longValue = ((Number) obj).longValue();
        ArrayList arrayList = new ArrayList();
        DataModel_ku1nCC8J ku1ncc8j2 = this.VqSO4Lt;
        ListIterator listIterator2 = ku1ncc8j2.listIterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator2;
            if (!l3yuamda6.hasNext()) {
                return arrayList;
            }
            wrznDVW wrzndvw = (wrznDVW) l3yuamda6.next();
            String str = wrzndvw.f6rOkeW;
            long j4 = wrzndvw.pCMOplmOO;
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            if (!EffectDef_kpF3wsvz.efpUr(this.qLct9R1Ik.get(str), Boolean.FALSE) || (bR5hKZl9 instanceof FLGIkr)) {
                if (bR5hKZl9 instanceof hXQHzPE1) {
                    hXQHzPE1 hxqhzpe1 = (hXQHzPE1) bR5hKZl9;
                    j = j4;
                    ghiqyibc = new DataModel_ghIqyIBc(hxqhzpe1.whjgU, Long.valueOf(hxqhzpe1.ezDzCv6), Long.valueOf(hxqhzpe1.l844Z));
                } else {
                    j = j4;
                    if (bR5hKZl9 instanceof FLGIkr) {
                        FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
                        ghiqyibc = new DataModel_ghIqyIBc(fLGIkr.whjgU, Long.valueOf(fLGIkr.l844Z), Long.valueOf(fLGIkr.UgSSdblux));
                    }
                }
                String str2 = (String) ghiqyibc.ADIKda;
                long longValue2 = ((Number) ghiqyibc.AAWjF6fH).longValue();
                long longValue3 = ((Number) ghiqyibc.QVd7WzeM).longValue();
                if (!FrFCZD.M2b6zB(str2)) {
                    Float f = (Float) this.rGxYDgGQl.get(str);
                    r6tv99dhV r6tv99dhv = this.rj2oTU;
                    r6tv99dhv.getClass();
                    str.getClass();
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(r6tv99dhv.UgSSdblux(str, "audio:volume"), longValue, f != null ? f.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 2.0f);
                    if (j8bBm6Bc > TimelineKeyframeEngine.ezDzCv6 || !r6tv99dhv.UgSSdblux(str, "audio:volume").isEmpty()) {
                        boolean isEmpty = r6tv99dhv.UgSSdblux(str, "time:remap").isEmpty();
                        String str3 = (String) this.v1apS.getValue();
                        long j5 = this.O6GpiiET;
                        wGMl1V HFMOOd6dn = pE6DD.HFMOOd6dn(ku1ncc8j2, wrzndvw, j5, str3);
                        if (HFMOOd6dn == null) {
                            ku1ncc8j = ku1ncc8j2;
                            listIterator = listIterator2;
                            wgml1v = HFMOOd6dn;
                            max = j;
                            j2 = max;
                        } else {
                            ku1ncc8j = ku1ncc8j2;
                            listIterator = listIterator2;
                            wgml1v = HFMOOd6dn;
                            j2 = j;
                            max = Math.max(j2, HFMOOd6dn.ADIKda);
                        }
                        long ezDzCv6 = wrzndvw.ezDzCv6(j5);
                        if (wgml1v == null) {
                            j3 = max;
                        } else {
                            wGMl1V wgml1v2 = wgml1v;
                            j3 = max;
                            ezDzCv6 = Math.min(ezDzCv6, wgml1v2.AAWjF6fH + 1);
                        }
                        if (ezDzCv6 > j3) {
                            j86r1 = new J86R1(wrzndvw.f6rOkeW, str2, j3, ezDzCv6, (j3 - j2) + longValue3, longValue2, EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, 4.0f), isEmpty ? null : Long.valueOf(Timeline_t78RT.vm8bbaTX(r6tv99dhv, wrzndvw, longValue)), isEmpty ? 1.0f : Timeline_t78RT.QsFrG(r6tv99dhv, wrzndvw, longValue));
                            if (j86r1 != null) {
                                arrayList.add(j86r1);
                            }
                            ku1ncc8j2 = ku1ncc8j;
                            listIterator2 = listIterator;
                        }
                        j86r1 = null;
                        if (j86r1 != null) {
                        }
                        ku1ncc8j2 = ku1ncc8j;
                        listIterator2 = listIterator;
                    }
                }
            }
            ku1ncc8j = ku1ncc8j2;
            listIterator = listIterator2;
            j86r1 = null;
            if (j86r1 != null) {
            }
            ku1ncc8j2 = ku1ncc8j;
            listIterator2 = listIterator;
        }
    }
}
