package defpackage;

import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class NndLk2 implements OeH2scV0n {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ NndLk2(dLG4I dlg4i, boolean Ads_z, List list, Iobgjo iobgjo) {
        this.ADIKda = 0;
        this.QVd7WzeM = dlg4i;
        this.AAWjF6fH = Ads_z;
        this.ETXmI = list;
        this.yzolvGg = iobgjo;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object qTFpCLH;
        int i = this.ADIKda;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj = this.yzolvGg;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                dLG4I dlg4i = (dLG4I) obj3;
                List list = (List) obj2;
                String str = ((Iobgjo) obj).f6rOkeW;
                dlg4i.invoke(Ads_z ? BVWVeKmIb.f8UnRI8(list, str) : BVWVeKmIb.Iae6nVod2(list, str));
                break;
            case 1:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                GDlMcAC gDlMcAC = (GDlMcAC) obj2;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj;
                if (Ads_z) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) bcoboemnl.getValue();
                    String obj4 = FrFCZD.KGq6Kc274((String) bcoboemnl2.getValue()).toString();
                    float f = TimelineKeyframeEngine.ezDzCv6;
                    Float valueOf = Float.valueOf(yluyeVar != null ? ((Number) yluyeVar.ADIKda).floatValue() : 0.0f);
                    if (yluyeVar != null) {
                        f = ((Number) yluyeVar.AAWjF6fH).floatValue();
                    }
                    gDlMcAC.whjgU(obj4, valueOf, Float.valueOf(f));
                    break;
                }
                break;
            case 2:
                dLG4I dlg4i2 = (dLG4I) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj5 = arrayList.get(i2);
                    i2++;
                    String str2 = (String) obj5;
                    if (Ads_z || !ecfmv.A05T2PMh(str2)) {
                        ecfmv = ecfmv.NrZbcH(str2);
                    }
                }
                dlg4i2.invoke(ecfmv);
                break;
            case 3:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj3;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj2;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj;
                if (Ads_z) {
                    EffectDef_wMIEmhTEE.YjE2wtb2(oeH2scV0n, bcoboemnl3, bcoboemnl4);
                    break;
                }
                break;
            case 4:
                dLG4I dlg4i3 = (dLG4I) obj3;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj;
                String udFZ2CUi = T2AXuk0.udFZ2CUi((String) obj2, "\r\n", "\n");
                if (udFZ2CUi.startsWith("// kf-builder v1 ")) {
                    udFZ2CUi = FrFCZD.Jtx7w0m(udFZ2CUi, '\n', udFZ2CUi);
                }
                dlg4i3.invoke(new z55NQeg(udFZ2CUi, Ads_z));
                bcoboemnl5.setValue(Boolean.FALSE);
                break;
            case 5:
                PoseTrack_NsY7FF5b.QVd7WzeM(Ads_z, (sqkxMv2h) obj3, (sqkxMv2h) obj2, (bcOBOeMNL) obj);
                break;
            case 6:
                qR9uKQjPj qr9ukqjpj = (qR9uKQjPj) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                dLG4I dlg4i4 = (dLG4I) obj3;
                Set set = qr9ukqjpj.f6rOkeW;
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj6 = arrayList2.get(i3);
                    i3++;
                    arrayList3.add(((UkuYJhI) obj6).f6rOkeW);
                }
                Set HFMOOd6dn = MediaCodec_L8WylxF6.HFMOOd6dn(set, BVWVeKmIb.veVFw0SX(arrayList3));
                if (!Ads_z) {
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                    int size3 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj7 = arrayList2.get(i4);
                        i4++;
                        arrayList4.add(((UkuYJhI) obj7).f6rOkeW);
                    }
                    HFMOOd6dn = MediaCodec_L8WylxF6.AAWjF6fH(HFMOOd6dn, arrayList4);
                }
                dlg4i4.invoke(qR9uKQjPj.f6rOkeW(qr9ukqjpj, HFMOOd6dn, false, false, 6));
                break;
            case 7:
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                LinkedHashMap linkedHashMap = Timeline_EckHGY.l844Z;
                Timeline_EckHGY eckHGY = Timeline_EckHGY.f6rOkeW;
                String str6 = str3 + "/" + str4;
                Timeline_t78RT.K9OlLG(str6);
                try {
                    File parentFile = new File(str6).getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    qTFpCLH = Boolean.valueOf(new File(str5).renameTo(new File(str6)));
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                Object obj8 = Boolean.FALSE;
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = obj8;
                }
                if (((Boolean) qTFpCLH).booleanValue()) {
                    e1XgQsvpp l844Z = Timeline_EckHGY.l844Z(str6);
                    if (l844Z != null) {
                        linkedHashMap.put(str4, l844Z);
                    } else {
                        linkedHashMap.remove(str4);
                    }
                    if (Ads_z) {
                        HashSet hashSet = Timeline_EckHGY.ADIKda;
                        if (hashSet.add(str4)) {
                            Timeline_t78RT.M2b6zB(v9PYFr2V.AAWjF6fH(str3, "/free-tier.txt"), T2AXuk0.IexGxNR(BVWVeKmIb.RB9Whqf(BVWVeKmIb.kpJ6UDC(hashSet), "\n", null, "\n", null, 58)));
                        }
                    }
                } else {
                    Timeline_t78RT.K9OlLG(str5);
                }
                Timeline_EckHGY.ul9uLJUM();
                break;
            default:
                dLG4I dlg4i5 = (dLG4I) obj3;
                dLG4I dlg4i6 = (dLG4I) obj;
                String str7 = ((HyAptSK) obj2).f6rOkeW;
                if (!Ads_z) {
                    dlg4i6.invoke(str7);
                    break;
                } else {
                    dlg4i5.invoke(str7);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ NndLk2(int i, Object obj, Object obj2, Object obj3, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
    }

    public /* synthetic */ NndLk2(qR9uKQjPj qr9ukqjpj, ArrayList arrayList, dLG4I dlg4i, boolean Ads_z) {
        this.ADIKda = 6;
        this.ETXmI = qr9ukqjpj;
        this.yzolvGg = arrayList;
        this.QVd7WzeM = dlg4i;
        this.AAWjF6fH = Ads_z;
    }

    public /* synthetic */ NndLk2(Object obj, Serializable serializable, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = serializable;
        this.yzolvGg = obj2;
        this.AAWjF6fH = Ads_z;
    }

    public /* synthetic */ NndLk2(String str, dLG4I dlg4i, boolean Ads_z, bcOBOeMNL bcoboemnl) {
        this.ADIKda = 4;
        this.ETXmI = str;
        this.QVd7WzeM = dlg4i;
        this.AAWjF6fH = Ads_z;
        this.yzolvGg = bcoboemnl;
    }
}
