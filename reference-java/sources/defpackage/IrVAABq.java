package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class IrVAABq implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ clnTCv2M wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ IrVAABq(OeH2scV0n oeH2scV0n, WcEWMG wcEWMG, AdiWBdA adiWBdA, GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, fGWhN fgwhn, fGWhN fgwhn2, clnTCv2M clntcv2m) {
        this.VqSO4Lt = oeH2scV0n;
        this.AAWjF6fH = wcEWMG;
        this.QVd7WzeM = adiWBdA;
        this.ETXmI = gkvO8DQb;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = fgwhn;
        this.K9OlLG = fgwhn2;
        this.wZgCypW = clntcv2m;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object obj;
        eCD0vO1o ecd0vo1o;
        List list;
        Object obj2;
        eCD0vO1o ecd0vo1o2;
        List list2;
        int i = this.ADIKda;
        int i2 = 0;
        int i3 = 1;
        clnTCv2M clntcv2m = this.wZgCypW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.ETXmI;
        Object obj7 = this.QVd7WzeM;
        Object obj8 = this.AAWjF6fH;
        Object obj9 = this.VqSO4Lt;
        switch (i) {
            case 0:
                PoseTrack_Hcag4.ezDzCv6((umLoksz) obj7, (bcOBOeMNL) obj6, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, clntcv2m.OmKzJapbx(), new WorkMgr_AkL4EL2G4((ziZyFV) obj9, (AQxJ86p36) obj8, null, 16));
                break;
            case 1:
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj8;
                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj9;
                umLoksz umloksz = (umLoksz) obj7;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj3;
                if (aQxJ86p36 != null && !((Boolean) bcoboemnl.getValue()).booleanValue()) {
                    bcoboemnl.setValue(Boolean.TRUE);
                    bcoboemnl2.setValue(null);
                    Model3D_eCfmV ecfmv = (Model3D_eCfmV) bcoboemnl3.getValue();
                    String str = yF7Lw.whjgU;
                    str.getClass();
                    StringBuilder sb = new StringBuilder();
                    boolean Ads_z = false;
                    while (i2 < str.length()) {
                        if (Character.isLetterOrDigit(str.charAt(i2))) {
                            int i4 = i2;
                            while (i4 < str.length() && Character.isLetterOrDigit(str.charAt(i4))) {
                                i4++;
                            }
                            String substring = str.substring(i2, i4);
                            String str2 = (String) EffectDef_NDs8Sf.whjgU.get(substring);
                            if (str2 != null) {
                                Ads_z = true;
                            }
                            if (str2 != null) {
                                substring = str2;
                            }
                            sb.append(substring);
                            i2 = i4;
                        } else {
                            sb.append(str.charAt(i2));
                            i2++;
                        }
                    }
                    clnTCv2M clntcv2m2 = this.wZgCypW;
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new n6zBHg6D(clntcv2m2, ecfmv, yF7Lw, aQxJ86p36, FrFCZD.DVehOvVpO(80, Ads_z ? sb.toString() : clntcv2m2.kNzuZTi(str)), bcoboemnl, bcoboemnl2, bcoboemnl4, null, 2), 3);
                    break;
                }
                break;
            case 2:
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj5;
                ((bcOBOeMNL) obj6).setValue(Boolean.FALSE);
                bcoboemnl5.setValue(Boolean.TRUE);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj7, null, null, new UI_ruZAPGb((RbHtkTk) obj8, this.wZgCypW, (Context) obj3, (Rz1sug) obj9, (bcOBOeMNL) obj4, bcoboemnl5, (Skjdi) null, 11), 3);
                break;
            default:
                WcEWMG wcEWMG = (WcEWMG) obj8;
                AdiWBdA adiWBdA = (AdiWBdA) obj7;
                ((OeH2scV0n) obj9).f6rOkeW();
                String str3 = ((wrznDVW) obj5).f6rOkeW;
                String str4 = ((fGWhN) obj4).f6rOkeW;
                String str5 = ((fGWhN) obj3).f6rOkeW;
                if (((GkvO8DQb) obj6).f6rOkeW() == null) {
                    DataModel_ku1nCC8J ku1ncc8j = wcEWMG.f6rOkeW;
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (l3yuamda6.hasNext()) {
                            obj = l3yuamda6.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str3)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wrznDVW wrzndvw = (wrznDVW) obj;
                    if (wrzndvw != null && (ecd0vo1o = wrzndvw.VqSO4Lt) != null && (list = ecd0vo1o.whjgU) != null) {
                        int size = list.size();
                        HashSet hashSet = new HashSet();
                        ListIterator listIterator2 = ku1ncc8j.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                            if (!l3yuamda62.hasNext()) {
                                adiWBdA.K9OlLG(str3, new HA1PEw(PoseTrack_HQZUzW.O6GpiiET(hashSet), str4, i3, str5));
                                ListIterator listIterator3 = ku1ncc8j.listIterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                    if (l3yuamda63.hasNext()) {
                                        Object next = l3yuamda63.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, str3)) {
                                            obj2 = next;
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                wrznDVW wrzndvw2 = (wrznDVW) obj2;
                                if (wrzndvw2 != null && (ecd0vo1o2 = wrzndvw2.VqSO4Lt) != null && (list2 = ecd0vo1o2.whjgU) != null && list2.size() > size) {
                                    wcEWMG.pCMOplmOO(clntcv2m.L2Qf4D(), false);
                                    break;
                                }
                            } else {
                                eCD0vO1o ecd0vo1o3 = ((wrznDVW) l3yuamda62.next()).VqSO4Lt;
                                List list3 = ecd0vo1o3 != null ? ecd0vo1o3.whjgU : null;
                                if (list3 == null) {
                                    list3 = iSrlW8ZYG.ADIKda;
                                }
                                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                Iterator it = list3.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((Zk6Q0Gjpq) it.next()).f6rOkeW);
                                }
                                kD6XDyk.rinpGNjq6(arrayList, hashSet);
                            }
                        }
                    }
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ IrVAABq(AQxJ86p36 aQxJ86p36, PoseTrack_YF7Lw yF7Lw, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl4) {
        this.AAWjF6fH = aQxJ86p36;
        this.VqSO4Lt = yF7Lw;
        this.QVd7WzeM = umloksz;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
        this.LyrUgTu = bcoboemnl3;
        this.wZgCypW = clntcv2m;
        this.K9OlLG = bcoboemnl4;
    }

    public /* synthetic */ IrVAABq(Rz1sug rz1sug, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, RbHtkTk rbHtkTk, clnTCv2M clntcv2m, Context context, bcOBOeMNL bcoboemnl3) {
        this.VqSO4Lt = rz1sug;
        this.QVd7WzeM = umloksz;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
        this.AAWjF6fH = rbHtkTk;
        this.wZgCypW = clntcv2m;
        this.K9OlLG = context;
        this.LyrUgTu = bcoboemnl3;
    }

    public /* synthetic */ IrVAABq(clnTCv2M clntcv2m, ziZyFV zizyfv, AQxJ86p36 aQxJ86p36, umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        this.wZgCypW = clntcv2m;
        this.VqSO4Lt = zizyfv;
        this.AAWjF6fH = aQxJ86p36;
        this.QVd7WzeM = umloksz;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
        this.LyrUgTu = bcoboemnl3;
        this.K9OlLG = bcoboemnl4;
    }
}
