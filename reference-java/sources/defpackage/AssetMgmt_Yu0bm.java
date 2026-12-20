package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class AssetMgmt_Yu0bm {
    public gmEdy1 AAWjF6fH;
    public final DataModel_V5wTnZ ADIKda;
    public boolean ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public final DataModel_rDGEZzxE K9OlLG;
    public AssetMgmt_rZXh6A5 LyrUgTu;
    public boolean O6GpiiET;
    public final LinkedHashSet QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public String VqSO4Lt;
    public final DataModel_V5wTnZ ezDzCv6;
    public final DataModel_V5wTnZ f6rOkeW;
    public final DataModel_rDGEZzxE l844Z;
    public final DataModel_rDGEZzxE pCMOplmOO;
    public final IIKfq5vsI qLct9R1Ik;
    public YZf6FGvH rGxYDgGQl;
    public Graphics_uIY5Upc rj2oTU;
    public final DataModel_j7erPF ul9uLJUM;
    public final DataModel_rDGEZzxE wZgCypW;
    public final DataModel_V5wTnZ whjgU;
    public final LinkedHashSet yzolvGg;

    public AssetMgmt_Yu0bm() {
        Boolean bool = Boolean.TRUE;
        this.f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.ul9uLJUM = new DataModel_j7erPF(22.0f);
        this.l844Z = new DataModel_rDGEZzxE(0);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(OsZD4ZNK9.f6rOkeW);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.pCMOplmOO = new DataModel_rDGEZzxE(0);
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.QVd7WzeM = new LinkedHashSet();
        this.yzolvGg = new LinkedHashSet();
        this.wZgCypW = new DataModel_rDGEZzxE(0);
        this.K9OlLG = new DataModel_rDGEZzxE(0);
        this.qLct9R1Ik = new IIKfq5vsI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ePIJk3pl QVd7WzeM(ePIJk3pl epijk3pl, List list) {
        byte[] O6GpiiET;
        TLjlLQ tLjlLQ = (TLjlLQ) BVWVeKmIb.K54fJgGL(list);
        if (epijk3pl != null) {
            int i = epijk3pl.whjgU;
            int i2 = epijk3pl.f6rOkeW;
            int i3 = tLjlLQ.whjgU;
            if (i2 != i3 || i != tLjlLQ.ezDzCv6) {
                int i4 = tLjlLQ.ezDzCv6;
                byte[][] bArr = epijk3pl.ul9uLJUM;
                long[] jArr = epijk3pl.ezDzCv6;
                if (i3 != i2 || i4 != i) {
                    byte[] bArr2 = new byte[i2 * i];
                    byte[] bArr3 = new byte[i3 * i4];
                    int length = jArr.length;
                    byte[][] bArr4 = new byte[length][];
                    for (int i5 = 0; i5 < length; i5++) {
                        if (Timeline_t78RT.LyrUgTu(bArr[i5], bArr2)) {
                            EffectDef_b7ZaW2Sr.QVd7WzeM(bArr2, epijk3pl.f6rOkeW, epijk3pl.whjgU, bArr3, i3, i4);
                            O6GpiiET = Timeline_t78RT.O6GpiiET(bArr3);
                        } else {
                            O6GpiiET = bArr[i5];
                        }
                        bArr4[i5] = O6GpiiET;
                    }
                    epijk3pl = new ePIJk3pl(i3, i4, Arrays.copyOf(jArr, jArr.length), bArr4);
                }
            }
        } else {
            epijk3pl = new ePIJk3pl(tLjlLQ.whjgU, tLjlLQ.ezDzCv6, new long[0], new byte[0][]);
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TLjlLQ tLjlLQ2 = (TLjlLQ) it.next();
            linkedHashMap.put(Long.valueOf(tLjlLQ2.f6rOkeW), tLjlLQ2.ul9uLJUM);
        }
        long[] jArr2 = epijk3pl.ezDzCv6;
        if (linkedHashMap.isEmpty()) {
            return epijk3pl;
        }
        HashMap hashMap = new HashMap(linkedHashMap.size() + jArr2.length);
        int length2 = jArr2.length;
        for (int i6 = 0; i6 < length2; i6++) {
            hashMap.put(Long.valueOf(jArr2[i6]), epijk3pl.ul9uLJUM[i6]);
        }
        hashMap.putAll(linkedHashMap);
        Set keySet = hashMap.keySet();
        keySet.getClass();
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(keySet);
        int i7 = epijk3pl.f6rOkeW;
        int Ads_i8 = epijk3pl.whjgU;
        long[] eV98xC0 = BVWVeKmIb.eV98xC0(kpJ6UDC);
        int size = kpJ6UDC.size();
        byte[][] bArr5 = new byte[size][];
        for (int UI_i9 = 0; UI_i9 < size; UI_i9++) {
            bArr5[UI_i9] = P70L5.EdgpIq(kpJ6UDC.get(UI_i9), hashMap);
        }
        return new ePIJk3pl(i7, Ads_i8, eV98xC0, bArr5);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(7:(2:3|(18:5|6|7|(2:77|(1:(1:(4:81|50|51|52)(2:82|83))(7:84|85|48|(4:53|(2:55|56)|51|52)|50|51|52))(3:86|87|88))(3:9|(3:11|(1:13)(1:75)|(2:17|(2:19|(6:21|(1:23)(1:72)|24|25|26|(2:28|29)(1:31)))(2:73|74)))|76)|32|33|34|35|36|37|38|39|40|41|42|43|44|(2:46|29)(6:47|48|(0)|50|51|52)))|40|41|42|43|44|(0)(0))|34|35|36|37|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0211, code lost:
    
        if (r1.UgSSdblux(r9, r8, r4, r4, UI_r6, r7, r10) == r15) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0217, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0218, code lost:
    
        r1 = r27;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ezDzCv6(AssetMgmt_Yu0bm yu0bm, Graphics_VfGLH9F vfGLH9F, String str, String str2, Graphics_uIY5Upc uiy5upc, ZoQjxgQI zoQjxgQI) {
        SdBkA sdBkA;
        int i;
        cHVQD chvqd;
        AssetMgmt_rZXh6A5 rzxh6a5;
        int i2;
        TvjUpNBo tvjUpNBo;
        MpAp3zo mpAp3zo;
        EXaioM eXaioM;
        Graphics_uIY5Upc uiy5upc2;
        String str3;
        String str4;
        AssetMgmt_rZXh6A5 rzxh6a52;
        int i3;
        Object obj;
        Graphics_VfGLH9F vfGLH9F2;
        int i4;
        int i5;
        DataModel_EyVXRY eyVXRY;
        ePIJk3pl epijk3pl;
        EXaioM eXaioM2;
        String str5;
        String str6;
        Graphics_VfGLH9F vfGLH9F3;
        AssetMgmt_rZXh6A5 rzxh6a53;
        ePIJk3pl epijk3pl2;
        Object K54fJgGL;
        wrznDVW wrzndvw;
        AssetMgmt_Yu0bm yu0bm2 = yu0bm;
        yu0bm2.getClass();
        try {
            try {
                if (zoQjxgQI instanceof SdBkA) {
                    sdBkA = (SdBkA) zoQjxgQI;
                    int i6 = sdBkA.LjzdkTaiR;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        sdBkA.LjzdkTaiR = i6 - Integer.MIN_VALUE;
                        SdBkA sdBkA2 = sdBkA;
                        Object obj2 = sdBkA2.O6GpiiET;
                        i = sdBkA2.LjzdkTaiR;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        Skjdi skjdi = null;
                        chvqd = cHVQD.ADIKda;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            int HFMOOd6dn = yu0bm2.wZgCypW.HFMOOd6dn();
                            i3 = yu0bm2.K9OlLG.HFMOOd6dn();
                            EXaioM ul9uLJUM = ul9uLJUM(vfGLH9F, str, str2);
                            if (ul9uLJUM != null) {
                                EXaioM eXaioM3 = !ul9uLJUM.f6rOkeW.isEmpty() ? ul9uLJUM : null;
                                if (eXaioM3 != null && (wrzndvw = (wrznDVW) ((MnYsno) vfGLH9F.ETXmI).invoke(str)) != null) {
                                    MpAp3zo mpAp3zo2 = (MpAp3zo) ((JSv6Iwf) vfGLH9F.LyrUgTu).invoke(wrzndvw);
                                    if (mpAp3zo2 == null) {
                                        throw new PTAhI();
                                    }
                                    TvjUpNBo l844Z = eXaioM3.l844Z(mpAp3zo2.ul9uLJUM, mpAp3zo2.l844Z);
                                    if (l844Z != null) {
                                        String whjgU = S2zNE.whjgU(str, str2);
                                        AssetMgmt_rZXh6A5 rzxh6a54 = new AssetMgmt_rZXh6A5();
                                        rzxh6a54.ADIKda = whjgU;
                                        rzxh6a54.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                        yu0bm2.LyrUgTu = rzxh6a54;
                                        yu0bm2.ezDzCv6.setValue(eXaioM3.UgSSdblux);
                                        yu0bm2.UgSSdblux.setValue(new JspeMQaG(TimelineKeyframeEngine.ezDzCv6, l844Z.ezDzCv6 != null));
                                        try {
                                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                                            Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                                            Graphics_Xh2PCzxk xh2PCzxk = new Graphics_Xh2PCzxk(rzxh6a54, eXaioM3, skjdi, 29);
                                            sdBkA2.ADIKda = vfGLH9F;
                                            sdBkA2.AAWjF6fH = str;
                                            sdBkA2.QVd7WzeM = str2;
                                            sdBkA2.ETXmI = uiy5upc;
                                            sdBkA2.yzolvGg = eXaioM3;
                                            sdBkA2.LyrUgTu = mpAp3zo2;
                                            sdBkA2.wZgCypW = l844Z;
                                            sdBkA2.K9OlLG = rzxh6a54;
                                            sdBkA2.rj2oTU = HFMOOd6dn;
                                            sdBkA2.rGxYDgGQl = i3;
                                            sdBkA2.LjzdkTaiR = 1;
                                            obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, xh2PCzxk, sdBkA2);
                                            if (obj == chvqd) {
                                                return chvqd;
                                            }
                                            mpAp3zo = mpAp3zo2;
                                            eXaioM = eXaioM3;
                                            tvjUpNBo = l844Z;
                                            rzxh6a52 = rzxh6a54;
                                            str3 = str2;
                                            uiy5upc2 = uiy5upc;
                                            str4 = str;
                                            i2 = HFMOOd6dn;
                                            vfGLH9F2 = vfGLH9F;
                                        } catch (Throwable th) {
                                            th = th;
                                            rzxh6a5 = null;
                                            yu0bm2.LyrUgTu = rzxh6a5;
                                            yu0bm2.HFMOOd6dn();
                                            throw th;
                                        }
                                    }
                                }
                            }
                            return rHta768t;
                        }
                        try {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    UI_s6jImW7A.rGxYDgGQl(obj2);
                                    rzxh6a53 = null;
                                    yu0bm2.LyrUgTu = rzxh6a53;
                                    yu0bm2.HFMOOd6dn();
                                    return rHta768t;
                                }
                                i4 = sdBkA2.rGxYDgGQl;
                                i5 = sdBkA2.rj2oTU;
                                eyVXRY = sdBkA2.qLct9R1Ik;
                                epijk3pl = sdBkA2.VqSO4Lt;
                                eXaioM2 = sdBkA2.yzolvGg;
                                str5 = sdBkA2.QVd7WzeM;
                                str6 = sdBkA2.AAWjF6fH;
                                vfGLH9F3 = sdBkA2.ADIKda;
                                UI_s6jImW7A.rGxYDgGQl(obj2);
                                dihi0xo dihi0xoVar = (dihi0xo) obj2;
                                epijk3pl2 = (ePIJk3pl) eyVXRY.ADIKda;
                                if (epijk3pl2 != null) {
                                    rzxh6a53 = null;
                                    if (epijk3pl2 != epijk3pl) {
                                        String str7 = str5;
                                        PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(18, dihi0xoVar);
                                        sdBkA2.ADIKda = null;
                                        sdBkA2.AAWjF6fH = null;
                                        sdBkA2.QVd7WzeM = null;
                                        sdBkA2.ETXmI = null;
                                        sdBkA2.yzolvGg = null;
                                        sdBkA2.LyrUgTu = null;
                                        sdBkA2.wZgCypW = null;
                                        sdBkA2.K9OlLG = null;
                                        sdBkA2.VqSO4Lt = null;
                                        sdBkA2.qLct9R1Ik = null;
                                        sdBkA2.rj2oTU = i5;
                                        sdBkA2.rGxYDgGQl = i4;
                                        sdBkA2.LjzdkTaiR = 3;
                                    }
                                    yu0bm2.LyrUgTu = rzxh6a53;
                                    yu0bm2.HFMOOd6dn();
                                    return rHta768t;
                                }
                                rzxh6a53 = null;
                                yu0bm2.LyrUgTu = rzxh6a53;
                                yu0bm2.HFMOOd6dn();
                                return rHta768t;
                            }
                            int i7 = sdBkA2.rGxYDgGQl;
                            i2 = sdBkA2.rj2oTU;
                            AssetMgmt_rZXh6A5 rzxh6a55 = sdBkA2.K9OlLG;
                            TvjUpNBo tvjUpNBo2 = sdBkA2.wZgCypW;
                            MpAp3zo mpAp3zo3 = sdBkA2.LyrUgTu;
                            EXaioM eXaioM4 = sdBkA2.yzolvGg;
                            Graphics_uIY5Upc uiy5upc3 = sdBkA2.ETXmI;
                            String str8 = sdBkA2.QVd7WzeM;
                            String str9 = sdBkA2.AAWjF6fH;
                            Graphics_VfGLH9F vfGLH9F4 = sdBkA2.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            tvjUpNBo = tvjUpNBo2;
                            mpAp3zo = mpAp3zo3;
                            eXaioM = eXaioM4;
                            uiy5upc2 = uiy5upc3;
                            str3 = str8;
                            str4 = str9;
                            rzxh6a52 = rzxh6a55;
                            i3 = i7;
                            obj = obj2;
                            vfGLH9F2 = vfGLH9F4;
                        } catch (Throwable th2) {
                            th = th2;
                            rzxh6a5 = null;
                            yu0bm2.LyrUgTu = rzxh6a5;
                            yu0bm2.HFMOOd6dn();
                            throw th;
                        }
                        ePIJk3pl epijk3pl3 = (ePIJk3pl) obj;
                        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                        eyVXRY2.ADIKda = epijk3pl3;
                        DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                        eyVXRY3.ADIKda = eXaioM.UgSSdblux;
                        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                        xfipftt.ADIKda = -1;
                        DataModel_EyVXRY eyVXRY4 = new DataModel_EyVXRY();
                        Graphics_VfGLH9F vfGLH9F5 = vfGLH9F2;
                        AssetMgmt_rZXh6A5 rzxh6a56 = rzxh6a52;
                        EXaioM eXaioM5 = eXaioM;
                        TNPcmWcQq tNPcmWcQq = new TNPcmWcQq(rzxh6a56, i2, yu0bm2, i3, eXaioM5, vfGLH9F5, str4, str3);
                        String str10 = str4;
                        String str11 = str3;
                        int Ads_i8 = i2;
                        int UI_i9 = i3;
                        PoseTrack_o4Evb o4evb = new PoseTrack_o4Evb(xfipftt, eyVXRY4, vfGLH9F5, yu0bm, rzxh6a56, 14);
                        yu0bm2 = yu0bm;
                        Graphics_Ug6F1ApM ug6F1ApM = new Graphics_Ug6F1ApM(yu0bm2, eyVXRY2, eyVXRY3, vfGLH9F5, rzxh6a56, eXaioM5, str10, str11, 6);
                        sdBkA2.ADIKda = vfGLH9F5;
                        sdBkA2.AAWjF6fH = str10;
                        sdBkA2.QVd7WzeM = str11;
                        sdBkA2.ETXmI = null;
                        sdBkA2.yzolvGg = eXaioM5;
                        sdBkA2.LyrUgTu = null;
                        sdBkA2.wZgCypW = null;
                        sdBkA2.K9OlLG = null;
                        sdBkA2.VqSO4Lt = epijk3pl3;
                        sdBkA2.qLct9R1Ik = eyVXRY2;
                        sdBkA2.rj2oTU = Ads_i8;
                        sdBkA2.rGxYDgGQl = UI_i9;
                        sdBkA2.LjzdkTaiR = 2;
                        uiy5upc2.getClass();
                        K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new UnMKhv(eXaioM5, tvjUpNBo, epijk3pl3, uiy5upc2, mpAp3zo, ug6F1ApM, o4evb, tNPcmWcQq, null), sdBkA2);
                        if (K54fJgGL != chvqd) {
                            return chvqd;
                        }
                        str6 = str10;
                        str5 = str11;
                        eyVXRY = eyVXRY2;
                        vfGLH9F3 = vfGLH9F5;
                        i5 = Ads_i8;
                        eXaioM2 = eXaioM5;
                        epijk3pl = epijk3pl3;
                        obj2 = K54fJgGL;
                        i4 = UI_i9;
                        dihi0xo dihi0xoVar2 = (dihi0xo) obj2;
                        epijk3pl2 = (ePIJk3pl) eyVXRY.ADIKda;
                        if (epijk3pl2 != null) {
                        }
                        rzxh6a53 = null;
                        yu0bm2.LyrUgTu = rzxh6a53;
                        yu0bm2.HFMOOd6dn();
                        return rHta768t;
                    }
                }
                PoseTrack_o4Evb o4evb2 = new PoseTrack_o4Evb(xfipftt, eyVXRY4, vfGLH9F5, yu0bm, rzxh6a56, 14);
                yu0bm2 = yu0bm;
                Graphics_Ug6F1ApM ug6F1ApM2 = new Graphics_Ug6F1ApM(yu0bm2, eyVXRY2, eyVXRY3, vfGLH9F5, rzxh6a56, eXaioM5, str10, str11, 6);
                sdBkA2.ADIKda = vfGLH9F5;
                sdBkA2.AAWjF6fH = str10;
                sdBkA2.QVd7WzeM = str11;
                sdBkA2.ETXmI = null;
                sdBkA2.yzolvGg = eXaioM5;
                sdBkA2.LyrUgTu = null;
                sdBkA2.wZgCypW = null;
                sdBkA2.K9OlLG = null;
                sdBkA2.VqSO4Lt = epijk3pl3;
                sdBkA2.qLct9R1Ik = eyVXRY2;
                sdBkA2.rj2oTU = Ads_i8;
                sdBkA2.rGxYDgGQl = UI_i9;
                sdBkA2.LjzdkTaiR = 2;
                uiy5upc2.getClass();
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new UnMKhv(eXaioM5, tvjUpNBo, epijk3pl3, uiy5upc2, mpAp3zo, ug6F1ApM2, o4evb2, tNPcmWcQq, null), sdBkA2);
                if (K54fJgGL != chvqd) {
                }
            } catch (Throwable th3) {
                th = th3;
                yu0bm2 = yu0bm;
                rzxh6a5 = null;
                yu0bm2.LyrUgTu = rzxh6a5;
                yu0bm2.HFMOOd6dn();
                throw th;
            }
            TNPcmWcQq tNPcmWcQq2 = new TNPcmWcQq(rzxh6a56, i2, yu0bm2, i3, eXaioM5, vfGLH9F5, str4, str3);
            String str102 = str4;
            String str112 = str3;
            int i82 = i2;
            int i92 = i3;
        } catch (Throwable th4) {
            th = th4;
            yu0bm2 = yu0bm2;
        }
        sdBkA = new SdBkA(yu0bm2, zoQjxgQI);
        SdBkA sdBkA22 = sdBkA;
        Object obj22 = sdBkA22.O6GpiiET;
        i = sdBkA22.LjzdkTaiR;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Skjdi skjdi2 = null;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
        ePIJk3pl epijk3pl32 = (ePIJk3pl) obj;
        DataModel_EyVXRY eyVXRY22 = new DataModel_EyVXRY();
        eyVXRY22.ADIKda = epijk3pl32;
        DataModel_EyVXRY eyVXRY32 = new DataModel_EyVXRY();
        eyVXRY32.ADIKda = eXaioM.UgSSdblux;
        DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
        xfipftt2.ADIKda = -1;
        DataModel_EyVXRY eyVXRY42 = new DataModel_EyVXRY();
        Graphics_VfGLH9F vfGLH9F52 = vfGLH9F2;
        AssetMgmt_rZXh6A5 rzxh6a562 = rzxh6a52;
        EXaioM eXaioM52 = eXaioM;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(AssetMgmt_Yu0bm yu0bm, Graphics_VfGLH9F vfGLH9F, ZoQjxgQI zoQjxgQI) {
        p2oj4v p2oj4vVar;
        int i;
        AssetMgmt_Yu0bm yu0bm2;
        yu0bm.getClass();
        if (zoQjxgQI instanceof p2oj4v) {
            p2oj4vVar = (p2oj4v) zoQjxgQI;
            int i2 = p2oj4vVar.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p2oj4vVar.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = p2oj4vVar.AAWjF6fH;
                i = p2oj4vVar.ETXmI;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_uIY5Upc uiy5upc = yu0bm.rj2oTU;
                    if (uiy5upc != null) {
                        return uiy5upc;
                    }
                    if (!yu0bm.O6GpiiET) {
                        yu0bm.O6GpiiET = true;
                        yu0bm.UgSSdblux.setValue(d08iTPiK.f6rOkeW);
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        YI9iFzkso yI9iFzkso = new YI9iFzkso(vfGLH9F, skjdi, 8);
                        p2oj4vVar.ADIKda = yu0bm;
                        p2oj4vVar.ETXmI = 1;
                        obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, yI9iFzkso, p2oj4vVar);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                        yu0bm2 = yu0bm;
                    }
                    Graphics_uIY5Upc uiy5upc2 = new Graphics_uIY5Upc(yu0bm.rGxYDgGQl);
                    yu0bm.rj2oTU = uiy5upc2;
                    return uiy5upc2;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu0bm2 = p2oj4vVar.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                yu0bm2.rGxYDgGQl = (YZf6FGvH) obj;
                yu0bm.ADIKda.setValue(Boolean.valueOf(yu0bm.rGxYDgGQl != null));
                Graphics_uIY5Upc uiy5upc22 = new Graphics_uIY5Upc(yu0bm.rGxYDgGQl);
                yu0bm.rj2oTU = uiy5upc22;
                return uiy5upc22;
            }
        }
        p2oj4vVar = new p2oj4v(yu0bm, zoQjxgQI);
        Object obj2 = p2oj4vVar.AAWjF6fH;
        i = p2oj4vVar.ETXmI;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        yu0bm2.rGxYDgGQl = (YZf6FGvH) obj2;
        yu0bm.ADIKda.setValue(Boolean.valueOf(yu0bm.rGxYDgGQl != null));
        Graphics_uIY5Upc uiy5upc222 = new Graphics_uIY5Upc(yu0bm.rGxYDgGQl);
        yu0bm.rj2oTU = uiy5upc222;
        return uiy5upc222;
    }

    public static EXaioM ul9uLJUM(Graphics_VfGLH9F vfGLH9F, String str, String str2) {
        List list;
        Object obj;
        wrznDVW wrzndvw = (wrznDVW) ((MnYsno) vfGLH9F.ETXmI).invoke(str);
        if (wrzndvw != null && (list = wrzndvw.wZgCypW) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj).f6rOkeW, str2)) {
                    break;
                }
            }
            l7wYZH l7wyzh = (l7wYZH) obj;
            if (l7wyzh != null) {
                return l7wyzh.pCMOplmOO;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0146, code lost:
    
        if (r4 == r12) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object whjgU(AssetMgmt_Yu0bm yu0bm, Graphics_VfGLH9F vfGLH9F, String str, String str2, Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, EXaioM eXaioM, long j, ZoQjxgQI zoQjxgQI) {
        kklJBrw1 kkljbrw1;
        int i;
        cHVQD chvqd;
        Graphics_VfGLH9F vfGLH9F2;
        Graphics_uIY5Upc uiy5upc2;
        long j2;
        MpAp3zo mpAp3zo2;
        String str3;
        ePIJk3pl epijk3pl;
        Object K54fJgGL;
        EXaioM eXaioM2;
        Graphics_VfGLH9F vfGLH9F3;
        String str4;
        long j3;
        String str5;
        LQcuc lQcuc;
        String str6 = str;
        EXaioM eXaioM3 = eXaioM;
        yu0bm.getClass();
        if (zoQjxgQI instanceof kklJBrw1) {
            kkljbrw1 = (kklJBrw1) zoQjxgQI;
            int i2 = kkljbrw1.rGxYDgGQl;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kkljbrw1.rGxYDgGQl = i2 - Integer.MIN_VALUE;
                Object obj = kkljbrw1.qLct9R1Ik;
                i = kkljbrw1.rGxYDgGQl;
                Skjdi skjdi = null;
                chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    VHWC9g vHWC9g = new VHWC9g(str6, str2, eXaioM3, (Skjdi) null);
                    vfGLH9F2 = vfGLH9F;
                    kkljbrw1.ADIKda = vfGLH9F2;
                    kkljbrw1.AAWjF6fH = str6;
                    kkljbrw1.QVd7WzeM = str2;
                    uiy5upc2 = uiy5upc;
                    kkljbrw1.ETXmI = uiy5upc2;
                    kkljbrw1.yzolvGg = mpAp3zo;
                    kkljbrw1.LyrUgTu = eXaioM3;
                    j2 = j;
                    kkljbrw1.VqSO4Lt = j2;
                    kkljbrw1.rGxYDgGQl = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, vHWC9g, kkljbrw1);
                    if (obj != chvqd) {
                        mpAp3zo2 = mpAp3zo;
                        str3 = str2;
                    }
                }
                if (i == 1) {
                    long j4 = kkljbrw1.VqSO4Lt;
                    eXaioM3 = kkljbrw1.LyrUgTu;
                    mpAp3zo2 = kkljbrw1.yzolvGg;
                    uiy5upc2 = kkljbrw1.ETXmI;
                    str3 = kkljbrw1.QVd7WzeM;
                    String str7 = kkljbrw1.AAWjF6fH;
                    vfGLH9F2 = kkljbrw1.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j2 = j4;
                    str6 = str7;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return obj;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = kkljbrw1.VqSO4Lt;
                        lQcuc = kkljbrw1.K9OlLG;
                        eXaioM2 = kkljbrw1.LyrUgTu;
                        str5 = kkljbrw1.QVd7WzeM;
                        str4 = kkljbrw1.AAWjF6fH;
                        vfGLH9F3 = kkljbrw1.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ePIJk3pl epijk3pl2 = (ePIJk3pl) obj;
                        S2zNE.UgSSdblux(S2zNE.whjgU(str4, str5), epijk3pl2);
                        DataModel_rDGEZzxE rdgezzxe = yu0bm.pCMOplmOO;
                        rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                        wBMUm wbmum = new wBMUm(j3, lQcuc, 9);
                        kkljbrw1.ADIKda = null;
                        kkljbrw1.AAWjF6fH = null;
                        kkljbrw1.QVd7WzeM = null;
                        kkljbrw1.ETXmI = null;
                        kkljbrw1.yzolvGg = null;
                        kkljbrw1.LyrUgTu = null;
                        kkljbrw1.wZgCypW = null;
                        kkljbrw1.K9OlLG = null;
                        kkljbrw1.VqSO4Lt = j3;
                        kkljbrw1.rGxYDgGQl = 4;
                        String str8 = str4;
                        Graphics_VfGLH9F vfGLH9F4 = vfGLH9F3;
                        Object UgSSdblux = yu0bm.UgSSdblux(vfGLH9F4, str8, str5, epijk3pl2, eXaioM2, wbmum, kkljbrw1);
                        return UgSSdblux == chvqd ? chvqd : UgSSdblux;
                    }
                    j3 = kkljbrw1.VqSO4Lt;
                    epijk3pl = kkljbrw1.wZgCypW;
                    eXaioM2 = kkljbrw1.LyrUgTu;
                    String str9 = kkljbrw1.QVd7WzeM;
                    String str10 = kkljbrw1.AAWjF6fH;
                    Graphics_VfGLH9F vfGLH9F5 = kkljbrw1.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    str5 = str9;
                    str4 = str10;
                    vfGLH9F3 = vfGLH9F5;
                    LQcuc lQcuc2 = (LQcuc) obj;
                    if (Graphics_lc1.pCMOplmOO(eXaioM2, ul9uLJUM(vfGLH9F3, str4, str5))) {
                        return Boolean.FALSE;
                    }
                    if (lQcuc2 == null) {
                        ((PoseTrack_YaAnWTbN) vfGLH9F3.yzolvGg).whjgU(str4, str5, new APYNkonMU(j3, 12));
                        return Boolean.TRUE;
                    }
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    VHWC9g vHWC9g2 = new VHWC9g(yu0bm, epijk3pl, lQcuc2, skjdi, 4);
                    lQcuc = lQcuc2;
                    kkljbrw1.ADIKda = vfGLH9F3;
                    kkljbrw1.AAWjF6fH = str4;
                    kkljbrw1.QVd7WzeM = str5;
                    kkljbrw1.ETXmI = null;
                    kkljbrw1.yzolvGg = null;
                    kkljbrw1.LyrUgTu = eXaioM2;
                    kkljbrw1.wZgCypW = null;
                    kkljbrw1.K9OlLG = lQcuc;
                    kkljbrw1.VqSO4Lt = j3;
                    kkljbrw1.rGxYDgGQl = 3;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, vHWC9g2, kkljbrw1);
                }
                ePIJk3pl epijk3pl3 = (ePIJk3pl) obj;
                kkljbrw1.ADIKda = vfGLH9F2;
                kkljbrw1.AAWjF6fH = str6;
                kkljbrw1.QVd7WzeM = str3;
                kkljbrw1.ETXmI = null;
                kkljbrw1.yzolvGg = null;
                kkljbrw1.LyrUgTu = eXaioM3;
                kkljbrw1.wZgCypW = epijk3pl3;
                kkljbrw1.VqSO4Lt = j2;
                kkljbrw1.rGxYDgGQl = 2;
                uiy5upc2.getClass();
                EXaioM eXaioM4 = eXaioM3;
                epijk3pl = epijk3pl3;
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new V9dTzQ(eXaioM4, j2, uiy5upc2, mpAp3zo2, epijk3pl3, null), kkljbrw1);
                if (K54fJgGL != chvqd) {
                    eXaioM2 = eXaioM4;
                    vfGLH9F3 = vfGLH9F2;
                    obj = K54fJgGL;
                    str4 = str6;
                    j3 = j2;
                    str5 = str3;
                    LQcuc lQcuc22 = (LQcuc) obj;
                    if (Graphics_lc1.pCMOplmOO(eXaioM2, ul9uLJUM(vfGLH9F3, str4, str5))) {
                    }
                }
            }
        }
        kkljbrw1 = new kklJBrw1(yu0bm, zoQjxgQI);
        Object obj2 = kkljbrw1.qLct9R1Ik;
        i = kkljbrw1.rGxYDgGQl;
        Skjdi skjdi2 = null;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
        ePIJk3pl epijk3pl32 = (ePIJk3pl) obj2;
        kkljbrw1.ADIKda = vfGLH9F2;
        kkljbrw1.AAWjF6fH = str6;
        kkljbrw1.QVd7WzeM = str3;
        kkljbrw1.ETXmI = null;
        kkljbrw1.yzolvGg = null;
        kkljbrw1.LyrUgTu = eXaioM3;
        kkljbrw1.wZgCypW = epijk3pl32;
        kkljbrw1.VqSO4Lt = j2;
        kkljbrw1.rGxYDgGQl = 2;
        uiy5upc2.getClass();
        EXaioM eXaioM42 = eXaioM3;
        epijk3pl = epijk3pl32;
        K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new V9dTzQ(eXaioM42, j2, uiy5upc2, mpAp3zo2, epijk3pl32, null), kkljbrw1);
        if (K54fJgGL != chvqd) {
        }
    }

    public final void AAWjF6fH(Graphics_VfGLH9F vfGLH9F, String str, String str2, HZG6iE9 hZG6iE9) {
        if (this.ETXmI) {
            return;
        }
        gmEdy1 gmedy1 = this.AAWjF6fH;
        int HFMOOd6dn = this.wZgCypW.HFMOOd6dn();
        DataModel_rDGEZzxE rdgezzxe = this.K9OlLG;
        rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
        int HFMOOd6dn2 = rdgezzxe.HFMOOd6dn();
        String whjgU = S2zNE.whjgU(str, str2);
        gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) vfGLH9F.QVd7WzeM, null, Pi26iq7t.AAWjF6fH, new LjMrUGiNK(gmedy1, this, HFMOOd6dn, str2, whjgU, hZG6iE9, HFMOOd6dn2, null), 1);
        this.QVd7WzeM.add(udFZ2CUi);
        udFZ2CUi.ETXmI(new Graphics_HFC7p(this, 11, udFZ2CUi));
        this.AAWjF6fH = udFZ2CUi;
        udFZ2CUi.start();
    }

    public final void ADIKda(String str, String str2) {
        AssetMgmt_rZXh6A5 rzxh6a5 = this.LyrUgTu;
        if (rzxh6a5 == null) {
            return;
        }
        DataModel_V5wTnZ v5wTnZ = (DataModel_V5wTnZ) rzxh6a5.AAWjF6fH;
        String whjgU = S2zNE.whjgU(str, str2);
        if (((String) rzxh6a5.ADIKda).equals(whjgU) && !((Boolean) v5wTnZ.getValue()).booleanValue()) {
            this.yzolvGg.add(whjgU);
        }
        v5wTnZ.setValue(Boolean.TRUE);
    }

    public final void HFMOOd6dn() {
        String str = this.VqSO4Lt;
        if (str != null) {
            S2zNE.UgSSdblux(str, null);
        }
        this.ezDzCv6.setValue(null);
        DataModel_rDGEZzxE rdgezzxe = this.pCMOplmOO;
        rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object UgSSdblux(Graphics_VfGLH9F vfGLH9F, String str, String str2, ePIJk3pl epijk3pl, EXaioM eXaioM, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        xsnrAE xsnrae;
        int i;
        String absolutePath;
        Object K54fJgGL;
        if (zoQjxgQI instanceof xsnrAE) {
            xsnrae = (xsnrAE) zoQjxgQI;
            int i2 = xsnrae.qLct9R1Ik;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xsnrae.qLct9R1Ik = i2 - Integer.MIN_VALUE;
                Object obj = xsnrae.K9OlLG;
                i = xsnrae.qLct9R1Ik;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (!Graphics_lc1.pCMOplmOO(eXaioM, ul9uLJUM(vfGLH9F, str, str2))) {
                        HFMOOd6dn();
                        return Boolean.FALSE;
                    }
                    this.UgSSdblux.setValue(vgl66Blw.f6rOkeW);
                    absolutePath = new File(((Context) vfGLH9F.AAWjF6fH).getFilesDir(), "roto_" + UUID.randomUUID() + ".roto").getAbsolutePath();
                    absolutePath.getClass();
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    Graphics_Xh2PCzxk xh2PCzxk = new Graphics_Xh2PCzxk(absolutePath, epijk3pl, skjdi, 28);
                    xsnrae.ADIKda = vfGLH9F;
                    xsnrae.AAWjF6fH = str;
                    xsnrae.QVd7WzeM = str2;
                    xsnrae.ETXmI = epijk3pl;
                    xsnrae.yzolvGg = eXaioM;
                    xsnrae.LyrUgTu = dlg4i;
                    xsnrae.wZgCypW = absolutePath;
                    xsnrae.qLct9R1Ik = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, xh2PCzxk, xsnrae);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str3 = xsnrae.wZgCypW;
                    dlg4i = xsnrae.LyrUgTu;
                    eXaioM = xsnrae.yzolvGg;
                    epijk3pl = xsnrae.ETXmI;
                    str2 = xsnrae.QVd7WzeM;
                    str = xsnrae.AAWjF6fH;
                    Graphics_VfGLH9F vfGLH9F2 = xsnrae.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    absolutePath = str3;
                    vfGLH9F = vfGLH9F2;
                    K54fJgGL = obj;
                }
                if (((Boolean) K54fJgGL).booleanValue()) {
                    Analytics_xd5R7wH.UgSSdblux("roto: matte file not written");
                    return null;
                }
                if (!Graphics_lc1.pCMOplmOO(eXaioM, ul9uLJUM(vfGLH9F, str, str2))) {
                    HFMOOd6dn();
                    return Boolean.FALSE;
                }
                gUgBW1mY gugbw1my = S2zNE.f6rOkeW;
                absolutePath.getClass();
                epijk3pl.getClass();
                gUgBW1mY gugbw1my2 = S2zNE.f6rOkeW;
                gugbw1my2.DeqBrqJkz();
                try {
                    S2zNE.ezDzCv6.remove(absolutePath);
                    S2zNE.l844Z(absolutePath, epijk3pl);
                    gugbw1my2.A05T2PMh();
                    ((PoseTrack_YaAnWTbN) vfGLH9F.yzolvGg).whjgU(str, str2, new XtY40Oh6S(2, eXaioM, dlg4i, absolutePath));
                    S2zNE.UgSSdblux(S2zNE.whjgU(str, str2), null);
                    DataModel_rDGEZzxE rdgezzxe = this.pCMOplmOO;
                    rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                    return Boolean.TRUE;
                } catch (Throwable th) {
                    gugbw1my2.A05T2PMh();
                    throw th;
                }
            }
        }
        xsnrae = new xsnrAE(this, zoQjxgQI);
        Object obj2 = xsnrae.K9OlLG;
        i = xsnrae.qLct9R1Ik;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        if (((Boolean) K54fJgGL).booleanValue()) {
        }
    }

    public final void l844Z() {
        DataModel_rDGEZzxE rdgezzxe = this.wZgCypW;
        rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
        this.yzolvGg.clear();
        AssetMgmt_rZXh6A5 rzxh6a5 = this.LyrUgTu;
        if (rzxh6a5 != null) {
            ((DataModel_V5wTnZ) rzxh6a5.AAWjF6fH).setValue(Boolean.TRUE);
        }
    }

    public final boolean pCMOplmOO() {
        return ((Boolean) this.f6rOkeW.getValue()).booleanValue();
    }
}
