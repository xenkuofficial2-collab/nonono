package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class SQJo5u47 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ PoseTrack_gUo9vfan ETXmI;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ j3Y7HY yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public SQJo5u47(PoseTrack_gUo9vfan guo9vfan, j3Y7HY j3y7hy, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = guo9vfan;
        this.yzolvGg = j3y7hy;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        j3Y7HY j3y7hy = this.yzolvGg;
        PoseTrack_gUo9vfan guo9vfan = this.ETXmI;
        switch (i) {
            case 0:
                SQJo5u47 sQJo5u47 = new SQJo5u47(j3y7hy, guo9vfan, skjdi);
                sQJo5u47.QVd7WzeM = obj;
                return sQJo5u47;
            default:
                SQJo5u47 sQJo5u472 = new SQJo5u47(guo9vfan, j3y7hy, skjdi);
                sQJo5u472.QVd7WzeM = obj;
                return sQJo5u472;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((SQJo5u47) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((SQJo5u47) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        int i = this.ADIKda;
        j3Y7HY j3y7hy = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        int i2 = 1;
        PoseTrack_gUo9vfan guo9vfan = this.ETXmI;
        switch (i) {
            case 0:
                int i3 = this.AAWjF6fH;
                try {
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 1;
                    obj = j3y7hy.l844Z(guo9vfan, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                qTFpCLH = (List) obj;
                if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                    return qTFpCLH;
                }
                return null;
            default:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
                int i4 = this.AAWjF6fH;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5bab.setValue(new C6NYz8x(3));
                    if (!EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
                        zmkw5bab.setValue(new C6NYz8x(i2));
                        return rHta768t;
                    }
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    SQJo5u47 sQJo5u47 = new SQJo5u47(j3y7hy, guo9vfan, (Skjdi) null);
                    this.QVd7WzeM = zmkw5bab;
                    this.AAWjF6fH = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, sQJo5u47, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i4 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                List list = (List) obj;
                if (list == null) {
                    list = iSrlW8ZYG.ADIKda;
                }
                zmkw5bab.setValue(new C6NYz8x(list, false));
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public SQJo5u47(j3Y7HY j3y7hy, PoseTrack_gUo9vfan guo9vfan, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = j3y7hy;
        this.ETXmI = guo9vfan;
    }
}
