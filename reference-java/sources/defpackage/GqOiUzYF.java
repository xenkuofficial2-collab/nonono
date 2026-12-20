package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class GqOiUzYF extends ml5g8EE implements HZG6iE9 {
    public wipCQj AAWjF6fH;
    public Mutex ADIKda;
    public A77b6Fzh ETXmI;
    public final /* synthetic */ dLG4I K9OlLG;
    public int LyrUgTu;
    public ZWIqQ QVd7WzeM;
    public final /* synthetic */ Model3D_eCfmV VqSO4Lt;
    public final /* synthetic */ ZWIqQ qLct9R1Ik;
    public final /* synthetic */ A77b6Fzh rj2oTU;
    public final /* synthetic */ wipCQj wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public GqOiUzYF(wipCQj wipcqj, dLG4I dlg4i, Model3D_eCfmV ecfmv, ZWIqQ zWIqQ, A77b6Fzh a77b6Fzh, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = wipcqj;
        this.K9OlLG = dlg4i;
        this.VqSO4Lt = ecfmv;
        this.qLct9R1Ik = zWIqQ;
        this.rj2oTU = a77b6Fzh;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new GqOiUzYF(this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((GqOiUzYF) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        IIKfq5vsI iIKfq5vsI;
        ZWIqQ zWIqQ;
        A77b6Fzh a77b6Fzh;
        int i;
        wipCQj wipcqj;
        A77b6Fzh a77b6Fzh2;
        Throwable th;
        Mutex mutex;
        int i2 = this.LyrUgTu;
        wipCQj wipcqj2 = this.wZgCypW;
        Skjdi skjdi = null;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            try {
            } catch (Throwable th2) {
                wipcqj2.pCMOplmOO(false);
                wipcqj2.AAWjF6fH(null);
                throw th2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            wipcqj2.ADIKda(true);
        }
        try {
            if (i2 == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                iIKfq5vsI = wipcqj2.rj2oTU;
                zWIqQ = this.qLct9R1Ik;
                a77b6Fzh = this.rj2oTU;
                this.ADIKda = iIKfq5vsI;
                this.AAWjF6fH = wipcqj2;
                this.QVd7WzeM = zWIqQ;
                this.ETXmI = a77b6Fzh;
                this.yzolvGg = 0;
                this.LyrUgTu = 1;
                if (iIKfq5vsI.l844Z(this) != chvqd) {
                    i = 0;
                    wipcqj = wipcqj2;
                }
                return chvqd;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex = this.ADIKda;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) obj;
                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                    this.K9OlLG.invoke(this.VqSO4Lt.Iae6nVod2(guo9vfan));
                    wipcqj2.ezDzCv6();
                    wipcqj2.pCMOplmOO(false);
                    wipcqj2.AAWjF6fH(null);
                    return RHta768t.f6rOkeW;
                } catch (Throwable th3) {
                    th = th3;
                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                    throw th;
                }
            }
            i = this.yzolvGg;
            a77b6Fzh = this.ETXmI;
            zWIqQ = this.QVd7WzeM;
            wipCQj wipcqj3 = this.AAWjF6fH;
            ?? r8 = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            iIKfq5vsI = r8;
            wipcqj = wipcqj3;
            FNuV1kd fNuV1kd = wipcqj.qLct9R1Ik;
            Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(zWIqQ, a77b6Fzh2, wipcqj, skjdi, 11);
            this.ADIKda = iIKfq5vsI;
            this.AAWjF6fH = null;
            this.QVd7WzeM = null;
            this.ETXmI = null;
            this.yzolvGg = i;
            this.LyrUgTu = 2;
            Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(fNuV1kd, ryQn1YFc, this);
            if (K54fJgGL != chvqd) {
                mutex = iIKfq5vsI;
                obj = K54fJgGL;
                PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) obj;
                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                this.K9OlLG.invoke(this.VqSO4Lt.Iae6nVod2(guo9vfan2));
                wipcqj2.ezDzCv6();
                wipcqj2.pCMOplmOO(false);
                wipcqj2.AAWjF6fH(null);
                return RHta768t.f6rOkeW;
            }
            return chvqd;
        } catch (Throwable th4) {
            th = th4;
            mutex = iIKfq5vsI;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        a77b6Fzh2 = a77b6Fzh;
    }
}
