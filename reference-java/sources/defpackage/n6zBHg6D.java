package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class n6zBHg6D extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ n6zBHg6D(Object obj, Object obj2, Object obj3, AQxJ86p36 aQxJ86p36, Object obj4, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Object obj5, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = aQxJ86p36;
        this.wZgCypW = obj4;
        this.K9OlLG = bcoboemnl;
        this.VqSO4Lt = bcoboemnl2;
        this.qLct9R1Ik = obj5;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        switch (i) {
            case 0:
                n6zBHg6D n6zbhg6d = new n6zBHg6D((XNqlM46) this.ETXmI, (XOLfdO) this.yzolvGg, (PoseTrack_VBxM8JI) this.LyrUgTu, (f1nT5) this.wZgCypW, (phT5zCQ) this.K9OlLG, (phT5zCQ) obj3, (PoseTrack_HJB2i4) obj2, skjdi, 0);
                n6zbhg6d.QVd7WzeM = obj;
                return n6zbhg6d;
            case 1:
                n6zBHg6D n6zbhg6d2 = new n6zBHg6D((WewPgth) this.ETXmI, (Ary37) this.yzolvGg, (String) this.LyrUgTu, (PoseTrack_gUo9vfan) this.wZgCypW, (Float) this.K9OlLG, (AQxJ86p36) obj3, (VyuNBw) obj2, skjdi, 1);
                n6zbhg6d2.QVd7WzeM = obj;
                return n6zbhg6d2;
            case 2:
                return new n6zBHg6D((clnTCv2M) this.QVd7WzeM, (Model3D_eCfmV) this.ETXmI, (PoseTrack_YF7Lw) this.yzolvGg, (AQxJ86p36) this.LyrUgTu, (String) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 2);
            case 3:
                return new n6zBHg6D((Model3D_eCfmV) this.QVd7WzeM, (Ary37) this.ETXmI, (Ary37) this.yzolvGg, (AQxJ86p36) this.LyrUgTu, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) obj3, (H2ruV) obj2, skjdi, 3);
            default:
                return new n6zBHg6D((NamvrZPeG) obj3, (NmB4VKq) obj2, skjdi);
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
        return ((n6zBHg6D) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0071, code lost:
    
        if (r1 == r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x005c, code lost:
    
        if (r1 == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [umLoksz] */
    /* JADX WARN: Type inference failed for: r2v2, types: [umLoksz] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, umLoksz] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        Object K54fJgGL;
        Object K54fJgGL2;
        List list;
        Object K54fJgGL3;
        Object f6rOkeW;
        RHta768t rHta768t;
        Object ETXmI;
        Olqqe olqqe;
        NmB4VKq nmB4VKq;
        stpJc1iok stpjc1iok;
        Object whjgU;
        C6ig1 c6ig1;
        Analytics_xAHeaZ xaheaz;
        fcNDybMR fcndybmr;
        String str;
        TlEvqlx tlEvqlx;
        fcNDybMR fcndybmr2;
        TlEvqlx tlEvqlx2;
        int i = this.ADIKda;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj2 = this.qLct9R1Ik;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj3 = this.VqSO4Lt;
        int i2 = 1;
        PoseTrack_YF7Lw yF7Lw = null;
        switch (i) {
            case 0:
                XOLfdO xOLfdO = (XOLfdO) this.yzolvGg;
                ?? r2 = this.AAWjF6fH;
                try {
                    if (r2 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        r2 = (umLoksz) this.QVd7WzeM;
                        XNqlM46 xNqlM46 = (XNqlM46) this.ETXmI;
                        m2OfPOg7 m2ofpog7 = xOLfdO.u7AVZt5;
                        PoseTrack_VBxM8JI vBxM8JI = (PoseTrack_VBxM8JI) this.LyrUgTu;
                        f1nT5 f1nt5 = (f1nT5) this.wZgCypW;
                        phT5zCQ pht5zcq = (phT5zCQ) this.K9OlLG;
                        PoseTrack_HJB2i4 hJB2i4 = (PoseTrack_HJB2i4) obj2;
                        this.QVd7WzeM = r2;
                        this.AAWjF6fH = 1;
                        float f = StY3WZPBH.f6rOkeW;
                        Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new IOkfBJj((phT5zCQ) obj3, new DataModel_fWKegs(), m2ofpog7, vBxM8JI, hJB2i4, pht5zcq, f1nt5, null), this);
                        if (j8bBm6Bc != chvqd) {
                            j8bBm6Bc = rHta768t2;
                        }
                        if (j8bBm6Bc == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (r2 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r2 = (umLoksz) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                } catch (CancellationException e) {
                    aUIWPV auiwpv = xOLfdO.YjE2wtb2;
                    if (auiwpv != null) {
                        auiwpv.qLct9R1Ik(Tw9Vp.f6rOkeW);
                    }
                    if (!EffectDef_VVuLd.JDp16(r2)) {
                        throw e;
                    }
                }
                return rHta768t2;
            case 1:
                int i3 = this.AAWjF6fH;
                try {
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    WewPgth wewPgth = (WewPgth) this.ETXmI;
                    Ary37 ary37 = (Ary37) this.yzolvGg;
                    String str2 = (String) this.LyrUgTu;
                    PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.wZgCypW;
                    Float f2 = (Float) this.K9OlLG;
                    AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj3;
                    VyuNBw vyuNBw = (VyuNBw) obj2;
                    DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                    String str3 = ary37.f6rOkeW;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new VdQjB(guo9vfan, f2, aQxJ86p36, vyuNBw, wewPgth, str3, str2, null), this);
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL = obj;
                }
                qTFpCLH = (ziZyFV) K54fJgGL;
                if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                    return qTFpCLH;
                }
                return null;
            case 2:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    PoseTrack_qenqFZ4 qenqfz4 = new PoseTrack_qenqFZ4((Model3D_eCfmV) this.ETXmI, (PoseTrack_YF7Lw) this.yzolvGg, (AQxJ86p36) this.LyrUgTu, (String) this.wZgCypW, null, 5);
                    this.AAWjF6fH = 1;
                    K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, qenqfz4, this);
                    if (K54fJgGL2 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i4 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL2 = obj;
                }
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) K54fJgGL2;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.K9OlLG;
                List list2 = EffectDef_NDs8Sf.f6rOkeW;
                bcoboemnl.setValue(Boolean.FALSE);
                if (ecfmv != null && (list = ecfmv.ul9uLJUM.kYyJL6z) != null) {
                    Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) this.ETXmI;
                    for (?? r4 : list) {
                        PoseTrack_YF7Lw yF7Lw2 = (PoseTrack_YF7Lw) r4;
                        List list3 = ecfmv2.ul9uLJUM.kYyJL6z;
                        if (list3 == null || !list3.isEmpty()) {
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it.next()).f6rOkeW, yF7Lw2.f6rOkeW)) {
                                    break;
                                }
                            }
                        }
                        yF7Lw = r4;
                        yF7Lw = yF7Lw;
                    }
                    yF7Lw = yF7Lw;
                }
                if (yF7Lw == null) {
                    ((bcOBOeMNL) obj3).setValue(((clnTCv2M) this.QVd7WzeM).rYUmK0mzt());
                } else {
                    ((dLG4I) ((bcOBOeMNL) obj2).getValue()).invoke(new Vlthc8(yF7Lw, i2));
                }
                return rHta768t2;
            case 3:
                Ary37 ary372 = (Ary37) this.yzolvGg;
                Ary37 ary373 = (Ary37) this.ETXmI;
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) this.QVd7WzeM;
                    String str4 = ary373.f6rOkeW;
                    String str5 = ary372.f6rOkeW;
                    this.AAWjF6fH = 1;
                    VyuNBw vyuNBw2 = Ac1xaIjt9.f6rOkeW;
                    ecfmv3.getClass();
                    K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new UylqocfV(vyuNBw2, ecfmv3, str4, str5, null, 5), this);
                    if (K54fJgGL3 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL3 = obj;
                }
                H2ruV h2ruV = (H2ruV) K54fJgGL3;
                ((bcOBOeMNL) this.wZgCypW).setValue(Boolean.FALSE);
                if (h2ruV == null) {
                    ((bcOBOeMNL) this.K9OlLG).setValue(Boolean.TRUE);
                } else {
                    ((H0hgFJ9) ((bcOBOeMNL) obj3).getValue()).f6rOkeW((AQxJ86p36) this.LyrUgTu, new GLRender_wD1oe4(ary373, (H2ruV) obj2, ary372, h2ruV, 10));
                }
                return rHta768t2;
            default:
                NamvrZPeG namvrZPeG = (NamvrZPeG) obj3;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    f6rOkeW = NamvrZPeG.f6rOkeW(namvrZPeG, this);
                    break;
                } else {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            ETXmI = obj;
                            olqqe = (Olqqe) ETXmI;
                            C6ig1 c6ig12 = C6ig1.f6rOkeW;
                            Analytics_xAHeaZ xaheaz2 = namvrZPeG.f6rOkeW;
                            nmB4VKq = (NmB4VKq) obj2;
                            stpjc1iok = namvrZPeG.ezDzCv6;
                            XpT5l xpT5l = XpT5l.f6rOkeW;
                            this.QVd7WzeM = olqqe;
                            this.ETXmI = namvrZPeG;
                            this.yzolvGg = c6ig12;
                            this.LyrUgTu = xaheaz2;
                            this.wZgCypW = nmB4VKq;
                            this.K9OlLG = stpjc1iok;
                            this.AAWjF6fH = 3;
                            whjgU = xpT5l.whjgU(this);
                            if (whjgU != chvqd) {
                                c6ig1 = c6ig12;
                                xaheaz = xaheaz2;
                                Map map = (Map) whjgU;
                                String str6 = olqqe.f6rOkeW;
                                String str7 = olqqe.whjgU;
                                c6ig1.getClass();
                                xaheaz.getClass();
                                nmB4VKq.getClass();
                                stpjc1iok.getClass();
                                map.getClass();
                                str7.getClass();
                                String str8 = nmB4VKq.f6rOkeW;
                                String str9 = nmB4VKq.whjgU;
                                int i7 = nmB4VKq.ezDzCv6;
                                long j = nmB4VKq.ul9uLJUM;
                                fcndybmr = (fcNDybMR) map.get(pM7cIXOB.AAWjF6fH);
                                TlEvqlx tlEvqlx3 = TlEvqlx.COLLECTION_DISABLED;
                                TlEvqlx tlEvqlx4 = TlEvqlx.COLLECTION_ENABLED;
                                TlEvqlx tlEvqlx5 = TlEvqlx.COLLECTION_SDK_NOT_INSTALLED;
                                if (fcndybmr != null) {
                                }
                                fcndybmr2 = (fcNDybMR) map.get(pM7cIXOB.ADIKda);
                                if (fcndybmr2 != null) {
                                }
                                FSbaYjBC fSbaYjBC = new FSbaYjBC(new Analytics_dI5k8dv(str8, str9, i7, j, new uPplZR(tlEvqlx, tlEvqlx2, stpjc1iok.f6rOkeW()), str6, str), C6ig1.f6rOkeW(xaheaz));
                                int Ads_i8 = NamvrZPeG.HFMOOd6dn;
                                namvrZPeG.getClass();
                                namvrZPeG.ul9uLJUM.f6rOkeW(fSbaYjBC);
                                return rHta768t;
                            }
                            return chvqd;
                        }
                        if (i6 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        stpJc1iok stpjc1iok2 = (stpJc1iok) this.K9OlLG;
                        nmB4VKq = (NmB4VKq) this.wZgCypW;
                        xaheaz = (Analytics_xAHeaZ) this.LyrUgTu;
                        c6ig1 = (C6ig1) this.yzolvGg;
                        namvrZPeG = (NamvrZPeG) this.ETXmI;
                        Olqqe olqqe2 = (Olqqe) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        stpjc1iok = stpjc1iok2;
                        olqqe = olqqe2;
                        whjgU = obj;
                        Map map2 = (Map) whjgU;
                        String str62 = olqqe.f6rOkeW;
                        String str72 = olqqe.whjgU;
                        c6ig1.getClass();
                        xaheaz.getClass();
                        nmB4VKq.getClass();
                        stpjc1iok.getClass();
                        map2.getClass();
                        str72.getClass();
                        String str82 = nmB4VKq.f6rOkeW;
                        String str92 = nmB4VKq.whjgU;
                        int i72 = nmB4VKq.ezDzCv6;
                        long j2 = nmB4VKq.ul9uLJUM;
                        fcndybmr = (fcNDybMR) map2.get(pM7cIXOB.AAWjF6fH);
                        TlEvqlx tlEvqlx32 = TlEvqlx.COLLECTION_DISABLED;
                        TlEvqlx tlEvqlx42 = TlEvqlx.COLLECTION_ENABLED;
                        TlEvqlx tlEvqlx52 = TlEvqlx.COLLECTION_SDK_NOT_INSTALLED;
                        if (fcndybmr != null) {
                            str = str72;
                            tlEvqlx = tlEvqlx52;
                        } else if (fcndybmr.f6rOkeW.LyrUgTu()) {
                            str = str72;
                            tlEvqlx = tlEvqlx42;
                        } else {
                            str = str72;
                            tlEvqlx = tlEvqlx32;
                        }
                        fcndybmr2 = (fcNDybMR) map2.get(pM7cIXOB.ADIKda);
                        if (fcndybmr2 != null) {
                            tlEvqlx2 = tlEvqlx52;
                            rHta768t = rHta768t2;
                        } else if (fcndybmr2.f6rOkeW.LyrUgTu()) {
                            rHta768t = rHta768t2;
                            tlEvqlx2 = tlEvqlx42;
                        } else {
                            rHta768t = rHta768t2;
                            tlEvqlx2 = tlEvqlx32;
                        }
                        FSbaYjBC fSbaYjBC2 = new FSbaYjBC(new Analytics_dI5k8dv(str82, str92, i72, j2, new uPplZR(tlEvqlx, tlEvqlx2, stpjc1iok.f6rOkeW()), str62, str), C6ig1.f6rOkeW(xaheaz));
                        int i82 = NamvrZPeG.HFMOOd6dn;
                        namvrZPeG.getClass();
                        try {
                            namvrZPeG.ul9uLJUM.f6rOkeW(fSbaYjBC2);
                        } catch (RuntimeException unused) {
                        }
                        return rHta768t;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    f6rOkeW = obj;
                }
                if (!((Boolean) f6rOkeW).booleanValue()) {
                    rHta768t = rHta768t2;
                    return rHta768t;
                }
                oPISZ opisz = namvrZPeG.whjgU;
                this.AAWjF6fH = 2;
                ETXmI = Olqqe.ezDzCv6.ETXmI(opisz, this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public n6zBHg6D(NamvrZPeG namvrZPeG, NmB4VKq nmB4VKq, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 4;
        this.VqSO4Lt = namvrZPeG;
        this.qLct9R1Ik = nmB4VKq;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ n6zBHg6D(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.LyrUgTu = obj3;
        this.wZgCypW = obj4;
        this.K9OlLG = obj5;
        this.VqSO4Lt = obj6;
        this.qLct9R1Ik = obj7;
    }
}
