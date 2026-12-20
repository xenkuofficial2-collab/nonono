package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Q4tmNhX implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Q4tmNhX(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        long l844Z;
        int i = 3;
        int i2 = 0;
        int i3 = 1;
        Object[] objArr = 0;
        switch (this.ADIKda) {
            case 0:
                ((dLG4I) this.AAWjF6fH).invoke(((Ary37) this.QVd7WzeM).f6rOkeW);
                break;
            case 1:
                wipCQj wipcqj = (wipCQj) this.AAWjF6fH;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.QVd7WzeM;
                VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
                Skjdi skjdi = null;
                A77b6Fzh a77b6Fzh = vyuNBw instanceof A77b6Fzh ? (A77b6Fzh) vyuNBw : null;
                if (a77b6Fzh != null && !wipcqj.ul9uLJUM() && a77b6Fzh.UgSSdblux(ecfmv.ul9uLJUM) == iXveqO1kj.ADIKda) {
                    wipcqj.pCMOplmOO(true);
                    wipcqj.ADIKda(false);
                    wipcqj.AAWjF6fH(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                    wipcqj.O6GpiiET = EffectDef_kpF3wsvz.udFZ2CUi(wipcqj.f6rOkeW, null, null, new WorkMgr_AkL4EL2G4(ecfmv, a77b6Fzh, wipcqj, skjdi, 24), 3);
                }
                break;
            case 2:
                ((dLG4I) this.AAWjF6fH).invoke((BxF2jE) this.QVd7WzeM);
                break;
            case 3:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.QVd7WzeM;
                bcoboemnl.setValue(Boolean.FALSE);
                j7erpf.ADIKda(Float.NaN);
                break;
            case 4:
                ((dLG4I) this.AAWjF6fH).invoke(((vIMA6) this.QVd7WzeM).pCMOplmOO);
                break;
            case 5:
                ZWIqQ zWIqQ = (ZWIqQ) this.AAWjF6fH;
                wipCQj wipcqj2 = (wipCQj) this.QVd7WzeM;
                if (zWIqQ == null) {
                    wipcqj2.whjgU();
                } else {
                    gmEdy1 gmedy1 = wipcqj2.O6GpiiET;
                    if (gmedy1 != null) {
                        gmedy1.f6rOkeW(null);
                    }
                }
                break;
            case 6:
                wipCQj wipcqj3 = (wipCQj) this.AAWjF6fH;
                String str = ((nQ7HfUn) this.QVd7WzeM).f6rOkeW;
                str.getClass();
                wipcqj3.HFMOOd6dn(false, new PoseTrack_YaAnWTbN(i, str));
                break;
            case 7:
                ArrayList arrayList = (ArrayList) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.QVd7WzeM;
                if (arrayList.size() > 1) {
                    PoseTrack_smRyB1C.ezDzCv6(bcoboemnl2, true);
                } else {
                    ((OeH2scV0n) BVWVeKmIb.K54fJgGL(arrayList)).f6rOkeW();
                }
                break;
            case 8:
                String str2 = (String) this.AAWjF6fH;
                puAd90CU puad90cu = (puAd90CU) this.QVd7WzeM;
                QrTrDPgdZ.ul9uLJUM = str2;
                puad90cu.f6rOkeW(new String[]{"*/*"});
                break;
            case 9:
                ((dLG4I) this.AAWjF6fH).invoke(Long.valueOf(((NVU1I76T) this.QVd7WzeM).HFMOOd6dn()));
                break;
            case 10:
                NVU1I76T nvu1i76t = (NVU1I76T) this.AAWjF6fH;
                long HFMOOd6dn = ((DataModel_cC6426) this.QVd7WzeM).HFMOOd6dn();
                Long valueOf = HFMOOd6dn >= 0 ? Long.valueOf(HFMOOd6dn) : null;
                if (valueOf != null) {
                    l844Z = valueOf.longValue();
                } else {
                    int intValue = ((Number) nvu1i76t.l844Z.getValue()).intValue();
                    l844Z = intValue >= 0 ? nvu1i76t.l844Z(intValue) : nvu1i76t.HFMOOd6dn();
                }
                break;
            case 11:
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.AAWjF6fH;
                de0C1i de0c1i = (de0C1i) this.QVd7WzeM;
                if (((String) bcoboemnl3.getValue()) != null) {
                    List list = (List) de0c1i.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj).LyrUgTu, (String) bcoboemnl3.getValue())) {
                            arrayList2.add(obj);
                        }
                    }
                    break;
                } else {
                    break;
                }
            case 12:
                break;
            case 13:
                NVU1I76T nvu1i76t2 = (NVU1I76T) this.AAWjF6fH;
                BRbRmh4 bRbRmh4 = (BRbRmh4) this.QVd7WzeM;
                if (nvu1i76t2.pCMOplmOO()) {
                    nvu1i76t2.AAWjF6fH();
                }
                YeGQBPlQ yeGQBPlQ = (YeGQBPlQ) bRbRmh4.ul9uLJUM.get();
                bRbRmh4.ul9uLJUM.set(new YeGQBPlQ(yeGQBPlQ.f6rOkeW, yeGQBPlQ.whjgU, false, yeGQBPlQ.ul9uLJUM));
                try {
                    AudioTrack audioTrack = bRbRmh4.UgSSdblux;
                    if (audioTrack != null) {
                        audioTrack.pause();
                    }
                } catch (Throwable unused) {
                }
                break;
            case 14:
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.AAWjF6fH, null, null, new zcMVzDLg((bcOBOeMNL) this.QVd7WzeM, objArr == true ? 1 : 0, 5), 3);
                break;
            case 15:
                rTBE8GKt rtbe8gkt = (rTBE8GKt) this.AAWjF6fH;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                if (rtbe8gkt.ezDzCv6() && (r11 = (wGMl1V) oeH2scV0n.f6rOkeW()) != null) {
                    break;
                }
                break;
            case 16:
                Timeline_G5BExk.hI1BdXh((DataModel_ku1nCC8J) this.QVd7WzeM, ((wrznDVW) this.AAWjF6fH).f6rOkeW, null);
                break;
            case 17:
                ((dLG4I) this.AAWjF6fH).invoke((uhcXuDzt0) this.QVd7WzeM);
                break;
            case 18:
                ((bcOBOeMNL) this.QVd7WzeM).setValue(((HyAptSK) this.AAWjF6fH).f6rOkeW);
                break;
            case 19:
                ((dLG4I) this.AAWjF6fH).invoke((GrZwg) this.QVd7WzeM);
                break;
            case 20:
                NIurx nIurx = (NIurx) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                try {
                    new File(nIurx.f6rOkeW).delete();
                } catch (Throwable unused2) {
                }
                bcoboemnl4.setValue(null);
                break;
            case 21:
                ((bcOBOeMNL) this.QVd7WzeM).setValue(((uJmfAWFeB) this.AAWjF6fH).f6rOkeW < 0 ? TxrHpa.f6rOkeW : js2j1y.f6rOkeW);
                break;
            case 22:
                ((bcOBOeMNL) this.QVd7WzeM).setValue(new uJmfAWFeB(((s19Jz0K) this.AAWjF6fH).f6rOkeW));
                break;
            case 23:
                ((PoseTrack_K6gFHH5XA) ((eJq77r6rn) this.AAWjF6fH)).whjgU(new Zmx3Uz2p(((TYxuuP) ((bcOBOeMNL) this.QVd7WzeM).getValue()).f6rOkeW.AAWjF6fH));
                break;
            case 24:
                ((bcOBOeMNL) this.QVd7WzeM).setValue(new a07sUSkW((Fqod6) this.AAWjF6fH));
                break;
            case 25:
                ((dLG4I) this.AAWjF6fH).invoke(((D4PFovZdz) this.QVd7WzeM).ezDzCv6);
                break;
            case 26:
                ((dLG4I) this.AAWjF6fH).invoke(new knpFlr2(i3, (wq66Q3m) this.QVd7WzeM));
                break;
            case 27:
                de0C1i de0c1i2 = (de0C1i) this.AAWjF6fH;
                List list2 = (List) this.QVd7WzeM;
                float floatValue = ((Number) de0c1i2.getValue()).floatValue();
                int size = list2.size();
                if (size > 1) {
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 2.0f;
                    if (j8bBm6Bc > 1.0f) {
                        j8bBm6Bc = 2.0f - j8bBm6Bc;
                    }
                    int i4 = size - 1;
                    i2 = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(j8bBm6Bc * i4), 0, i4);
                }
                break;
            case 28:
                ((DataModel_EyVXRY) this.AAWjF6fH).ADIKda = GLRender_Nah0nt.u7AVZt5((PoseTrack_kuJfbbBj) this.QVd7WzeM, P67xYTz0y.f6rOkeW);
                break;
            default:
                ((Handler) this.AAWjF6fH).post(new Graphics_lLZOWzJQI(14, (bcOBOeMNL) this.QVd7WzeM));
                break;
        }
        return RHta768t.f6rOkeW;
    }
}
