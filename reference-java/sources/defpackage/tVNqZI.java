package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class tVNqZI {
    public final DataModel_V5wTnZ AAWjF6fH;
    public oc864eBag ADIKda;
    public int ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public gmEdy1 QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_V5wTnZ ezDzCv6;
    public final umLoksz f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final DataModel_V5wTnZ whjgU;

    public tVNqZI(umLoksz umloksz) {
        umloksz.getClass();
        this.f6rOkeW = umloksz;
        this.whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    }

    public final void AAWjF6fH(MLInfer_qojzka qojzkaVar) {
        this.whjgU.setValue(qojzkaVar);
    }

    public final void ADIKda(Float f) {
        this.UgSSdblux.setValue(f);
    }

    public final void HFMOOd6dn(boolean Ads_z) {
        this.l844Z.setValue(Boolean.valueOf(Ads_z));
    }

    public final void QVd7WzeM(String str) {
        this.ezDzCv6.setValue(str);
    }

    public final String UgSSdblux() {
        return (String) this.ezDzCv6.getValue();
    }

    public final boolean ezDzCv6() {
        return l844Z() != null || ul9uLJUM();
    }

    public final void f6rOkeW() {
        this.ETXmI++;
        gmEdy1 gmedy1 = this.QVd7WzeM;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.QVd7WzeM = null;
        AAWjF6fH(null);
        QVd7WzeM(null);
        this.ADIKda = null;
        this.AAWjF6fH.setValue(null);
        HFMOOd6dn(false);
        ADIKda(null);
        pCMOplmOO(false);
    }

    public final MLInfer_qojzka l844Z() {
        return (MLInfer_qojzka) this.whjgU.getValue();
    }

    public final void pCMOplmOO(boolean Ads_z) {
        this.pCMOplmOO.setValue(Boolean.valueOf(Ads_z));
    }

    public final boolean ul9uLJUM() {
        return ((Boolean) this.l844Z.getValue()).booleanValue();
    }

    public final void whjgU(Model3D_eCfmV ecfmv, dLG4I dlg4i, boolean Ads_z) {
        String str;
        MLInfer_qojzka l844Z = l844Z();
        if (l844Z == null) {
            return;
        }
        List list = l844Z.f6rOkeW;
        oc864eBag oc864ebag = this.ADIKda;
        if (oc864ebag == null || ul9uLJUM() || list.isEmpty()) {
            return;
        }
        if (!Ads_z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(((nQ7HfUn) it.next()).f6rOkeW);
            }
            String str2 = ecfmv.whjgU;
            Timeline_CIEeezFy cIEeezFy = ecfmv.f6rOkeW;
            Map map = cIEeezFy.u7AVZt5;
            PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
            Set keySet = guo9vfan.rGxYDgGQl.keySet();
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                Iterator it2 = keySet.iterator();
                while (it2.hasNext()) {
                    if (!linkedHashSet.contains((String) it2.next())) {
                        break;
                    }
                }
            }
            List list2 = guo9vfan.u7AVZt5;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (Model3D_eCfmV.y5Wb1RRUB((ziZyFV) it3.next(), linkedHashSet) == null) {
                        break;
                    }
                }
            }
            List list3 = guo9vfan.nccOKIk2y;
            if (list3 == null || !list3.isEmpty()) {
                Iterator it4 = list3.iterator();
                loop2: while (it4.hasNext()) {
                    List list4 = ((Z0ijdx5D) it4.next()).ezDzCv6;
                    if (!list4.isEmpty()) {
                        Iterator it5 = list4.iterator();
                        while (it5.hasNext()) {
                            if (!linkedHashSet.contains((String) it5.next())) {
                                break loop2;
                            }
                        }
                    }
                }
            }
            Map map2 = cIEeezFy.nccOKIk2y;
            LinkedHashSet<String> AAWjF6fH = MediaCodec_L8WylxF6.AAWjF6fH(map.keySet(), map2.keySet());
            if (!AAWjF6fH.isEmpty()) {
                for (String str3 : AAWjF6fH) {
                    DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str3);
                    if (vm8bbaTX != null && (str = (String) vm8bbaTX.ADIKda) != null && !linkedHashSet.contains(str)) {
                        Map map3 = (Map) map.get(str3);
                        List list5 = map3 != null ? (List) map3.get(str2) : null;
                        if (list5 == null) {
                            list5 = iSrlW8ZYG.ADIKda;
                        }
                        if (list5.isEmpty()) {
                            Map map4 = (Map) map2.get(str3);
                            if (map4 != null && map4.containsKey(str2)) {
                            }
                        }
                        pCMOplmOO(true);
                        return;
                    }
                }
            }
        }
        pCMOplmOO(false);
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        A77b6Fzh a77b6Fzh = vyuNBw instanceof A77b6Fzh ? (A77b6Fzh) vyuNBw : null;
        if (a77b6Fzh == null) {
            return;
        }
        int i = this.ETXmI + 1;
        this.ETXmI = i;
        HFMOOd6dn(true);
        ADIKda(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
        this.HFMOOd6dn.setValue(Boolean.FALSE);
        this.QVd7WzeM = EffectDef_kpF3wsvz.udFZ2CUi(this.f6rOkeW, null, null, new Xx3ohV(dlg4i, ecfmv, l844Z, this, i, a77b6Fzh, oc864ebag, null), 3);
    }
}
