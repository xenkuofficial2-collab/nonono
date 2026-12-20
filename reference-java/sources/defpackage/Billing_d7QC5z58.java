package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.media.MediaPlayer;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Billing_d7QC5z58 implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Billing_d7QC5z58(PXmJg pXmJg, GLRender_q04aYW q04ayw, Object obj, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = pXmJg;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59, types: [DataModel_QTFpCLH] */
    /* JADX WARN: Type inference failed for: r10v80, types: [X6fMYNBX] */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        String[] names;
        Skjdi qTFpCLH;
        Activity activity;
        Billing_ZC4A2b1qk zC4A2b1qk;
        int i = 7;
        int i2 = 1;
        switch (this.ADIKda) {
            case 0:
                GxOwWoJU gxOwWoJU = (GxOwWoJU) this.QVd7WzeM;
                ((bcOBOeMNL) this.AAWjF6fH).setValue(Boolean.FALSE);
                GLRender_qcMlACWN qcmlacwn = gxOwWoJU.whjgU;
                if (qcmlacwn != null) {
                    GLRender_Yh9SB1 yh9SB1 = qcmlacwn.wZgCypW;
                    yh9SB1.nxY6Wnl = true;
                    yh9SB1.ezDzCv6.ul9uLJUM();
                }
                return RHta768t.f6rOkeW;
            case 1:
                MediaPlayer mediaPlayer = (MediaPlayer) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
                try {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                        bcoboemnl.setValue(Boolean.FALSE);
                    } else {
                        mediaPlayer.start();
                        bcoboemnl.setValue(Boolean.TRUE);
                    }
                } catch (Exception unused) {
                }
                return RHta768t.f6rOkeW;
            case 2:
                ((sqkxMv2h) this.QVd7WzeM).tbvUv(((List) this.AAWjF6fH).toArray(new String[0]), null);
                return RHta768t.f6rOkeW;
            case 3:
                f84bunf f84bunfVar = (f84bunf) this.QVd7WzeM;
                BIDjF bIDjF = (BIDjF) this.AAWjF6fH;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                bIDjF.f6rOkeW.getClass();
                Timeline_lw0.NypfFTf(bIDjF, f84bunfVar);
                int UgSSdblux = f84bunfVar.UgSSdblux();
                for (int i3 = 0; i3 < UgSSdblux; i3++) {
                    List ADIKda = f84bunfVar.ADIKda(i3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : ADIKda) {
                        if (obj instanceof Ep1ihHED) {
                            arrayList.add(obj);
                        }
                    }
                    Ep1ihHED ep1ihHED = (Ep1ihHED) BVWVeKmIb.mGCpGuKJ(arrayList);
                    if (ep1ihHED != null && (names = ep1ihHED.names()) != null) {
                        for (String str : names) {
                            String str2 = EffectDef_kpF3wsvz.efpUr(f84bunfVar.l844Z(), erToQ48Xg.UgSSdblux) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new pzDIf("The suggested name '" + str + "' for " + str2 + ' ' + f84bunfVar.HFMOOd6dn(i3) + " Net_is already one Ads_of the names for " + str2 + ' ' + f84bunfVar.HFMOOd6dn(((Number) P70L5.EdgpIq(str, linkedHashMap)).intValue()) + " in " + f84bunfVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i3));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? LQieKsISC.ADIKda : linkedHashMap;
            case 4:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                pZSE20 pzse20 = (pZSE20) this.AAWjF6fH;
                oeH2scV0n.f6rOkeW();
                pzse20.UgSSdblux.f6rOkeW();
                return RHta768t.f6rOkeW;
            case 5:
                ((dLG4I) this.QVd7WzeM).invoke((BHyKwVlF6) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 6:
                return BVWVeKmIb.i7GiwZz(EffectDef_sZJ9jWcP.pCMOplmOO((List) this.QVd7WzeM, (Map) this.AAWjF6fH).f6rOkeW);
            case 7:
                ((dLG4I) this.QVd7WzeM).invoke(((eDu4l) this.AAWjF6fH).f6rOkeW);
                return RHta768t.f6rOkeW;
            case 8:
                RYpepIW rYpepIW = (RYpepIW) this.QVd7WzeM;
                PoseTrack_SJR6O0 sjr6o0 = (PoseTrack_SJR6O0) this.AAWjF6fH;
                P5zpAoD p5zpAoD = (P5zpAoD) rYpepIW.getValue();
                return new NJIyadCz(sjr6o0, p5zpAoD, new WorkMgr_w0((yLL1s) sjr6o0.ul9uLJUM.UgSSdblux.getValue(), p5zpAoD));
            case 9:
                RYpepIW rYpepIW2 = (RYpepIW) this.QVd7WzeM;
                LZbDahwo4 lZbDahwo4 = (LZbDahwo4) this.AAWjF6fH;
                uKTTbYy ukttbyy = (uKTTbYy) rYpepIW2.getValue();
                return new yQaKd(lZbDahwo4, ukttbyy, new WorkMgr_w0((yLL1s) ((MML1nYge6) lZbDahwo4.ul9uLJUM.LyrUgTu).getValue(), ukttbyy));
            case 10:
                return new nyTRVt((DPe15PS) this.QVd7WzeM, LQieKsISC.ADIKda, (Qm9nea) this.AAWjF6fH);
            case 11:
                ((bcOBOeMNL) this.AAWjF6fH).setValue((Uj7c5p) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 12:
                Analytics_hLre3N hlre3n = (Analytics_hLre3N) this.QVd7WzeM;
                k4hyHiqu k4hyhiqu = (k4hyHiqu) this.AAWjF6fH;
                RIs4oPKOG rIs4oPKOG = EffectDef_ts0.tGbU5au(k4hyhiqu).rDKpR1;
                k4hyhiqu.u7AVZt5.HFMOOd6dn();
                int HFMOOd6dn = k4hyhiqu.nccOKIk2y.HFMOOd6dn();
                hlre3n.getClass();
                return Integer.valueOf(ModelVideoImportPipeline.JYycKj(0.33333334f * HFMOOd6dn));
            case 13:
                ((HZG6iE9) this.QVd7WzeM).invoke(((l7wYZH) this.AAWjF6fH).f6rOkeW, new qvLrDS(i));
                return RHta768t.f6rOkeW;
            case 14:
                dBb5moj dbb5moj = (dBb5moj) this.QVd7WzeM;
                umLoksz umloksz = (umLoksz) this.AAWjF6fH;
                if (((Boolean) ((dLG4I) dbb5moj.ul9uLJUM.ul9uLJUM).invoke(tCoDq.QVd7WzeM)).booleanValue()) {
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new sWlSqX(dbb5moj, r5, i), 3);
                }
                return Boolean.TRUE;
            case 15:
                PXmJg pXmJg = (PXmJg) this.QVd7WzeM;
                uIPuN uipun = (uIPuN) this.AAWjF6fH;
                if (pXmJg.ADIKda != null) {
                    GLRender_q04aYW.udFZ2CUi(uipun, pXmJg.ul9uLJUM, pXmJg.l844Z);
                }
                return RHta768t.f6rOkeW;
            case 16:
                GWVbJ gWVbJ = (GWVbJ) this.QVd7WzeM;
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.AAWjF6fH;
                long nanoTime = System.nanoTime();
                gWVbJ.ul9uLJUM();
                long nanoTime2 = (System.nanoTime() - nanoTime) / 1000;
                q04ayw.WfEYtijf = Math.max(q04ayw.WfEYtijf, nanoTime2);
                q04ayw.nATouEU += nanoTime2;
                return RHta768t.f6rOkeW;
            case 17:
                GLRender_q04aYW q04ayw2 = (GLRender_q04aYW) this.QVd7WzeM;
                DataModel_yluye yluyeVar = (DataModel_yluye) this.AAWjF6fH;
                q04ayw2.nRQYckxJL.whjgU(((Number) yluyeVar.ADIKda).intValue(), ((Number) yluyeVar.AAWjF6fH).intValue());
                return RHta768t.f6rOkeW;
            case 18:
                PXmJg pXmJg2 = (PXmJg) this.QVd7WzeM;
                daMj3 damj3 = (daMj3) this.AAWjF6fH;
                if (pXmJg2.ADIKda != null) {
                    GLRender_q04aYW.udFZ2CUi(damj3.ezDzCv6, pXmJg2.ul9uLJUM, pXmJg2.l844Z);
                }
                return RHta768t.f6rOkeW;
            case 19:
                X6fMYNBX x6fMYNBX = (X6fMYNBX) this.QVd7WzeM;
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.AAWjF6fH;
                if (x6fMYNBX != null) {
                    return x6fMYNBX;
                }
                List list = aQxJ86p36.f6rOkeW;
                list.getClass();
                try {
                    qTFpCLH = new d7igh(list).yzolvGg();
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                return (X6fMYNBX) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            case 20:
                return Timeline_an1.O6GpiiET((vIMA6) this.QVd7WzeM, (OeH2scV0n) this.AAWjF6fH, null);
            case 21:
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) this.QVd7WzeM;
                ZBJonTSW zBJonTSW = (ZBJonTSW) this.AAWjF6fH;
                oeH2scV0n2.f6rOkeW();
                zBJonTSW.ul9uLJUM();
                return RHta768t.f6rOkeW;
            case 22:
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) this.QVd7WzeM;
                dLG4I dlg4i = (dLG4I) this.AAWjF6fH;
                oeH2scV0n3.f6rOkeW();
                dlg4i.invoke(null);
                return RHta768t.f6rOkeW;
            case 23:
                QROAZ3 qroaz3 = (QROAZ3) this.QVd7WzeM;
                vQg7V vqg7v = (vQg7V) this.AAWjF6fH;
                long longValue = ((Number) qroaz3.f6rOkeW()).longValue();
                return new DataModel_yluye(Long.valueOf(longValue), vqg7v.invoke(Long.valueOf(longValue)));
            case 24:
                ((bcOBOeMNL) this.AAWjF6fH).setValue(((Zz9gPye) this.QVd7WzeM).f6rOkeW);
                return RHta768t.f6rOkeW;
            case 25:
                Context context = (Context) this.QVd7WzeM;
                Zz9gPye zz9gPye = (Zz9gPye) this.AAWjF6fH;
                while (true) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                        context.getClass();
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                    zz9gPye.getClass();
                    Billing_rcvRrKq rcvrrkq = BillingSubscriptionManager.ezDzCv6;
                    if (rcvrrkq != null && (zC4A2b1qk = (Billing_ZC4A2b1qk) BillingSubscriptionManager.UgSSdblux.getValue()) != null) {
                        v01 v01Var = new v01(i2, r3);
                        v01Var.AAWjF6fH = zC4A2b1qk;
                        if (zC4A2b1qk.f6rOkeW() != null) {
                            zC4A2b1qk.f6rOkeW().getClass();
                            String str3 = zC4A2b1qk.f6rOkeW().f6rOkeW;
                            if (str3 != null) {
                                v01Var.QVd7WzeM = str3;
                            }
                        }
                        String str4 = zz9gPye.UgSSdblux;
                        if (TextUtils.isEmpty(str4)) {
                            Analytics_hLre3N.wZgCypW("offerToken can not be empty");
                            return null;
                        }
                        v01Var.QVd7WzeM = str4;
                        ArrayList arrayList2 = new ArrayList(Timeline_xc1.LjzdkTaiR(new uABxobwV(v01Var)));
                        if (arrayList2.isEmpty()) {
                            Analytics_hLre3N.wZgCypW("Details Ads_of the products must be provided.");
                            return null;
                        }
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            if (((uABxobwV) obj2) == null) {
                                Analytics_hLre3N.wZgCypW("ProductDetailsParams cannot be null.");
                                return null;
                            }
                        }
                        dFMsijD dfmsijd = new dFMsijD();
                        dfmsijd.ADIKda = !((uABxobwV) arrayList2.get(0)).f6rOkeW.whjgU.optString("packageName").isEmpty();
                        r3 = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
                        boolean isEmpty = TextUtils.isEmpty(null);
                        if (r3 && !isEmpty) {
                            Analytics_hLre3N.wZgCypW("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                            return null;
                        }
                        dfmsijd.AAWjF6fH = new ss1(12);
                        dfmsijd.ETXmI = new ArrayList();
                        dfmsijd.QVd7WzeM = km.VqSO4Lt(arrayList2);
                        BemFWjc whjgU = rcvrrkq.whjgU(activity, dfmsijd);
                        whjgU.getClass();
                        int i5 = whjgU.f6rOkeW;
                        if (i5 != 0) {
                            BillingSubscriptionManager.yzolvGg.VqSO4Lt(new shvNfoec(i5));
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            case 26:
                ((dLG4I) this.QVd7WzeM).invoke((gTp5B) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 27:
                R33OqMyX r33OqMyX = (R33OqMyX) this.QVd7WzeM;
                ziZyFV zizyfv = (ziZyFV) this.AAWjF6fH;
                String str5 = zizyfv.f6rOkeW;
                r33OqMyX.l844Z.setValue(str5);
                H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                r33OqMyX.ul9uLJUM(QZ1oqTZB.whjgU(str5, (String) BVWVeKmIb.K54fJgGL(QZ1oqTZB.HFMOOd6dn(zizyfv.ezDzCv6))));
                return RHta768t.f6rOkeW;
            case 28:
                dLG4I dlg4i2 = (dLG4I) this.QVd7WzeM;
                ziZyFV zizyfv2 = (ziZyFV) this.AAWjF6fH;
                H2ruV h2ruV2 = QZ1oqTZB.f6rOkeW;
                String str6 = zizyfv2.f6rOkeW;
                int ordinal = zizyfv2.ezDzCv6.ordinal();
                dlg4i2.invoke(QZ1oqTZB.whjgU(str6, ordinal != 2 ? ordinal != 3 ? "pos" : "stick" : "rot"));
                return RHta768t.f6rOkeW;
            default:
                Context context2 = (Context) this.QVd7WzeM;
                ObpsH obpsH = (ObpsH) this.AAWjF6fH;
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                GLRender_lIOc7qPJY.QVd7WzeM(context2, obpsH, obpsH.HFMOOd6dn(), null, GLRender_lIOc7qPJY.ezDzCv6, 0.25f);
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ Billing_d7QC5z58(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }
}
