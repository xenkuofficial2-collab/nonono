package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class ntWU16Won implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ ntWU16Won(wrznDVW wrzndvw, BiWD0 biWD0, N1fObMQ n1fObMQ, R33OqMyX r33OqMyX, SNWLJ2D snwlj2d, NVU1I76T nvu1i76t, Timeline_DK9QFO dk9qfo, AQxJ86p36 aQxJ86p36, String str, DataModel_ku1nCC8J ku1ncc8j) {
        this.ADIKda = 1;
        this.AAWjF6fH = wrzndvw;
        this.QVd7WzeM = biWD0;
        this.ETXmI = n1fObMQ;
        this.yzolvGg = r33OqMyX;
        this.qLct9R1Ik = snwlj2d;
        this.LyrUgTu = nvu1i76t;
        this.wZgCypW = dk9qfo;
        this.rj2oTU = aQxJ86p36;
        this.K9OlLG = str;
        this.VqSO4Lt = ku1ncc8j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0182, code lost:
    
        if (r11.equals("spring:" + r7 + ":weight") != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ec  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        String RB9Whqf;
        int length;
        int i;
        PoseTrack_gUo9vfan guo9vfan;
        List list;
        AQxJ86p36 aQxJ86p36;
        AQxJ86p36 aQxJ86p362;
        int i2 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_yluye yluyeVar = null;
        Object obj = this.VqSO4Lt;
        Object obj2 = this.rj2oTU;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.qLct9R1Ik;
        Object obj6 = this.K9OlLG;
        Object obj7 = this.yzolvGg;
        Object obj8 = this.ETXmI;
        Object obj9 = this.QVd7WzeM;
        Object obj10 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                wrznDVW wrzndvw = (wrznDVW) obj10;
                BiWD0 biWD0 = (BiWD0) obj9;
                N1fObMQ n1fObMQ = (N1fObMQ) obj8;
                R33OqMyX r33OqMyX = (R33OqMyX) obj7;
                String str = (String) obj6;
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) obj3;
                String str2 = (String) obj5;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj;
                long HFMOOd6dn = ((NVU1I76T) obj4).HFMOOd6dn();
                AQxJ86p36 aQxJ86p363 = (AQxJ86p36) ((Map) ((MediaCodec_khwFzL) obj2).AAWjF6fH).get(str2);
                n1fObMQ.getClass();
                r33OqMyX.getClass();
                str.getClass();
                if (str.startsWith("spring:") && 1 <= (length = (RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str, "spring:"), ':', "")).length()) && length < 17) {
                    while (true) {
                        if (i >= RB9Whqf.length()) {
                            break;
                        } else {
                            char charAt = RB9Whqf.charAt(i);
                            i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
                        }
                    }
                }
                RB9Whqf = null;
                if (RB9Whqf != null) {
                    BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                    uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                    if (upkbnef != null && (guo9vfan = upkbnef.f6rOkeW) != null && ((list = guo9vfan.nccOKIk2y) == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) it.next()).f6rOkeW, RB9Whqf)) {
                                    AQxJ86p36 aQxJ86p364 = (AQxJ86p36) r33OqMyX.pCMOplmOO.get(wrzndvw.f6rOkeW);
                                    if (aQxJ86p364 == null) {
                                        if (aQxJ86p363 == null) {
                                            aQxJ86p363 = new AQxJ86p36(iSrlW8ZYG.ADIKda, null);
                                        }
                                        aQxJ86p36 = aQxJ86p363;
                                    } else {
                                        aQxJ86p36 = aQxJ86p364;
                                    }
                                    YgQpSj pCMOplmOO = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw, biWD0, n1fObMQ), wrzndvw.f6rOkeW, aQxJ86p36, HFMOOd6dn, false, dk9qfo);
                                    Model3D_eCfmV ecfmv = pCMOplmOO.f6rOkeW;
                                    ecfmv.getClass();
                                    List list2 = ecfmv.qLct9R1Ik.whjgU;
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it2 = list2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (EffectDef_kpF3wsvz.efpUr(((byduVZTB) it2.next()).f6rOkeW, str)) {
                                                    if (ecfmv.DeqBrqJkz(str)) {
                                                        ecfmv = ecfmv.NrZbcH(str);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    PoseTrack_Wceabcfl ezDzCv6 = pCMOplmOO.UgSSdblux(ecfmv).ezDzCv6();
                                    if (ezDzCv6.f6rOkeW()) {
                                        yluyeVar = new DataModel_yluye(ezDzCv6.f6rOkeW, ezDzCv6.whjgU);
                                    }
                                }
                            }
                        }
                    }
                }
                if (yluyeVar != null) {
                    Timeline_G5BExk.tGbU5au(ku1ncc8j, biWD0, n1fObMQ, str2, (Timeline_CIEeezFy) yluyeVar.ADIKda, (Timeline_CIEeezFy) yluyeVar.AAWjF6fH);
                    break;
                }
                break;
            case 1:
                wrznDVW wrzndvw2 = (wrznDVW) obj10;
                BiWD0 biWD02 = (BiWD0) obj9;
                N1fObMQ n1fObMQ2 = (N1fObMQ) obj8;
                R33OqMyX r33OqMyX2 = (R33OqMyX) obj7;
                Timeline_DK9QFO dk9qfo2 = (Timeline_DK9QFO) obj3;
                AQxJ86p36 aQxJ86p365 = (AQxJ86p36) obj2;
                String str3 = (String) obj6;
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj;
                String str4 = ((SNWLJ2D) obj5).whjgU;
                long HFMOOd6dn2 = ((NVU1I76T) obj4).HFMOOd6dn();
                n1fObMQ2.getClass();
                r33OqMyX2.getClass();
                str4.getClass();
                AQxJ86p36 aQxJ86p366 = (AQxJ86p36) r33OqMyX2.pCMOplmOO.get(wrzndvw2.f6rOkeW);
                if (aQxJ86p366 == null) {
                    if (aQxJ86p365 != null) {
                        aQxJ86p362 = aQxJ86p365;
                    }
                    if (yluyeVar != null) {
                        Timeline_G5BExk.tGbU5au(ku1ncc8j2, biWD02, n1fObMQ2, str3, (Timeline_CIEeezFy) yluyeVar.ADIKda, (Timeline_CIEeezFy) yluyeVar.AAWjF6fH);
                        break;
                    }
                } else {
                    aQxJ86p362 = aQxJ86p366;
                }
                PoseTrack_Wceabcfl ezDzCv62 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw2, biWD02, n1fObMQ2), wrzndvw2.f6rOkeW, aQxJ86p362, HFMOOd6dn2, false, dk9qfo2).ul9uLJUM(str4).ezDzCv6();
                if (ezDzCv62.f6rOkeW()) {
                    yluyeVar = new DataModel_yluye(ezDzCv62.f6rOkeW, ezDzCv62.whjgU);
                }
                if (yluyeVar != null) {
                }
                break;
            case 2:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj9;
                EffectDef_wMIEmhTEE.v1apS(bcoboemnl, true);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj10, null, null, new HGtiPmD5Y((Context) obj8, (NIurx) obj7, (clnTCv2M) obj6, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) obj, bcoboemnl, null, 1), 3);
                break;
            default:
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj9;
                EffectDef_wMIEmhTEE.v1apS(bcoboemnl2, true);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj10, null, null, new HGtiPmD5Y((Context) obj8, (OtmiHZcyb) obj7, (clnTCv2M) obj6, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) obj, bcoboemnl2, null, 0), 3);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ ntWU16Won(umLoksz umloksz, bcOBOeMNL bcoboemnl, Context context, Object obj, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = umloksz;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = context;
        this.yzolvGg = obj;
        this.K9OlLG = clntcv2m;
        this.qLct9R1Ik = bcoboemnl2;
        this.LyrUgTu = bcoboemnl3;
        this.wZgCypW = bcoboemnl4;
        this.rj2oTU = bcoboemnl5;
        this.VqSO4Lt = bcoboemnl6;
    }

    public /* synthetic */ ntWU16Won(wrznDVW wrzndvw, BiWD0 biWD0, N1fObMQ n1fObMQ, R33OqMyX r33OqMyX, String str, NVU1I76T nvu1i76t, Timeline_DK9QFO dk9qfo, MediaCodec_khwFzL khwfzl, String str2, DataModel_ku1nCC8J ku1ncc8j) {
        this.ADIKda = 0;
        this.AAWjF6fH = wrzndvw;
        this.QVd7WzeM = biWD0;
        this.ETXmI = n1fObMQ;
        this.yzolvGg = r33OqMyX;
        this.K9OlLG = str;
        this.LyrUgTu = nvu1i76t;
        this.wZgCypW = dk9qfo;
        this.rj2oTU = khwfzl;
        this.qLct9R1Ik = str2;
        this.VqSO4Lt = ku1ncc8j;
    }
}
