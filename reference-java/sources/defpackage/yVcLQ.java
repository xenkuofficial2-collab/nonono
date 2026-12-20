package defpackage;

import android.os.Handler;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class yVcLQ extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 3;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public yVcLQ(boolean Ads_z, NVU1I76T nvu1i76t, BRbRmh4 bRbRmh4, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = Ads_z;
        this.yzolvGg = nvu1i76t;
        this.LyrUgTu = bRbRmh4;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        switch (i) {
            case 0:
                return new yVcLQ(this.QVd7WzeM, (bcOBOeMNL) this.ETXmI, (bcOBOeMNL) obj3, (VyuNBw) obj2, skjdi);
            case 1:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
                return new yVcLQ(this.QVd7WzeM, (NVU1I76T) obj3, (BRbRmh4) obj2, bcoboemnl, skjdi);
            case 2:
                return new yVcLQ((trRDpaY) this.ETXmI, this.QVd7WzeM, (xrwK4I) obj3, (OeH2scV0n) obj2, skjdi);
            default:
                return new yVcLQ((bcOBOeMNL) obj3, this.QVd7WzeM, (fz3a4) obj2, skjdi);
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
        return ((yVcLQ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0166, code lost:
    
        if (defpackage.ModelVideoImportPipeline.JDp16(r1, r2, r16) == r0) goto L58;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        switch (this.ADIKda) {
            case 0:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                int i = this.AAWjF6fH;
                if (i == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl.setValue(null);
                    if (this.QVd7WzeM) {
                        nioH8zx efpUr = ModelVideoImportPipeline.efpUr(EffectDef_lpDEzQ097.udFZ2CUi(new VOBpJf((bcOBOeMNL) this.yzolvGg, 10)), -1);
                        be7B4w be7b4w = new be7B4w((VyuNBw) this.LyrUgTu, 0, bcoboemnl);
                        this.AAWjF6fH = 1;
                        if (efpUr.f6rOkeW(be7b4w, this) == chvqd) {
                            return chvqd;
                        }
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t;
            case 1:
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i2 = this.AAWjF6fH;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        do {
                            long nanoTime = System.nanoTime();
                            long QVd7WzeM = ((NVU1I76T) this.yzolvGg).QVd7WzeM();
                            BRbRmh4 bRbRmh4 = (BRbRmh4) this.LyrUgTu;
                            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.ETXmI;
                            List list = Timeline_G5BExk.f6rOkeW;
                            bRbRmh4.UgSSdblux((List) ((dLG4I) ((igZqu) bcoboemnl2.getValue())).invoke(new Long(QVd7WzeM)), QVd7WzeM, true, nanoTime);
                            this.AAWjF6fH = 1;
                        } while (EffectDef_vg0.nccOKIk2y(40L, this) != chvqd2);
                        return chvqd2;
                    } catch (Throwable th) {
                        long HFMOOd6dn = ((NVU1I76T) this.yzolvGg).HFMOOd6dn();
                        BRbRmh4 bRbRmh42 = (BRbRmh4) this.LyrUgTu;
                        bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                        List list2 = Timeline_G5BExk.f6rOkeW;
                        bRbRmh42.UgSSdblux((List) ((dLG4I) ((igZqu) bcoboemnl3.getValue())).invoke(new Long(HFMOOd6dn)), HFMOOd6dn, false, System.nanoTime());
                        throw th;
                    }
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                boolean Ads_z = this.QVd7WzeM;
                Handler handler = MevgZs4ba.f6rOkeW;
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                GLRender_lIOc7qPJY.nccOKIk2y = Ads_z;
                if (!Ads_z) {
                    Handler handler2 = GLRender_lIOc7qPJY.HFMOOd6dn;
                    GLRender_jWmbC7V0 jwmbc7v0 = GLRender_lIOc7qPJY.YjE2wtb2;
                    handler2.removeCallbacks(jwmbc7v0);
                    handler2.post(jwmbc7v0);
                }
                if (!this.QVd7WzeM) {
                    NkUGF udFZ2CUi = EffectDef_lpDEzQ097.udFZ2CUi(new Billing_d7QC5z58(new QROAZ3((NVU1I76T) this.yzolvGg, 2), 23, new vQg7V((bcOBOeMNL) this.ETXmI, 15)));
                    g2uLu g2ulu = new g2uLu((BRbRmh4) this.LyrUgTu, null);
                    this.AAWjF6fH = 2;
                    break;
                }
                do {
                    long nanoTime2 = System.nanoTime();
                    long QVd7WzeM2 = ((NVU1I76T) this.yzolvGg).QVd7WzeM();
                    BRbRmh4 bRbRmh43 = (BRbRmh4) this.LyrUgTu;
                    bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) this.ETXmI;
                    List list3 = Timeline_G5BExk.f6rOkeW;
                    bRbRmh43.UgSSdblux((List) ((dLG4I) ((igZqu) bcoboemnl22.getValue())).invoke(new Long(QVd7WzeM2)), QVd7WzeM2, true, nanoTime2);
                    this.AAWjF6fH = 1;
                } while (EffectDef_vg0.nccOKIk2y(40L, this) != chvqd2);
                return chvqd2;
            case 2:
                cHVQD chvqd3 = cHVQD.ADIKda;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay = (trRDpaY) this.ETXmI;
                    Float f = new Float(this.QVd7WzeM ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                    xrwK4I xrwk4i = (xrwK4I) this.yzolvGg;
                    this.AAWjF6fH = 1;
                    if (trRDpaY.ezDzCv6(trrdpay, f, xrwk4i, null, this, 12) == chvqd3) {
                        return chvqd3;
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                ((OeH2scV0n) this.LyrUgTu).f6rOkeW();
                return RHta768t.f6rOkeW;
            default:
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.yzolvGg;
                cHVQD chvqd4 = cHVQD.ADIKda;
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Vn6PGL vn6PGL = (Vn6PGL) bcoboemnl4.getValue();
                    if (vn6PGL != null) {
                        boolean z2 = this.QVd7WzeM;
                        fz3a4 fz3a4Var = (fz3a4) this.LyrUgTu;
                        iUNvx rGoCLKT = z2 ? new RGoCLKT(vn6PGL) : new PHSQKfgDR(vn6PGL);
                        if (fz3a4Var != null) {
                            this.ETXmI = bcoboemnl4;
                            this.AAWjF6fH = 1;
                            if (fz3a4Var.f6rOkeW(rGoCLKT, this) == chvqd4) {
                                return chvqd4;
                            }
                        }
                    }
                    return RHta768t.f6rOkeW;
                }
                if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bcoboemnl4 = (bcOBOeMNL) this.ETXmI;
                UI_s6jImW7A.rGxYDgGQl(obj);
                bcoboemnl4.setValue(null);
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public yVcLQ(bcOBOeMNL bcoboemnl, boolean Ads_z, fz3a4 fz3a4Var, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = bcoboemnl;
        this.QVd7WzeM = Ads_z;
        this.LyrUgTu = fz3a4Var;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public yVcLQ(trRDpaY trrdpay, boolean Ads_z, xrwK4I xrwk4i, OeH2scV0n oeH2scV0n, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = trrdpay;
        this.QVd7WzeM = Ads_z;
        this.yzolvGg = xrwk4i;
        this.LyrUgTu = oeH2scV0n;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public yVcLQ(boolean Ads_z, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, VyuNBw vyuNBw, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = Ads_z;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
        this.LyrUgTu = vyuNBw;
    }
}
