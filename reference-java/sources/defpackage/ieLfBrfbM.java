package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class ieLfBrfbM extends ml5g8EE implements HZG6iE9 {
    public wipCQj AAWjF6fH;
    public Mutex ADIKda;
    public ZWIqQ ETXmI;
    public final /* synthetic */ ZWIqQ K9OlLG;
    public int LyrUgTu;
    public GDlMcAC QVd7WzeM;
    public final /* synthetic */ boolean VqSO4Lt;
    public final /* synthetic */ GDlMcAC qLct9R1Ik;
    public final /* synthetic */ wipCQj wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ieLfBrfbM(wipCQj wipcqj, ZWIqQ zWIqQ, boolean Ads_z, GDlMcAC gDlMcAC, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = wipcqj;
        this.K9OlLG = zWIqQ;
        this.VqSO4Lt = Ads_z;
        this.qLct9R1Ik = gDlMcAC;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ieLfBrfbM(this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ieLfBrfbM) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b7, code lost:
    
        return defpackage.RHta768t.f6rOkeW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009a, code lost:
    
        if (defpackage.wipCQj.f6rOkeW(r8, r2, r19) == r15) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (r5 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.K54fJgGL(r14, r9, r19) == r15) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [IIKfq5vsI] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean Ads_z;
        GDlMcAC gDlMcAC;
        ZWIqQ zWIqQ;
        int i;
        wipCQj wipcqj;
        IIKfq5vsI iIKfq5vsI;
        Object obj2;
        ?? r1 = this.LyrUgTu;
        ZWIqQ zWIqQ2 = this.K9OlLG;
        boolean z2 = this.VqSO4Lt;
        wipCQj wipcqj2 = this.wZgCypW;
        Object obj3 = null;
        boolean z3 = false;
        Float f = null;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            try {
                try {
                    try {
                        if (r1 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            IIKfq5vsI iIKfq5vsI2 = wipcqj2.rj2oTU;
                            gDlMcAC = this.qLct9R1Ik;
                            this.ADIKda = iIKfq5vsI2;
                            this.AAWjF6fH = wipcqj2;
                            this.QVd7WzeM = gDlMcAC;
                            this.ETXmI = zWIqQ2;
                            this.yzolvGg = 0;
                            this.LyrUgTu = 1;
                            if (iIKfq5vsI2.l844Z(this) != chvqd) {
                                zWIqQ = zWIqQ2;
                                i = 0;
                                wipcqj = wipcqj2;
                                iIKfq5vsI = iIKfq5vsI2;
                            }
                            return chvqd;
                        }
                        if (r1 == 1) {
                            int i2 = this.yzolvGg;
                            ZWIqQ zWIqQ3 = this.ETXmI;
                            gDlMcAC = this.QVd7WzeM;
                            wipCQj wipcqj3 = this.AAWjF6fH;
                            ?? r12 = this.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            i = i2;
                            iIKfq5vsI = r12;
                            wipcqj = wipcqj3;
                            zWIqQ = zWIqQ3;
                        } else if (r1 == 2) {
                            Object obj4 = this.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            obj2 = obj4;
                            try {
                                r1 = (IIKfq5vsI) obj2;
                                r1.pCMOplmOO(null);
                                this.ADIKda = null;
                                this.LyrUgTu = 3;
                            } catch (Exception unused) {
                                Ads_z = true;
                                wipcqj2.ADIKda(Ads_z);
                            }
                        } else {
                            if (r1 != 3) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                        FNuV1kd fNuV1kd = wipcqj.qLct9R1Ik;
                        int i3 = i;
                        Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc((Object) gDlMcAC, (Object) zWIqQ, (Object) wipcqj, (Skjdi) (z3 ? 1 : 0), 12);
                        this.ADIKda = iIKfq5vsI;
                        this.AAWjF6fH = null;
                        this.QVd7WzeM = null;
                        this.ETXmI = null;
                        this.yzolvGg = i3;
                        this.LyrUgTu = 2;
                        obj2 = iIKfq5vsI;
                    } finally {
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } finally {
                if (z2) {
                    wipcqj2.pCMOplmOO(false);
                    wipcqj2.AAWjF6fH(null);
                }
            }
        } catch (Exception unused2) {
            Ads_z = true;
            wipcqj2.ADIKda(Ads_z);
        }
    }
}
