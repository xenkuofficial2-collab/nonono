package defpackage;

import android.app.ActivityManager;
import android.opengl.GLES20;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_Bf9bOH implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_Bf9bOH(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object qTFpCLH;
        Object qTFpCLH2;
        int i = this.ADIKda;
        boolean Ads_z = false;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                if (!((GLRender_lg0) obj).ADIKda) {
                    return isrlw8zyg;
                }
                int[] iArr = new int[1];
                GLES20.glGetIntegerv(36183, iArr, 0);
                List ETXmI = GLRender_lg0.ETXmI(32856);
                List ETXmI2 = GLRender_lg0.ETXmI(33189);
                if (GLES20.glGetError() != 0) {
                    return isrlw8zyg;
                }
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(4, 2);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : w1oFEcp8) {
                    int intValue = ((Number) obj2).intValue();
                    if (intValue <= iArr[0] && ETXmI.contains(Integer.valueOf(intValue)) && ETXmI2.contains(Integer.valueOf(intValue))) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 1:
                EffectDef_ZbzY8.O6GpiiET((PoseTrack_G7Hn2) obj);
                return RHta768t.f6rOkeW;
            case 2:
                return ((HwvrvC6) obj).EdgpIq();
            case 3:
                return (Zmx3Uz2p) obj;
            case 4:
                return (G47j96X) obj;
            case 5:
                MediaCodec_N3R6yINNc n3R6yINNc = (MediaCodec_N3R6yINNc) obj;
                Runtime runtime = Runtime.getRuntime();
                if (runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) >= 67108864 && !((Boolean) n3R6yINNc.whjgU.f6rOkeW()).booleanValue()) {
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
            case 6:
                return ((Iterable) obj).iterator();
            case 7:
                OeH2scV0n oeH2scV0n = ((NcSTs2) obj).w1oFEcp8;
                if (oeH2scV0n != null) {
                    oeH2scV0n.f6rOkeW();
                }
                return Boolean.TRUE;
            case 8:
                return new xPzoRE((m2OfPOg7) obj, TimelineKeyframeEngine.ezDzCv6);
            case 9:
                return ((JA4Hu) obj).ul9uLJUM();
            case 10:
                ((NBD6W1) obj).close();
                return RHta768t.f6rOkeW;
            case 11:
                dLG4I dlg4i = ((FPKWETiy) obj).whjgU;
                jpJVk.f6rOkeW.getClass();
                dlg4i.invoke(UWR1GYI6.whjgU);
                return RHta768t.f6rOkeW;
            case 12:
                ((E3sj12I) obj).f6rOkeW.setValue(null);
                return RHta768t.f6rOkeW;
            case 13:
                ((lxAbHO9) obj).whjgU.setValue(Boolean.valueOf(!((Boolean) r9.getValue()).booleanValue()));
                return RHta768t.f6rOkeW;
            case 14:
                ((EAtHAUGGw) obj).kYyJL6z = true;
                return RHta768t.f6rOkeW;
            case 15:
                return Boolean.valueOf(((hwENHFgmw) obj).f6rOkeW());
            case 16:
                return ((LeA3oG) obj).AAWjF6fH();
            case 17:
                EB7MZJeUU eB7MZJeUU = (EB7MZJeUU) obj;
                DataModel_ku1nCC8J ku1ncc8j = eB7MZJeUU.f6rOkeW.AAWjF6fH;
                int size = ku1ncc8j.size();
                Iterator<E> it = ku1ncc8j.iterator();
                while (it.hasNext()) {
                    size = (size * 31) + System.identityHashCode((wrznDVW) it.next());
                }
                DataModel_yluye yluyeVar = eB7MZJeUU.ezDzCv6;
                if (yluyeVar != null) {
                    int intValue2 = ((Number) yluyeVar.ADIKda).intValue();
                    S0HUl s0HUl = (S0HUl) yluyeVar.AAWjF6fH;
                    if (intValue2 == size) {
                        return s0HUl;
                    }
                }
                S0HUl s0HUl2 = (S0HUl) eB7MZJeUU.whjgU.invoke(ku1ncc8j);
                eB7MZJeUU.ezDzCv6 = new DataModel_yluye(Integer.valueOf(size), s0HUl2);
                return s0HUl2;
            case 18:
                ((DataModel_V5wTnZ) ((crDOFXJO) obj).ADIKda.ETXmI).setValue(Boolean.FALSE);
                return RHta768t.f6rOkeW;
            case 19:
                DataModel_rDGEZzxE rdgezzxe = ((kAN64NTt) obj).f6rOkeW;
                rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                return RHta768t.f6rOkeW;
            case 20:
                ((xVEesW2p7) obj).ezDzCv6.f6rOkeW();
                return RHta768t.f6rOkeW;
            case 21:
                int[] iArr2 = new int[1];
                ((GLRender_lntaN) obj).whjgU.getClass();
                GLES20.glGetIntegerv(3379, iArr2, 0);
                int i2 = iArr2[0];
                if (i2 <= 0) {
                    i2 = 2048;
                }
                return Integer.valueOf(i2);
            case 22:
                ObpsH obpsH = (ObpsH) obj;
                YngGl yngGl = obpsH.kYyJL6z;
                if (yngGl != null) {
                    Ads_z = yngGl.ul9uLJUM;
                } else {
                    List list = zh2xZ6OQE.f6rOkeW;
                    List<Rq51cP> list2 = obpsH.l844Z;
                    if (obpsH.qLct9R1Ik == rNQUL1DZ.SHADER && !list2.isEmpty() && obpsH.K9OlLG.isEmpty() && obpsH.VqSO4Lt == null && !obpsH.rGxYDgGQl && !obpsH.rDKpR1) {
                        if (!list2.isEmpty()) {
                            for (Rq51cP rq51cP : list2) {
                                if (rq51cP.whjgU == 1.0f) {
                                    String str = rq51cP.f6rOkeW;
                                    str.getClass();
                                    String UgSSdblux = zh2xZ6OQE.whjgU.UgSSdblux(zh2xZ6OQE.ezDzCv6.UgSSdblux(str, " "), " ");
                                    List list3 = zh2xZ6OQE.f6rOkeW;
                                    if (list3 == null || !list3.isEmpty()) {
                                        Iterator it2 = list3.iterator();
                                        while (it2.hasNext()) {
                                            if (FrFCZD.UhKhm3qDn(UgSSdblux, (String) it2.next(), false)) {
                                            }
                                        }
                                    }
                                    if (PXGrCl.vnhhF08tq(DataModel_eQlr9C.whjgU(zh2xZ6OQE.ul9uLJUM, UgSSdblux)) == PXGrCl.vnhhF08tq(DataModel_eQlr9C.whjgU(zh2xZ6OQE.UgSSdblux, UgSSdblux)) + PXGrCl.vnhhF08tq(DataModel_eQlr9C.whjgU(zh2xZ6OQE.l844Z, UgSSdblux))) {
                                    }
                                }
                            }
                        }
                        Ads_z = true;
                    }
                }
                return Boolean.valueOf(Ads_z);
            case 23:
                ((nlSvfQ9z) obj).f6rOkeW.await();
                return RHta768t.f6rOkeW;
            case 24:
                ((GLRender_sjskmuBh) obj).f6rOkeW.getClass();
                return GLRender_eiF65DCY.ezDzCv6();
            case 25:
                try {
                    ((Uu1AN) obj).f6rOkeW();
                    qTFpCLH = RHta768t.f6rOkeW;
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                return Boolean.valueOf(qTFpCLH instanceof DataModel_QTFpCLH);
            case 26:
                try {
                    ((Uu1AN) obj).f6rOkeW();
                    qTFpCLH2 = RHta768t.f6rOkeW;
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                return Boolean.valueOf(qTFpCLH2 instanceof DataModel_QTFpCLH);
            case 27:
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) obj).getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.availMem - memoryInfo.threshold);
            case 28:
                Ca20GQFeq ca20GQFeq = (Ca20GQFeq) obj;
                H2ruV h2ruV = (H2ruV) ca20GQFeq.ul9uLJUM;
                H2ruV h2ruV2 = (H2ruV) ca20GQFeq.l844Z;
                H2ruV whjgU = h2ruV.whjgU(h2ruV2);
                H2ruV h2ruV3 = (H2ruV) ca20GQFeq.ezDzCv6;
                return new H2ruV[]{whjgU, h2ruV2.whjgU(h2ruV3), h2ruV3.whjgU(h2ruV)};
            default:
                Object systemService = ((View) ((MediaCodec_khwFzL) obj).AAWjF6fH).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
        }
    }

    public /* synthetic */ GLRender_Bf9bOH(GLRender_aj514aF aj514af, OeH2scV0n oeH2scV0n, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = oeH2scV0n;
    }
}
