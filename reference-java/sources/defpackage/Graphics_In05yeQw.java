package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import com.alluka.keyflawx.playback.PreRenderCacheManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_In05yeQw implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_In05yeQw(GLRender_qcMlACWN qcmlacwn, wrznDVW wrzndvw, List list, Map map, Map map2, Map map3) {
        this.ADIKda = 1;
        this.QVd7WzeM = qcmlacwn;
        this.ETXmI = wrzndvw;
        this.AAWjF6fH = list;
        this.yzolvGg = map;
        this.LyrUgTu = map2;
        this.wZgCypW = map3;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0564  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Map map;
        boolean Ads_z;
        AyzSnuX ayzSnuX;
        boolean z2;
        AyzSnuX ayzSnuX2;
        boolean z3;
        wrznDVW wrzndvw;
        int i;
        int i2;
        FibivntCh fibivntCh;
        float f;
        int i3;
        boolean Ads_z4;
        int i4;
        int i5;
        DataModel_yluye yluyeVar;
        wrznDVW wrzndvw2;
        int i6;
        fHqyRIS fhqyris;
        int i7;
        fGWhN fgwhn;
        fGWhN fgwhn2;
        GH189hEdB gH189hEdB;
        long j;
        int Ads_i8 = 0;
        switch (this.ADIKda) {
            case 0:
                int UI_i9 = 0;
                uOT3x3828[] uot3x3828Arr = (uOT3x3828[]) this.QVd7WzeM;
                List list = (List) this.AAWjF6fH;
                FcxfHPJn fcxfHPJn = (FcxfHPJn) this.ETXmI;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) this.yzolvGg;
                DataModel_xFIPftT xfipftt2 = (DataModel_xFIPftT) this.LyrUgTu;
                qVs5odu qvs5odu = (qVs5odu) this.wZgCypW;
                z8QOJ z8qoj = (z8QOJ) obj;
                int length = uot3x3828Arr.length;
                while (Ads_i8 < length) {
                    uOT3x3828 uot3x3828 = uot3x3828Arr[Ads_i8];
                    uot3x3828.getClass();
                    wu3fxQOM.whjgU(z8qoj, uot3x3828, (udNi3OR) list.get(UI_i9), fcxfHPJn.getLayoutDirection(), xfipftt.ADIKda, xfipftt2.ADIKda, qvs5odu.f6rOkeW);
                    Ads_i8++;
                    UI_i9++;
                }
                return RHta768t.f6rOkeW;
            case 1:
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.QVd7WzeM;
                wrznDVW wrzndvw3 = (wrznDVW) this.ETXmI;
                List list2 = (List) qcmlacwn.u7AVZt5(((Long) obj).longValue(), qcmlacwn.ezDzCv6.oi1me3gJ, wrzndvw3, (List) this.AAWjF6fH, (Map) this.yzolvGg, qcmlacwn.ezDzCv6.QsFrG, (Map) this.LyrUgTu, (Map) this.wZgCypW).ezDzCv6.get(wrzndvw3.f6rOkeW);
                return list2 == null ? iSrlW8ZYG.ADIKda : list2;
            case 2:
                umLoksz umloksz = (umLoksz) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
                Context context = (Context) this.ETXmI;
                clnTCv2M clntcv2m = (clnTCv2M) this.yzolvGg;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.LyrUgTu;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.wZgCypW;
                Uri uri = (Uri) obj;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (uri != null) {
                    bcoboemnl.setValue(Boolean.TRUE);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new UI_ruZAPGb(2, (Skjdi) null, bcoboemnl, bcoboemnl2, bcoboemnl3, context, uri, clntcv2m), 3);
                }
                return rHta768t;
            case 3:
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.QVd7WzeM;
                umLoksz umloksz2 = (umLoksz) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.ETXmI;
                clnTCv2M clntcv2m2 = (clnTCv2M) this.yzolvGg;
                Context context2 = (Context) this.LyrUgTu;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.wZgCypW;
                String str = (String) obj;
                str.getClass();
                bcoboemnl4.setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new UI_ruZAPGb(clntcv2m2, context2, str, aQxJ86p36, bcoboemnl4, bcoboemnl5, (Skjdi) null, 6), 3);
                return RHta768t.f6rOkeW;
            case 4:
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.ETXmI;
                HsZSY hsZSY = (HsZSY) this.yzolvGg;
                List list3 = (List) this.AAWjF6fH;
                dLG4I dlg4i2 = (dLG4I) this.LyrUgTu;
                dLG4I dlg4i3 = (dLG4I) this.wZgCypW;
                int intValue = ((Integer) obj).intValue();
                dlg4i.invoke(ecfmv.UgSSdblux(HsZSY.f6rOkeW(hsZSY, intValue == 0 ? null : Integer.valueOf(((R7ZJN) list3.get(intValue - 1)).f6rOkeW), TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, null, 30)));
                dlg4i2.invoke(Float.valueOf(hsZSY.ul9uLJUM));
                dlg4i3.invoke(Boolean.valueOf(intValue != 0));
                return RHta768t.f6rOkeW;
            case 5:
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.QVd7WzeM;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.AAWjF6fH;
                N1fObMQ n1fObMQ = (N1fObMQ) this.ETXmI;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.yzolvGg;
                clnTCv2M clntcv2m3 = (clnTCv2M) this.LyrUgTu;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) this.wZgCypW;
                PiPCnBQ piPCnBQ = (PiPCnBQ) obj;
                piPCnBQ.getClass();
                Timeline_G5BExk.vgWUZteRi(bcoboemnl6, ku1ncc8j, n1fObMQ, bcoboemnl7, clntcv2m3, bcoboemnl8, piPCnBQ);
                return RHta768t.f6rOkeW;
            case 6:
                String str2 = (String) this.QVd7WzeM;
                clnTCv2M clntcv2m4 = (clnTCv2M) this.AAWjF6fH;
                Context context3 = (Context) this.ETXmI;
                de0C1i de0c1i = (de0C1i) this.yzolvGg;
                BiWD0 biWD0 = (BiWD0) this.LyrUgTu;
                N1fObMQ n1fObMQ2 = (N1fObMQ) this.wZgCypW;
                HyAptSK hyAptSK = (HyAptSK) obj;
                hyAptSK.getClass();
                Timeline_G5BExk.IexGxNR(clntcv2m4, context3, de0c1i, biWD0, n1fObMQ2, str2, Timeline_xc1.LjzdkTaiR(hyAptSK));
                return RHta768t.f6rOkeW;
            case 7:
                final GxOwWoJU gxOwWoJU = (GxOwWoJU) this.QVd7WzeM;
                VflyhM vflyhM = (VflyhM) this.ETXmI;
                Handler handler = (Handler) this.yzolvGg;
                List list4 = (List) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) this.LyrUgTu;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) this.wZgCypW;
                Context context4 = (Context) obj;
                context4.getClass();
                TextureView textureView = new TextureView(context4);
                int i10 = 1;
                textureView.setOpaque(true);
                Context applicationContext = context4.getApplicationContext();
                applicationContext.getClass();
                GLRender_qcMlACWN qcmlacwn2 = new GLRender_qcMlACWN(applicationContext, new WIt8xfo(gxOwWoJU, 0));
                PreRenderCacheManager.registerEditorRenderer(qcmlacwn2);
                qcmlacwn2.ezDzCv6.A05T2PMh = new Graphics_w3OJG2ny(i10, vflyhM);
                qcmlacwn2.ezDzCv6.udFZ2CUi = new vQvCFHCYC(vflyhM, i10);
                Object systemService = context4.getSystemService("activity");
                systemService.getClass();
                ActivityManager activityManager = (ActivityManager) systemService;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                long j2 = memoryInfo.totalMem;
                qcmlacwn2.wZgCypW.BeCsUfuE = activityManager.isLowRamDevice() ? 33554432L : EffectDef_p54LN8d.BeCsUfuE((j2 / 100) * 8, 67108864L, 1610612736L);
                qcmlacwn2.wZgCypW.jFnKp = (activityManager.isLowRamDevice() || j2 < 5242880000L) ? 600 : j2 < 7340032000L ? 900 : 1200;
                qcmlacwn2.wZgCypW.HyZdy = new GLRender_Bf9bOH(27, activityManager);
                qcmlacwn2.IexGxNR = MediaCodec_DL0F56nYJ.ul9uLJUM(context4, 1);
                qcmlacwn2.wZgCypW.NypfFTf = new Graphics_LOUczobE(handler, 17, list4);
                qcmlacwn2.LjzdkTaiR = new UI_l9NrQ9(handler, gxOwWoJU, qcmlacwn2, bcoboemnl9);
                gxOwWoJU.whjgU = qcmlacwn2;
                YsU7tp.f6rOkeW(qcmlacwn2);
                DPWBoTDMT dPWBoTDMT = new DPWBoTDMT(qcmlacwn2, new Q4tmNhX(handler, 29, bcoboemnl10));
                dPWBoTDMT.start();
                gxOwWoJU.f6rOkeW = dPWBoTDMT;
                textureView.setSurfaceTextureListener(new NEtnY2(1, gxOwWoJU));
                textureView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: YBBDvon
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                        GxOwWoJU gxOwWoJU2 = GxOwWoJU.this;
                        gxOwWoJU2.ul9uLJUM = i13 - i11;
                        gxOwWoJU2.l844Z = i14 - i12;
                    }
                });
                return textureView;
            case 8:
                umLoksz umloksz3 = (umLoksz) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) this.AAWjF6fH;
                Context context5 = (Context) this.ETXmI;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) this.yzolvGg;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) this.LyrUgTu;
                bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) this.wZgCypW;
                x1tKun x1tkun = (x1tKun) obj;
                x1tkun.getClass();
                Timeline_lw0.l844Z(umloksz3, bcoboemnl11, context5, bcoboemnl12, bcoboemnl13, bcoboemnl14, x1tkun.l844Z, x1tkun.f6rOkeW);
                return RHta768t.f6rOkeW;
            case 9:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.QVd7WzeM;
                Nt31MBi nt31MBi = (Nt31MBi) this.AAWjF6fH;
                A9fVfH659 a9fVfH659 = (A9fVfH659) this.ETXmI;
                Map map2 = (Map) this.yzolvGg;
                AyzSnuX ayzSnuX3 = (AyzSnuX) this.LyrUgTu;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) this.wZgCypW;
                kwxop kwxopVar = (kwxop) obj;
                kwxopVar.getClass();
                if (nt31MBi != null) {
                    map = map2;
                    Ads_z = true;
                } else {
                    map = map2;
                    Ads_z = false;
                }
                if (a9fVfH659 != null) {
                    ayzSnuX = ayzSnuX3;
                    z2 = true;
                } else {
                    ayzSnuX = ayzSnuX3;
                    z2 = false;
                }
                if (map != null) {
                    ayzSnuX2 = ayzSnuX;
                    z3 = true;
                } else {
                    ayzSnuX2 = ayzSnuX;
                    z3 = false;
                }
                return GLRender_q04aYW.AAWjF6fH(q04ayw, kwxopVar, Ads_z, z2, z3, ayzSnuX2 != null, yluyeVar2 != null, false, 64);
            case 10:
                umLoksz umloksz4 = (umLoksz) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl15 = (bcOBOeMNL) this.AAWjF6fH;
                RbHtkTk rbHtkTk = (RbHtkTk) this.ETXmI;
                Context context6 = (Context) this.yzolvGg;
                clnTCv2M clntcv2m5 = (clnTCv2M) this.LyrUgTu;
                bcOBOeMNL bcoboemnl16 = (bcOBOeMNL) this.wZgCypW;
                Uri uri2 = (Uri) obj;
                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                if (uri2 != null) {
                    bcoboemnl15.setValue(Boolean.TRUE);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz4, null, null, new UI_ruZAPGb(rbHtkTk, context6, uri2, clntcv2m5, bcoboemnl15, bcoboemnl16, (Skjdi) null, 12), 3);
                }
                return rHta768t2;
            case 11:
                nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) this.QVd7WzeM;
                mahuQU2fQ mahuqu2fq = (mahuQU2fQ) this.AAWjF6fH;
                DataModel_fWKegs fwkegs = (DataModel_fWKegs) this.ETXmI;
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.yzolvGg;
                DataModel_fWKegs fwkegs2 = (DataModel_fWKegs) this.LyrUgTu;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) this.wZgCypW;
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                double qLct9R1Ik = nmrKhv7X2.qLct9R1Ik(mahuqu2fq, fwkegs, tXEfk3, fwkegs2, eyVXRY);
                int length2 = objArr.length;
                if (length2 != 0) {
                    if (length2 != 1) {
                        nmrkhv7x2.getClass();
                        qLct9R1Ik = ((nmrKhv7X2.yzolvGg(objArr, 1, 1.0d) - nmrKhv7X2.yzolvGg(objArr, 0, 0.0d)) * qLct9R1Ik) + nmrKhv7X2.yzolvGg(objArr, 0, 0.0d);
                    } else {
                        nmrkhv7x2.getClass();
                        qLct9R1Ik *= nmrKhv7X2.yzolvGg(objArr, 0, 1.0d);
                    }
                }
                return Double.valueOf(qLct9R1Ik);
            case 12:
                nmrKhv7X2 nmrkhv7x22 = (nmrKhv7X2) this.QVd7WzeM;
                mahuQU2fQ mahuqu2fq2 = (mahuQU2fQ) this.AAWjF6fH;
                ArrayList arrayList = (ArrayList) this.ETXmI;
                ArrayList arrayList2 = (ArrayList) this.yzolvGg;
                org.mozilla.javascript.Context context7 = (org.mozilla.javascript.Context) this.LyrUgTu;
                Scriptable scriptable = (Scriptable) this.wZgCypW;
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                double d = mahuqu2fq2.whjgU;
                nmrkhv7x22.getClass();
                double yzolvGg = nmrKhv7X2.yzolvGg(objArr2, 0, d);
                int size = arrayList.size();
                double d2 = Double.MAX_VALUE;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    double abs = Math.abs(((Number) obj2).doubleValue() - yzolvGg);
                    if (abs < d2) {
                        i11 = i14;
                        d2 = abs;
                    }
                    i13 = i14;
                }
                return nmrKhv7X2.QVd7WzeM(arrayList2, context7, scriptable, i11);
            case 13:
                float f2 = 0.0f;
                Map map3 = (Map) this.QVd7WzeM;
                String str3 = (String) this.AAWjF6fH;
                fGWhN fgwhn3 = (fGWhN) this.ETXmI;
                vGids vgids = (vGids) this.yzolvGg;
                DataModel_yluye yluyeVar3 = (DataModel_yluye) this.LyrUgTu;
                fHqyRIS fhqyris2 = (fHqyRIS) this.wZgCypW;
                wrznDVW wrzndvw4 = (wrznDVW) obj;
                wrzndvw4.getClass();
                sV0X9q sv0x9q = wrzndvw4.rj2oTU;
                if (sv0x9q == null) {
                    sv0x9q = (sV0X9q) map3.get(str3);
                }
                sV0X9q sv0x9q2 = sv0x9q;
                FibivntCh fibivntCh2 = wrzndvw4.qLct9R1Ik;
                String str4 = fgwhn3.f6rOkeW;
                float f3 = vgids.ul9uLJUM;
                float f4 = fgwhn3.l844Z;
                String str5 = (yluyeVar3 == null || (fgwhn2 = (fGWhN) yluyeVar3.AAWjF6fH) == null) ? null : fgwhn2.f6rOkeW;
                Float valueOf = yluyeVar3 != null ? Float.valueOf(vgids.yzolvGg.HFMOOd6dn()) : null;
                Float valueOf2 = (yluyeVar3 == null || (fgwhn = (fGWhN) yluyeVar3.AAWjF6fH) == null) ? null : Float.valueOf(fgwhn.l844Z);
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                str4.getClass();
                fhqyris2.getClass();
                if (fibivntCh2 == null) {
                    fibivntCh2 = new FibivntCh();
                }
                List list5 = fibivntCh2.f6rOkeW;
                float f5 = f3 + TimelineKeyframeEngine.ezDzCv6;
                int i15 = -1;
                if (str5 == null || str5.equals(str4) || valueOf == null || valueOf2 == null) {
                    wrzndvw = wrzndvw4;
                    Iterator it = list5.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            kQodHQ kqodhq = (kQodHQ) it.next();
                            i = (EffectDef_kpF3wsvz.efpUr(kqodhq.whjgU, str4) && (kqodhq.ul9uLJUM == null || kqodhq.l844Z.isEmpty())) ? 0 : i + 1;
                        } else {
                            i = -1;
                        }
                    }
                    if (i >= 0) {
                        kQodHQ kqodhq2 = (kQodHQ) list5.get(i);
                        if (kqodhq2.ul9uLJUM != null) {
                            kqodhq2 = kQodHQ.f6rOkeW(kqodhq2, null, isrlw8zyg, null, 39);
                        }
                        DataModel_yluye oi1me3gJ = EffectDef_p54LN8d.oi1me3gJ(kqodhq2, f5);
                        if (oi1me3gJ != null) {
                            kQodHQ kqodhq3 = (kQodHQ) oi1me3gJ.ADIKda;
                            int intValue2 = ((Number) oi1me3gJ.AAWjF6fH).intValue();
                            ArrayList arrayList3 = new ArrayList(kqodhq3.UgSSdblux);
                            fHqyRIS fhqyris3 = (fHqyRIS) arrayList3.get(intValue2);
                            if (fhqyris3.whjgU()) {
                                i2 = 2;
                            } else {
                                fHqyRIS[] fhqyrisArr = {fhqyris3, fhqyris2};
                                i2 = 2;
                                fhqyris2 = EB0R1dRr.pCMOplmOO(fhqyrisArr, new float[]{1.0f, 1.0f});
                            }
                            arrayList3.set(intValue2, fhqyris2);
                            ArrayList arrayList4 = new ArrayList(list5);
                            arrayList4.set(i, kQodHQ.f6rOkeW(kqodhq3, null, null, arrayList3, 31));
                            fibivntCh2 = FibivntCh.f6rOkeW(fibivntCh2, arrayList4, null, i2);
                        }
                    } else if (list5.size() < 32) {
                        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(oq9Xze3p.w1oFEcp8(Float.valueOf(f4 + TimelineKeyframeEngine.ezDzCv6), Float.valueOf(f5)))));
                        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(kpJ6UDC, 10));
                        Iterator it2 = kpJ6UDC.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((Number) it2.next()).floatValue() == f5 ? fhqyris2 : fHqyRIS.AAWjF6fH);
                        }
                        fibivntCh2 = FibivntCh.f6rOkeW(fibivntCh2, BVWVeKmIb.Iae6nVod2(list5, new kQodHQ(EffectDef_p54LN8d.A05T2PMh(str4, null, list5), str4, kpJ6UDC, null, isrlw8zyg, arrayList5)), null, 2);
                    }
                } else {
                    float floatValue = valueOf.floatValue() + TimelineKeyframeEngine.ezDzCv6;
                    Iterator it3 = list5.iterator();
                    int i16 = 0;
                    while (true) {
                        if (it3.hasNext()) {
                            f = f2;
                            kQodHQ kqodhq4 = (kQodHQ) it3.next();
                            if (!EffectDef_kpF3wsvz.efpUr(kqodhq4.whjgU, str4) || !EffectDef_kpF3wsvz.efpUr(kqodhq4.ul9uLJUM, str5) || kqodhq4.l844Z.isEmpty()) {
                                i16++;
                                f2 = f;
                            }
                        } else {
                            f = f2;
                            i16 = -1;
                        }
                    }
                    if (i16 < 0) {
                        Iterator it4 = list5.iterator();
                        int i17 = 0;
                        while (true) {
                            if (it4.hasNext()) {
                                kQodHQ kqodhq5 = (kQodHQ) it4.next();
                                if (EffectDef_kpF3wsvz.efpUr(kqodhq5.whjgU, str5) && EffectDef_kpF3wsvz.efpUr(kqodhq5.ul9uLJUM, str4) && !kqodhq5.l844Z.isEmpty()) {
                                    i15 = i17;
                                } else {
                                    i17++;
                                }
                            }
                        }
                        Ads_z4 = i15 >= 0;
                        i3 = i15;
                    } else {
                        i3 = i16;
                        Ads_z4 = false;
                    }
                    if (i3 >= 0) {
                        DataModel_yluye yluyeVar4 = Ads_z4 ? new DataModel_yluye(Float.valueOf(floatValue), Float.valueOf(f5)) : new DataModel_yluye(Float.valueOf(f5), Float.valueOf(floatValue));
                        float floatValue2 = ((Number) yluyeVar4.ADIKda).floatValue();
                        float floatValue3 = ((Number) yluyeVar4.AAWjF6fH).floatValue();
                        DataModel_yluye oi1me3gJ2 = EffectDef_p54LN8d.oi1me3gJ((kQodHQ) list5.get(i3), floatValue2);
                        if (oi1me3gJ2 != null) {
                            kQodHQ kqodhq6 = (kQodHQ) oi1me3gJ2.ADIKda;
                            int intValue3 = ((Number) oi1me3gJ2.AAWjF6fH).intValue();
                            List list6 = kqodhq6.l844Z;
                            List list7 = kqodhq6.UgSSdblux;
                            List list8 = kqodhq6.ezDzCv6;
                            int EdgpIq = EffectDef_p54LN8d.EdgpIq(floatValue3, list6);
                            if (EdgpIq >= 0) {
                                yluyeVar = new DataModel_yluye(kqodhq6, Integer.valueOf(EdgpIq));
                                i5 = intValue3;
                            } else {
                                int size2 = list6.size();
                                if (size2 >= 16) {
                                    i5 = intValue3;
                                    yluyeVar = null;
                                } else {
                                    int size3 = list8.size();
                                    if (list6.isEmpty()) {
                                        i4 = 0;
                                    } else {
                                        Iterator it5 = list6.iterator();
                                        int i18 = 0;
                                        while (it5.hasNext()) {
                                            if (((Number) it5.next()).floatValue() < floatValue3 && (i18 = i18 + 1) < 0) {
                                                oq9Xze3p.VIhQS3();
                                                throw null;
                                            }
                                        }
                                        i4 = i18;
                                    }
                                    ArrayList arrayList6 = new ArrayList(list6);
                                    arrayList6.add(i4, Float.valueOf(floatValue3));
                                    ArrayList arrayList7 = new ArrayList((size2 + 1) * size3);
                                    if (size2 >= 0) {
                                        int i19 = 0;
                                        while (true) {
                                            i5 = intValue3;
                                            int i20 = 0;
                                            while (i20 < size3) {
                                                if (i19 < i4) {
                                                    wrzndvw2 = wrzndvw4;
                                                    int DataModel_i21 = (i19 * size3) + i20;
                                                    i6 = size3;
                                                    fhqyris = (fHqyRIS) ((DataModel_i21 < 0 || DataModel_i21 >= list7.size()) ? fHqyRIS.AAWjF6fH : list7.get(DataModel_i21));
                                                } else {
                                                    wrzndvw2 = wrzndvw4;
                                                    i6 = size3;
                                                    if (i19 == i4) {
                                                        fHqyRIS fhqyris4 = EB0R1dRr.f6rOkeW;
                                                        fhqyris = EB0R1dRr.whjgU(kqodhq6, ((Number) list8.get(i20)).floatValue(), floatValue3);
                                                    } else {
                                                        int i22 = ((i19 - 1) * i6) + i20;
                                                        fhqyris = (fHqyRIS) ((i22 < 0 || i22 >= list7.size()) ? fHqyRIS.AAWjF6fH : list7.get(i22));
                                                    }
                                                }
                                                arrayList7.add(fhqyris);
                                                i20++;
                                                size3 = i6;
                                                wrzndvw4 = wrzndvw2;
                                            }
                                            wrzndvw = wrzndvw4;
                                            int i23 = size3;
                                            if (i19 != size2) {
                                                i19++;
                                                intValue3 = i5;
                                                size3 = i23;
                                                wrzndvw4 = wrzndvw;
                                            }
                                        }
                                    } else {
                                        i5 = intValue3;
                                        wrzndvw = wrzndvw4;
                                    }
                                    yluyeVar = new DataModel_yluye(kQodHQ.f6rOkeW(kqodhq6, null, arrayList6, arrayList7, 15), Integer.valueOf(i4));
                                    if (yluyeVar != null) {
                                        kQodHQ kqodhq7 = (kQodHQ) yluyeVar.ADIKda;
                                        int intValue4 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                        ArrayList arrayList8 = new ArrayList(kqodhq7.UgSSdblux);
                                        int size4 = (kqodhq7.ezDzCv6.size() * intValue4) + i5;
                                        fHqyRIS fhqyris5 = (fHqyRIS) arrayList8.get(size4);
                                        if (fhqyris5.whjgU()) {
                                            i7 = 2;
                                        } else {
                                            fHqyRIS[] fhqyrisArr2 = {fhqyris5, fhqyris2};
                                            i7 = 2;
                                            fhqyris2 = EB0R1dRr.pCMOplmOO(fhqyrisArr2, new float[]{1.0f, 1.0f});
                                        }
                                        arrayList8.set(size4, fhqyris2);
                                        ArrayList arrayList9 = new ArrayList(list5);
                                        arrayList9.set(i3, kQodHQ.f6rOkeW(kqodhq7, null, null, arrayList8, 31));
                                        fibivntCh2 = FibivntCh.f6rOkeW(fibivntCh2, arrayList9, null, i7);
                                    }
                                }
                            }
                            wrzndvw = wrzndvw4;
                            if (yluyeVar != null) {
                            }
                        }
                    } else if (list5.size() < 32) {
                        List kpJ6UDC2 = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(oq9Xze3p.w1oFEcp8(Float.valueOf(f4 + f), Float.valueOf(f5)))));
                        List kpJ6UDC3 = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(oq9Xze3p.w1oFEcp8(Float.valueOf(valueOf2.floatValue() + f), Float.valueOf(floatValue)))));
                        ArrayList arrayList10 = new ArrayList(kpJ6UDC3.size() * kpJ6UDC2.size());
                        Iterator it6 = kpJ6UDC3.iterator();
                        while (it6.hasNext()) {
                            float floatValue4 = ((Number) it6.next()).floatValue();
                            Iterator it7 = kpJ6UDC2.iterator();
                            while (it7.hasNext()) {
                                arrayList10.add((((Number) it7.next()).floatValue() == f5 && floatValue4 == floatValue) ? fhqyris2 : fHqyRIS.AAWjF6fH);
                            }
                        }
                        fibivntCh = FibivntCh.f6rOkeW(fibivntCh2, BVWVeKmIb.Iae6nVod2(list5, new kQodHQ(EffectDef_p54LN8d.A05T2PMh(str4, str5, list5), str4, kpJ6UDC2, str5, kpJ6UDC3, arrayList10)), null, 2);
                        wrzndvw = wrzndvw4;
                        return wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, sv0x9q2, false, null, 1703935);
                    }
                    wrzndvw = wrzndvw4;
                }
                fibivntCh = fibivntCh2;
                return wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, sv0x9q2, false, null, 1703935);
            default:
                KOgPpo kOgPpo = (KOgPpo) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl17 = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl18 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl19 = (bcOBOeMNL) this.yzolvGg;
                bcOBOeMNL bcoboemnl20 = (bcOBOeMNL) this.LyrUgTu;
                bcOBOeMNL bcoboemnl21 = (bcOBOeMNL) this.wZgCypW;
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                RHta768t rHta768t3 = RHta768t.f6rOkeW;
                gH189hEdB2.getClass();
                y7TgmE ul9uLJUM = PoseTrack_HQZUzW.ul9uLJUM(bcoboemnl17, kOgPpo);
                if (ul9uLJUM != null) {
                    Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB2.JYycKj(6.0f), gH189hEdB2.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6));
                    Iterator it8 = ((List) ul9uLJUM.ezDzCv6).iterator();
                    while (it8.hasNext()) {
                        GH189hEdB gH189hEdB3 = gH189hEdB2;
                        OEaAD l844Z = PoseTrack_HQZUzW.l844Z(gH189hEdB3, bcoboemnl18, bcoboemnl17, bcoboemnl19, bcoboemnl20, (List) it8.next());
                        gH189hEdB2 = gH189hEdB3;
                        if (l844Z != null) {
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, l844Z, XcKdE5p6S.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(3.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, l844Z, XcKdE5p6S.lfEweIeJ, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, mwicn, 14), 52);
                        }
                    }
                    GH189hEdB gH189hEdB4 = gH189hEdB2;
                    OEaAD l844Z2 = PoseTrack_HQZUzW.l844Z(gH189hEdB4, bcoboemnl18, bcoboemnl17, bcoboemnl19, bcoboemnl20, (List) ul9uLJUM.whjgU);
                    if (l844Z2 != null) {
                        GH189hEdB.vw9q9qHLp(gH189hEdB4, l844Z2, XcKdE5p6S.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB4.JYycKj(3.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        GH189hEdB.vw9q9qHLp(gH189hEdB4, l844Z2, XcKdE5p6S.lfEweIeJ, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB4.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                    }
                    GXIrryl0 HFMOOd6dn = PoseTrack_HQZUzW.HFMOOd6dn(bcoboemnl18, bcoboemnl17, bcoboemnl19, bcoboemnl20, ul9uLJUM.f6rOkeW, gH189hEdB4.l844Z());
                    if (HFMOOd6dn != null) {
                        long j3 = HFMOOd6dn.f6rOkeW;
                        long pCMOplmOO = PoseTrack_HQZUzW.pCMOplmOO(gH189hEdB4.JYycKj(24.0f), j3, gH189hEdB4.l844Z());
                        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(pCMOplmOO, j3)) > 1.0f) {
                            long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j3, pCMOplmOO);
                            gH189hEdB = gH189hEdB4;
                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.lfEweIeJ, pCMOplmOO, GXIrryl0.pCMOplmOO(pCMOplmOO, GXIrryl0.ADIKda(GXIrryl0.ezDzCv6(HFMOOd6dn2, GXIrryl0.l844Z(HFMOOd6dn2)), gH189hEdB4.JYycKj(22.0f))), gH189hEdB4.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            j = pCMOplmOO;
                        } else {
                            gH189hEdB = gH189hEdB4;
                            j = pCMOplmOO;
                        }
                        float JYycKj = gH189hEdB.JYycKj(((Boolean) bcoboemnl21.getValue()).booleanValue() ? 12 : 9);
                        float JYycKj2 = gH189hEdB.JYycKj(16.0f);
                        long j4 = XcKdE5p6S.AAWjF6fH;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j4, GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j4, GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L)), GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        long j5 = XcKdE5p6S.lfEweIeJ;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j5, GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L) | (Float.floatToRawIntBits(JYycKj2) << 32)), GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j5, GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L)), GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        long j6 = j;
                        GH189hEdB.nRQYckxJL(gH189hEdB, j4, gH189hEdB.JYycKj(2.0f) + JYycKj, j6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        GH189hEdB.nRQYckxJL(gH189hEdB, j5, JYycKj, j6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    }
                }
                return rHta768t3;
        }
    }

    public /* synthetic */ Graphics_In05yeQw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
        this.wZgCypW = obj6;
    }

    public /* synthetic */ Graphics_In05yeQw(Object obj, Object obj2, Object obj3, List list, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.AAWjF6fH = list;
        this.LyrUgTu = obj4;
        this.wZgCypW = obj5;
    }
}
