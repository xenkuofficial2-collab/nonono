package defpackage;

import android.widget.VideoView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_zqwWz implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String QVd7WzeM;

    public /* synthetic */ UI_zqwWz(String str, dLG4I dlg4i) {
        this.ADIKda = 2;
        this.QVd7WzeM = str;
        this.AAWjF6fH = dlg4i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        int i2 = 1;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                dlg4i.invoke(new SQn3bu(str, ((Integer) obj).intValue(), i2));
                break;
            case 1:
                VideoView videoView = (VideoView) obj;
                videoView.getClass();
                dlg4i.invoke(videoView);
                if (!EffectDef_kpF3wsvz.efpUr(videoView.getTag(), str)) {
                    videoView.setTag(str);
                    videoView.setVideoPath(str);
                    break;
                }
                break;
            case 2:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
                eCD0vO1o ecd0vo1o2 = null;
                if (ecd0vo1o != null) {
                    List<fGWhN> list = ecd0vo1o.f6rOkeW;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (fGWhN fgwhn : list) {
                        if (EffectDef_kpF3wsvz.efpUr(fgwhn.f6rOkeW, str)) {
                            fgwhn = (fGWhN) dlg4i.invoke(fgwhn);
                        }
                        arrayList.add(fgwhn);
                    }
                    ecd0vo1o2 = eCD0vO1o.f6rOkeW(ecd0vo1o, arrayList, null, 2);
                }
                break;
            case 3:
                dlg4i.invoke(new pKCruI0N(0, ((Long) obj).longValue(), str));
                break;
            default:
                dlg4i.invoke(new pKCruI0N(i2, ((Long) obj).longValue(), str));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ UI_zqwWz(dLG4I dlg4i, String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = str;
    }
}
