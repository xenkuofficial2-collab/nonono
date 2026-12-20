package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public final class UylqocfV extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UylqocfV(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        switch (i) {
            case 0:
                UylqocfV uylqocfV = new UylqocfV((zLHhCh0Gf) obj5, (S5IhT) obj4, (Ws0Rd) obj3, (GLRender_Liogb) obj2, skjdi, 0);
                uylqocfV.AAWjF6fH = obj;
                return uylqocfV;
            case 1:
                UylqocfV uylqocfV2 = new UylqocfV((VyuNBw) obj5, (PoseTrack_gUo9vfan) obj4, (Float) obj3, (List) obj2, skjdi, 1);
                uylqocfV2.AAWjF6fH = obj;
                return uylqocfV2;
            case 2:
                UylqocfV uylqocfV3 = new UylqocfV((Context) obj5, (String) obj4, (List) obj3, (AQxJ86p36) obj2, skjdi, 2);
                uylqocfV3.AAWjF6fH = obj;
                return uylqocfV3;
            case 3:
                return new UylqocfV((A77b6Fzh) this.AAWjF6fH, (Model3D_eCfmV) obj5, (MLInfer_qojzka) obj4, (oc864eBag) obj3, (tVNqZI) obj2, skjdi, 3);
            case 4:
                return new UylqocfV((PoseTrack_gUo9vfan) this.AAWjF6fH, (Float) obj5, (AQxJ86p36) obj4, (VyuNBw) obj3, (dLG4I) obj2, skjdi, 4);
            case 5:
                UylqocfV uylqocfV4 = new UylqocfV((VyuNBw) obj5, (Model3D_eCfmV) obj4, (String) obj3, (String) obj2, skjdi, 5);
                uylqocfV4.AAWjF6fH = obj;
                return uylqocfV4;
            case 6:
                UylqocfV uylqocfV5 = new UylqocfV((Model3D_eCfmV) obj5, (PoseTrack_YF7Lw) obj4, (AQxJ86p36) obj3, (VyuNBw) obj2, skjdi, 6);
                uylqocfV5.AAWjF6fH = obj;
                return uylqocfV5;
            case 7:
                return new UylqocfV((ziZyFV) this.AAWjF6fH, (PoseTrack_gUo9vfan) obj5, (Float) obj4, (AQxJ86p36) obj3, (VyuNBw) obj2, skjdi, 7);
            case 8:
                return new UylqocfV((Context) this.AAWjF6fH, (String) obj5, (x1tKun) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 8);
            case 9:
                UylqocfV uylqocfV6 = new UylqocfV((VyuNBw) obj5, (PoseTrack_gUo9vfan) obj4, (AQxJ86p36) obj3, (ROs9uS2J) obj2, skjdi, 9);
                uylqocfV6.AAWjF6fH = obj;
                return uylqocfV6;
            case 10:
                UylqocfV uylqocfV7 = new UylqocfV((yA6ynq) obj5, (DataModel_EyVXRY) obj4, (float[]) obj3, (utsFAYc) obj2, skjdi, 10);
                uylqocfV7.AAWjF6fH = obj;
                return uylqocfV7;
            default:
                return new UylqocfV((Long) this.AAWjF6fH, (wrznDVW) obj5, (l7wYZH) obj4, (EXaioM) obj3, (k2Ltq) obj2, skjdi, 11);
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
        return ((UylqocfV) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0184, code lost:
    
        if (r5 != null) goto L72;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0897 A[Catch: all -> 0x089c, TryCatch #6 {all -> 0x089c, blocks: (B:365:0x088b, B:367:0x0897, B:368:0x089e, B:370:0x08a6), top: B:364:0x088b }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x08a6 A[Catch: all -> 0x089c, TRY_LEAVE, TryCatch #6 {all -> 0x089c, blocks: (B:365:0x088b, B:367:0x0897, B:368:0x089e, B:370:0x08a6), top: B:364:0x088b }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x08e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0819 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x087b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        int i;
        Object qTFpCLH4;
        ziZyFV zizyfv;
        CharSequence charSequence;
        Object qTFpCLH5;
        String str;
        Object qTFpCLH6;
        Object qTFpCLH7;
        Context context;
        String str2;
        File file;
        Timeline_lEaEuxc f5vhpaul;
        Object qTFpCLH8;
        Object qTFpCLH9;
        DataModel_yluye yluyeVar3;
        cOQBi coqbi;
        Tx97RK8 efpUr;
        float[] copyOf;
        ib3rYY ib3ryy;
        int[] iArr;
        byte[] bArr;
        int i2;
        k2Ltq k2ltq;
        int i3 = this.ADIKda;
        int i4 = 7;
        WewPgth wewPgth = WewPgth.yzolvGg;
        Object obj2 = this.yzolvGg;
        Object obj3 = this.ETXmI;
        Object obj4 = this.QVd7WzeM;
        float[] fArr = null;
        Object obj5 = this.LyrUgTu;
        switch (i3) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                umLoksz umloksz = (umLoksz) this.AAWjF6fH;
                zLHhCh0Gf zlhhch0gf = (zLHhCh0Gf) obj4;
                Skjdi skjdi = null;
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new WorkMgr_AkL4EL2G4(zlhhch0gf, (S5IhT) obj3, (Ws0Rd) obj2, skjdi, 7), 3);
                return EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new YxwFqnhGZ(zlhhch0gf, (GLRender_Liogb) obj5, skjdi, i4), 3);
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    qTFpCLH = ((VyuNBw) obj4).ADIKda((PoseTrack_gUo9vfan) obj3, (Float) obj2, (List) obj5, false);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    qTFpCLH2 = Boolean.valueOf(Graphics_yhKfRoIU.VqSO4Lt.Wfzx5PyIL((Context) obj4, (String) obj3, (List) obj2, (AQxJ86p36) obj5));
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                return qTFpCLH2 instanceof DataModel_QTFpCLH ? Boolean.FALSE : qTFpCLH2;
            case 3:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return ((A77b6Fzh) this.AAWjF6fH).ezDzCv6(((Model3D_eCfmV) obj4).ul9uLJUM, (MLInfer_qojzka) obj3, (oc864eBag) obj2, new Yuw8yeiD(1, getContext()), new UYBIk((tVNqZI) obj5, 0));
            case 4:
                UI_s6jImW7A.rGxYDgGQl(obj);
                DataModel_eQlr9C eqlr9c = UIZMtGUH.f6rOkeW;
                PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.AAWjF6fH;
                Float f = (Float) obj4;
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj3;
                VyuNBw vyuNBw = (VyuNBw) obj2;
                dLG4I dlg4i = (dLG4I) obj5;
                guo9vfan.getClass();
                aQxJ86p36.getClass();
                vyuNBw.getClass();
                dlg4i.getClass();
                X6fMYNBX whjgU = aQxJ86p36.whjgU();
                if (whjgU != null) {
                    QYVbb qYVbb = whjgU.l844Z;
                    QYVbb qYVbb2 = whjgU.UgSSdblux;
                    String str3 = whjgU.ul9uLJUM;
                    MLInfer_uJAF4F ujaf4f = new MLInfer_uJAF4F(guo9vfan, f, aQxJ86p36, vyuNBw);
                    try {
                        qTFpCLH3 = ujaf4f.UgSSdblux();
                    } catch (Throwable th3) {
                        qTFpCLH3 = new DataModel_QTFpCLH(th3);
                    }
                    if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                        qTFpCLH3 = null;
                    }
                    if (qTFpCLH3 != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = PjvpeHV.AAWjF6fH.iterator();
                        while (it.hasNext()) {
                            PjvpeHV pjvpeHV = (PjvpeHV) it.next();
                            int ordinal = pjvpeHV.ordinal();
                            WewPgth wewPgth2 = WewPgth.AAWjF6fH;
                            switch (ordinal) {
                                case 0:
                                    yluyeVar = new DataModel_yluye(wewPgth2, qYVbb.ul9uLJUM);
                                    yluyeVar2 = yluyeVar;
                                    WewPgth wewPgth3 = (WewPgth) yluyeVar2.ADIKda;
                                    String str4 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                        case 0:
                                        case 2:
                                            i = 1;
                                            try {
                                                charSequence = (CharSequence) dlg4i.invoke(pjvpeHV);
                                                if (FrFCZD.M2b6zB(charSequence)) {
                                                    charSequence = pjvpeHV.name();
                                                }
                                                ziZyFV ul9uLJUM = ujaf4f.ul9uLJUM(wewPgth3, str4, (String) charSequence);
                                                qTFpCLH4 = ul9uLJUM == null ? ziZyFV.f6rOkeW(ul9uLJUM, null, null, null, null, i, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262111) : null;
                                            } catch (Throwable th4) {
                                                qTFpCLH4 = new DataModel_QTFpCLH(th4);
                                            }
                                            if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                                qTFpCLH4 = null;
                                            }
                                            zizyfv = (ziZyFV) qTFpCLH4;
                                            if (zizyfv == null) {
                                                arrayList.add(zizyfv);
                                            }
                                        case 1:
                                        case 3:
                                            i = 2;
                                            charSequence = (CharSequence) dlg4i.invoke(pjvpeHV);
                                            if (FrFCZD.M2b6zB(charSequence)) {
                                            }
                                            ziZyFV ul9uLJUM2 = ujaf4f.ul9uLJUM(wewPgth3, str4, (String) charSequence);
                                            if (ul9uLJUM2 == null) {
                                            }
                                            if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                            }
                                            zizyfv = (ziZyFV) qTFpCLH4;
                                            if (zizyfv == null) {
                                            }
                                            break;
                                        case 4:
                                            i = 7;
                                            charSequence = (CharSequence) dlg4i.invoke(pjvpeHV);
                                            if (FrFCZD.M2b6zB(charSequence)) {
                                            }
                                            ziZyFV ul9uLJUM22 = ujaf4f.ul9uLJUM(wewPgth3, str4, (String) charSequence);
                                            if (ul9uLJUM22 == null) {
                                            }
                                            if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                            }
                                            zizyfv = (ziZyFV) qTFpCLH4;
                                            if (zizyfv == null) {
                                            }
                                            break;
                                        case 5:
                                        case 6:
                                            i = 4;
                                            charSequence = (CharSequence) dlg4i.invoke(pjvpeHV);
                                            if (FrFCZD.M2b6zB(charSequence)) {
                                            }
                                            ziZyFV ul9uLJUM222 = ujaf4f.ul9uLJUM(wewPgth3, str4, (String) charSequence);
                                            if (ul9uLJUM222 == null) {
                                            }
                                            if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                            }
                                            zizyfv = (ziZyFV) qTFpCLH4;
                                            if (zizyfv == null) {
                                            }
                                            break;
                                        default:
                                            Analytics_hLre3N.ADIKda();
                                            break;
                                    }
                                case 1:
                                    yluyeVar = new DataModel_yluye(wewPgth2, qYVbb2.ul9uLJUM);
                                    yluyeVar2 = yluyeVar;
                                    WewPgth wewPgth32 = (WewPgth) yluyeVar2.ADIKda;
                                    String str42 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                case 2:
                                    yluyeVar = new DataModel_yluye(wewPgth2, qYVbb.HFMOOd6dn);
                                    yluyeVar2 = yluyeVar;
                                    WewPgth wewPgth322 = (WewPgth) yluyeVar2.ADIKda;
                                    String str422 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                case 3:
                                    yluyeVar = new DataModel_yluye(wewPgth2, qYVbb2.HFMOOd6dn);
                                    yluyeVar2 = yluyeVar;
                                    WewPgth wewPgth3222 = (WewPgth) yluyeVar2.ADIKda;
                                    String str4222 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                case 4:
                                    yluyeVar2 = new DataModel_yluye(WewPgth.ADIKda, whjgU.f6rOkeW);
                                    WewPgth wewPgth32222 = (WewPgth) yluyeVar2.ADIKda;
                                    String str42222 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                case 5:
                                    yluyeVar2 = new DataModel_yluye(wewPgth, str3);
                                    WewPgth wewPgth322222 = (WewPgth) yluyeVar2.ADIKda;
                                    String str422222 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                case 6:
                                    yluyeVar2 = new DataModel_yluye(WewPgth.ETXmI, str3);
                                    WewPgth wewPgth3222222 = (WewPgth) yluyeVar2.ADIKda;
                                    String str4222222 = (String) yluyeVar2.AAWjF6fH;
                                    switch (pjvpeHV.ordinal()) {
                                    }
                                default:
                                    Analytics_hLre3N.ADIKda();
                                    break;
                            }
                        }
                        return arrayList;
                    }
                }
                return null;
            case 5:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj3;
                String str5 = (String) obj2;
                try {
                    qTFpCLH5 = ((VyuNBw) obj4).pCMOplmOO(ecfmv.ICM9sxe(), str5, (String) obj5, ecfmv.u7AVZt5(str5));
                } catch (Throwable th5) {
                    qTFpCLH5 = new DataModel_QTFpCLH(th5);
                }
                if (qTFpCLH5 instanceof DataModel_QTFpCLH) {
                    qTFpCLH5 = null;
                }
                H2ruV h2ruV = (H2ruV) qTFpCLH5;
                if (h2ruV != null) {
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new Float(h2ruV.f6rOkeW), new Float(h2ruV.whjgU), new Float(h2ruV.ezDzCv6));
                    if (!w1oFEcp8.isEmpty()) {
                        Iterator it2 = w1oFEcp8.iterator();
                        while (it2.hasNext()) {
                            if (Math.abs(((Number) it2.next()).floatValue()) <= Float.MAX_VALUE) {
                            }
                        }
                    }
                    return h2ruV;
                }
                return null;
            case 6:
                UI_s6jImW7A.rGxYDgGQl(obj);
                PoseTrack_gUo9vfan ICM9sxe = ((Model3D_eCfmV) obj4).ICM9sxe();
                List<PoseTrack_Xt3f2> list = ((PoseTrack_YF7Lw) obj3).UgSSdblux;
                AQxJ86p36 aQxJ86p362 = (AQxJ86p36) obj2;
                VyuNBw vyuNBw2 = (VyuNBw) obj5;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (PoseTrack_Xt3f2 xt3f2 : list) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : xt3f2.whjgU.entrySet()) {
                        String str6 = (String) entry.getKey();
                        H2ruV h2ruV2 = (H2ruV) entry.getValue();
                        Ary37 ary37 = (Ary37) aQxJ86p362.whjgU.get(str6);
                        if (ary37 == null || (str = ary37.l844Z) == null) {
                            str = str6;
                        }
                        try {
                            qTFpCLH6 = vyuNBw2.pCMOplmOO(ICM9sxe, str6, str, h2ruV2);
                        } catch (Throwable th6) {
                            qTFpCLH6 = new DataModel_QTFpCLH(th6);
                        }
                        if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                            qTFpCLH6 = null;
                        }
                        H2ruV h2ruV3 = (H2ruV) qTFpCLH6;
                        if (h2ruV3 != null) {
                            if (Math.abs(h2ruV3.f6rOkeW) > Float.MAX_VALUE || Math.abs(h2ruV3.whjgU) > Float.MAX_VALUE || Math.abs(h2ruV3.ezDzCv6) > Float.MAX_VALUE) {
                                h2ruV3 = null;
                            }
                            if (h2ruV3 != null) {
                                linkedHashMap.put(str, h2ruV3);
                            }
                        }
                    }
                    arrayList2.add(new PoseTrack_Xt3f2(xt3f2.f6rOkeW, linkedHashMap));
                }
                return arrayList2;
            case 7:
                UI_s6jImW7A.rGxYDgGQl(obj);
                DataModel_eQlr9C eqlr9c2 = UIZMtGUH.f6rOkeW;
                ziZyFV zizyfv2 = (ziZyFV) this.AAWjF6fH;
                PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) obj4;
                Float f2 = (Float) obj3;
                AQxJ86p36 aQxJ86p363 = (AQxJ86p36) obj2;
                VyuNBw vyuNBw3 = (VyuNBw) obj5;
                aQxJ86p363.getClass();
                vyuNBw3.getClass();
                try {
                    MLInfer_uJAF4F ujaf4f2 = new MLInfer_uJAF4F(guo9vfan2, f2, aQxJ86p363, vyuNBw3);
                    if (zizyfv2.ezDzCv6 == wewPgth) {
                        ujaf4f2 = ujaf4f2.whjgU(zizyfv2.ul9uLJUM);
                    }
                    qTFpCLH7 = ujaf4f2.AAWjF6fH(zizyfv2);
                } catch (Throwable th7) {
                    qTFpCLH7 = new DataModel_QTFpCLH(th7);
                }
                return (ziZyFV) (qTFpCLH7 instanceof DataModel_QTFpCLH ? null : qTFpCLH7);
            case 8:
                float f3 = 1.0f;
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context2 = (Context) this.AAWjF6fH;
                String str7 = (String) obj4;
                context2.getClass();
                File file2 = new File(context2.getCacheDir(), "packages");
                file2.mkdirs();
                File file3 = new File(file2, str7);
                AssetMgmt_lT3o2S3jQ lt3o2s3jq = AssetMgmt_lT3o2S3jQ.f6rOkeW;
                x1tKun x1tkun = (x1tKun) obj3;
                boolean booleanValue = ((Boolean) ((bcOBOeMNL) obj2).getValue()).booleanValue();
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                File filesDir = context2.getFilesDir();
                filesDir.getClass();
                String u7AVZt5 = Graphics_k91.u7AVZt5(context2, false);
                Context applicationContext = context2.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context2;
                }
                Resources resources = applicationContext.getResources();
                float f4 = resources.getDisplayMetrics().density * resources.getConfiguration().fontScale;
                String str8 = x1tkun.l844Z;
                String AAWjF6fH = AssetMgmt_lT3o2S3jQ.AAWjF6fH(filesDir, x1tkun, f4);
                if (AAWjF6fH == null) {
                    f5vhpaul = new f5vhPauL(lwH0w.ETXmI("Ads_no state file for ", str8));
                    context = context2;
                    str2 = str7;
                } else {
                    dLG4I f6rOkeW = AssetMgmt_lT3o2S3jQ.f6rOkeW(filesDir);
                    List nccOKIk2y = EffectDef_ahYTF0COw.nccOKIk2y(AAWjF6fH, f6rOkeW);
                    List nccOKIk2y2 = EffectDef_ahYTF0COw.nccOKIk2y(AAWjF6fH, new kBLQA7O(filesDir.getAbsolutePath(), 23));
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = nccOKIk2y2.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        Iterator it4 = it3;
                        if (!new File((String) next).isFile()) {
                            arrayList3.add(next);
                        }
                        it3 = it4;
                    }
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                    int size = arrayList3.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        arrayList4.add(new File((String) arrayList3.get(i5)).getName());
                        size = size;
                    }
                    HashSet hashSet = new HashSet();
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(nccOKIk2y, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                    Iterator it5 = nccOKIk2y.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        Iterator it6 = it5;
                        Context context3 = context2;
                        String name = new File((String) next2).getName();
                        String str9 = name;
                        String str10 = str7;
                        int i6 = 1;
                        while (!hashSet.add(str9)) {
                            name.getClass();
                            HashSet hashSet2 = hashSet;
                            String NrZbcH = FrFCZD.NrZbcH(name, '.', name);
                            bcOBOeMNL bcoboemnl2 = bcoboemnl;
                            String qKXwb9 = FrFCZD.qKXwb9(name, '.', "");
                            String str11 = name;
                            str9 = qKXwb9.length() == 0 ? H6OWkXZ5h.K9OlLG(NrZbcH, "_", i6) : NrZbcH + "_" + i6 + "." + qKXwb9;
                            i6++;
                            hashSet = hashSet2;
                            bcoboemnl = bcoboemnl2;
                            name = str11;
                        }
                        linkedHashMap2.put(next2, str9);
                        it5 = it6;
                        context2 = context3;
                        str7 = str10;
                    }
                    context = context2;
                    bcOBOeMNL bcoboemnl3 = bcoboemnl;
                    str2 = str7;
                    hXHJaQOv hxhjaqov = new hXHJaQOv(3, linkedHashMap2);
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    Object ul9uLJUM3 = new K6fzuJ(2, AAWjF6fH, false).ul9uLJUM();
                    if (!(ul9uLJUM3 instanceof Gs0LuPN)) {
                        throw new GWv0u("Value " + ul9uLJUM3 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM3.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
                    }
                    linkedHashMap3.putAll(((Gs0LuPN) ul9uLJUM3).f6rOkeW);
                    wMi0ucE wmi0uce = new wMi0ucE(new Graphics_EP5YqZ(f6rOkeW, 26, hxhjaqov), 3);
                    Gs0LuPN gs0LuPN = new Gs0LuPN();
                    for (String str12 : linkedHashMap3.keySet()) {
                        str12.getClass();
                        Object obj6 = linkedHashMap3.get(str12);
                        if (obj6 == null) {
                            throw new GWv0u("No value for ".concat(str12), 6);
                        }
                        gs0LuPN.v1apS(EffectDef_ahYTF0COw.vnhhF08tq(str12, obj6, wmi0uce), str12);
                    }
                    String gs0LuPN2 = gs0LuPN.toString();
                    File file4 = new File(filesDir, "fonts");
                    if (!file4.exists()) {
                        file4.mkdirs();
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    EffectDef_ahYTF0COw.Je7HgT(new Graphics_CemLrv(23, linkedHashSet), new Gs0LuPN(gs0LuPN2));
                    List ChGta = BVWVeKmIb.ChGta(linkedHashSet);
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(ChGta, 10));
                    Iterator it7 = ChGta.iterator();
                    while (it7.hasNext()) {
                        arrayList5.add(new File(file4, AssetMgmt_lT3o2S3jQ.QVd7WzeM((String) it7.next())));
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj7 = arrayList5.get(i7);
                        i7++;
                        if (((File) obj7).isFile()) {
                            arrayList6.add(obj7);
                        }
                    }
                    Map map = booleanValue ? linkedHashMap2 : LQieKsISC.ADIKda;
                    Iterator it8 = map.keySet().iterator();
                    long j = 0;
                    while (it8.hasNext()) {
                        j += new File((String) it8.next()).length();
                    }
                    if (j < 1) {
                        j = 1;
                    }
                    try {
                        File parentFile = file3.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        file = file3;
                        try {
                            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3), 8192));
                            try {
                                String HFMOOd6dn = AssetMgmt_lT3o2S3jQ.HFMOOd6dn(u7AVZt5, x1tkun, booleanValue, linkedHashMap2, arrayList4);
                                zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
                                Charset charset = ePEtAg9.f6rOkeW;
                                byte[] bytes = HFMOOd6dn.getBytes(charset);
                                bytes.getClass();
                                zipOutputStream.write(bytes);
                                zipOutputStream.closeEntry();
                                zipOutputStream.putNextEntry(new ZipEntry("project.json"));
                                byte[] bytes2 = gs0LuPN2.getBytes(charset);
                                bytes2.getClass();
                                zipOutputStream.write(bytes2);
                                zipOutputStream.closeEntry();
                                int size3 = arrayList6.size();
                                int Ads_i8 = 0;
                                while (Ads_i8 < size3) {
                                    Object obj8 = arrayList6.get(Ads_i8);
                                    Ads_i8++;
                                    File file5 = (File) obj8;
                                    AssetMgmt_lT3o2S3jQ.yzolvGg(zipOutputStream, "fonts/" + file5.getName(), file5);
                                }
                                File whjgU2 = mPlfdLu.whjgU(filesDir, str8);
                                if (!whjgU2.isFile()) {
                                    whjgU2 = null;
                                }
                                if (whjgU2 != null) {
                                    AssetMgmt_lT3o2S3jQ.yzolvGg(zipOutputStream, "thumbnail.jpg", whjgU2);
                                }
                                long j2 = 0;
                                for (Map.Entry entry2 : map.entrySet()) {
                                    String str13 = (String) entry2.getKey();
                                    String str14 = (String) entry2.getValue();
                                    File file6 = new File(str13);
                                    AssetMgmt_lT3o2S3jQ.LyrUgTu(zipOutputStream, "media/" + str14, file6);
                                    j2 += file6.length();
                                    bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                                    bcoboemnl4.setValue(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((float) j2) / ((float) j), TimelineKeyframeEngine.ezDzCv6, f3)));
                                    bcoboemnl3 = bcoboemnl4;
                                    f3 = 1.0f;
                                }
                                bcOBOeMNL bcoboemnl5 = bcoboemnl3;
                                zipOutputStream.close();
                                bcoboemnl5.setValue(Float.valueOf(1.0f));
                                f5vhpaul = new Gaz4hyoD7(file, file.length(), booleanValue, arrayList4);
                            } catch (Throwable th8) {
                                try {
                                    throw th8;
                                } catch (Throwable th9) {
                                    EffectDef_ts0.DeqBrqJkz(zipOutputStream, th8);
                                    throw th9;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            file.delete();
                            String message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            f5vhpaul = new f5vhPauL(message);
                            if (!(f5vhpaul instanceof f5vhPauL)) {
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        file = file3;
                    }
                }
                if (!(f5vhpaul instanceof f5vhPauL)) {
                    return ZgLS5IND.f6rOkeW;
                }
                if (!(f5vhpaul instanceof Gaz4hyoD7)) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                Gaz4hyoD7 gaz4hyoD7 = (Gaz4hyoD7) f5vhpaul;
                File file7 = gaz4hyoD7.VIhQS3;
                Context context4 = context;
                oxz33 vnhhF08tq = DepthMeshTextureRenderer.vnhhF08tq(context4, file7, str2, "application/octet-stream");
                return new HBA7lcXdz(vnhhF08tq != null ? vnhhF08tq.f6rOkeW : DepthMeshTextureRenderer.vm8bbaTX(context4, file7), vnhhF08tq != null ? vnhhF08tq.whjgU : null, gaz4hyoD7.Je7HgT, gaz4hyoD7.vm8bbaTX.size());
            case 9:
                UI_s6jImW7A.rGxYDgGQl(obj);
                AQxJ86p36 aQxJ86p364 = (AQxJ86p36) obj2;
                ROs9uS2J rOs9uS2J = (ROs9uS2J) obj5;
                try {
                    Map AAWjF6fH2 = ((VyuNBw) obj4).AAWjF6fH((PoseTrack_gUo9vfan) obj3);
                    if (AAWjF6fH2 != null) {
                        aQxJ86p364.getClass();
                        qTFpCLH8 = EffectDef_r20.rGxYDgGQl(aQxJ86p364, AAWjF6fH2, rOs9uS2J, XCwsb.ETXmI);
                    } else {
                        qTFpCLH8 = null;
                    }
                } catch (Throwable th10) {
                    qTFpCLH8 = new DataModel_QTFpCLH(th10);
                }
                if (qTFpCLH8 instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH8;
            case 10:
                UI_s6jImW7A.rGxYDgGQl(obj);
                yA6ynq ya6ynq = (yA6ynq) obj4;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj3;
                float[] fArr2 = (float[]) obj2;
                utsFAYc utsfayc = (utsFAYc) obj5;
                try {
                    ib3rYY ib3ryy2 = ya6ynq.whjgU;
                    String str15 = ya6ynq.f6rOkeW;
                    ArrayList O6GpiiET = DepthMeshTextureRenderer.O6GpiiET(ib3ryy2);
                    ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(O6GpiiET, 10));
                    int size4 = O6GpiiET.size();
                    int UI_i9 = 0;
                    while (UI_i9 < size4) {
                        Object obj9 = O6GpiiET.get(UI_i9);
                        UI_i9++;
                        arrayList7.add(((pZqXG) obj9).f6rOkeW);
                    }
                    DataModel_yluye yluyeVar4 = (DataModel_yluye) eyVXRY.ADIKda;
                    if (yluyeVar4 != null) {
                        if (!EffectDef_kpF3wsvz.efpUr(yluyeVar4.ADIKda, arrayList7)) {
                            yluyeVar4 = null;
                        }
                        if (yluyeVar4 != null) {
                            yluyeVar3 = (DataModel_yluye) yluyeVar4.AAWjF6fH;
                            break;
                        }
                    }
                    cOQBi ADIKda = EffectDef_bapWYK.ADIKda(str15, utsfayc, O6GpiiET);
                    DataModel_yluye yluyeVar5 = new DataModel_yluye(ADIKda, new senvlkI(ADIKda.ul9uLJUM, ADIKda.whjgU.size()));
                    eyVXRY.ADIKda = new DataModel_yluye(arrayList7, yluyeVar5);
                    yluyeVar3 = yluyeVar5;
                    coqbi = (cOQBi) yluyeVar3.ADIKda;
                    senvlkI senvlki = (senvlkI) yluyeVar3.AAWjF6fH;
                    double[] dArr = new double[coqbi.whjgU.size() * 4];
                    DepthMeshTextureRenderer.VIhQS3(ib3ryy2, coqbi, dArr);
                    coqbi.whjgU(dArr, senvlki, fArr2);
                    ArrayList YjE2wtb2 = DepthMeshTextureRenderer.YjE2wtb2(ib3ryy2);
                    efpUr = YjE2wtb2.isEmpty() ? null : EffectDef_uz.efpUr(str15, utsfayc, YjE2wtb2);
                    copyOf = Arrays.copyOf(fArr2, fArr2.length);
                    ib3ryy = ya6ynq.whjgU;
                } catch (Throwable th11) {
                    qTFpCLH9 = new DataModel_QTFpCLH(th11);
                }
                if (efpUr != null) {
                    ArrayList arrayList8 = efpUr.whjgU;
                    if (!arrayList8.isEmpty() && efpUr.f6rOkeW == coqbi.f6rOkeW) {
                        int length = efpUr.ezDzCv6.length;
                        double[] dArr2 = new double[arrayList8.size()];
                        DepthMeshTextureRenderer.wG8XtF(ib3ryy, efpUr, dArr2);
                        iArr = new int[length];
                        efpUr.whjgU(dArr2, new long[length], iArr);
                        qTFpCLH9 = new Sbd8iluR(copyOf, iArr, efpUr);
                        if (qTFpCLH9 instanceof DataModel_QTFpCLH) {
                            return qTFpCLH9;
                        }
                        return null;
                    }
                }
                iArr = coqbi.l844Z;
                qTFpCLH9 = new Sbd8iluR(copyOf, iArr, efpUr);
                if (qTFpCLH9 instanceof DataModel_QTFpCLH) {
                }
                break;
            default:
                k2Ltq k2ltq2 = (k2Ltq) obj5;
                UI_s6jImW7A.rGxYDgGQl(obj);
                Long l = (Long) this.AAWjF6fH;
                if (l != null) {
                    long longValue = l.longValue();
                    gUgBW1mY gugbw1my = S2zNE.f6rOkeW;
                    EXaioM eXaioM = (EXaioM) obj2;
                    ePIJk3pl ul9uLJUM4 = S2zNE.ul9uLJUM(S2zNE.whjgU(((wrznDVW) obj4).f6rOkeW, ((l7wYZH) obj3).f6rOkeW), eXaioM != null ? eXaioM.whjgU : null);
                    if (ul9uLJUM4 != null) {
                        int i10 = ul9uLJUM4.whjgU;
                        int i11 = ul9uLJUM4.f6rOkeW;
                        byte[] f6rOkeW2 = ul9uLJUM4.f6rOkeW(ul9uLJUM4.whjgU(longValue), null);
                        if (f6rOkeW2 != null) {
                            ArrayList arrayList9 = new ArrayList(4096);
                            int i12 = i10 - 1;
                            for (int i13 = 0; i13 < i12; i13++) {
                                int i14 = i11 - 1;
                                int i15 = 0;
                                while (i15 < i14) {
                                    int i16 = i13 * i11;
                                    int i17 = f6rOkeW2[i16 + i15] & 255;
                                    int i18 = i15 + 1;
                                    int i19 = f6rOkeW2[i16 + i18] & 255;
                                    int i20 = (i13 + 1) * i11;
                                    int DataModel_i21 = f6rOkeW2[i20 + i18] & 255;
                                    int i22 = f6rOkeW2[i20 + i15] & 255;
                                    int i23 = i17 >= 128 ? 1 : 0;
                                    if (i19 >= 128) {
                                        i23 |= 2;
                                    }
                                    if (DataModel_i21 >= 128) {
                                        i23 |= 4;
                                    }
                                    if (i22 >= 128) {
                                        i23 |= 8;
                                    }
                                    int i24 = i23;
                                    if (i24 != 0 && i24 != 15) {
                                        float f5 = i15 + 0.5f;
                                        float f6 = i13 + 0.5f;
                                        bArr = f6rOkeW2;
                                        float Nz1TwXGk = EffectDef_kg2B870dM.Nz1TwXGk(i17, i19) + f5;
                                        i2 = i12;
                                        float UI_f7 = f5 + 1.0f;
                                        float Nz1TwXGk2 = EffectDef_kg2B870dM.Nz1TwXGk(i19, DataModel_i21) + f6;
                                        float Nz1TwXGk3 = EffectDef_kg2B870dM.Nz1TwXGk(i22, DataModel_i21) + f5;
                                        k2ltq = k2ltq2;
                                        float f8 = f6 + 1.0f;
                                        float Nz1TwXGk4 = EffectDef_kg2B870dM.Nz1TwXGk(i17, i22) + f6;
                                        switch (i24) {
                                            case 1:
                                            case 14:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, f5, Nz1TwXGk4, Nz1TwXGk, f6);
                                                break;
                                            case 2:
                                            case 13:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, Nz1TwXGk, f6, UI_f7, Nz1TwXGk2);
                                                break;
                                            case 3:
                                            case 12:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, f5, Nz1TwXGk4, UI_f7, Nz1TwXGk2);
                                                break;
                                            case 4:
                                            case 11:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, UI_f7, Nz1TwXGk2, Nz1TwXGk3, f8);
                                                break;
                                            case 5:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, f5, Nz1TwXGk4, Nz1TwXGk, f6);
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, UI_f7, Nz1TwXGk2, Nz1TwXGk3, f8);
                                                break;
                                            case 6:
                                            case 9:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, Nz1TwXGk, f6, Nz1TwXGk3, f8);
                                                break;
                                            case 7:
                                            case 8:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, f5, Nz1TwXGk4, Nz1TwXGk3, f8);
                                                break;
                                            case 10:
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, Nz1TwXGk, f6, UI_f7, Nz1TwXGk2);
                                                EffectDef_kg2B870dM.j8bBm6Bc(arrayList9, f5, Nz1TwXGk4, Nz1TwXGk3, f8);
                                                break;
                                        }
                                    } else {
                                        bArr = f6rOkeW2;
                                        i2 = i12;
                                        k2ltq = k2ltq2;
                                    }
                                    f6rOkeW2 = bArr;
                                    i12 = i2;
                                    i15 = i18;
                                    k2ltq2 = k2ltq;
                                }
                            }
                            k2Ltq k2ltq3 = k2ltq2;
                            fArr = BVWVeKmIb.yAWRFT8N(arrayList9);
                            float whjgU3 = k2ltq3.whjgU() / i11;
                            float f6rOkeW3 = k2ltq3.f6rOkeW() / i10;
                            int length2 = fArr.length;
                            for (int i25 = 0; i25 < length2; i25++) {
                                fArr[i25] = fArr[i25] * (i25 % 2 == 0 ? whjgU3 : f6rOkeW3);
                            }
                        }
                    }
                }
                return fArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UylqocfV(Object obj, Object obj2, Object obj3, Object obj4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
    }
}
