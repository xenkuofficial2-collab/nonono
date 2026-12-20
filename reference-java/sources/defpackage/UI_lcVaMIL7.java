package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.eureka.keytools.R;

/* loaded from: classes.dex */
public abstract class UI_lcVaMIL7 {
    public static final ViewGroup.LayoutParams f6rOkeW = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final VJuqY7Vsp f6rOkeW(PoseTrack_UqI6Edatb uqI6Edatb, jzU7eHT jzu7eht, PoseTrack_I5TUgJER i5TUgJER) {
        Graphics_x1Yof7A x1yof7a;
        VJuqY7Vsp vJuqY7Vsp;
        int i = 0;
        Object[] objArr = 0;
        if (gR3aq.f6rOkeW.compareAndSet(false, true)) {
            aUIWPV whjgU = EffectDef_kpF3wsvz.whjgU(1, 6, null);
            EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU((URTwCe9Pt) XAZyRP.O6GpiiET.getValue()), null, null, new eC9x0(whjgU, objArr == true ? 1 : 0, i), 3);
            PoseTrack_mJxlXbh mjxlxbh = new PoseTrack_mJxlXbh(11, whjgU);
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                PoseTrack_ZdhyOTyW9.ADIKda = BVWVeKmIb.Iae6nVod2(PoseTrack_ZdhyOTyW9.ADIKda, mjxlxbh);
            }
            PoseTrack_ZdhyOTyW9.f6rOkeW();
        }
        if (uqI6Edatb.getChildCount() > 0) {
            View childAt = uqI6Edatb.getChildAt(0);
            if (childAt instanceof Graphics_x1Yof7A) {
                x1yof7a = (Graphics_x1Yof7A) childAt;
                if (x1yof7a == null) {
                    x1yof7a = new Graphics_x1Yof7A(uqI6Edatb.getContext(), jzu7eht.AAWjF6fH());
                    uqI6Edatb.addView(x1yof7a.getView(), f6rOkeW);
                }
                Object tag = x1yof7a.getView().getTag(R.id.wrapped_composition_tag);
                vJuqY7Vsp = tag instanceof VJuqY7Vsp ? (VJuqY7Vsp) tag : null;
                if (vJuqY7Vsp == null) {
                    vJuqY7Vsp = new VJuqY7Vsp(x1yof7a, new PoseTrack_tjtcvTYgF(jzu7eht, new UI_Yo2Pv(x1yof7a.getRoot())));
                    x1yof7a.getView().setTag(R.id.wrapped_composition_tag, vJuqY7Vsp);
                }
                vJuqY7Vsp.UgSSdblux(i5TUgJER);
                if (!EffectDef_kpF3wsvz.efpUr(x1yof7a.getCoroutineContext(), jzu7eht.AAWjF6fH())) {
                    x1yof7a.setCoroutineContext(jzu7eht.AAWjF6fH());
                }
                return vJuqY7Vsp;
            }
        } else {
            uqI6Edatb.removeAllViews();
        }
        x1yof7a = null;
        if (x1yof7a == null) {
        }
        Object tag2 = x1yof7a.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof VJuqY7Vsp) {
        }
        if (vJuqY7Vsp == null) {
        }
        vJuqY7Vsp.UgSSdblux(i5TUgJER);
        if (!EffectDef_kpF3wsvz.efpUr(x1yof7a.getCoroutineContext(), jzu7eht.AAWjF6fH())) {
        }
        return vJuqY7Vsp;
    }
}
