package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class Graphics_DH2cbX extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 2;
    public Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_DH2cbX(Context context, dxk4a dxk4aVar, int i, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = context;
        this.LyrUgTu = dxk4aVar;
        this.QVd7WzeM = i;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        switch (i) {
            case 0:
                return new Graphics_DH2cbX((ljNPIuUHy) this.yzolvGg, (String) this.LyrUgTu, (GDlMcAC) obj3, (dLG4I) obj2, skjdi);
            case 1:
                return new Graphics_DH2cbX((wipCQj) obj3, (ZWIqQ) obj2, skjdi);
            default:
                return new Graphics_DH2cbX((Context) this.yzolvGg, (dxk4a) this.LyrUgTu, this.QVd7WzeM, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi);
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
        return ((Graphics_DH2cbX) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.K54fJgGL(r7, r8, r18) == UI_r6) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:44:0x00e5, B:46:0x011e, B:48:0x012a, B:51:0x012e, B:53:0x013c, B:55:0x014a, B:56:0x014e, B:58:0x0154, B:60:0x015d, B:61:0x0171, B:62:0x017d, B:64:0x00f9, B:68:0x0181), top: B:43:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:44:0x00e5, B:46:0x011e, B:48:0x012a, B:51:0x012e, B:53:0x013c, B:55:0x014a, B:56:0x014e, B:58:0x0154, B:60:0x015d, B:61:0x0171, B:62:0x017d, B:64:0x00f9, B:68:0x0181), top: B:43:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Type inference failed for: r1v13, types: [IIKfq5vsI] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x011a -> B:42:0x011e). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Model3D_eCfmV ecfmv;
        Object K54fJgGL;
        DataModel_yluye yluyeVar;
        wipCQj wipcqj;
        ZWIqQ zWIqQ;
        int i2;
        Object obj2;
        Object obj3;
        bcOBOeMNL bcoboemnl;
        Object ezDzCv6;
        int i3 = this.ADIKda;
        boolean Ads_z = false;
        boolean z2 = false;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.K9OlLG;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj5 = this.wZgCypW;
        Skjdi skjdi = null;
        switch (i3) {
            case 0:
                String str = (String) this.LyrUgTu;
                ljNPIuUHy ljnpiuuhy = (ljNPIuUHy) this.yzolvGg;
                int i4 = this.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i = 0;
                    ecfmv = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(obj4, (Object) ecfmv, (Skjdi) null, 1, false);
                    this.ETXmI = ecfmv;
                    this.AAWjF6fH = i;
                    this.QVd7WzeM = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, ryQn1YFc, this);
                    if (K54fJgGL == chvqd) {
                    }
                    yluyeVar = (DataModel_yluye) K54fJgGL;
                    Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
                    if (yluyeVar == null) {
                    }
                    return rHta768t;
                }
                if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.AAWjF6fH;
                Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) this.ETXmI;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ecfmv = ecfmv3;
                    K54fJgGL = obj;
                    yluyeVar = (DataModel_yluye) K54fJgGL;
                    Model3D_eCfmV ecfmv22 = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
                    if (yluyeVar == null) {
                        ljnpiuuhy.ul9uLJUM(str);
                    } else {
                        Object obj6 = yluyeVar.ADIKda;
                        Object obj7 = yluyeVar.AAWjF6fH;
                        if (ecfmv22.VqSO4Lt.equals(ecfmv.VqSO4Lt)) {
                            if (((Boolean) ljnpiuuhy.ul9uLJUM.f6rOkeW()).booleanValue()) {
                                ljnpiuuhy.ul9uLJUM(str);
                            } else if (ecfmv22.fOimT(ecfmv)) {
                                if (((Number) obj7).intValue() > 0) {
                                    ljnpiuuhy.ezDzCv6.invoke(((Model3D_eCfmV) obj6).Jtx7w0m(ecfmv22.ezDzCv6).s58UT5AXy(ecfmv22.LyrUgTu));
                                }
                                ljnpiuuhy.ul9uLJUM((String) ((GDlMcAC) obj5).whjgU(ecfmv, obj6, obj7));
                            } else {
                                i++;
                                if (i >= 3) {
                                    ljnpiuuhy.ul9uLJUM(str);
                                }
                                ecfmv = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
                                NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                                Graphics_RyQn1YFc ryQn1YFc2 = new Graphics_RyQn1YFc(obj4, (Object) ecfmv, (Skjdi) null, 1, false);
                                this.ETXmI = ecfmv;
                                this.AAWjF6fH = i;
                                this.QVd7WzeM = 1;
                                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, ryQn1YFc2, this);
                                if (K54fJgGL == chvqd) {
                                    return chvqd;
                                }
                                yluyeVar = (DataModel_yluye) K54fJgGL;
                                Model3D_eCfmV ecfmv222 = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
                                if (yluyeVar == null) {
                                }
                            }
                        }
                    }
                    return rHta768t;
                } finally {
                    ljnpiuuhy.ezDzCv6(false);
                }
            case 1:
                ?? r1 = this.QVd7WzeM;
                try {
                    if (r1 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        wipCQj wipcqj2 = (wipCQj) obj5;
                        IIKfq5vsI iIKfq5vsI = wipcqj2.rj2oTU;
                        ZWIqQ zWIqQ2 = (ZWIqQ) obj4;
                        this.ETXmI = iIKfq5vsI;
                        this.yzolvGg = wipcqj2;
                        this.LyrUgTu = zWIqQ2;
                        this.AAWjF6fH = 0;
                        this.QVd7WzeM = 1;
                        if (iIKfq5vsI.l844Z(this) != chvqd) {
                            wipcqj = wipcqj2;
                            zWIqQ = zWIqQ2;
                            i2 = 0;
                            obj2 = iIKfq5vsI;
                        }
                        return chvqd;
                    }
                    if (r1 != 1) {
                        if (r1 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Object obj8 = (Mutex) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj3 = obj8;
                        return rHta768t;
                    }
                    int i5 = this.AAWjF6fH;
                    ZWIqQ zWIqQ3 = (ZWIqQ) this.LyrUgTu;
                    wipCQj wipcqj3 = (wipCQj) this.yzolvGg;
                    Object obj9 = (Mutex) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    i2 = i5;
                    obj2 = obj9;
                    wipcqj = wipcqj3;
                    zWIqQ = zWIqQ3;
                    FNuV1kd fNuV1kd = wipcqj.qLct9R1Ik;
                    MPTrHZm mPTrHZm = new MPTrHZm(zWIqQ, skjdi, z2 ? 1 : 0);
                    this.ETXmI = obj2;
                    this.yzolvGg = null;
                    this.LyrUgTu = null;
                    this.AAWjF6fH = i2;
                    this.QVd7WzeM = 2;
                    obj3 = obj2;
                    break;
                } finally {
                    ((IIKfq5vsI) r1).pCMOplmOO(null);
                }
            default:
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_VeIeXWM veIeXWM = Graphics_Zhxy6.f6rOkeW;
                    bcoboemnl2.setValue(Boolean.FALSE);
                    bcoboemnl = (bcOBOeMNL) obj4;
                    Context context = (Context) this.yzolvGg;
                    dxk4a dxk4aVar = (dxk4a) this.LyrUgTu;
                    int i7 = this.QVd7WzeM;
                    this.ETXmI = bcoboemnl;
                    this.AAWjF6fH = 1;
                    ezDzCv6 = Graphics_Zhxy6.ezDzCv6(context, dxk4aVar, i7, this);
                    if (ezDzCv6 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i6 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl = bcoboemnl3;
                    ezDzCv6 = obj;
                }
                Graphics_VeIeXWM veIeXWM2 = Graphics_Zhxy6.f6rOkeW;
                bcoboemnl.setValue((Bitmap) ezDzCv6);
                bcoboemnl2.setValue(Boolean.TRUE);
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_DH2cbX(wipCQj wipcqj, ZWIqQ zWIqQ, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = wipcqj;
        this.K9OlLG = zWIqQ;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_DH2cbX(ljNPIuUHy ljnpiuuhy, String str, GDlMcAC gDlMcAC, dLG4I dlg4i, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = ljnpiuuhy;
        this.LyrUgTu = str;
        this.wZgCypW = gDlMcAC;
        this.K9OlLG = dlg4i;
    }
}
