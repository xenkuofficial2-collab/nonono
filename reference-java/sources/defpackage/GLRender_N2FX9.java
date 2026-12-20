package defpackage;

import android.opengl.GLES20;
import android.os.Bundle;
import android.view.Window;
import android.view.inputmethod.BaseInputConnection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_N2FX9 implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_N2FX9(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object qTFpCLH;
        DataModel_yluye yluyeVar;
        VFweMa vFweMa;
        Neb3bh LjzdkTaiR;
        int i = this.ADIKda;
        int i2 = 0;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                Window window = (Window) obj;
                if (window != null) {
                    window.setDimAmount(TimelineKeyframeEngine.ezDzCv6);
                    window.clearFlags(2);
                    window.setSoftInputMode(16);
                }
                return RHta768t.f6rOkeW;
            case 1:
                return new BaseInputConnection(((UI_oObl24) obj).f6rOkeW, false);
            case 2:
                k4hyHiqu k4hyhiqu = (k4hyHiqu) obj;
                if (k4hyhiqu.u7AVZt5.HFMOOd6dn() <= k4hyhiqu.nccOKIk2y.HFMOOd6dn()) {
                    return null;
                }
                ((whfHucR9) k4hyhiqu.JDp16.getValue()).getClass();
                return Float.valueOf(k4hyhiqu.tDwmhV29() + r1.HFMOOd6dn());
            case 3:
                return Boolean.valueOf(((BRbRmh4) obj).QVd7WzeM);
            case 4:
                ((PoseTrack_ILRvN) obj).ETXmI.f6rOkeW();
                return RHta768t.f6rOkeW;
            case 5:
                byte[] bArr = ((N0EFTfx) obj).f6rOkeW;
                int i3 = 0;
                for (byte Ads_b : bArr) {
                    if ((Ads_b & 255) < 128) {
                        i3++;
                    }
                }
                return Boolean.valueOf(i3 > bArr.length / Context.VERSION_ES6);
            case 6:
                ct5DDcp ct5ddcp = (ct5DDcp) obj;
                return Graphics_yhKfRoIU.DeqBrqJkz(ct5ddcp.f6rOkeW, ct5ddcp.whjgU);
            case 7:
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, ((LPY1tlpd) obj).f6rOkeW);
                GLES20.glTexParameteri(3553, 10241, 9728);
                GLES20.glTexParameteri(3553, 10240, 9728);
                return RHta768t.f6rOkeW;
            case 8:
                ((GWVbJ) obj).ul9uLJUM();
                return RHta768t.f6rOkeW;
            case 9:
                F6ohoFf f6ohoFf = (F6ohoFf) ((Ads_VXsn68o) obj).AAWjF6fH;
                f6ohoFf.getClass();
                CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
                wCoRN wcorn = f6ohoFf.f6rOkeW;
                int[] iArr = (int[]) wcorn.ETXmI;
                int length = iArr.length;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    String str = ((String[]) wcorn.qLct9R1Ik)[i4];
                    if (str != null) {
                        try {
                            qTFpCLH = Timeline_t78RT.LjzdkTaiR(i4, (float[]) wcorn.wZgCypW);
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        tCN3uD tcn3ud = (tCN3uD) qTFpCLH;
                        if (tcn3ud != null) {
                        }
                    }
                    i2++;
                }
                return cg2ol92z7.whjgU();
            case 10:
                VLibvLcJ vLibvLcJ = (VLibvLcJ) obj;
                gUgBW1mY gugbw1my = vLibvLcJ.HFMOOd6dn;
                while (true) {
                    LinkedHashMap linkedHashMap = vLibvLcJ.ADIKda;
                    LinkedHashMap linkedHashMap2 = vLibvLcJ.pCMOplmOO;
                    gugbw1my.DeqBrqJkz();
                    try {
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        Object fOimT = BVWVeKmIb.fOimT(keySet);
                        if (fOimT == null) {
                            vLibvLcJ.ETXmI = false;
                            vLibvLcJ.yzolvGg = null;
                            yluyeVar = null;
                        } else {
                            vLibvLcJ.yzolvGg = fOimT;
                            Object remove = linkedHashMap.remove(fOimT);
                            remove.getClass();
                            yluyeVar = new DataModel_yluye(fOimT, ((DataModel_yluye) remove).AAWjF6fH);
                        }
                        if (yluyeVar == null) {
                            return RHta768t.f6rOkeW;
                        }
                        try {
                            vFweMa = (VFweMa) ((OeH2scV0n) yluyeVar.AAWjF6fH).f6rOkeW();
                        } catch (Exception e) {
                            vFweMa = new VFweMa(null, null, 0L, 0, e, 15);
                        }
                        gugbw1my.DeqBrqJkz();
                        try {
                            VFweMa vFweMa2 = (VFweMa) linkedHashMap2.put(yluyeVar.ADIKda, vFweMa);
                            if (vFweMa2 != null) {
                                vLibvLcJ.LyrUgTu -= vFweMa2.ezDzCv6;
                            }
                            vLibvLcJ.LyrUgTu += vFweMa.ezDzCv6;
                            while (linkedHashMap2.size() > 1 && (linkedHashMap2.size() > vLibvLcJ.ezDzCv6 || vLibvLcJ.LyrUgTu > vLibvLcJ.whjgU)) {
                                long j = vLibvLcJ.LyrUgTu;
                                Set keySet2 = linkedHashMap2.keySet();
                                keySet2.getClass();
                                Object remove2 = linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(keySet2));
                                remove2.getClass();
                                vLibvLcJ.LyrUgTu = j - ((VFweMa) remove2).ezDzCv6;
                            }
                            vLibvLcJ.yzolvGg = null;
                            gugbw1my.A05T2PMh();
                            vLibvLcJ.ul9uLJUM.f6rOkeW();
                        } finally {
                        }
                    } finally {
                        gugbw1my.A05T2PMh();
                    }
                }
            case 11:
                ((gmEdy1) obj).f6rOkeW(null);
                return RHta768t.f6rOkeW;
            case 12:
                HashMap hashMap = new HashMap();
                wCoRN wcorn2 = ((GIicG) obj).whjgU;
                int[] iArr2 = (int[]) wcorn2.ETXmI;
                int length2 = iArr2.length;
                while (i2 < length2) {
                    int i5 = iArr2[i2];
                    String str2 = ((String[]) wcorn2.qLct9R1Ik)[i5];
                    if (str2 != null) {
                    }
                    i2++;
                }
                return hashMap;
            case 13:
                return (ywhgh) HE9oo0.f6rOkeW(((A9rhusi3U) obj).l844Z());
            case 14:
                GrIF41zF grIF41zF = (GrIF41zF) obj;
                return Boolean.valueOf(EffectDef_kpF3wsvz.efpUr(grIF41zF.whjgU.getValue(), grIF41zF.ezDzCv6.getValue()) && !((Boolean) grIF41zF.f6rOkeW.getValue()).booleanValue());
            case 15:
                return new zoc2E(AudioDecodeAAC_Merged.Nz1TwXGk(24.0f, 16.0f, ((yNGkBR) obj).f6rOkeW()));
            case 16:
                ((uw7CYgKW) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
            case 17:
                PoseTrack_FyL4l fyL4l = (PoseTrack_FyL4l) obj;
                synchronized (fyL4l.whjgU) {
                    LjzdkTaiR = fyL4l.LjzdkTaiR();
                    if (((a8tcdL) fyL4l.rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) <= 0) {
                        Throwable th2 = fyL4l.ul9uLJUM;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th2);
                        throw cancellationException;
                    }
                }
                if (LjzdkTaiR != null) {
                    ((PoseTrack_fPHcPXCO) LjzdkTaiR).resumeWith(RHta768t.f6rOkeW);
                }
                return RHta768t.f6rOkeW;
            case 18:
                ((DataModel_TXEfk3) obj).ADIKda = true;
                return RHta768t.f6rOkeW;
            case 19:
                XaeDjnlqw xaeDjnlqw = (XaeDjnlqw) obj;
                int i6 = xaeDjnlqw.f6rOkeW;
                int i7 = xaeDjnlqw.whjgU;
                int Ads_i8 = i6 * i7;
                float[] fArr = new float[Ads_i8];
                while (i2 < Ads_i8) {
                    int UI_i9 = xaeDjnlqw.ezDzCv6[i2];
                    fArr[i2] = x81uH1X.efpUr(UI_i9 & 255, 0.114f, (((UI_i9 >> 8) & 255) * 0.587f) + (((UI_i9 >> 16) & 255) * 0.299f), 255.0f);
                    i2++;
                }
                return new QaVInR(i6, i7, fArr);
            case 20:
                return (PtqBrJ) obj;
            case 21:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                ((HCQru4) obj).UhKhm3qDn(rHta768t);
                return rHta768t;
            case 22:
                na0xY48 na0xy48 = (na0xY48) obj;
                LpfG0 lpfG0 = na0xy48.ADIKda;
                Object obj2 = na0xy48.ETXmI;
                if (obj2 != null) {
                    return lpfG0.l844Z(na0xy48, obj2);
                }
                Analytics_hLre3N.wZgCypW("Value should be initialized");
                return null;
            case 23:
                Bundle YjE2wtb2 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
                ((GGOyJa) obj).AAWjF6fH.HFMOOd6dn(YjE2wtb2);
                if (YjE2wtb2.isEmpty()) {
                    return null;
                }
                return YjE2wtb2;
            case 24:
                bjqj4mf bjqj4mfVar = (bjqj4mf) obj;
                bjqj4mfVar.HFMOOd6dn().f6rOkeW(new h7H2UATz6(i2, bjqj4mfVar));
                return RHta768t.f6rOkeW;
            case 25:
                return Boolean.valueOf(((PoseTrack_LdR6VJ) obj).v1apS);
            case 26:
                IoanmKr ioanmKr = (IoanmKr) obj;
                cywOSi90 cywosi90 = (cywOSi90) GLRender_Nah0nt.u7AVZt5(ioanmKr, PIkosALTu.f6rOkeW);
                ioanmKr.Nz1TwXGk = cywosi90;
                ioanmKr.IexGxNR = cywosi90 != null ? new UI_VipWXoCM(cywosi90.f6rOkeW, cywosi90.whjgU, cywosi90.ezDzCv6, cywosi90.ul9uLJUM) : null;
                return RHta768t.f6rOkeW;
            case 27:
                return obj;
            case 28:
                LvvU5ceul lvvU5ceul = (LvvU5ceul) obj;
                DataModel_V5wTnZ v5wTnZ = lvvU5ceul.QVd7WzeM;
                if (((gGXc3OEx) v5wTnZ.getValue()).f6rOkeW == 9205357640488583168L || gGXc3OEx.ezDzCv6(((gGXc3OEx) v5wTnZ.getValue()).f6rOkeW)) {
                    return null;
                }
                return lvvU5ceul.ADIKda.whjgU(((gGXc3OEx) v5wTnZ.getValue()).f6rOkeW);
            default:
                return ((dBb5moj) obj).ezDzCv6;
        }
    }
}
