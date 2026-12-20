package defpackage;

import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_IPoyhj8j implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ UI_IPoyhj8j(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.QVd7WzeM;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                Hf7UDa hf7UDa = (Hf7UDa) obj3;
                ((Long) obj).getClass();
                float f = hf7UDa.l844Z;
                hf7UDa.l844Z = TimelineKeyframeEngine.ezDzCv6;
                ((dLG4I) obj2).invoke(Float.valueOf(f));
                return rHta768t;
            case 1:
                ((AdiWBdA) obj3).ezDzCv6(((wrznDVW) obj2).f6rOkeW, true, new tWZdrgNAJ(24, ((Boolean) obj).booleanValue()));
                return rHta768t;
            default:
                UI_DVH0zZ dVH0zZ = (UI_DVH0zZ) obj3;
                View view = (View) obj2;
                UI_RyPEO ryPEO = dVH0zZ.O6GpiiET;
                if (dVH0zZ.rGxYDgGQl == 0) {
                    Field field = UI_YLklNBk9A.f6rOkeW;
                    Graphics_fW5TN4.UgSSdblux(view, ryPEO);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(ryPEO);
                    UI_YLklNBk9A.ezDzCv6(view, ryPEO);
                }
                dVH0zZ.rGxYDgGQl++;
                return new UI_fnUWUq(dVH0zZ, 14, view);
        }
    }
}
