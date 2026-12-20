package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xjVcQuiZZ extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Context QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ xjVcQuiZZ(Context context, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = context;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 0);
            case 1:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 1);
            case 2:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 2);
            case 3:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 3);
            case 4:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 4);
            case 5:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 5);
            default:
                return new xjVcQuiZZ(this.QVd7WzeM, skjdi, 6);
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
        return ((xjVcQuiZZ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0232, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(3500, r7) == r4) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0222, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(1500, r7) == r4) goto L117;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = 2;
        final int i2 = 1;
        Skjdi skjdi = null;
        switch (this.ADIKda) {
            case 0:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                cHVQD chvqd = cHVQD.ADIKda;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (NhtWj.ezDzCv6().isEmpty()) {
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                        DeviceTrustCheck lFDtkYYx = new DeviceTrustCheck(this.QVd7WzeM, skjdi, i);
                        this.AAWjF6fH = 1;
                        obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, lFDtkYYx, this);
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                YMaSk yMaSk = (YMaSk) obj;
                if (yMaSk != null && NhtWj.ezDzCv6().isEmpty()) {
                    ArrayList arrayList = yMaSk.whjgU;
                    NhtWj.ul9uLJUM = yMaSk.f6rOkeW;
                    NhtWj.ezDzCv6.setValue(arrayList);
                }
                return rHta768t;
            case 1:
                Context context = this.QVd7WzeM;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        MevgZs4ba.f6rOkeW(context, tq7Hefm.AAWjF6fH, iSrlW8ZYG.ADIKda);
                        return RHta768t.f6rOkeW;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                MevgZs4ba.f6rOkeW(context, tq7Hefm.ADIKda, iSrlW8ZYG.ADIKda);
                this.AAWjF6fH = 2;
                break;
            case 2:
                cHVQD chvqd3 = cHVQD.ADIKda;
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                    DeviceTrustCheck lFDtkYYx2 = new DeviceTrustCheck(this.QVd7WzeM, skjdi, 3);
                    this.AAWjF6fH = 1;
                    if (EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, lFDtkYYx2, this) == chvqd3) {
                        return chvqd3;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 3:
                cHVQD chvqd4 = cHVQD.ADIKda;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    oEHRlpc oehrlpc = oEHRlpc.f6rOkeW;
                    Context context2 = this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    if (oehrlpc.l844Z(context2, this) == chvqd4) {
                        return chvqd4;
                    }
                } else {
                    if (i6 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 4:
                cHVQD chvqd5 = cHVQD.ADIKda;
                int i7 = this.AAWjF6fH;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Context context3 = this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(this));
                    fphcpxco.rj2oTU();
                    t6ITW t6itw = new t6ITW(fphcpxco);
                    final gh0 ul9uLJUM = gh0.ul9uLJUM();
                    synchronized (ul9uLJUM.ul9uLJUM) {
                        try {
                            if (ul9uLJUM.UgSSdblux) {
                                ul9uLJUM.l844Z.add(t6itw);
                            } else if (ul9uLJUM.HFMOOd6dn) {
                                ul9uLJUM.l844Z();
                                if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                                    fphcpxco.resumeWith(RHta768t.f6rOkeW);
                                }
                            } else {
                                ul9uLJUM.UgSSdblux = true;
                                ul9uLJUM.l844Z.add(t6itw);
                                if (context3 == null) {
                                    Analytics_hLre3N.wZgCypW("Context cannot be null.");
                                    return null;
                                }
                                synchronized (ul9uLJUM.pCMOplmOO) {
                                    try {
                                        try {
                                            ul9uLJUM.whjgU(context3);
                                            ly lyVar = ul9uLJUM.ADIKda;
                                            if (lyVar != null) {
                                                lyVar.jjkMY231E(new Ads_kb0(1, ul9uLJUM));
                                                ul9uLJUM.ADIKda.hpecdqBCZ(new Ads_nj());
                                            }
                                            ul9uLJUM.AAWjF6fH.getClass();
                                            ul9uLJUM.AAWjF6fH.getClass();
                                        } catch (RemoteException unused) {
                                            s90.AAWjF6fH(5);
                                        }
                                        PoseTrack_tc.f6rOkeW(context3);
                                        if (((Boolean) yd.f6rOkeW.udFZ2CUi()).booleanValue()) {
                                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nK3JlSVix)).booleanValue()) {
                                                s90.ezDzCv6("Initializing on bg thread");
                                                o4.f6rOkeW.execute(new Runnable() { // from class: mf0
                                                    @Override // java.lang.Runnable
                                                    public final /* synthetic */ void run() {
                                                        int Ads_i8 = i2;
                                                        gh0 gh0Var = ul9uLJUM;
                                                        switch (Ads_i8) {
                                                            case 0:
                                                                synchronized (gh0Var.pCMOplmOO) {
                                                                    gh0Var.ezDzCv6();
                                                                }
                                                                return;
                                                            default:
                                                                synchronized (gh0Var.pCMOplmOO) {
                                                                    gh0Var.ezDzCv6();
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                ul9uLJUM.f6rOkeW = new yd0(context3, PIWWIs.INTERSTITIAL);
                                                ul9uLJUM.whjgU = new yd0(context3, PIWWIs.REWARDED);
                                                ul9uLJUM.ezDzCv6 = new yd0(context3, PIWWIs.APP_OPEN_AD);
                                            }
                                        }
                                        if (((Boolean) yd.whjgU.udFZ2CUi()).booleanValue()) {
                                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nK3JlSVix)).booleanValue()) {
                                                final int Ads_i8 = 0;
                                                o4.whjgU.execute(new Runnable() { // from class: mf0
                                                    @Override // java.lang.Runnable
                                                    public final /* synthetic */ void run() {
                                                        int i82 = Ads_i8;
                                                        gh0 gh0Var = ul9uLJUM;
                                                        switch (i82) {
                                                            case 0:
                                                                synchronized (gh0Var.pCMOplmOO) {
                                                                    gh0Var.ezDzCv6();
                                                                }
                                                                return;
                                                            default:
                                                                synchronized (gh0Var.pCMOplmOO) {
                                                                    gh0Var.ezDzCv6();
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                ul9uLJUM.f6rOkeW = new yd0(context3, PIWWIs.INTERSTITIAL);
                                                ul9uLJUM.whjgU = new yd0(context3, PIWWIs.REWARDED);
                                                ul9uLJUM.ezDzCv6 = new yd0(context3, PIWWIs.APP_OPEN_AD);
                                            }
                                        }
                                        s90.ezDzCv6("Initializing on calling thread");
                                        ul9uLJUM.ezDzCv6();
                                        ul9uLJUM.f6rOkeW = new yd0(context3, PIWWIs.INTERSTITIAL);
                                        ul9uLJUM.whjgU = new yd0(context3, PIWWIs.REWARDED);
                                        ul9uLJUM.ezDzCv6 = new yd0(context3, PIWWIs.APP_OPEN_AD);
                                    } finally {
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    if (fphcpxco.VqSO4Lt() == chvqd5) {
                        return chvqd5;
                    }
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 5:
                cHVQD chvqd6 = cHVQD.ADIKda;
                int UI_i9 = this.AAWjF6fH;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG3 = Mw1GEbyG.QVd7WzeM;
                    xjVcQuiZZ xjvcquizz = new xjVcQuiZZ(this.QVd7WzeM, skjdi, 4);
                    this.AAWjF6fH = 1;
                    if (EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG3, xjvcquizz, this) == chvqd6) {
                        return chvqd6;
                    }
                } else {
                    if (UI_i9 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            default:
                cHVQD chvqd7 = cHVQD.ADIKda;
                int i10 = this.AAWjF6fH;
                if (i10 != 0) {
                    if (i10 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context4 = this.QVd7WzeM;
                this.AAWjF6fH = 1;
                PoseTrack_fPHcPXCO fphcpxco2 = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(this));
                fphcpxco2.rj2oTU();
                so.f6rOkeW(context4, DepthMeshTextureRenderer.jFnKp ? "Ads_ca-app-pub-3940256099942544/5224354917" : "Ads_ca-app-pub-3666250555789548/3176909747", new EOjDpU(new kvO9QgP(1)), new UUZ7Pm(fphcpxco2));
                Object VqSO4Lt = fphcpxco2.VqSO4Lt();
                return VqSO4Lt == chvqd7 ? chvqd7 : VqSO4Lt;
        }
    }
}
