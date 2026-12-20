package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.layout.BJ6if9D7;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_vIwlDUz extends IkXwYNXjC implements Runnable, UI_IvJGt, View.OnAttachStateChangeListener {
    public int ETXmI;
    public final V4v3QFHZ K9OlLG;
    public final J0ipPBO LyrUgTu;
    public boolean QVd7WzeM;
    public final DataModel_ku1nCC8J VqSO4Lt;
    public final DataModel_rDGEZzxE wZgCypW;
    public UI_E9psu yzolvGg;

    public PoseTrack_vIwlDUz() {
        super(1);
        J0ipPBO j0ipPBO = new J0ipPBO(9);
        kn8ISw6.f6rOkeW.getClass();
        j0ipPBO.yzolvGg(VQoGGg6wE.whjgU, new cZAFr("caption bar"));
        j0ipPBO.yzolvGg(VQoGGg6wE.ezDzCv6, new cZAFr("display cutout"));
        j0ipPBO.yzolvGg(VQoGGg6wE.ul9uLJUM, new cZAFr("ime"));
        j0ipPBO.yzolvGg(VQoGGg6wE.l844Z, new cZAFr("mandatory system gestures"));
        j0ipPBO.yzolvGg(VQoGGg6wE.UgSSdblux, new cZAFr("navigation bars"));
        j0ipPBO.yzolvGg(VQoGGg6wE.HFMOOd6dn, new cZAFr("status bars"));
        j0ipPBO.yzolvGg(VQoGGg6wE.pCMOplmOO, new cZAFr("system gestures"));
        j0ipPBO.yzolvGg(VQoGGg6wE.ADIKda, new cZAFr("tappable element"));
        j0ipPBO.yzolvGg(VQoGGg6wE.AAWjF6fH, new cZAFr("waterfall"));
        this.LyrUgTu = j0ipPBO;
        this.wZgCypW = new DataModel_rDGEZzxE(0);
        this.K9OlLG = new V4v3QFHZ(4);
        this.VqSO4Lt = new DataModel_ku1nCC8J();
    }

    @Override // defpackage.IkXwYNXjC
    public final WorkMgr_UtE8I3HR0 ADIKda(oYz3mvg60 oyz3mvg60, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        UI_E9psu e9psu = this.yzolvGg;
        boolean Ads_z = false;
        this.QVd7WzeM = false;
        this.yzolvGg = null;
        if (oyz3mvg60.f6rOkeW.f6rOkeW() > 0 && e9psu != null) {
            int ezDzCv6 = oyz3mvg60.f6rOkeW.ezDzCv6();
            this.ETXmI |= ezDzCv6;
            kn8ISw6 kn8isw6 = (kn8ISw6) BJ6if9D7.ezDzCv6.whjgU(ezDzCv6);
            if (kn8isw6 != null) {
                Object HFMOOd6dn = this.LyrUgTu.HFMOOd6dn(kn8isw6);
                HFMOOd6dn.getClass();
                cZAFr czafr = (cZAFr) HFMOOd6dn;
                SZfC1kKe HFMOOd6dn2 = e9psu.f6rOkeW.HFMOOd6dn(ezDzCv6);
                long j = (HFMOOd6dn2.f6rOkeW << 48) | (HFMOOd6dn2.whjgU << 32) | (HFMOOd6dn2.ezDzCv6 << 16) | HFMOOd6dn2.ul9uLJUM;
                long j2 = czafr.pCMOplmOO;
                if (!EffectDef_kkE67MZZm.ETXmI(j, j2)) {
                    czafr.AAWjF6fH = j2;
                    czafr.QVd7WzeM = j;
                    czafr.whjgU.setValue(Boolean.TRUE);
                    i5UjmW i5ujmw = oyz3mvg60.f6rOkeW;
                    czafr.ezDzCv6.ADIKda(i5ujmw.whjgU());
                    czafr.l844Z.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                    czafr.ul9uLJUM.ADIKda(i5ujmw.f6rOkeW());
                    DataModel_rDGEZzxE rdgezzxe = this.wZgCypW;
                    rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                    synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                        Kbp5XgXS7 kbp5XgXS7 = PoseTrack_ZdhyOTyW9.AAWjF6fH.pCMOplmOO;
                        if (kbp5XgXS7 != null) {
                            if (kbp5XgXS7.pCMOplmOO()) {
                                Ads_z = true;
                            }
                        }
                    }
                    if (Ads_z) {
                        PoseTrack_ZdhyOTyW9.f6rOkeW();
                        return utE8I3HR0;
                    }
                }
            }
        }
        return utE8I3HR0;
    }

    @Override // defpackage.IkXwYNXjC
    public final UI_E9psu HFMOOd6dn(UI_E9psu e9psu, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            oYz3mvg60 oyz3mvg60 = (oYz3mvg60) list.get(i);
            kn8ISw6 kn8isw6 = (kn8ISw6) BJ6if9D7.ezDzCv6.whjgU(oyz3mvg60.f6rOkeW.ezDzCv6());
            if (kn8isw6 != null) {
                Object HFMOOd6dn = this.LyrUgTu.HFMOOd6dn(kn8isw6);
                HFMOOd6dn.getClass();
                cZAFr czafr = (cZAFr) HFMOOd6dn;
                if (((Boolean) czafr.whjgU.getValue()).booleanValue()) {
                    i5UjmW i5ujmw = oyz3mvg60.f6rOkeW;
                    czafr.ezDzCv6.ADIKda(i5ujmw.whjgU());
                    czafr.l844Z.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                    czafr.ul9uLJUM.ADIKda(i5ujmw.f6rOkeW());
                }
            }
        }
        Nz1TwXGk(e9psu);
        return e9psu;
    }

    public final void Nz1TwXGk(UI_E9psu e9psu) {
        char c;
        char c2;
        char c3;
        char c4;
        long j;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        long j2;
        long pCMOplmOO;
        boolean Ads_z4;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i;
        Gd97N gd97N = BJ6if9D7.f6rOkeW;
        int[] iArr5 = gd97N.whjgU;
        Object[] objArr = gd97N.ezDzCv6;
        long[] jArr5 = gd97N.f6rOkeW;
        int length = jArr5.length - 2;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            z2 = false;
            z3 = false;
            c = 7;
            c2 = 16;
            c3 = ' ';
            while (true) {
                long j3 = jArr5[i3];
                c4 = '0';
                j = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j3 & 255) < 128) {
                            int i6 = (i3 << 3) + i5;
                            int i7 = iArr5[i6];
                            kn8ISw6 kn8isw6 = (kn8ISw6) objArr[i6];
                            i = i2;
                            SZfC1kKe HFMOOd6dn = e9psu.f6rOkeW.HFMOOd6dn(i7);
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long j4 = (HFMOOd6dn.whjgU << 32) | (HFMOOd6dn.f6rOkeW << 48) | (HFMOOd6dn.ezDzCv6 << 16) | HFMOOd6dn.ul9uLJUM;
                            Object HFMOOd6dn2 = this.LyrUgTu.HFMOOd6dn(kn8isw6);
                            HFMOOd6dn2.getClass();
                            cZAFr czafr = (cZAFr) HFMOOd6dn2;
                            if (!EffectDef_kkE67MZZm.ETXmI(j4, czafr.pCMOplmOO)) {
                                czafr.pCMOplmOO = j4;
                                z2 = true;
                                if (!EffectDef_kkE67MZZm.ETXmI(j4, 0L)) {
                                    z3 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i = i2;
                        }
                        j3 >>= i;
                        i5++;
                        i2 = i;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    Ads_z = true;
                    if (i4 != i2) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    Ads_z = true;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i2 = 8;
            }
        } else {
            c = 7;
            c2 = 16;
            c3 = ' ';
            c4 = '0';
            j = -9187201950435737472L;
            Ads_z = true;
            z2 = false;
            z3 = false;
        }
        Gd97N gd97N2 = BJ6if9D7.ezDzCv6;
        int[] iArr6 = gd97N2.whjgU;
        Object[] objArr2 = gd97N2.ezDzCv6;
        long[] jArr6 = gd97N2.f6rOkeW;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int Ads_i8 = 0;
            while (true) {
                long j5 = jArr6[Ads_i8];
                if ((((~j5) << c) & j5 & j) != j) {
                    int UI_i9 = 8 - ((~(Ads_i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < UI_i9) {
                        if ((j5 & 255) < 128) {
                            int i11 = (Ads_i8 << 3) + i10;
                            int i12 = iArr6[i11];
                            Object HFMOOd6dn3 = this.LyrUgTu.HFMOOd6dn((kn8ISw6) objArr2[i11]);
                            HFMOOd6dn3.getClass();
                            cZAFr czafr2 = (cZAFr) HFMOOd6dn3;
                            if (i12 != 8) {
                                SZfC1kKe pCMOplmOO2 = e9psu.f6rOkeW.pCMOplmOO(i12);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long j6 = (pCMOplmOO2.whjgU << c3) | (pCMOplmOO2.f6rOkeW << c4) | (pCMOplmOO2.ezDzCv6 << c2) | pCMOplmOO2.ul9uLJUM;
                                if (!EffectDef_kkE67MZZm.ETXmI(czafr2.ADIKda, j6)) {
                                    czafr2.ADIKda = j6;
                                    z2 = Ads_z;
                                    if (!EffectDef_kkE67MZZm.ETXmI(j6, 0L)) {
                                        z3 = z2;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            czafr2.f6rOkeW.setValue(Boolean.valueOf(e9psu.f6rOkeW.VqSO4Lt(i12)));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j5 >>= 8;
                        i10++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (UI_i9 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (Ads_i8 == length2) {
                    break;
                }
                Ads_i8++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        uTDg3VOkA UgSSdblux = e9psu.f6rOkeW.UgSSdblux();
        if (UgSSdblux == null) {
            j2 = 0;
        } else {
            SZfC1kKe f6rOkeW = UgSSdblux.f6rOkeW();
            j2 = (f6rOkeW.f6rOkeW << c4) | (f6rOkeW.whjgU << c3) | (f6rOkeW.ezDzCv6 << c2) | f6rOkeW.ul9uLJUM;
        }
        J0ipPBO j0ipPBO = this.LyrUgTu;
        kn8ISw6.f6rOkeW.getClass();
        Object HFMOOd6dn4 = j0ipPBO.HFMOOd6dn(VQoGGg6wE.AAWjF6fH);
        HFMOOd6dn4.getClass();
        cZAFr czafr3 = (cZAFr) HFMOOd6dn4;
        if (!EffectDef_kkE67MZZm.ETXmI(czafr3.pCMOplmOO, j2)) {
            czafr3.pCMOplmOO = j2;
            czafr3.ADIKda = j2;
            z2 = Ads_z;
            if (!EffectDef_kkE67MZZm.ETXmI(j2, 0L)) {
                z3 = z2;
            }
        }
        if (UgSSdblux == null) {
            pCMOplmOO = 0;
        } else {
            int i13 = Build.VERSION.SDK_INT;
            pCMOplmOO = (i13 >= 28 ? UI_oPCxjDsMs.pCMOplmOO(UgSSdblux.f6rOkeW) : 0) | ((i13 >= 28 ? UI_oPCxjDsMs.QVd7WzeM(UgSSdblux.f6rOkeW) : 0) << c3) | ((i13 >= 28 ? UI_oPCxjDsMs.ADIKda(UgSSdblux.f6rOkeW) : 0) << c4) | ((i13 >= 28 ? UI_oPCxjDsMs.AAWjF6fH(UgSSdblux.f6rOkeW) : 0) << c2);
        }
        Object HFMOOd6dn5 = this.LyrUgTu.HFMOOd6dn(VQoGGg6wE.ezDzCv6);
        HFMOOd6dn5.getClass();
        cZAFr czafr4 = (cZAFr) HFMOOd6dn5;
        if (!EffectDef_kkE67MZZm.ETXmI(pCMOplmOO, czafr4.pCMOplmOO)) {
            czafr4.pCMOplmOO = pCMOplmOO;
            czafr4.ADIKda = pCMOplmOO;
            z2 = Ads_z;
            if (!EffectDef_kkE67MZZm.ETXmI(pCMOplmOO, 0L)) {
                z3 = z2;
            }
        }
        if (UgSSdblux == null) {
            V4v3QFHZ v4v3QFHZ = this.K9OlLG;
            if (v4v3QFHZ.whjgU > 0) {
                v4v3QFHZ.ezDzCv6();
                this.VqSO4Lt.clear();
                z2 = Ads_z;
            }
        } else {
            List ezDzCv6 = Build.VERSION.SDK_INT >= 28 ? UI_oPCxjDsMs.ezDzCv6(UgSSdblux.f6rOkeW) : Collections.EMPTY_LIST;
            int size = ezDzCv6.size();
            V4v3QFHZ v4v3QFHZ2 = this.K9OlLG;
            if (size < v4v3QFHZ2.whjgU) {
                v4v3QFHZ2.QVd7WzeM(ezDzCv6.size(), this.K9OlLG.whjgU);
                this.VqSO4Lt.ETXmI(ezDzCv6.size(), this.VqSO4Lt.size());
                z2 = Ads_z;
            } else {
                int size2 = ezDzCv6.size() - this.K9OlLG.whjgU;
                int i14 = 0;
                while (i14 < size2) {
                    V4v3QFHZ v4v3QFHZ3 = this.K9OlLG;
                    v4v3QFHZ3.f6rOkeW(EffectDef_lpDEzQ097.Nz1TwXGk(ezDzCv6.get(v4v3QFHZ3.whjgU)));
                    this.VqSO4Lt.add(new kq5AXGIj("display cutout rect " + this.K9OlLG.whjgU));
                    i14++;
                    z2 = Ads_z;
                }
            }
            int size3 = ezDzCv6.size();
            for (int i15 = 0; i15 < size3; i15++) {
                Rect rect = (Rect) ezDzCv6.get(i15);
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.K9OlLG.l844Z(i15);
                if (!EffectDef_kpF3wsvz.efpUr(bcoboemnl.getValue(), rect)) {
                    bcoboemnl.setValue(rect);
                    z2 = Ads_z;
                }
            }
            if (!ezDzCv6.isEmpty()) {
                z3 = Ads_z;
            }
        }
        if ((z3 || this.wZgCypW.HFMOOd6dn() != 0) && z2) {
            DataModel_rDGEZzxE rdgezzxe = this.wZgCypW;
            rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                Kbp5XgXS7 kbp5XgXS7 = PoseTrack_ZdhyOTyW9.AAWjF6fH.pCMOplmOO;
                if (kbp5XgXS7 != null) {
                    boolean z5 = Ads_z;
                    Ads_z4 = kbp5XgXS7.pCMOplmOO() == z5 ? z5 : false;
                }
            }
            if (Ads_z4) {
                PoseTrack_ZdhyOTyW9.f6rOkeW();
            }
        }
    }

    @Override // defpackage.IkXwYNXjC
    public final void UgSSdblux() {
        this.QVd7WzeM = true;
    }

    @Override // defpackage.IkXwYNXjC
    public final void l844Z(oYz3mvg60 oyz3mvg60) {
        boolean Ads_z = false;
        this.QVd7WzeM = false;
        int ezDzCv6 = oyz3mvg60.f6rOkeW.ezDzCv6();
        this.ETXmI &= ~ezDzCv6;
        this.yzolvGg = null;
        kn8ISw6 kn8isw6 = (kn8ISw6) BJ6if9D7.ezDzCv6.whjgU(ezDzCv6);
        if (kn8isw6 != null) {
            Object HFMOOd6dn = this.LyrUgTu.HFMOOd6dn(kn8isw6);
            HFMOOd6dn.getClass();
            cZAFr czafr = (cZAFr) HFMOOd6dn;
            czafr.ezDzCv6.ADIKda(TimelineKeyframeEngine.ezDzCv6);
            czafr.l844Z.ADIKda(1.0f);
            czafr.ul9uLJUM.ADIKda(0L);
            czafr.ezDzCv6.ADIKda(TimelineKeyframeEngine.ezDzCv6);
            czafr.whjgU.setValue(Boolean.FALSE);
            czafr.AAWjF6fH = -1L;
            czafr.QVd7WzeM = -1L;
            DataModel_rDGEZzxE rdgezzxe = this.wZgCypW;
            rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                Kbp5XgXS7 kbp5XgXS7 = PoseTrack_ZdhyOTyW9.AAWjF6fH.pCMOplmOO;
                if (kbp5XgXS7 != null) {
                    if (kbp5XgXS7.pCMOplmOO()) {
                        Ads_z = true;
                    }
                }
            }
            if (Ads_z) {
                PoseTrack_ZdhyOTyW9.f6rOkeW();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        Field field = UI_YLklNBk9A.f6rOkeW;
        Graphics_fW5TN4.UgSSdblux(view, this);
        UI_YLklNBk9A.ezDzCv6(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        Field field = UI_YLklNBk9A.f6rOkeW;
        Graphics_fW5TN4.UgSSdblux(view, null);
        UI_YLklNBk9A.ezDzCv6(view, null);
    }

    @Override // defpackage.UI_IvJGt
    public final UI_E9psu pCMOplmOO(View view, UI_E9psu e9psu) {
        if (this.QVd7WzeM) {
            this.yzolvGg = e9psu;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return e9psu;
            }
        } else if (this.ETXmI == 0) {
            Nz1TwXGk(e9psu);
        }
        return e9psu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.QVd7WzeM) {
            this.ETXmI = 0;
            this.QVd7WzeM = false;
            UI_E9psu e9psu = this.yzolvGg;
            if (e9psu != null) {
                Nz1TwXGk(e9psu);
                this.yzolvGg = null;
            }
        }
    }
}
