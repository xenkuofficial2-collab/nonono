package defpackage;

import android.graphics.DashPathEffect;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_HMp9Rvc0A implements dLG4I {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Model3D_eCfmV ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_HMp9Rvc0A(Model3D_eCfmV ecfmv, Rm7UYhg rm7UYhg, float f, String str, VflyhM vflyhM, clnTCv2M clntcv2m) {
        this.ETXmI = ecfmv;
        this.yzolvGg = rm7UYhg;
        this.QVd7WzeM = f;
        this.AAWjF6fH = str;
        this.LyrUgTu = vflyhM;
        this.wZgCypW = clntcv2m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        if (r9 <= r8) goto L14;
     */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Model3D_eCfmV ecfmv = this.ETXmI;
        Object obj2 = this.wZgCypW;
        float f = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        switch (i) {
            case 0:
                Rm7UYhg rm7UYhg = (Rm7UYhg) obj4;
                VflyhM vflyhM = (VflyhM) obj3;
                clnTCv2M clntcv2m = (clnTCv2M) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                long K54fJgGL = gH189hEdB.K54fJgGL();
                char c = ' ';
                float min = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) * 0.36f;
                Iterator it = ecfmv.ul9uLJUM.ETXmI.UgSSdblux.iterator();
                while (it.hasNext()) {
                    String str2 = ((KluSSK) it.next()).f6rOkeW;
                    H2ruV j8bBm6Bc = EffectDef_uz.j8bBm6Bc(ecfmv, str2, rm7UYhg, f);
                    char c2 = c;
                    RHta768t rHta768t2 = rHta768t;
                    long pCMOplmOO = GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda((Float.floatToRawIntBits(j8bBm6Bc.f6rOkeW) << c2) | (Float.floatToRawIntBits(j8bBm6Bc.whjgU) & 4294967295L), min));
                    long rDKpR1 = EffectDef_uz.rDKpR1(ecfmv, str2);
                    Rm7UYhg rm7UYhg2 = rm7UYhg;
                    boolean Ads_z = j8bBm6Bc.ezDzCv6 < TimelineKeyframeEngine.ezDzCv6;
                    long j = K54fJgGL;
                    GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(rDKpR1, Ads_z ? 0.25f : 0.5f), GXIrryl0.pCMOplmOO(K54fJgGL, GXIrryl0.ADIKda(GXIrryl0.HFMOOd6dn(pCMOplmOO, K54fJgGL), 0.3f)), pCMOplmOO, gH189hEdB.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB.JYycKj(8.0f), gH189hEdB.JYycKj(6.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                    if (!Ads_z) {
                        for (int i2 = 0; i2 < 8; i2++) {
                            double d = i2 * 0.7853982f;
                            long floatToRawIntBits = (Float.floatToRawIntBits((float) Math.cos(d)) << c2) | (Float.floatToRawIntBits((float) Math.sin(d)) & 4294967295L);
                            GH189hEdB.rGxYDgGQl(gH189hEdB, rDKpR1, GXIrryl0.pCMOplmOO(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB.JYycKj(11.0f))), GXIrryl0.pCMOplmOO(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB.JYycKj(16.0f))), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        }
                    }
                    boolean z2 = Ads_z;
                    EffectDef_uz.rj2oTU(gH189hEdB, pCMOplmOO, rDKpR1, z2, str2.equals(str));
                    GH189hEdB gH189hEdB2 = gH189hEdB;
                    gH189hEdB = gH189hEdB2;
                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, VflyhM.f6rOkeW(vflyhM, v9PYFr2V.AAWjF6fH(clntcv2m.Q2clnpx(str2), z2 ? lwH0w.ETXmI(" · ", clntcv2m.VYE07zCf()) : ""), new k9aSAXlAz(FLGa5.ezDzCv6(XcKdE5p6S.IexGxNR, z2 ? 0.6f : 0.9f), EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), 0L, GXIrryl0.pCMOplmOO(pCMOplmOO, (Float.floatToRawIntBits(gH189hEdB2.JYycKj(19.0f)) & 4294967295L) | (Float.floatToRawIntBits((-((int) (r10.ezDzCv6 >> c2))) / 2.0f) << c2)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                    c = c2;
                    rHta768t = rHta768t2;
                    rm7UYhg = rm7UYhg2;
                    K54fJgGL = j;
                }
                break;
            default:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj4;
                byduVZTB byduvztb = (byduVZTB) obj3;
                dLG4I dlg4i = (dLG4I) obj2;
                String str3 = (String) obj;
                str3.getClass();
                bcoboemnl.setValue(str3);
                Float YjE2wtb2 = HmzFimK.YjE2wtb2(str3);
                if (YjE2wtb2 != null) {
                    float floatValue = YjE2wtb2.floatValue();
                    if (Math.abs(floatValue) <= Float.MAX_VALUE) {
                        float f2 = byduvztb.UgSSdblux;
                        if (floatValue <= byduvztb.HFMOOd6dn) {
                            break;
                        }
                    }
                    YjE2wtb2 = null;
                    if (YjE2wtb2 != null) {
                        float floatValue2 = YjE2wtb2.floatValue();
                        Model3D_eCfmV JDp16 = ecfmv.JDp16(str, floatValue2 / f);
                        float Wfzx5PyIL = JDp16.Wfzx5PyIL(str) * f;
                        if (Wfzx5PyIL != floatValue2) {
                            bcoboemnl.setValue(Timeline_L4D3H2.nxY6Wnl(Wfzx5PyIL));
                        }
                        dlg4i.invoke(JDp16);
                        break;
                    }
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ Graphics_HMp9Rvc0A(bcOBOeMNL bcoboemnl, byduVZTB byduvztb, String str, float f, dLG4I dlg4i, Model3D_eCfmV ecfmv) {
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = byduvztb;
        this.AAWjF6fH = str;
        this.QVd7WzeM = f;
        this.wZgCypW = dlg4i;
        this.ETXmI = ecfmv;
    }
}
