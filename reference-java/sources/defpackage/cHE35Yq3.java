package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class cHE35Yq3 extends ml5g8EE implements HZG6iE9 {
    public DataModel_EyVXRY AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public int ETXmI;
    public final /* synthetic */ XOLfdO LyrUgTu;
    public DataModel_EyVXRY QVd7WzeM;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cHE35Yq3(DataModel_EyVXRY eyVXRY, XOLfdO xOLfdO, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = eyVXRY;
        this.LyrUgTu = xOLfdO;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        XOLfdO xOLfdO = this.LyrUgTu;
        switch (i) {
            case 0:
                cHE35Yq3 che35yq3 = new cHE35Yq3(this.QVd7WzeM, xOLfdO, skjdi);
                che35yq3.yzolvGg = obj;
                return che35yq3;
            default:
                cHE35Yq3 che35yq32 = new cHE35Yq3(xOLfdO, skjdi);
                che35yq32.yzolvGg = obj;
                return che35yq32;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((cHE35Yq3) create((dLG4I) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((cHE35Yq3) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (r5.i7GiwZz(r9, r8) != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d9, code lost:
    
        if (defpackage.XOLfdO.GzHHoVv(r5, r8) == r4) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e7, code lost:
    
        if (defpackage.XOLfdO.GzHHoVv(r5, r8) != r4) goto L12;
     */
    /* JADX WARN: Path cross not found for [B:32:0x00ca, B:29:0x00b8], limit reached: 87 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0089 -> B:10:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c5 -> B:10:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cc -> B:10:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d9 -> B:10:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e7 -> B:9:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0133 -> B:60:0x0134). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0137 -> B:61:0x0139). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        dLG4I dlg4i;
        Object obj2;
        umLoksz umloksz;
        DataModel_EyVXRY eyVXRY;
        DataModel_EyVXRY eyVXRY2;
        DataModel_EyVXRY eyVXRY3;
        umLoksz umloksz2;
        umLoksz umloksz3;
        wHzBNO whzbno;
        Object obj3;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        XOLfdO xOLfdO = this.LyrUgTu;
        switch (i) {
            case 0:
                DataModel_EyVXRY eyVXRY4 = this.QVd7WzeM;
                int i2 = this.ETXmI;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    dlg4i = (dLG4I) this.yzolvGg;
                    obj2 = eyVXRY4.ADIKda;
                    if (obj2 instanceof yq0qM) {
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    DataModel_EyVXRY eyVXRY5 = this.AAWjF6fH;
                    dlg4i = (dLG4I) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    wHzBNO whzbno2 = (wHzBNO) obj;
                    eyVXRY5.ADIKda = whzbno2;
                    obj2 = eyVXRY4.ADIKda;
                    if ((obj2 instanceof yq0qM) && !(obj2 instanceof Tw9Vp)) {
                        S38d2qAmg s38d2qAmg = obj2 instanceof S38d2qAmg ? (S38d2qAmg) obj2 : null;
                        if (s38d2qAmg != null) {
                            dlg4i.invoke(s38d2qAmg);
                        }
                        aUIWPV auiwpv = xOLfdO.YjE2wtb2;
                        if (auiwpv != null) {
                            this.yzolvGg = dlg4i;
                            this.AAWjF6fH = eyVXRY4;
                            this.ETXmI = 1;
                            obj = aUIWPV.lfEweIeJ(auiwpv, this);
                            if (obj == chvqd) {
                                return chvqd;
                            }
                            eyVXRY5 = eyVXRY4;
                            wHzBNO whzbno22 = (wHzBNO) obj;
                            eyVXRY5.ADIKda = whzbno22;
                            obj2 = eyVXRY4.ADIKda;
                            return obj2 instanceof yq0qM ? rHta768t : rHta768t;
                        }
                        eyVXRY5 = eyVXRY4;
                        whzbno22 = null;
                        eyVXRY5.ADIKda = whzbno22;
                        obj2 = eyVXRY4.ADIKda;
                        if (obj2 instanceof yq0qM) {
                        }
                    }
                }
            default:
                switch (this.ETXmI) {
                    case 0:
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umloksz = (umLoksz) this.yzolvGg;
                        if (EffectDef_VVuLd.JDp16(umloksz)) {
                            eyVXRY = new DataModel_EyVXRY();
                            aUIWPV auiwpv2 = xOLfdO.YjE2wtb2;
                            if (auiwpv2 != null) {
                                this.yzolvGg = umloksz;
                                this.AAWjF6fH = eyVXRY;
                                this.QVd7WzeM = eyVXRY;
                                this.ETXmI = 1;
                                obj = aUIWPV.lfEweIeJ(auiwpv2, this);
                                if (obj != chvqd) {
                                    eyVXRY2 = eyVXRY;
                                    whzbno = (wHzBNO) obj;
                                    eyVXRY.ADIKda = whzbno;
                                    obj3 = eyVXRY2.ADIKda;
                                    if (obj3 instanceof NGvk07L) {
                                        this.yzolvGg = umloksz;
                                        this.AAWjF6fH = eyVXRY2;
                                        this.QVd7WzeM = null;
                                        this.ETXmI = 2;
                                        if (XOLfdO.VyNX2(xOLfdO, (NGvk07L) obj3, this) != chvqd) {
                                            eyVXRY3 = eyVXRY2;
                                            umloksz2 = umloksz;
                                            cHE35Yq3 che35yq3 = new cHE35Yq3(eyVXRY3, xOLfdO, null);
                                            this.yzolvGg = umloksz2;
                                            this.AAWjF6fH = eyVXRY3;
                                            this.ETXmI = 3;
                                            break;
                                        }
                                    }
                                    if (EffectDef_VVuLd.JDp16(umloksz)) {
                                        return rHta768t;
                                    }
                                }
                                return chvqd;
                            }
                            eyVXRY2 = eyVXRY;
                            whzbno = null;
                            eyVXRY.ADIKda = whzbno;
                            obj3 = eyVXRY2.ADIKda;
                            if (obj3 instanceof NGvk07L) {
                            }
                            if (EffectDef_VVuLd.JDp16(umloksz)) {
                            }
                        }
                    case 1:
                        eyVXRY = this.QVd7WzeM;
                        eyVXRY2 = this.AAWjF6fH;
                        umloksz = (umLoksz) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        whzbno = (wHzBNO) obj;
                        eyVXRY.ADIKda = whzbno;
                        obj3 = eyVXRY2.ADIKda;
                        if (obj3 instanceof NGvk07L) {
                        }
                        if (EffectDef_VVuLd.JDp16(umloksz)) {
                        }
                        break;
                    case 2:
                        eyVXRY3 = this.AAWjF6fH;
                        umloksz2 = (umLoksz) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        cHE35Yq3 che35yq32 = new cHE35Yq3(eyVXRY3, xOLfdO, null);
                        this.yzolvGg = umloksz2;
                        this.AAWjF6fH = eyVXRY3;
                        this.ETXmI = 3;
                        break;
                    case 3:
                        eyVXRY3 = this.AAWjF6fH;
                        umloksz2 = (umLoksz) this.yzolvGg;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        } catch (CancellationException unused) {
                            umloksz3 = umloksz2;
                            this.yzolvGg = umloksz3;
                            this.AAWjF6fH = null;
                            this.ETXmI = 6;
                            break;
                        }
                        umloksz = umloksz2;
                        try {
                        } catch (CancellationException unused2) {
                            umloksz3 = umloksz;
                            this.yzolvGg = umloksz3;
                            this.AAWjF6fH = null;
                            this.ETXmI = 6;
                        }
                        Object obj4 = eyVXRY3.ADIKda;
                        if (obj4 instanceof yq0qM) {
                            this.yzolvGg = umloksz;
                            this.AAWjF6fH = null;
                            this.ETXmI = 4;
                            if (XOLfdO.eqTAAq9U7(xOLfdO, (yq0qM) obj4, this) == chvqd) {
                                return chvqd;
                            }
                            if (EffectDef_VVuLd.JDp16(umloksz)) {
                            }
                        } else {
                            if (obj4 instanceof Tw9Vp) {
                                this.yzolvGg = umloksz;
                                this.AAWjF6fH = null;
                                this.ETXmI = 5;
                                break;
                            }
                            if (EffectDef_VVuLd.JDp16(umloksz)) {
                            }
                        }
                        break;
                    case 4:
                        umloksz3 = (umLoksz) this.yzolvGg;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        } catch (CancellationException unused3) {
                            this.yzolvGg = umloksz3;
                            this.AAWjF6fH = null;
                            this.ETXmI = 6;
                            break;
                        }
                        umloksz = umloksz3;
                        if (EffectDef_VVuLd.JDp16(umloksz)) {
                        }
                        break;
                    case 5:
                        umloksz3 = (umLoksz) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umloksz = umloksz3;
                        if (EffectDef_VVuLd.JDp16(umloksz)) {
                        }
                        break;
                    case 6:
                        umloksz3 = (umLoksz) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umloksz = umloksz3;
                        if (EffectDef_VVuLd.JDp16(umloksz)) {
                        }
                        break;
                    default:
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cHE35Yq3(XOLfdO xOLfdO, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = xOLfdO;
    }
}
