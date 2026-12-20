package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f05XZMsAq extends ml5g8EE implements HZG6iE9 {
    public ZygrigKW AAWjF6fH;
    public OeH2scV0n ADIKda;
    public int ETXmI;
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ ZWIqQ LyrUgTu;
    public final /* synthetic */ hJA4O4PD7 O6GpiiET;
    public HbTBl QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ A9rhusi3U qLct9R1Ik;
    public final /* synthetic */ float rGxYDgGQl;
    public final /* synthetic */ float rj2oTU;
    public final /* synthetic */ boolean v1apS;
    public final /* synthetic */ float[] wZgCypW;
    public final /* synthetic */ wipCQj yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public f05XZMsAq(wipCQj wipcqj, ZWIqQ zWIqQ, float[] fArr, int i, int i2, A9rhusi3U a9rhusi3U, float f, float f2, hJA4O4PD7 hja4o4pd7, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = wipcqj;
        this.LyrUgTu = zWIqQ;
        this.wZgCypW = fArr;
        this.K9OlLG = i;
        this.VqSO4Lt = i2;
        this.qLct9R1Ik = a9rhusi3U;
        this.rj2oTU = f;
        this.rGxYDgGQl = f2;
        this.O6GpiiET = hja4o4pd7;
        this.v1apS = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new f05XZMsAq(this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((f05XZMsAq) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007f A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:6:0x0016, B:9:0x0077, B:11:0x007f, B:13:0x00b6, B:15:0x0066, B:20:0x00c1, B:31:0x005c), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1 A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:6:0x0016, B:9:0x0077, B:11:0x007f, B:13:0x00b6, B:15:0x0066, B:20:0x00c1, B:31:0x005c), top: B:2:0x000c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0074 -> B:8:0x001b). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ZygrigKW zygrigKW;
        HbTBl it;
        OeH2scV0n oeH2scV0n;
        Object whjgU;
        cHVQD chvqd;
        int i = this.ETXmI;
        wipCQj wipcqj = this.yzolvGg;
        ZWIqQ zWIqQ = this.LyrUgTu;
        try {
            if (i == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                Yuw8yeiD yuw8yeiD = new Yuw8yeiD(6, getContext());
                ZygrigKW QVd7WzeM = wipcqj.QVd7WzeM(this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, yuw8yeiD);
                zWIqQ.f6rOkeW();
                if (zWIqQ.AAWjF6fH() || zWIqQ.QVd7WzeM()) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                zWIqQ.ETXmI = new ArrayList();
                zWIqQ.yzolvGg.clear();
                zygrigKW = QVd7WzeM;
                it = this.qLct9R1Ik.iterator();
                oeH2scV0n = yuw8yeiD;
                this.ADIKda = oeH2scV0n;
                this.AAWjF6fH = zygrigKW;
                this.QVd7WzeM = it;
                this.ETXmI = 1;
                whjgU = it.whjgU(this);
                chvqd = cHVQD.ADIKda;
                if (whjgU == chvqd) {
                }
                ZygrigKW zygrigKW2 = zygrigKW;
                OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                if (((Boolean) whjgU).booleanValue()) {
                }
            } else {
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = this.QVd7WzeM;
                zygrigKW = this.AAWjF6fH;
                oeH2scV0n = this.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                whjgU = obj;
                ZygrigKW zygrigKW22 = zygrigKW;
                OeH2scV0n oeH2scV0n22 = oeH2scV0n;
                if (((Boolean) whjgU).booleanValue()) {
                    long j = ((GXIrryl0) it.ezDzCv6()).f6rOkeW;
                    this.LyrUgTu.UgSSdblux(zygrigKW22, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, oeH2scV0n22);
                    oeH2scV0n = oeH2scV0n22;
                    String str = wipcqj.rGxYDgGQl;
                    if (str != null) {
                        gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
                        I07yPI.ul9uLJUM(str, zWIqQ.ETXmI());
                    }
                    zygrigKW = zygrigKW22;
                    this.ADIKda = oeH2scV0n;
                    this.AAWjF6fH = zygrigKW;
                    this.QVd7WzeM = it;
                    this.ETXmI = 1;
                    whjgU = it.whjgU(this);
                    chvqd = cHVQD.ADIKda;
                    if (whjgU == chvqd) {
                        return chvqd;
                    }
                    ZygrigKW zygrigKW222 = zygrigKW;
                    OeH2scV0n oeH2scV0n222 = oeH2scV0n;
                    if (((Boolean) whjgU).booleanValue()) {
                        zWIqQ.pCMOplmOO(oeH2scV0n222, new tSurZN(23));
                        return RHta768t.f6rOkeW;
                    }
                }
            }
        } catch (Exception e) {
            zWIqQ.f6rOkeW();
            if (!zWIqQ.AAWjF6fH()) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            zWIqQ.K9OlLG();
            zWIqQ.ETXmI = null;
            zWIqQ.yzolvGg.clear();
            zWIqQ.K9OlLG++;
            throw e;
        }
    }
}
