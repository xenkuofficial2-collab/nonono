package defpackage;

import android.widget.VideoView;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_xQfjhxRp implements dLG4I {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ UI_xQfjhxRp(String str, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                VideoView videoView = (VideoView) obj;
                videoView.getClass();
                bcoboemnl.setValue(videoView);
                if (!EffectDef_kpF3wsvz.efpUr(videoView.getTag(), str)) {
                    videoView.setTag(str);
                    videoView.setVideoPath(str);
                    videoView.start();
                }
                return RHta768t.f6rOkeW;
            default:
                ((HSWWpyqj) obj).getClass();
                DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                tXEfk3.ADIKda = true;
                ExecutorService executorService = GLRender_QgPGI.f6rOkeW;
                Graphics_EP5YqZ eP5YqZ = new Graphics_EP5YqZ(tXEfk3, 12, bcoboemnl);
                str.getClass();
                if (Model3D_ICgZbCiN2.f6rOkeW.contains(str)) {
                    GLRender_QgPGI.f6rOkeW.execute(new Graphics_gSRIzyH7(str, 14, eP5YqZ));
                    return new tG95z(24, tXEfk3);
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
        }
    }
}
