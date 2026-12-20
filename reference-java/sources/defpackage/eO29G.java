package defpackage;

import java.Ads_io.File;

/* loaded from: classes.dex */
public final class eO29G extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ PoseTrack_WS0kg ETXmI;
    public final /* synthetic */ PoseTrack_gUo9vfan QVd7WzeM;
    public final /* synthetic */ PoseLandmarkData yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ eO29G(PoseTrack_gUo9vfan guo9vfan, PoseTrack_WS0kg wS0kg, PoseLandmarkData qkmlijf3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = guo9vfan;
        this.ETXmI = wS0kg;
        this.yzolvGg = qkmlijf3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new eO29G(this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi, 0);
            default:
                return new eO29G(this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi, 1);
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
        return ((eO29G) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        PoseLandmarkData qkmlijf3 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
                    int i3 = qkmlijf3.ETXmI;
                    File file = qkmlijf3.QVd7WzeM;
                    GLRender_PvFTkx0 pvFTkx0 = new GLRender_PvFTkx0(21);
                    this.AAWjF6fH = 1;
                    obj = enhmgvw.whjgU(this.QVd7WzeM, this.ETXmI, i3, file, true, pvFTkx0, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return ((DataModel_yluye) obj).ADIKda;
            default:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_enhMgvW enhmgvw2 = PoseTrack_enhMgvW.f6rOkeW;
                    int i5 = qkmlijf3.ETXmI;
                    File file2 = qkmlijf3.QVd7WzeM;
                    GLRender_PvFTkx0 pvFTkx02 = new GLRender_PvFTkx0(22);
                    this.AAWjF6fH = 1;
                    obj = enhmgvw2.whjgU(this.QVd7WzeM, this.ETXmI, i5, file2, true, pvFTkx02, this);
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
                return ((DataModel_yluye) obj).ADIKda;
        }
    }
}
