package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class nFJpvKo implements dLG4I {
    public final /* synthetic */ AQxJ86p36 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ nFJpvKo(AQxJ86p36 aQxJ86p36, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = aQxJ86p36;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        String str;
        Ary37 ary37;
        int i = this.ADIKda;
        AQxJ86p36 aQxJ86p36 = this.AAWjF6fH;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        switch (i) {
            case 0:
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                ecfmv.getClass();
                return Model3D_eCfmV.AAWjF6fH(ecfmv, aQxJ86p36, (Map) bcoboemnl.getValue());
            case 1:
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) obj;
                ecfmv2.getClass();
                aQxJ86p36.getClass();
                List list = ecfmv2.ul9uLJUM.nccOKIk2y;
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    kD6XDyk.rinpGNjq6(((Z0ijdx5D) it.next()).ezDzCv6, hashSet);
                }
                List list2 = aQxJ86p36.f6rOkeW;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    Ary37 ary372 = (Ary37) obj2;
                    DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
                    String whjgU = NVHKIx9A.whjgU(ary372.whjgU);
                    DataModel_eQlr9C eqlr9c2 = NVHKIx9A.l844Z;
                    if (eqlr9c2.f6rOkeW(whjgU) && !hashSet.contains(ary372.f6rOkeW) && ((str = ary372.ezDzCv6) == null || (ary37 = (Ary37) aQxJ86p36.whjgU.get(str)) == null || !eqlr9c2.f6rOkeW(NVHKIx9A.whjgU(ary37.whjgU)))) {
                        arrayList.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    String lowerCase = Model3D_eCfmV.K9OlLG((Ary37) obj3).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    Object obj4 = linkedHashMap.get(lowerCase);
                    if (obj4 == null) {
                        obj4 = lwH0w.rj2oTU(lowerCase, linkedHashMap);
                    }
                    ((List) obj4).add(obj3);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    List list3 = (List) entry.getValue();
                    String K9OlLG = Model3D_eCfmV.K9OlLG((Ary37) BVWVeKmIb.K54fJgGL(list3));
                    if (FrFCZD.M2b6zB(K9OlLG)) {
                        if (FrFCZD.M2b6zB(str2)) {
                            str2 = ((Ary37) BVWVeKmIb.K54fJgGL(list3)).f6rOkeW;
                        }
                        K9OlLG = str2;
                    }
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Ary37) it2.next()).f6rOkeW);
                    }
                    DataModel_yluye l844Z = ecfmv2.l844Z(arrayList2, aQxJ86p36, K9OlLG);
                    Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) l844Z.ADIKda;
                    if (((String) l844Z.AAWjF6fH).length() > 0) {
                        i2++;
                        ecfmv2 = ecfmv3;
                    }
                }
                return (i2 <= 0 || !ecfmv2.ul9uLJUM.efpUr.isEmpty() || ((Map) bcoboemnl.getValue()).isEmpty()) ? new DataModel_yluye(ecfmv2, Integer.valueOf(i2)) : new DataModel_yluye(Model3D_eCfmV.AAWjF6fH(ecfmv2, aQxJ86p36, (Map) bcoboemnl.getValue()).ADIKda, Integer.valueOf(i2));
            default:
                dLG4I dlg4i = (dLG4I) obj;
                dlg4i.getClass();
                H0hgFJ9 h0hgFJ9 = (H0hgFJ9) bcoboemnl.getValue();
                h0hgFJ9.getClass();
                AQxJ86p36 aQxJ86p362 = this.AAWjF6fH;
                aQxJ86p362.getClass();
                wrznDVW wrzndvw = h0hgFJ9.f6rOkeW;
                PoseTrack_Wceabcfl ezDzCv6 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw, h0hgFJ9.whjgU, h0hgFJ9.ezDzCv6), wrzndvw.f6rOkeW, aQxJ86p362, h0hgFJ9.ul9uLJUM, h0hgFJ9.UgSSdblux, h0hgFJ9.l844Z).l844Z(dlg4i).ezDzCv6();
                if (ezDzCv6.f6rOkeW()) {
                    h0hgFJ9.HFMOOd6dn.invoke(ezDzCv6.f6rOkeW, ezDzCv6.whjgU);
                }
                return RHta768t.f6rOkeW;
        }
    }
}
