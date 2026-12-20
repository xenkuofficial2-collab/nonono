package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_qenqFZ4 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_qenqFZ4(dLG4I dlg4i, Context context, Object obj, Object obj2, bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = dlg4i;
        this.QVd7WzeM = context;
        this.ETXmI = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = bcoboemnl;
    }

    public static final void QVd7WzeM(DataModel_j7erPF j7erpf, DataModel_j7erPF j7erpf2, i54hsDt i54hsdt) {
        PoseTrack_aFXv5A YjE2wtb2;
        float f = TimelineKeyframeEngine.f6rOkeW;
        if (j7erpf.HFMOOd6dn() == TimelineKeyframeEngine.ezDzCv6 && j7erpf2.HFMOOd6dn() == TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
            try {
                i54hsdt.l844Z(-j7erpf.HFMOOd6dn());
                j7erpf.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                YjE2wtb2.LjzdkTaiR().wZgCypW();
            } finally {
                pXEiAqk.VqSO4Lt(AAWjF6fH);
            }
        } finally {
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.LyrUgTu;
        switch (i) {
            case 0:
                PoseTrack_qenqFZ4 qenqfz4 = new PoseTrack_qenqFZ4((UI_XvJm1Q0P) this.ETXmI, (dLG4I) obj3, (UI_aDP1pn6EH) obj4, (RNXFoiq01) obj2, skjdi, 0);
                qenqfz4.QVd7WzeM = obj;
                return qenqfz4;
            case 1:
                PoseTrack_qenqFZ4 qenqfz42 = new PoseTrack_qenqFZ4((Hf7UDa) this.ETXmI, (PgWMtC) obj3, (Pis48) obj4, (lbPc7RGt0) obj2, skjdi, 1);
                qenqfz42.QVd7WzeM = obj;
                return qenqfz42;
            case 2:
                return new PoseTrack_qenqFZ4((JA4Hu) this.QVd7WzeM, (bcOBOeMNL) this.ETXmI, (cpHdmv) obj3, (FfwSpBk) obj4, (VgWOo3NpF) obj2, skjdi, 2);
            case 3:
                return new PoseTrack_qenqFZ4((YvXqB7ZX) this.QVd7WzeM, (TYxuuP) this.ETXmI, (JA4Hu) obj3, (Op8KtroR) obj4, (fcjID4v) obj2, skjdi, 3);
            case 4:
                PoseTrack_qenqFZ4 qenqfz43 = new PoseTrack_qenqFZ4((PoseTrack_gUo9vfan) this.ETXmI, (VyuNBw) obj3, (Float) obj4, (List) obj2, skjdi, 4);
                qenqfz43.QVd7WzeM = obj;
                return qenqfz43;
            case 5:
                PoseTrack_qenqFZ4 qenqfz44 = new PoseTrack_qenqFZ4((Model3D_eCfmV) this.ETXmI, (PoseTrack_YF7Lw) obj3, (AQxJ86p36) obj4, (String) obj2, skjdi, 5);
                qenqfz44.QVd7WzeM = obj;
                return qenqfz44;
            case 6:
                PoseTrack_qenqFZ4 qenqfz45 = new PoseTrack_qenqFZ4((Timeline_CIEeezFy) this.ETXmI, (String) obj3, (Context) obj4, (String) obj2, skjdi, 6);
                qenqfz45.QVd7WzeM = obj;
                return qenqfz45;
            case 7:
                return new PoseTrack_qenqFZ4((Float) this.QVd7WzeM, (i54hsDt) this.ETXmI, (bcOBOeMNL) obj3, (DataModel_j7erPF) obj4, (DataModel_j7erPF) obj2, skjdi, 7);
            case 8:
                return new PoseTrack_qenqFZ4((dLG4I) obj3, (Context) this.QVd7WzeM, this.ETXmI, obj4, (bcOBOeMNL) obj2, skjdi, 8);
            case 9:
                return new PoseTrack_qenqFZ4((Uri) this.ETXmI, (Context) obj3, (clnTCv2M) obj4, (bcOBOeMNL) obj2, skjdi, 9);
            case 10:
                return new PoseTrack_qenqFZ4((Context) obj3, (INj0gv) obj4, (clnTCv2M) obj2, skjdi, 10);
            case 11:
                return new PoseTrack_qenqFZ4((dLG4I) obj3, (Context) this.QVd7WzeM, this.ETXmI, obj4, (bcOBOeMNL) obj2, skjdi, 11);
            case 12:
                PoseTrack_qenqFZ4 qenqfz46 = new PoseTrack_qenqFZ4((PoseTrack_FyL4l) obj3, (duc929Evb) obj4, (Mxjmjm2sz) obj2, skjdi, 12);
                qenqfz46.QVd7WzeM = obj;
                return qenqfz46;
            case 13:
                return new PoseTrack_qenqFZ4((bcOBOeMNL) this.QVd7WzeM, (bcOBOeMNL) this.ETXmI, (AdiWBdA) obj3, (wrznDVW) obj4, (fGWhN) obj2, skjdi, 13);
            case 14:
                PoseTrack_qenqFZ4 qenqfz47 = new PoseTrack_qenqFZ4((AssetMgmt_Yu0bm) this.ETXmI, (Graphics_VfGLH9F) obj3, (String) obj4, (String) obj2, skjdi, 14);
                qenqfz47.QVd7WzeM = obj;
                return qenqfz47;
            default:
                PoseTrack_qenqFZ4 qenqfz48 = new PoseTrack_qenqFZ4((XNqlM46) this.ETXmI, (GDlMcAC) obj4, (dLG4I) obj3, (X6v89H4g) obj2, skjdi);
                qenqfz48.QVd7WzeM = obj;
                return qenqfz48;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
            case 1:
                return ((PoseTrack_qenqFZ4) create((UI_bo0vakW6) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((PoseTrack_qenqFZ4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 6:
                return ((PoseTrack_qenqFZ4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 7:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 8:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 9:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 10:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 11:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 12:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 13:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 14:
                return ((PoseTrack_qenqFZ4) create((OeH2scV0n) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((PoseTrack_qenqFZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x03c4, code lost:
    
        if (r8 == r2) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x03ae, code lost:
    
        if (r9.l844Z(r1, r16) == r2) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04d9, code lost:
    
        if (r8 != null) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:
    
        if (defpackage.AssetMgmt_Yu0bm.ezDzCv6(r0, r1, r3, UI_r6, r2, r16) == r8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x062f, code lost:
    
        if (r3 == r2) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0652, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(100, r16) == r2) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        if (r2 == r8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0655, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0256 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:308:0x0652 -> B:298:0x060e). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long f6rOkeW;
        G47j96X g47j96X;
        Object obj2;
        Object qTFpCLH;
        Object nRQYckxJL;
        Object K54fJgGL;
        Float f;
        Float f2;
        Object K54fJgGL2;
        Uri uri;
        Object K54fJgGL3;
        String AfvYCn;
        Context context;
        Object ul9uLJUM;
        clnTCv2M clntcv2m;
        Object K54fJgGL4;
        Object uve3eCwv;
        bW8tfPp bw8tfpp;
        KHgslc kHgslc;
        KHgslc kHgslc2;
        lbPc7RGt0 lbpc7rgt0;
        Net_UkNN4wF ukNN4wF;
        PoseTrack_FyL4l fyL4l;
        List nccOKIk2y;
        PoseTrack_FyL4l fyL4l2;
        Object f6rOkeW2;
        int i = 8;
        int i2 = 3;
        int i3 = 2;
        Skjdi skjdi = null;
        switch (this.ADIKda) {
            case 0:
                UI_aDP1pn6EH adp1pn6eh = (UI_aDP1pn6EH) this.LyrUgTu;
                UI_XvJm1Q0P xvJm1Q0P = (UI_XvJm1Q0P) this.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                int i4 = this.AAWjF6fH;
                try {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        throw new FVZOGnye(2, (byte) 0);
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz = (umLoksz) this.QVd7WzeM;
                    UI_fxoN3xx fxon3xx = mJcshr3u.f6rOkeW;
                    View view = xvJm1Q0P.ADIKda;
                    fxon3xx.getClass();
                    MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(view);
                    UI_oObl24 oobl24 = new UI_oObl24(xvJm1Q0P.ADIKda, new PoseTrack_MCyXLp((RNXFoiq01) this.wZgCypW), khwfzl);
                    if (exj4V.f6rOkeW) {
                        EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new YxwFqnhGZ(adp1pn6eh, khwfzl, skjdi, i2), 3);
                    }
                    dLG4I dlg4i = (dLG4I) this.yzolvGg;
                    if (dlg4i != null) {
                        dlg4i.invoke(oobl24);
                    }
                    adp1pn6eh.ezDzCv6 = oobl24;
                    this.AAWjF6fH = 1;
                    xvJm1Q0P.f6rOkeW(oobl24, this);
                    return chvqd;
                } catch (Throwable th) {
                    adp1pn6eh.ezDzCv6 = null;
                    throw th;
                }
            case 1:
                Pis48 pis48 = (Pis48) this.LyrUgTu;
                PgWMtC pgWMtC = (PgWMtC) this.yzolvGg;
                Hf7UDa hf7UDa = (Hf7UDa) this.ETXmI;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.QVd7WzeM;
                    hf7UDa.l844Z = PgWMtC.SVzd8(pgWMtC, pis48);
                    f1nT5 f1nt5 = new f1nT5(pgWMtC, hf7UDa, (lbPc7RGt0) this.wZgCypW, bo0vakw6);
                    GLRender_Liogb liogb = new GLRender_Liogb(i, pgWMtC, hf7UDa, pis48);
                    this.AAWjF6fH = 1;
                    if (hf7UDa.f6rOkeW(f1nt5, liogb, this) == chvqd2) {
                        return chvqd2;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 2:
                JA4Hu jA4Hu = (JA4Hu) this.QVd7WzeM;
                cHVQD chvqd3 = cHVQD.ADIKda;
                int i6 = this.AAWjF6fH;
                try {
                    if (i6 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        NkUGF udFZ2CUi = EffectDef_lpDEzQ097.udFZ2CUi(new br8pDS((bcOBOeMNL) this.ETXmI, 6));
                        pZwpSa pzwpsa = new pZwpSa(jA4Hu, (cpHdmv) this.yzolvGg, (FfwSpBk) this.LyrUgTu, (VgWOo3NpF) this.wZgCypW, 1);
                        this.AAWjF6fH = 1;
                        if (udFZ2CUi.f6rOkeW(pzwpsa, this) == chvqd3) {
                            return chvqd3;
                        }
                    } else {
                        if (i6 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    EffectDef_wUzRf.kYyJL6z(jA4Hu);
                    return RHta768t.f6rOkeW;
                } catch (Throwable th2) {
                    EffectDef_wUzRf.kYyJL6z(jA4Hu);
                    throw th2;
                }
            case 3:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                cHVQD chvqd4 = cHVQD.ADIKda;
                int i7 = this.AAWjF6fH;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    YvXqB7ZX yvXqB7ZX = (YvXqB7ZX) this.QVd7WzeM;
                    TYxuuP tYxuuP = (TYxuuP) this.ETXmI;
                    U8kTzE u8kTzE = ((JA4Hu) this.yzolvGg).f6rOkeW;
                    QM13DLl5f qM13DLl5f = ((Op8KtroR) this.LyrUgTu).f6rOkeW;
                    fcjID4v fcjid4v = (fcjID4v) this.wZgCypW;
                    this.AAWjF6fH = 1;
                    int rGxYDgGQl = fcjid4v.rGxYDgGQl(daAp3zg.l844Z(tYxuuP.whjgU));
                    if (rGxYDgGQl < qM13DLl5f.f6rOkeW.f6rOkeW.AAWjF6fH.length()) {
                        g47j96X = qM13DLl5f.whjgU(rGxYDgGQl);
                    } else if (rGxYDgGQl != 0) {
                        g47j96X = qM13DLl5f.whjgU(rGxYDgGQl - 1);
                    } else {
                        f6rOkeW = TZaOsS.f6rOkeW(u8kTzE.whjgU, u8kTzE.HFMOOd6dn, u8kTzE.pCMOplmOO, TZaOsS.f6rOkeW, 1);
                        g47j96X = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, (int) (f6rOkeW & 4294967295L));
                    }
                    Object f6rOkeW3 = yvXqB7ZX.f6rOkeW(g47j96X, this);
                    if (f6rOkeW3 != chvqd4) {
                        f6rOkeW3 = rHta768t;
                    }
                    if (f6rOkeW3 == chvqd4) {
                        return chvqd4;
                    }
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t;
            case 4:
                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
                cHVQD chvqd5 = cHVQD.ADIKda;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((PoseTrack_gUo9vfan) this.ETXmI) == null) {
                        zmkw5bab.setValue(LQieKsISC.ADIKda);
                        return rHta768t2;
                    }
                } else {
                    if (Ads_i8 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj2 = obj;
                        J3bWI j3bWI = (J3bWI) obj2;
                        if (j3bWI instanceof gA2SNIbCA) {
                            zmkw5bab.setValue(((gA2SNIbCA) j3bWI).f6rOkeW);
                        } else if (EffectDef_kpF3wsvz.efpUr(j3bWI, Y5GUatxY.f6rOkeW)) {
                            this.QVd7WzeM = zmkw5bab;
                            this.AAWjF6fH = 2;
                            break;
                        }
                        return rHta768t2;
                    }
                    if (Ads_i8 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                UylqocfV uylqocfV = new UylqocfV((VyuNBw) this.yzolvGg, (PoseTrack_gUo9vfan) this.ETXmI, (Float) this.LyrUgTu, (List) this.wZgCypW, null, 1);
                this.QVd7WzeM = zmkw5bab;
                this.AAWjF6fH = 1;
                obj2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, uylqocfV, this);
                break;
            case 5:
                cHVQD chvqd6 = cHVQD.ADIKda;
                int UI_i9 = this.AAWjF6fH;
                try {
                    if (UI_i9 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.ETXmI;
                        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) this.yzolvGg;
                        AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.LyrUgTu;
                        String str = (String) this.wZgCypW;
                        String str2 = yF7Lw.f6rOkeW;
                        this.QVd7WzeM = null;
                        this.AAWjF6fH = 1;
                        nRQYckxJL = ecfmv.nRQYckxJL(str2, aQxJ86p36, str, Ac1xaIjt9.f6rOkeW, this);
                        if (nRQYckxJL == chvqd6) {
                            return chvqd6;
                        }
                    } else {
                        if (UI_i9 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        nRQYckxJL = obj;
                    }
                    qTFpCLH = (Model3D_eCfmV) nRQYckxJL;
                } catch (Throwable th3) {
                    qTFpCLH = new DataModel_QTFpCLH(th3);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH;
            case 6:
                String str3 = (String) this.yzolvGg;
                RHta768t rHta768t3 = RHta768t.f6rOkeW;
                zmkw5BaB zmkw5bab2 = (zmkw5BaB) this.QVd7WzeM;
                cHVQD chvqd7 = cHVQD.ADIKda;
                int i10 = this.AAWjF6fH;
                if (i10 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((Timeline_CIEeezFy) this.ETXmI) == null) {
                        zmkw5bab2.setValue(null);
                        NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                        Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                        F0i9Ax f0i9Ax = new F0i9Ax((Context) this.LyrUgTu, str3, (String) this.wZgCypW, null, 0);
                        this.QVd7WzeM = zmkw5bab2;
                        this.AAWjF6fH = 1;
                        K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, f0i9Ax, this);
                        if (K54fJgGL == chvqd7) {
                            return chvqd7;
                        }
                    }
                    return rHta768t3;
                }
                if (i10 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                K54fJgGL = obj;
                zmkw5bab2.setValue(new DataModel_yluye(str3, (Timeline_CIEeezFy) K54fJgGL));
                return rHta768t3;
            case 7:
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.LyrUgTu;
                RHta768t rHta768t4 = RHta768t.f6rOkeW;
                DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) this.wZgCypW;
                i54hsDt i54hsdt = (i54hsDt) this.ETXmI;
                cHVQD chvqd8 = cHVQD.ADIKda;
                int i11 = this.AAWjF6fH;
                if (i11 != 0) {
                    if (i11 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        f2 = (Float) this.QVd7WzeM;
                        if (f2 != null) {
                            int min = Math.min(ModelVideoImportPipeline.JYycKj(f2.floatValue()), i54hsdt.ul9uLJUM.HFMOOd6dn()) - i54hsdt.f6rOkeW.HFMOOd6dn();
                            if (Math.abs(min) > 2) {
                                this.AAWjF6fH = 3;
                                if (EffectDef_naDfNLY.UgSSdblux(i54hsdt, min, new xrwK4I(7, null), this) == chvqd8) {
                                    return chvqd8;
                                }
                            }
                        }
                        return rHta768t4;
                    }
                    if (i11 == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        f = (Float) this.QVd7WzeM;
                        break;
                    } else {
                        if (i11 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    return rHta768t4;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.yzolvGg;
                float f3 = TimelineKeyframeEngine.f6rOkeW;
                if (((String) bcoboemnl.getValue()) == null) {
                    f = (Float) this.QVd7WzeM;
                    if (f == null) {
                        QVd7WzeM(j7erpf, j7erpf2, i54hsdt);
                    } else {
                        QVd7WzeM(j7erpf, j7erpf2, i54hsdt);
                        if (ModelVideoImportPipeline.JYycKj(f.floatValue()) > i54hsdt.ul9uLJUM.HFMOOd6dn()) {
                            this.AAWjF6fH = 2;
                            if (EffectDef_vg0.nccOKIk2y(24L, this) == chvqd8) {
                                return chvqd8;
                            }
                        }
                        int JYycKj = ModelVideoImportPipeline.JYycKj(f.floatValue()) - i54hsdt.f6rOkeW.HFMOOd6dn();
                        if (JYycKj != 0) {
                            this.AAWjF6fH = 1;
                            if (EffectDef_naDfNLY.UgSSdblux(i54hsdt, JYycKj, new xrwK4I(7, null), this) == chvqd8) {
                                return chvqd8;
                            }
                            f2 = (Float) this.QVd7WzeM;
                            if (f2 != null) {
                            }
                        }
                    }
                }
                return rHta768t4;
            case 8:
                cHVQD chvqd9 = cHVQD.ADIKda;
                int i12 = this.AAWjF6fH;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                    JmGljJ jmGljJ = new JmGljJ((Context) this.QVd7WzeM, (byte[]) this.ETXmI, (clnTCv2M) this.LyrUgTu, null, 11);
                    this.AAWjF6fH = 1;
                    K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, jmGljJ, this);
                    if (K54fJgGL2 == chvqd9) {
                        return chvqd9;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL2 = obj;
                }
                ((bcOBOeMNL) this.wZgCypW).setValue(Boolean.FALSE);
                ((dLG4I) this.yzolvGg).invoke((hzRRQgXEW) K54fJgGL2);
                return RHta768t.f6rOkeW;
            case 9:
                RHta768t rHta768t5 = RHta768t.f6rOkeW;
                Context context2 = (Context) this.yzolvGg;
                cHVQD chvqd10 = cHVQD.ADIKda;
                int i13 = this.AAWjF6fH;
                if (i13 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    uri = (Uri) this.ETXmI;
                    if (uri != null) {
                        DataModel_V5wTnZ v5wTnZ = xQzMTix.f6rOkeW;
                        if (EffectDef_kpF3wsvz.efpUr((Uri) v5wTnZ.getValue(), uri)) {
                            v5wTnZ.setValue(null);
                        }
                        oEHRlpc oehrlpc = oEHRlpc.f6rOkeW;
                        this.QVd7WzeM = uri;
                        this.AAWjF6fH = 1;
                        break;
                    }
                    return rHta768t5;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL3 = obj;
                    w7gilKt w7gilkt = (w7gilKt) K54fJgGL3;
                    if (w7gilkt instanceof vjAvwZuom) {
                        ((bcOBOeMNL) this.wZgCypW).setValue((vjAvwZuom) w7gilkt);
                    } else {
                        if (!(w7gilkt instanceof NuFyTHO)) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        Hr5Q6MWKd hr5Q6MWKd = ((NuFyTHO) w7gilkt).f6rOkeW;
                        clnTCv2M clntcv2m2 = (clnTCv2M) this.LyrUgTu;
                        clntcv2m2.getClass();
                        int ordinal = hr5Q6MWKd.ordinal();
                        if (ordinal == 0) {
                            AfvYCn = clntcv2m2.AfvYCn();
                        } else if (ordinal == 1) {
                            AfvYCn = clntcv2m2.CIozqj9();
                        } else if (ordinal == 2) {
                            AfvYCn = clntcv2m2.D8X9FKl();
                        } else {
                            if (ordinal != 3 && ordinal != 4) {
                                Analytics_hLre3N.ADIKda();
                                return null;
                            }
                            AfvYCn = clntcv2m2.xfaYWTZIj();
                        }
                        UI_exqX7Ra.whjgU(context2, AfvYCn, true);
                    }
                    return rHta768t5;
                }
                uri = (Uri) this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                oEHRlpc oehrlpc2 = oEHRlpc.f6rOkeW;
                this.QVd7WzeM = null;
                this.AAWjF6fH = 2;
                NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_bJWLYsao(context2, uri, skjdi, i3), this);
                break;
            case 10:
                cHVQD chvqd11 = cHVQD.ADIKda;
                int i14 = this.AAWjF6fH;
                if (i14 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    context = (Context) this.yzolvGg;
                    clnTCv2M clntcv2m3 = (clnTCv2M) this.wZgCypW;
                    oEHRlpc oehrlpc3 = oEHRlpc.f6rOkeW;
                    String str4 = ((INj0gv) this.LyrUgTu).f6rOkeW;
                    this.QVd7WzeM = context;
                    this.ETXmI = clntcv2m3;
                    this.AAWjF6fH = 1;
                    ul9uLJUM = oehrlpc3.ul9uLJUM(context, str4, this);
                    if (ul9uLJUM == chvqd11) {
                        return chvqd11;
                    }
                    clntcv2m = clntcv2m3;
                } else {
                    if (i14 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    clntcv2m = (clnTCv2M) this.ETXmI;
                    context = (Context) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ul9uLJUM = obj;
                }
                if (!((Boolean) ul9uLJUM).booleanValue()) {
                    UI_exqX7Ra.whjgU(context, !oEHRlpc.UgSSdblux() ? clntcv2m.hpecdqBCZ() : clntcv2m.K54fJgGL(), true);
                }
                return RHta768t.f6rOkeW;
            case 11:
                cHVQD chvqd12 = cHVQD.ADIKda;
                int i15 = this.AAWjF6fH;
                if (i15 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd5 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG3 = Mw1GEbyG.QVd7WzeM;
                    JmGljJ jmGljJ2 = new JmGljJ((Context) this.QVd7WzeM, (Uri) this.ETXmI, (ArrayList) this.LyrUgTu, null, 13);
                    this.AAWjF6fH = 1;
                    K54fJgGL4 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG3, jmGljJ2, this);
                    if (K54fJgGL4 == chvqd12) {
                        return chvqd12;
                    }
                } else {
                    if (i15 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL4 = obj;
                }
                Mjj2jb mjj2jb = (Mjj2jb) K54fJgGL4;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.wZgCypW;
                if (mjj2jb instanceof uuXDsfh) {
                    dLG4I dlg4i2 = (dLG4I) this.yzolvGg;
                    uuXDsfh uuxdsfh = (uuXDsfh) mjj2jb;
                    x1tKun x1tkun = uuxdsfh.f6rOkeW;
                    dlg4i2.invoke(x1tkun);
                    uve3eCwv = new bwiWDwMl(x1tkun.f6rOkeW, uuxdsfh.whjgU, uuxdsfh.ezDzCv6);
                } else if (mjj2jb instanceof cIW1PADc) {
                    uve3eCwv = new Uve3eCwv(((cIW1PADc) mjj2jb).f6rOkeW);
                } else {
                    if (mjj2jb != null) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    uve3eCwv = new Uve3eCwv(qTnV7lh0.ADIKda);
                }
                bcoboemnl2.setValue(uve3eCwv);
                return RHta768t.f6rOkeW;
            case 12:
                cHVQD chvqd13 = cHVQD.ADIKda;
                int i16 = this.AAWjF6fH;
                if (i16 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    lbPc7RGt0 ABtCvv = EffectDef_gFtJR2g0.ABtCvv(((umLoksz) this.QVd7WzeM).wZgCypW());
                    PoseTrack_FyL4l fyL4l3 = (PoseTrack_FyL4l) this.yzolvGg;
                    synchronized (fyL4l3.whjgU) {
                        Throwable th4 = fyL4l3.ul9uLJUM;
                        if (th4 != null) {
                            throw th4;
                        }
                        if (((a8tcdL) fyL4l3.rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) <= 0) {
                            throw new IllegalStateException("Recomposer shut down");
                        }
                        if (fyL4l3.ezDzCv6 != null) {
                            throw new IllegalStateException("Recomposer already running");
                        }
                        fyL4l3.ezDzCv6 = ABtCvv;
                        fyL4l3.LjzdkTaiR();
                    }
                    Graphics_CemLrv cemLrv = new Graphics_CemLrv(27, (PoseTrack_FyL4l) this.yzolvGg);
                    PoseTrack_ZdhyOTyW9.UgSSdblux(PoseTrack_ZdhyOTyW9.f6rOkeW);
                    synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                        PoseTrack_ZdhyOTyW9.pCMOplmOO = BVWVeKmIb.Iae6nVod2(PoseTrack_ZdhyOTyW9.pCMOplmOO, cemLrv);
                    }
                    Net_UkNN4wF ukNN4wF2 = new Net_UkNN4wF(12, cemLrv);
                    bW8tfPp bw8tfpp2 = PoseTrack_FyL4l.u7AVZt5;
                    Graphics_gYOzq72AO gyozq72ao = ((PoseTrack_FyL4l) this.yzolvGg).kYyJL6z;
                    try {
                        do {
                            bw8tfpp = PoseTrack_FyL4l.u7AVZt5;
                            kHgslc = (KHgslc) bw8tfpp.getValue();
                            DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.wG8XtF;
                            XlxuYhds9 xlxuYhds9 = kHgslc.QVd7WzeM;
                            if (xlxuYhds9.containsKey(gyozq72ao)) {
                                kHgslc2 = kHgslc;
                            } else if (kHgslc.isEmpty()) {
                                kHgslc2 = new KHgslc(gyozq72ao, gyozq72ao, xlxuYhds9.HFMOOd6dn(gyozq72ao, new FkuvdoA(mxOrvpb7, mxOrvpb7)));
                            } else {
                                Object obj3 = kHgslc.AAWjF6fH;
                                Object obj4 = xlxuYhds9.get(obj3);
                                obj4.getClass();
                                kHgslc2 = new KHgslc(kHgslc.ADIKda, gyozq72ao, xlxuYhds9.HFMOOd6dn(obj3, new FkuvdoA(((FkuvdoA) obj4).f6rOkeW, gyozq72ao)).HFMOOd6dn(gyozq72ao, new FkuvdoA(obj3, mxOrvpb7)));
                            }
                            if (kHgslc != kHgslc2) {
                            }
                            fyL4l = (PoseTrack_FyL4l) this.yzolvGg;
                            synchronized (fyL4l.whjgU) {
                                nccOKIk2y = fyL4l.nccOKIk2y();
                            }
                            int size = nccOKIk2y.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                ((PoseTrack_tjtcvTYgF) nccOKIk2y.get(i17)).rGxYDgGQl();
                            }
                            eC9x0 ec9x0 = new eC9x0((duc929Evb) this.LyrUgTu, (Mxjmjm2sz) this.wZgCypW, skjdi, i);
                            this.QVd7WzeM = ABtCvv;
                            this.ETXmI = ukNN4wF2;
                            this.AAWjF6fH = 1;
                            if (EffectDef_VVuLd.AAWjF6fH(ec9x0, this) == chvqd13) {
                                return chvqd13;
                            }
                            lbpc7rgt0 = ABtCvv;
                            ukNN4wF = ukNN4wF2;
                        } while (!bw8tfpp.AAWjF6fH(kHgslc, kHgslc2));
                        fyL4l = (PoseTrack_FyL4l) this.yzolvGg;
                        synchronized (fyL4l.whjgU) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        lbpc7rgt0 = ABtCvv;
                        ukNN4wF = ukNN4wF2;
                        ukNN4wF.ADIKda();
                        fyL4l2 = (PoseTrack_FyL4l) this.yzolvGg;
                        synchronized (fyL4l2.whjgU) {
                            try {
                                if (fyL4l2.ezDzCv6 == lbpc7rgt0) {
                                    fyL4l2.ezDzCv6 = null;
                                }
                                fyL4l2.LjzdkTaiR();
                            } finally {
                            }
                        }
                        bW8tfPp bw8tfpp3 = PoseTrack_FyL4l.u7AVZt5;
                        Graphics_eUIIUBuip.ETXmI(((PoseTrack_FyL4l) this.yzolvGg).kYyJL6z);
                        throw th;
                    }
                } else {
                    if (i16 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ukNN4wF = (Net_UkNN4wF) this.ETXmI;
                    lbpc7rgt0 = (lbPc7RGt0) this.QVd7WzeM;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (Throwable th6) {
                        th = th6;
                        ukNN4wF.ADIKda();
                        fyL4l2 = (PoseTrack_FyL4l) this.yzolvGg;
                        synchronized (fyL4l2.whjgU) {
                        }
                    }
                }
                ukNN4wF.ADIKda();
                PoseTrack_FyL4l fyL4l4 = (PoseTrack_FyL4l) this.yzolvGg;
                synchronized (fyL4l4.whjgU) {
                    try {
                        if (fyL4l4.ezDzCv6 == lbpc7rgt0) {
                            fyL4l4.ezDzCv6 = null;
                        }
                        fyL4l4.LjzdkTaiR();
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
                bW8tfPp bw8tfpp4 = PoseTrack_FyL4l.u7AVZt5;
                Graphics_eUIIUBuip.ETXmI(((PoseTrack_FyL4l) this.yzolvGg).kYyJL6z);
                return RHta768t.f6rOkeW;
            case 13:
                RHta768t rHta768t6 = RHta768t.f6rOkeW;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                cHVQD chvqd14 = cHVQD.ADIKda;
                int i18 = this.AAWjF6fH;
                if (i18 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    eLs9D els9d = (eLs9D) bcoboemnl4.getValue();
                    eLs9D els9d2 = (eLs9D) bcoboemnl3.getValue();
                    if (els9d2 == null) {
                        els9d2 = new eLs9D();
                    }
                    if (!EffectDef_kpF3wsvz.efpUr(els9d, els9d2)) {
                        this.AAWjF6fH = 1;
                        if (EffectDef_vg0.nccOKIk2y(350L, this) == chvqd14) {
                            return chvqd14;
                        }
                    }
                    return rHta768t6;
                }
                if (i18 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                PoseTrack_ATPsxy9L.l844Z((AdiWBdA) this.yzolvGg, (wrznDVW) this.LyrUgTu, (fGWhN) this.wZgCypW, bcoboemnl3, (eLs9D) bcoboemnl4.getValue());
                return rHta768t6;
            case 14:
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) this.yzolvGg;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                cHVQD chvqd15 = cHVQD.ADIKda;
                int i19 = this.AAWjF6fH;
                if (i19 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) this.ETXmI;
                    this.QVd7WzeM = oeH2scV0n;
                    this.AAWjF6fH = 1;
                    f6rOkeW2 = AssetMgmt_Yu0bm.f6rOkeW(yu0bm, vfGLH9F, this);
                    break;
                } else {
                    if (i19 != 1) {
                        if (i19 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    f6rOkeW2 = obj;
                }
                Graphics_uIY5Upc uiy5upc = (Graphics_uIY5Upc) f6rOkeW2;
                if (((Boolean) oeH2scV0n.f6rOkeW()).booleanValue()) {
                    AssetMgmt_Yu0bm yu0bm2 = (AssetMgmt_Yu0bm) this.ETXmI;
                    String str5 = (String) this.LyrUgTu;
                    String str6 = (String) this.wZgCypW;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 2;
                    break;
                }
                return RHta768t.f6rOkeW;
            default:
                cHVQD chvqd16 = cHVQD.ADIKda;
                int i20 = this.AAWjF6fH;
                if (i20 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz2 = (umLoksz) this.QVd7WzeM;
                    XNqlM46 xNqlM46 = (XNqlM46) this.ETXmI;
                    FuMy8U3xG fuMy8U3xG = new FuMy8U3xG(umloksz2, (GDlMcAC) this.LyrUgTu, (dLG4I) this.yzolvGg, (X6v89H4g) this.wZgCypW, null);
                    this.AAWjF6fH = 1;
                    if (EffectDef_a21.j8bBm6Bc(xNqlM46, fuMy8U3xG, this) == chvqd16) {
                        return chvqd16;
                    }
                } else {
                    if (i20 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_qenqFZ4(XNqlM46 xNqlM46, GDlMcAC gDlMcAC, dLG4I dlg4i, X6v89H4g x6v89H4g, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 15;
        this.ETXmI = xNqlM46;
        this.LyrUgTu = gDlMcAC;
        this.yzolvGg = dlg4i;
        this.wZgCypW = x6v89H4g;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_qenqFZ4(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = obj3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_qenqFZ4(Object obj, Object obj2, Object obj3, Object obj4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.LyrUgTu = obj3;
        this.wZgCypW = obj4;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_qenqFZ4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.wZgCypW = obj5;
    }
}
