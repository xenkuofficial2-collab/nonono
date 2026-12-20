package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.Ads_io.File;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Graphics_lwI86kj extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_lwI86kj(Graphics_NMJWMwF nMJWMwF, String str, int i, String str2, dLG4I dlg4i, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = nMJWMwF;
        this.yzolvGg = str;
        this.QVd7WzeM = i;
        this.LyrUgTu = str2;
        this.wZgCypW = dlg4i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        switch (i) {
            case 0:
                return new Graphics_lwI86kj((Graphics_NMJWMwF) this.ETXmI, (String) this.yzolvGg, this.QVd7WzeM, (String) obj3, (dLG4I) obj2, skjdi);
            default:
                Graphics_lwI86kj lwi86kj = new Graphics_lwI86kj((uIPuN) obj3, this.QVd7WzeM, (GLRender_q04aYW) obj2, skjdi);
                lwi86kj.yzolvGg = obj;
                return lwi86kj;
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
        return ((Graphics_lwI86kj) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0110, code lost:
    
        if (r13.ezDzCv6.LyrUgTu(r2) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x015c, code lost:
    
        r12.ADIKda.f6rOkeW();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0158, code lost:
    
        if (r13.ezDzCv6.LyrUgTu(new defpackage.DataModel_QTFpCLH(new defpackage.ryLm9ErVE(defpackage.ODAl9zR2E.rj2oTU, null, r1, 2))) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011e, code lost:
    
        if (r13.ezDzCv6.LyrUgTu(new defpackage.DataModel_QTFpCLH(r0)) != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PoseTrack_gUo9vfan guo9vfan;
        PoseTrack_gUo9vfan f6rOkeW;
        Object whjgU;
        int i = this.ADIKda;
        int i2 = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.wZgCypW;
        int i3 = 1;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                Graphics_NMJWMwF nMJWMwF = (Graphics_NMJWMwF) this.ETXmI;
                int i4 = this.AAWjF6fH;
                try {
                    if (i4 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Bitmap u7AVZt5 = EffectDef_vg0.u7AVZt5(i2, (String) this.yzolvGg);
                        if (u7AVZt5 != null) {
                            nMJWMwF.f6rOkeW.put((String) obj2, u7AVZt5);
                            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                            qjhlQy0 qjhlqy0 = K7AczM5.f6rOkeW;
                            Graphics_Xh2PCzxk xh2PCzxk = new Graphics_Xh2PCzxk((dLG4I) obj3, u7AVZt5, skjdi, i3);
                            this.AAWjF6fH = 1;
                            if (EffectDef_kpF3wsvz.K54fJgGL(qjhlqy0, xh2PCzxk, this) == chvqd) {
                                return chvqd;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                } catch (Exception unused) {
                }
                return rHta768t;
            default:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) obj3;
                uIPuN uipun = (uIPuN) obj2;
                umLoksz umloksz = (umLoksz) this.yzolvGg;
                int i5 = this.AAWjF6fH;
                int i6 = 2;
                try {
                    if (i5 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        SystemClock.elapsedRealtime();
                        PoseTrack_gUo9vfan guo9vfan2 = uipun.whjgU;
                        PoseTrack_WS0kg wS0kg = uipun.f6rOkeW;
                        BNCXrIt bNCXrIt = wS0kg.wZgCypW;
                        if (bNCXrIt != null) {
                            f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, bNCXrIt, null, null, null, null, null, null, null, null, 133955583);
                        } else {
                            vIMA6 vima6 = wS0kg.qLct9R1Ik;
                            if (vima6 != null) {
                                f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, vima6, null, null, null, null, null, 132120575);
                            } else {
                                guo9vfan = guo9vfan2;
                                PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
                                PoseTrack_WS0kg wS0kg2 = uipun.f6rOkeW;
                                int i7 = this.QVd7WzeM;
                                File file = q04ayw.ETXmI;
                                boolean Ads_z = !uipun.wDcZsq;
                                Uu1AN uu1AN = new Uu1AN(umloksz, i6);
                                this.yzolvGg = umloksz;
                                this.ETXmI = guo9vfan;
                                this.AAWjF6fH = 1;
                                whjgU = enhmgvw.whjgU(guo9vfan, wS0kg2, i7, file, Ads_z, uu1AN, this);
                                if (whjgU == chvqd) {
                                    return chvqd;
                                }
                            }
                        }
                        guo9vfan = f6rOkeW;
                        PoseTrack_enhMgvW enhmgvw2 = PoseTrack_enhMgvW.f6rOkeW;
                        PoseTrack_WS0kg wS0kg22 = uipun.f6rOkeW;
                        int i72 = this.QVd7WzeM;
                        File file2 = q04ayw.ETXmI;
                        boolean z2 = !uipun.wDcZsq;
                        Uu1AN uu1AN2 = new Uu1AN(umloksz, i6);
                        this.yzolvGg = umloksz;
                        this.ETXmI = guo9vfan;
                        this.AAWjF6fH = 1;
                        whjgU = enhmgvw2.whjgU(guo9vfan, wS0kg22, i72, file2, z2, uu1AN2, this);
                        if (whjgU == chvqd) {
                        }
                    } else {
                        if (i5 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        PoseTrack_gUo9vfan guo9vfan3 = (PoseTrack_gUo9vfan) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        guo9vfan = guo9vfan3;
                        whjgU = obj;
                    }
                    DataModel_yluye yluyeVar = (DataModel_yluye) whjgU;
                    SuirMGP suirMGP = (SuirMGP) yluyeVar.ADIKda;
                    boolean booleanValue = ((Boolean) yluyeVar.AAWjF6fH).booleanValue();
                    SystemClock.elapsedRealtime();
                    if (guo9vfan.rj2oTU != null || guo9vfan.v1apS != null) {
                        suirMGP = DepthMeshTextureRenderer.rinpGNjq6(suirMGP, guo9vfan, uipun.f6rOkeW.yzolvGg, i2, new Uu1AN(umloksz, 3));
                    }
                    SystemClock.elapsedRealtime();
                    EffectDef_VVuLd.rj2oTU(umloksz);
                    if (booleanValue) {
                        suirMGP.whjgU.size();
                    } else {
                        String str = suirMGP.ezDzCv6;
                    }
                    SystemClock.elapsedRealtime();
                    suirMGP.f6rOkeW();
                    break;
                } catch (OutOfMemoryError unused2) {
                    Runtime runtime = Runtime.getRuntime();
                    VF0DVqz vF0DVqz = new VF0DVqz("process heap bytes", Long.valueOf(runtime.totalMemory() - runtime.freeMemory()), Long.valueOf(runtime.maxMemory()));
                    PoseTrack_enhMgvW enhmgvw3 = PoseTrack_enhMgvW.f6rOkeW;
                    PoseTrack_enhMgvW.f6rOkeW();
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_lwI86kj(uIPuN uipun, int i, GLRender_q04aYW q04ayw, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = uipun;
        this.QVd7WzeM = i;
        this.wZgCypW = q04ayw;
    }
}
