package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class aBRbzt implements OeH2scV0n {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ boolean K9OlLG;
    public final /* synthetic */ BiWD0 LyrUgTu;
    public final /* synthetic */ List QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ NVU1I76T wZgCypW;
    public final /* synthetic */ DataModel_ku1nCC8J yzolvGg;

    public /* synthetic */ aBRbzt(boolean Ads_z, List list, long j, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, NVU1I76T nvu1i76t, boolean z2, bcOBOeMNL bcoboemnl) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = list;
        this.ETXmI = j;
        this.yzolvGg = ku1ncc8j;
        this.LyrUgTu = biWD0;
        this.wZgCypW = nvu1i76t;
        this.K9OlLG = z2;
        this.VqSO4Lt = bcoboemnl;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        BR5hKZl9 ABtCvv;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = -1;
        bcOBOeMNL bcoboemnl3 = this.VqSO4Lt;
        boolean Ads_z = this.K9OlLG;
        NVU1I76T nvu1i76t = this.wZgCypW;
        BiWD0 biWD0 = this.LyrUgTu;
        DataModel_ku1nCC8J ku1ncc8j = this.yzolvGg;
        long j = this.ETXmI;
        List list = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (!z2) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        int JN3AEsbZ = Timeline_G5BExk.JN3AEsbZ(ku1ncc8j, nvu1i76t, j, (String) it.next());
                        if (JN3AEsbZ != i2) {
                            wrznDVW wrzndvw = (wrznDVW) ku1ncc8j.get(JN3AEsbZ);
                            long HFMOOd6dn = nvu1i76t.HFMOOd6dn() - wrzndvw.pCMOplmOO;
                            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                            if (bR5hKZl9 instanceof FLGIkr) {
                                FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
                                bcoboemnl2 = bcoboemnl3;
                                long j2 = fLGIkr.UgSSdblux + HFMOOd6dn;
                                ABtCvv = FLGIkr.f6rOkeW(fLGIkr, j2 < 0 ? 0L : j2, null, null, 991);
                            } else {
                                bcoboemnl2 = bcoboemnl3;
                                if (bR5hKZl9 instanceof hXQHzPE1) {
                                    hXQHzPE1 hxqhzpe1 = (hXQHzPE1) bR5hKZl9;
                                    long j3 = hxqhzpe1.l844Z + HFMOOd6dn;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    ABtCvv = hXQHzPE1.f6rOkeW(hxqhzpe1, j3);
                                } else {
                                    ABtCvv = ModelVideoImportPipeline.ABtCvv(bR5hKZl9, HFMOOd6dn);
                                }
                            }
                            ku1ncc8j.set(JN3AEsbZ, EffectDef_vg0.Nz1TwXGk(wrznDVW.whjgU(wrzndvw, null, null, null, ABtCvv, null, null, nvu1i76t.HFMOOd6dn(), 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097015), HFMOOd6dn));
                            if (Ads_z) {
                                bcoboemnl = bcoboemnl2;
                            } else {
                                bcoboemnl = bcoboemnl2;
                                bcoboemnl.setValue(((wrznDVW) ku1ncc8j.get(JN3AEsbZ)).f6rOkeW);
                            }
                        } else {
                            bcoboemnl = bcoboemnl3;
                        }
                        bcoboemnl3 = bcoboemnl;
                        i2 = -1;
                    }
                    break;
                } else {
                    Timeline_G5BExk.soZGydHlB(list, ku1ncc8j, biWD0, nvu1i76t, new efpfma(17));
                    break;
                }
            default:
                if (!z2) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        int JN3AEsbZ2 = Timeline_G5BExk.JN3AEsbZ(ku1ncc8j, nvu1i76t, j, (String) it2.next());
                        if (JN3AEsbZ2 != -1) {
                            ku1ncc8j.set(JN3AEsbZ2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(JN3AEsbZ2), null, null, null, null, null, null, 0L, nvu1i76t.HFMOOd6dn(), null, null, false, false, false, null, null, null, null, null, false, null, 2096895));
                            if (!Ads_z) {
                                bcoboemnl3.setValue(((wrznDVW) ku1ncc8j.get(JN3AEsbZ2)).f6rOkeW);
                            }
                        }
                    }
                    break;
                } else {
                    Timeline_G5BExk.soZGydHlB(list, ku1ncc8j, biWD0, nvu1i76t, new APYNkonMU(j, 6));
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ aBRbzt(boolean Ads_z, List list, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, NVU1I76T nvu1i76t, boolean z2, long j, bcOBOeMNL bcoboemnl) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = list;
        this.yzolvGg = ku1ncc8j;
        this.LyrUgTu = biWD0;
        this.wZgCypW = nvu1i76t;
        this.K9OlLG = z2;
        this.ETXmI = j;
        this.VqSO4Lt = bcoboemnl;
    }
}
