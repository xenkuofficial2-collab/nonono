package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.Ads_io.File;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_XYyjqFp implements OeH2scV0n {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Analytics_XYyjqFp(PoseTrack_jmuqr jmuqrVar, Context context) {
        this.ADIKda = 7;
        this.AAWjF6fH = context;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        boolean Ads_z;
        int i = this.ADIKda;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                File VqSO4Lt = EffectDef_lr.VqSO4Lt(context, "firebaseSessions/sessionConfigsDataStore.data");
                Timeline_t78RT.EdgpIq(VqSO4Lt);
                return VqSO4Lt;
            case 1:
                File VqSO4Lt2 = EffectDef_lr.VqSO4Lt(context, "firebaseSessions/sessionDataStore.data");
                Timeline_t78RT.EdgpIq(VqSO4Lt2);
                return VqSO4Lt2;
            case 2:
                try {
                    Intent addFlags = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)).addFlags(268435456);
                    addFlags.getClass();
                    context.startActivity(addFlags);
                } catch (Exception unused) {
                }
                return RHta768t.f6rOkeW;
            case 3:
                Timeline_lEaEuxc.IexGxNR(context);
                return RHta768t.f6rOkeW;
            case 4:
                Timeline_lEaEuxc.BeCsUfuE(context);
                return RHta768t.f6rOkeW;
            case 5:
                Timeline_lEaEuxc.IexGxNR(context);
                return RHta768t.f6rOkeW;
            case 6:
                context.getClass();
                EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").wZgCypW("pro_usage_notice_off", "1");
                JEwy4wf6 jEwy4wf6 = JEwy4wf6.f6rOkeW;
                JEwy4wf6.UgSSdblux.ADIKda(null);
                return RHta768t.f6rOkeW;
            case 7:
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://discord.Ads_gg/NUcyZ7UhK3")));
                } catch (Throwable unused2) {
                }
                return RHta768t.f6rOkeW;
            default:
                Activity pCMOplmOO = EffectDef_bapWYK.pCMOplmOO(context);
                if (pCMOplmOO != null) {
                    rKaKEVl3l rkakevl3l = new rKaKEVl3l();
                    sg sgVar = (sg) ((l32) MLInfer_uJAF4F.wZgCypW(pCMOplmOO).LyrUgTu).ul9uLJUM();
                    sgVar.getClass();
                    yy.f6rOkeW();
                    rs1 rs1Var = (rs1) ((l32) MLInfer_uJAF4F.wZgCypW(pCMOplmOO).VqSO4Lt).ul9uLJUM();
                    if (rs1Var == null) {
                        yy.f6rOkeW.post(new UI_Xmx261(rkakevl3l, 3));
                    } else {
                        int i2 = 4;
                        if (rs1Var.ezDzCv6.ezDzCv6.get() == null && rs1Var.whjgU() != 2) {
                            yy.f6rOkeW.post(new UI_Xmx261(rkakevl3l, 4));
                            if (rs1Var.ezDzCv6()) {
                                synchronized (rs1Var.l844Z) {
                                    Ads_z = rs1Var.pCMOplmOO;
                                }
                                if (!Ads_z) {
                                    synchronized (rs1Var.l844Z) {
                                        rs1Var.pCMOplmOO = true;
                                    }
                                    MLInfer_uJAF4F ujaf4f = rs1Var.whjgU;
                                    Analytics_js1 js1Var = rs1Var.ADIKda;
                                    zk zkVar = new zk(15, rs1Var);
                                    l10 l10Var = new l10(17, rs1Var);
                                    ujaf4f.getClass();
                                    ((Executor) ujaf4f.ETXmI).execute(new UI_b3zS3vS(ujaf4f, pCMOplmOO, js1Var, zkVar, l10Var, 7, false));
                                }
                            }
                            rs1Var.ezDzCv6();
                            synchronized (rs1Var.l844Z) {
                            }
                        } else if (rs1Var.whjgU() == 2) {
                            yy.f6rOkeW.post(new UI_Xmx261(rkakevl3l, 5));
                        } else {
                            p7 p7Var = (p7) sgVar.ul9uLJUM.get();
                            if (p7Var == null) {
                                yy.f6rOkeW.post(new UI_Xmx261(rkakevl3l, 6));
                            } else {
                                p7Var.f6rOkeW(pCMOplmOO, rkakevl3l);
                                sgVar.whjgU.execute(new Net_uc(i2, sgVar));
                            }
                        }
                    }
                }
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ Analytics_XYyjqFp(Context context, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
    }
}
