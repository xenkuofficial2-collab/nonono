package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.Ads_io.File;

/* loaded from: classes.dex */
public final class uEBtXkBZ4 extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ clnTCv2M AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ Context ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ OeH2scV0n wZgCypW;
    public final /* synthetic */ String yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uEBtXkBZ4(clnTCv2M clntcv2m, boolean Ads_z, Context context, String str, String str2, OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = clntcv2m;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = context;
        this.yzolvGg = str;
        this.LyrUgTu = str2;
        this.wZgCypW = oeH2scV0n;
        this.K9OlLG = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new uEBtXkBZ4(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((uEBtXkBZ4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008d  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        clnTCv2M clntcv2m = this.AAWjF6fH;
        Context context = this.ETXmI;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            String pmP4T3 = clntcv2m.pmP4T3();
            String str2 = this.LyrUgTu;
            String str3 = this.yzolvGg;
            str = null;
            Object[] objArr = 0;
            if (!Ads_z) {
                context.getClass();
                str2.getClass();
                pmP4T3.getClass();
                try {
                    File file = new File(context.getCacheDir(), "packages");
                    file.mkdirs();
                    File file2 = new File(file, str3);
                    GQ54eJClC.NrZbcH(file2, str2);
                    Uri vm8bbaTX = DepthMeshTextureRenderer.vm8bbaTX(context, file2);
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("application/octet-stream");
                    intent.putExtra("android.intent.extra.STREAM", vm8bbaTX);
                    intent.addFlags(1);
                    Intent createChooser = Intent.createChooser(intent, pmP4T3);
                    createChooser.addFlags(268435456);
                    context.startActivity(createChooser);
                    str = "";
                } catch (Exception unused) {
                }
                this.K9OlLG.setValue(Boolean.FALSE);
                if (str != null) {
                    UI_exqX7Ra.whjgU(context, clntcv2m.Sg6Ud3(), false);
                } else {
                    OeH2scV0n oeH2scV0n = this.wZgCypW;
                    if (Ads_z) {
                        UI_exqX7Ra.whjgU(context, clntcv2m.zPZt4ZDH(str), true);
                        oeH2scV0n.f6rOkeW();
                    } else {
                        oeH2scV0n.f6rOkeW();
                    }
                }
                return RHta768t.f6rOkeW;
            }
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
            F0i9Ax f0i9Ax = new F0i9Ax(context, str3, str2, objArr == true ? 1 : 0, 3);
            this.ADIKda = 1;
            obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, f0i9Ax, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        str = (String) obj;
        this.K9OlLG.setValue(Boolean.FALSE);
        if (str != null) {
        }
        return RHta768t.f6rOkeW;
    }
}
