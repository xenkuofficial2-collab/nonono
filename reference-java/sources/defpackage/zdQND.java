package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class zdQND extends ml5g8EE implements HZG6iE9 {
    public wipCQj AAWjF6fH;
    public Mutex ADIKda;
    public float[] ETXmI;
    public int K9OlLG;
    public final /* synthetic */ float[] LjzdkTaiR;
    public hJA4O4PD7 LyrUgTu;
    public final /* synthetic */ wipCQj O6GpiiET;
    public ZWIqQ QVd7WzeM;
    public float VqSO4Lt;
    public final /* synthetic */ hJA4O4PD7 YjE2wtb2;
    public final /* synthetic */ float efpUr;
    public final /* synthetic */ int kYyJL6z;
    public final /* synthetic */ aUIWPV nccOKIk2y;
    public float qLct9R1Ik;
    public int rGxYDgGQl;
    public boolean rj2oTU;
    public final /* synthetic */ int u7AVZt5;
    public final /* synthetic */ ZWIqQ v1apS;
    public final /* synthetic */ boolean wDcZsq;
    public final /* synthetic */ float wG8XtF;
    public int wZgCypW;
    public aUIWPV yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zdQND(wipCQj wipcqj, ZWIqQ zWIqQ, float[] fArr, int i, int i2, aUIWPV auiwpv, float f, float f2, hJA4O4PD7 hja4o4pd7, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.O6GpiiET = wipcqj;
        this.v1apS = zWIqQ;
        this.LjzdkTaiR = fArr;
        this.kYyJL6z = i;
        this.u7AVZt5 = i2;
        this.nccOKIk2y = auiwpv;
        this.efpUr = f;
        this.wG8XtF = f2;
        this.YjE2wtb2 = hja4o4pd7;
        this.wDcZsq = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new zdQND(this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((zdQND) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ca, code lost:
    
        if (defpackage.wipCQj.f6rOkeW(r5, r2, r28) == r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b8, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.K54fJgGL(r3, r16, r28) == r8) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r7v6, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        float[] fArr;
        int i;
        int i2;
        aUIWPV auiwpv;
        float f;
        float f2;
        hJA4O4PD7 hja4o4pd7;
        ZWIqQ zWIqQ;
        boolean Ads_z;
        wipCQj wipcqj;
        IIKfq5vsI iIKfq5vsI;
        Object obj2;
        ?? r1 = this.rGxYDgGQl;
        ZWIqQ zWIqQ2 = this.v1apS;
        wipCQj wipcqj2 = this.O6GpiiET;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            try {
            } catch (Throwable th) {
                ((IIKfq5vsI) r1).pCMOplmOO(null);
                throw th;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            wipcqj2.ADIKda(true);
        }
        if (r1 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            IIKfq5vsI iIKfq5vsI2 = wipcqj2.rj2oTU;
            fArr = this.LjzdkTaiR;
            i = this.kYyJL6z;
            i2 = this.u7AVZt5;
            auiwpv = this.nccOKIk2y;
            f = this.efpUr;
            f2 = this.wG8XtF;
            hja4o4pd7 = this.YjE2wtb2;
            boolean z2 = this.wDcZsq;
            this.ADIKda = iIKfq5vsI2;
            this.AAWjF6fH = wipcqj2;
            this.QVd7WzeM = zWIqQ2;
            this.ETXmI = fArr;
            this.yzolvGg = auiwpv;
            this.LyrUgTu = hja4o4pd7;
            this.wZgCypW = i;
            this.K9OlLG = i2;
            this.VqSO4Lt = f;
            this.qLct9R1Ik = f2;
            this.rj2oTU = z2;
            this.rGxYDgGQl = 1;
            if (iIKfq5vsI2.l844Z(this) != chvqd) {
                zWIqQ = zWIqQ2;
                Ads_z = z2;
                wipcqj = wipcqj2;
                iIKfq5vsI = iIKfq5vsI2;
            }
            return chvqd;
        }
        if (r1 == 1) {
            boolean z3 = this.rj2oTU;
            f2 = this.qLct9R1Ik;
            f = this.VqSO4Lt;
            i2 = this.K9OlLG;
            i = this.wZgCypW;
            hja4o4pd7 = this.LyrUgTu;
            auiwpv = this.yzolvGg;
            fArr = this.ETXmI;
            ZWIqQ zWIqQ3 = this.QVd7WzeM;
            wipcqj = this.AAWjF6fH;
            ?? r7 = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            Ads_z = z3;
            zWIqQ = zWIqQ3;
            iIKfq5vsI = r7;
        } else {
            if (r1 != 2) {
                if (r1 == 3) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return RHta768t.f6rOkeW;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj3 = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            obj2 = obj3;
            ((IIKfq5vsI) obj2).pCMOplmOO(null);
            this.ADIKda = null;
            r1 = 3;
            this.rGxYDgGQl = 3;
        }
        float f3 = f2;
        float f4 = f;
        int i3 = i2;
        int i4 = i;
        hJA4O4PD7 hja4o4pd72 = hja4o4pd7;
        aUIWPV auiwpv2 = auiwpv;
        float[] fArr2 = fArr;
        FNuV1kd fNuV1kd = wipcqj.qLct9R1Ik;
        f05XZMsAq f05xzmsaq = new f05XZMsAq(wipcqj, zWIqQ, fArr2, i4, i3, auiwpv2, f4, f3, hja4o4pd72, Ads_z, null);
        this.ADIKda = iIKfq5vsI;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = 0;
        this.K9OlLG = 0;
        this.rGxYDgGQl = 2;
        obj2 = iIKfq5vsI;
    }
}
