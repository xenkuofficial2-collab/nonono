package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class XEMW9VXbz implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ XEMW9VXbz(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long j;
        boolean Ads_z = true;
        switch (this.ADIKda) {
            case 0:
                KeyEvent keyEvent = ((rT3Jgt) obj).f6rOkeW;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                if (!((Y1pAmPwcu) this.AAWjF6fH).whjgU()) {
                    bcoboemnl.setValue(Boolean.FALSE);
                }
                return Boolean.FALSE;
            case 1:
                KeyEvent keyEvent2 = ((rT3Jgt) obj).f6rOkeW;
                if (((JA4Hu) this.AAWjF6fH).f6rOkeW() == g6ImBxL5.AAWjF6fH && keyEvent2.getKeyCode() == 4 && EffectDef_ahYTF0COw.jFnKp(keyEvent2) == 1) {
                    ((FfwSpBk) this.QVd7WzeM).HFMOOd6dn(null);
                } else {
                    Ads_z = false;
                }
                return Boolean.valueOf(Ads_z);
            case 2:
                return ((tSurZN) this.AAWjF6fH).invoke(((ArrayList) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 3:
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                boolean z2 = ((eIbOzF) this.AAWjF6fH).ul9uLJUM;
                clnTCv2M clntcv2m = (clnTCv2M) this.QVd7WzeM;
                PoseTrack_OftZSR.whjgU(ve0l8zy8r, z2 ? clntcv2m.vMqUwkAlT() : clntcv2m.f8UnRI8());
                return RHta768t.f6rOkeW;
            case 4:
                return ((tSurZN) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 5:
                return ((kBLQA7O) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 6:
                return ((KdoVZ) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 7:
                w4hUodR9v w4huodr9v = (w4hUodR9v) obj;
                synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                    j = PoseTrack_ZdhyOTyW9.l844Z;
                    PoseTrack_ZdhyOTyW9.l844Z = 1 + j;
                }
                return new PoseTrack_aFXv5A(j, w4huodr9v, (dLG4I) this.AAWjF6fH, (dLG4I) this.QVd7WzeM);
            case 8:
                return ((zwEsaTUr) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 9:
                dFMsijD dfmsijd = (dFMsijD) this.AAWjF6fH;
                Object obj2 = dfmsijd.AAWjF6fH;
                PoseTrack_fPHcPXCO fphcpxco = (PoseTrack_fPHcPXCO) this.QVd7WzeM;
                synchronized (obj2) {
                    ((ArrayList) dfmsijd.ETXmI).remove(fphcpxco);
                }
                return RHta768t.f6rOkeW;
            case 10:
                int intValue = ((Number) obj).intValue();
                return ((PoseTrack_xiegq) this.AAWjF6fH).invoke(Integer.valueOf(intValue), ((List) this.QVd7WzeM).get(intValue));
            case 11:
                return ((eLrpWci2) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 12:
                return ((eLrpWci2) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 13:
                return ((eLrpWci2) this.AAWjF6fH).invoke(((ArrayList) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 14:
                return ((eLrpWci2) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 15:
                return ((eLrpWci2) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            case 16:
                int intValue2 = ((Number) obj).intValue();
                return ((zYXev9) this.AAWjF6fH).invoke(Integer.valueOf(intValue2), ((List) this.QVd7WzeM).get(intValue2));
            case 17:
                return ((zlCKpv) this.AAWjF6fH).invoke(((List) this.QVd7WzeM).get(((Number) obj).intValue()));
            default:
                KeyEvent keyEvent3 = ((rT3Jgt) obj).f6rOkeW;
                fFCP1 ffcp1 = (fFCP1) this.AAWjF6fH;
                InputDevice device = keyEvent3.getDevice();
                if (device != null && device.supportsSource(513) && !device.isVirtual() && EffectDef_ahYTF0COw.jFnKp(keyEvent3) == 2 && keyEvent3.getSource() != 257) {
                    if (EffectDef_sZJ9jWcP.ul9uLJUM(19, keyEvent3)) {
                        Ads_z = ((PoseTrack_tDRM0D) ffcp1).HFMOOd6dn(5);
                    } else if (EffectDef_sZJ9jWcP.ul9uLJUM(20, keyEvent3)) {
                        Ads_z = ((PoseTrack_tDRM0D) ffcp1).HFMOOd6dn(6);
                    } else if (EffectDef_sZJ9jWcP.ul9uLJUM(21, keyEvent3)) {
                        Ads_z = ((PoseTrack_tDRM0D) ffcp1).HFMOOd6dn(3);
                    } else if (EffectDef_sZJ9jWcP.ul9uLJUM(22, keyEvent3)) {
                        Ads_z = ((PoseTrack_tDRM0D) ffcp1).HFMOOd6dn(4);
                    } else if (EffectDef_sZJ9jWcP.ul9uLJUM(23, keyEvent3)) {
                        U9XepNgT u9XepNgT = ((JA4Hu) this.QVd7WzeM).ezDzCv6;
                        if (u9XepNgT != null) {
                            ((Lig4Y) u9XepNgT).whjgU();
                        }
                    }
                    return Boolean.valueOf(Ads_z);
                }
                Ads_z = false;
                return Boolean.valueOf(Ads_z);
        }
    }
}
