package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Xx3ohV extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public int ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public Model3D_eCfmV QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Xx3ohV(dLG4I dlg4i, Model3D_eCfmV ecfmv, MLInfer_qojzka qojzkaVar, tVNqZI tvnqzi, int i, A77b6Fzh a77b6Fzh, oc864eBag oc864ebag, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = dlg4i;
        this.QVd7WzeM = ecfmv;
        this.wZgCypW = qojzkaVar;
        this.K9OlLG = tvnqzi;
        this.ETXmI = i;
        this.VqSO4Lt = a77b6Fzh;
        this.qLct9R1Ik = oc864ebag;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        Object obj4 = this.K9OlLG;
        Object obj5 = this.wZgCypW;
        Object obj6 = this.LyrUgTu;
        switch (i) {
            case 0:
                return new Xx3ohV((String) this.yzolvGg, (bcOBOeMNL) obj6, (HZG6iE9) obj2, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, skjdi);
            default:
                Xx3ohV xx3ohV = new Xx3ohV((dLG4I) obj6, this.QVd7WzeM, (MLInfer_qojzka) obj5, (tVNqZI) obj4, this.ETXmI, (A77b6Fzh) obj3, (oc864eBag) obj2, skjdi);
                xx3ohV.yzolvGg = obj;
                return xx3ohV;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Xx3ohV) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x010d -> B:39:0x0112). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object K54fJgGL;
        umLoksz umloksz;
        MLInfer_qojzka qojzkaVar;
        Object K54fJgGL2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.qLct9R1Ik;
        Object obj4 = this.VqSO4Lt;
        cHVQD chvqd = cHVQD.ADIKda;
        int i2 = 0;
        Object obj5 = this.wZgCypW;
        Object obj6 = this.K9OlLG;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                String str = (String) this.yzolvGg;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                int i3 = this.ETXmI;
                if (i3 != 0) {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i4 = this.AAWjF6fH;
                    Model3D_eCfmV ecfmv = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL = obj;
                    Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) K54fJgGL;
                    List list = PoseTrack_Hcag4.f6rOkeW;
                    Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) bcoboemnl2.getValue();
                    if (ecfmv2 == null) {
                        if (ecfmv3.VqSO4Lt.equals(ecfmv.VqSO4Lt)) {
                            if (ecfmv3.fOimT(ecfmv) && ecfmv3.ezDzCv6 == ecfmv.ezDzCv6) {
                                ((dLG4I) ((bcOBOeMNL) obj6).getValue()).invoke(ecfmv2.s58UT5AXy(ecfmv3.LyrUgTu));
                            } else {
                                i2 = i4 + 1;
                                if (i2 >= 3) {
                                    bcoboemnl.setValue(str);
                                } else {
                                    skjdi = null;
                                    List list2 = PoseTrack_Hcag4.f6rOkeW;
                                    Model3D_eCfmV ecfmv4 = (Model3D_eCfmV) bcoboemnl2.getValue();
                                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                                    WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4((HZG6iE9) obj3, ecfmv4, skjdi, 18);
                                    this.QVd7WzeM = ecfmv4;
                                    this.AAWjF6fH = i2;
                                    this.ETXmI = 1;
                                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, akL4EL2G4, this);
                                    if (K54fJgGL != chvqd) {
                                        return chvqd;
                                    }
                                    int i5 = i2;
                                    ecfmv = ecfmv4;
                                    i4 = i5;
                                    Model3D_eCfmV ecfmv22 = (Model3D_eCfmV) K54fJgGL;
                                    List list3 = PoseTrack_Hcag4.f6rOkeW;
                                    Model3D_eCfmV ecfmv32 = (Model3D_eCfmV) bcoboemnl2.getValue();
                                    if (ecfmv22 == null) {
                                        bcoboemnl.setValue(str);
                                    }
                                }
                            }
                        }
                    }
                    ((bcOBOeMNL) obj4).setValue(Boolean.FALSE);
                    return rHta768t;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                List list22 = PoseTrack_Hcag4.f6rOkeW;
                Model3D_eCfmV ecfmv42 = (Model3D_eCfmV) bcoboemnl2.getValue();
                NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                WorkMgr_AkL4EL2G4 akL4EL2G42 = new WorkMgr_AkL4EL2G4((HZG6iE9) obj3, ecfmv42, skjdi, 18);
                this.QVd7WzeM = ecfmv42;
                this.AAWjF6fH = i2;
                this.ETXmI = 1;
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, akL4EL2G42, this);
                if (K54fJgGL != chvqd) {
                }
                break;
            default:
                MLInfer_qojzka qojzkaVar2 = (MLInfer_qojzka) obj5;
                Model3D_eCfmV ecfmv5 = this.QVd7WzeM;
                int i6 = this.ETXmI;
                tVNqZI tvnqzi = (tVNqZI) obj6;
                umLoksz umloksz2 = (umLoksz) this.yzolvGg;
                int i7 = this.AAWjF6fH;
                try {
                    try {
                        if (i7 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                            umloksz = umloksz2;
                            UylqocfV uylqocfV = new UylqocfV((A77b6Fzh) obj4, ecfmv5, qojzkaVar2, (oc864eBag) obj3, (tVNqZI) obj6, null, 3);
                            qojzkaVar = qojzkaVar2;
                            this.yzolvGg = umloksz;
                            this.AAWjF6fH = 1;
                            K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd3, uylqocfV, this);
                            if (K54fJgGL2 == chvqd) {
                                return chvqd;
                            }
                        } else {
                            if (i7 != 1) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            K54fJgGL2 = obj;
                            umloksz = umloksz2;
                            qojzkaVar = qojzkaVar2;
                        }
                        String str2 = (String) K54fJgGL2;
                        EffectDef_VVuLd.rj2oTU(umloksz);
                        dLG4I dlg4i = (dLG4I) obj2;
                        List list4 = qojzkaVar.f6rOkeW;
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.add(((nQ7HfUn) it.next()).f6rOkeW);
                        }
                        dlg4i.invoke(ecfmv5.f8UnRI8(str2, linkedHashSet));
                        tvnqzi.AAWjF6fH(null);
                        tvnqzi.QVd7WzeM(null);
                        tvnqzi.ADIKda = null;
                        tvnqzi.AAWjF6fH.setValue(null);
                        if (i6 != tvnqzi.ETXmI) {
                            return rHta768t;
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused) {
                        tvnqzi.HFMOOd6dn.setValue(Boolean.TRUE);
                        if (i6 != tvnqzi.ETXmI) {
                            return rHta768t;
                        }
                    }
                    tvnqzi.HFMOOd6dn(false);
                    tvnqzi.ADIKda(null);
                    return rHta768t;
                } catch (Throwable th) {
                    if (i6 == tvnqzi.ETXmI) {
                        tvnqzi.HFMOOd6dn(false);
                        tvnqzi.ADIKda(null);
                    }
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Xx3ohV(String str, bcOBOeMNL bcoboemnl, HZG6iE9 hZG6iE9, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = str;
        this.LyrUgTu = bcoboemnl;
        this.qLct9R1Ik = hZG6iE9;
        this.wZgCypW = bcoboemnl2;
        this.K9OlLG = bcoboemnl3;
        this.VqSO4Lt = bcoboemnl4;
    }
}
