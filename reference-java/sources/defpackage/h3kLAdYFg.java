package defpackage;

import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class h3kLAdYFg implements je0 {
    public final int AAWjF6fH;
    public final int ADIKda;
    public final Object ETXmI;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object yzolvGg;

    public h3kLAdYFg(byjmRN byjmrn) {
        this.QVd7WzeM = byjmrn;
        int i = byjmrn.f6rOkeW;
        this.ADIKda = i;
        int i2 = (i * 2) + 1;
        int i3 = i2 * i2;
        this.AAWjF6fH = i3;
        this.ETXmI = new float[i3];
        this.yzolvGg = new float[i3];
        this.LyrUgTu = new float[i3];
    }

    public LdABhX ezDzCv6(int i) {
        Q87EWmj whjgU = ((TPc1B) this.LyrUgTu).whjgU(i);
        int i2 = whjgU.f6rOkeW;
        int size = whjgU.whjgU.size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.ADIKda) ? 0 : this.AAWjF6fH;
        PoseTrack_LHyLa1wa[] lHyLa1waArr = new PoseTrack_LHyLa1wa[size];
        int i5 = 0;
        while (true) {
            List list = whjgU.whjgU;
            if (i3 >= size) {
                return new LdABhX(i, lHyLa1waArr, (WorkMgr_kKz4q) this.ETXmI, list, i4);
            }
            int i6 = (int) ((ry6iyxaGG) list.get(i3)).f6rOkeW;
            int i7 = i4;
            PoseTrack_LHyLa1wa zPZt4ZDH = ((PoseTrack_Wq7yZGdm) this.yzolvGg).zPZt4ZDH(i2 + i3, whjgU(i5, i6), i5, i6, i7);
            i5 += i6;
            lHyLa1waArr[i3] = zPZt4ZDH;
            i3++;
            i4 = i7;
        }
    }

    @Override // defpackage.je0
    public Object f6rOkeW() {
        String str = (String) this.QVd7WzeM;
        String str2 = (String) this.ETXmI;
        WebView webView = (WebView) this.yzolvGg;
        String str3 = (String) this.LyrUgTu;
        String str4 = "Google";
        if (TextUtils.isEmpty("Google")) {
            Analytics_hLre3N.wZgCypW("Name Net_is null or empty");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            Analytics_hLre3N.wZgCypW("Version Net_is null or empty");
            return null;
        }
        MediaCodec_y40 y40Var = new MediaCodec_y40(str4, 25, str);
        vr0 ETXmI = UI_ap.ETXmI("javascript");
        int i = this.ADIKda;
        rr0 LyrUgTu = UI_ap.LyrUgTu(cJndfciT.UgSSdblux(i));
        vr0 vr0Var = vr0.NONE;
        if (ETXmI == vr0Var) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (LyrUgTu == null) {
            String concat = "Omid html session error; Unable to parse creative type: ".concat(cJndfciT.UgSSdblux(i));
            int i3 = s90.whjgU;
            s90.HFMOOd6dn(concat);
            return null;
        }
        vr0 ETXmI2 = UI_ap.ETXmI(str2);
        if (LyrUgTu == rr0.VIDEO && ETXmI2 == vr0Var) {
            String valueOf = String.valueOf(str2);
            int i4 = s90.whjgU;
            s90.HFMOOd6dn("Omid html session error; Video events owner unknown for video creative: ".concat(valueOf));
            return null;
        }
        Ads_VXsn68o vXsn68o = new Ads_VXsn68o(y40Var, webView, str3, "", or0.HTML);
        UI_iu0 UgSSdblux = UI_iu0.UgSSdblux(LyrUgTu, UI_ap.yzolvGg(cJndfciT.pCMOplmOO(this.AAWjF6fH)), ETXmI, ETXmI2, true);
        if (Timeline_xc1.pCMOplmOO.AAWjF6fH) {
            return new le0(new MLInfer_pr0(UgSSdblux, vXsn68o, UUID.randomUUID().toString()), vXsn68o);
        }
        Analytics_xd5R7wH.UgSSdblux("Method called before OM SDK activation");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d3, code lost:
    
        r24 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ul9uLJUM(gUgBW1mY gugbw1my, gUgBW1mY gugbw1my2, float f, float f2, float f3, float f4, float[] fArr) {
        boolean Ads_z;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        ArrayList arrayList;
        int i;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        ArrayList arrayList2;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        h3kLAdYFg h3kladyfg = this;
        byjmRN byjmrn = (byjmRN) h3kladyfg.QVd7WzeM;
        float[] fArr5 = (float[]) h3kladyfg.LyrUgTu;
        float[] fArr6 = (float[]) h3kladyfg.yzolvGg;
        float[] fArr7 = (float[]) h3kladyfg.ETXmI;
        gugbw1my.getClass();
        gugbw1my2.getClass();
        ArrayList arrayList3 = (ArrayList) gugbw1my.AAWjF6fH;
        int size = arrayList3.size();
        ArrayList arrayList4 = (ArrayList) gugbw1my2.AAWjF6fH;
        int i2 = 1;
        int min = Math.min(size, arrayList4.size()) - 1;
        float f18 = 1 << min;
        float f19 = f3 / f18;
        float f20 = f4 / f18;
        float f21 = TimelineKeyframeEngine.ezDzCv6;
        while (true) {
            if (-1 < min) {
                float f22 = 1.0f / (i2 << min);
                float f23 = f * f22;
                float f24 = f22 * f2;
                int i3 = i2;
                pBbhew pbbhew = (pBbhew) arrayList3.get(min);
                pBbhew pbbhew2 = (pBbhew) arrayList4.get(min);
                Ads_z = false;
                int i4 = h3kladyfg.ADIKda;
                int i5 = -i4;
                if (i5 <= i4) {
                    f6 = 0.0f;
                    float f25 = 0.0f;
                    UI_f7 = 0.0f;
                    f8 = 0.0f;
                    Ads_f9 = 0.0f;
                    f10 = 0.0f;
                    int i6 = 0;
                    fArr2 = fArr5;
                    int i7 = i5;
                    while (true) {
                        fArr3 = fArr6;
                        fArr4 = fArr7;
                        if (i5 <= i4) {
                            int Ads_i8 = i5;
                            while (true) {
                                float f26 = f23 + Ads_i8;
                                arrayList = arrayList3;
                                float f27 = i7 + f24;
                                i = min;
                                float whjgU = pbbhew.f6rOkeW.whjgU(f26, f27);
                                float f6rOkeW = pbbhew.f6rOkeW(f26, f27, pbbhew.whjgU);
                                float f6rOkeW2 = pbbhew.f6rOkeW(f26, f27, pbbhew.ezDzCv6);
                                fArr4[i6] = whjgU;
                                fArr3[i6] = f6rOkeW;
                                fArr2[i6] = f6rOkeW2;
                                f6 = (f6rOkeW * f6rOkeW) + f6;
                                f25 = (f6rOkeW * f6rOkeW2) + f25;
                                UI_f7 = (f6rOkeW2 * f6rOkeW2) + UI_f7;
                                f8 += whjgU;
                                Ads_f9 += f6rOkeW;
                                f10 += f6rOkeW2;
                                i6++;
                                if (Ads_i8 == i4) {
                                    break;
                                }
                                Ads_i8++;
                                arrayList3 = arrayList;
                                min = i;
                            }
                        } else {
                            arrayList = arrayList3;
                            i = min;
                        }
                        if (i7 == i4) {
                            break;
                        }
                        i7++;
                        fArr6 = fArr3;
                        fArr7 = fArr4;
                        arrayList3 = arrayList;
                        min = i;
                    }
                    f5 = f25;
                } else {
                    fArr2 = fArr5;
                    fArr3 = fArr6;
                    fArr4 = fArr7;
                    arrayList = arrayList3;
                    i = min;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    UI_f7 = 0.0f;
                    f8 = 0.0f;
                    Ads_f9 = 0.0f;
                    f10 = 0.0f;
                }
                float f28 = (f6 * UI_f7) - (f5 * f5);
                float f29 = (f6 - UI_f7) * 0.5f;
                float sqrt = ((f6 + UI_f7) * 0.5f) - ((float) Math.sqrt((f29 * f29) + r4));
                float f30 = h3kladyfg.AAWjF6fH;
                if (sqrt / f30 < byjmrn.ezDzCv6 || f28 <= TimelineKeyframeEngine.ezDzCv6) {
                    arrayList2 = arrayList4;
                    f11 = 2.0f;
                    if (i == 0) {
                        break;
                    }
                    f19 *= f11;
                    f20 *= f11;
                } else {
                    float f31 = f8 / f30;
                    float f32 = i4 + 1.0f;
                    int UI_i9 = 0;
                    f11 = 2.0f;
                    while (true) {
                        if (UI_i9 >= 20) {
                            f12 = f30;
                            arrayList2 = arrayList4;
                            break;
                        }
                        float f33 = f23 + f19;
                        float f34 = f24 + f20;
                        if (f33 >= f32 && f34 >= f32) {
                            QaVInR qaVInR = pbbhew2.f6rOkeW;
                            f12 = f30;
                            if (f33 > (qaVInR.f6rOkeW - 1) - f32 || f34 > (qaVInR.whjgU - 1) - f32) {
                                break;
                            }
                            if (i5 <= i4) {
                                f14 = 0.0f;
                                f15 = 0.0f;
                                f16 = 0.0f;
                                int i10 = 0;
                                int i11 = i5;
                                while (true) {
                                    if (i5 <= i4) {
                                        float f35 = f14;
                                        f13 = f32;
                                        int i12 = i5;
                                        while (true) {
                                            f17 = f33;
                                            arrayList2 = arrayList4;
                                            float whjgU2 = pbbhew2.f6rOkeW.whjgU(f17 + i12, f34 + i11);
                                            float f36 = fArr4[i10] - whjgU2;
                                            f35 = (fArr3[i10] * f36) + f35;
                                            f15 = (f36 * fArr2[i10]) + f15;
                                            f16 += whjgU2;
                                            i10++;
                                            if (i12 == i4) {
                                                break;
                                            }
                                            i12++;
                                            f33 = f17;
                                            arrayList4 = arrayList2;
                                        }
                                        f14 = f35;
                                    } else {
                                        f13 = f32;
                                        f17 = f33;
                                        arrayList2 = arrayList4;
                                    }
                                    if (i11 == i4) {
                                        break;
                                    }
                                    i11++;
                                    f32 = f13;
                                    f33 = f17;
                                    arrayList4 = arrayList2;
                                }
                            } else {
                                f13 = f32;
                                arrayList2 = arrayList4;
                                f14 = 0.0f;
                                f15 = 0.0f;
                                f16 = 0.0f;
                            }
                            float f37 = f31 - (f16 / f12);
                            float f38 = f14 - (f37 * Ads_f9);
                            float f39 = f15 - (f37 * f10);
                            float YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(f5, f39, UI_f7 * f38, f28);
                            float YjE2wtb22 = H6OWkXZ5h.YjE2wtb2(f5, f38, f39 * f6, f28);
                            f19 += YjE2wtb2;
                            f20 += YjE2wtb22;
                            if ((YjE2wtb22 * YjE2wtb22) + (YjE2wtb2 * YjE2wtb2) < 1.0E-4f) {
                                break;
                            }
                            UI_i9++;
                            f30 = f12;
                            f32 = f13;
                            arrayList4 = arrayList2;
                        } else {
                            break;
                        }
                    }
                    arrayList2 = arrayList4;
                    if (i == 0) {
                        break;
                    }
                    if (i <= 0) {
                        float f40 = f23 + f19;
                        float f41 = f24 + f20;
                        float f42 = 0.0f;
                        if (i5 <= i4) {
                            int i13 = i5;
                            while (true) {
                                if (i5 <= i4) {
                                    int i14 = i5;
                                    while (true) {
                                        f42 += pbbhew2.f6rOkeW.whjgU(f40 + i14, i13 + f41);
                                        if (i14 == i4) {
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                                if (i13 == i4) {
                                    break;
                                }
                                i13++;
                            }
                        }
                        float f43 = f31 - (f42 / f12);
                        float f44 = 0.0f;
                        if (i5 <= i4) {
                            int i15 = 0;
                            int i16 = i5;
                            while (true) {
                                if (i5 <= i4) {
                                    int i17 = i5;
                                    while (true) {
                                        f44 += Math.abs((fArr4[i15] - pbbhew2.f6rOkeW.whjgU(f40 + i17, i16 + f41)) - f43);
                                        i15++;
                                        if (i17 == i4) {
                                            break;
                                        }
                                        i17++;
                                    }
                                }
                                if (i16 == i4) {
                                    break;
                                }
                                i16++;
                            }
                        }
                        f21 = f44 / f12;
                    }
                    f19 *= f11;
                    f20 *= f11;
                }
                min = i - 1;
                h3kladyfg = this;
                i2 = i3;
                fArr5 = fArr2;
                fArr6 = fArr3;
                fArr7 = fArr4;
                arrayList3 = arrayList;
                arrayList4 = arrayList2;
            } else {
                boolean z2 = i2;
                Ads_z = false;
                if (f21 <= byjmrn.whjgU) {
                    fArr[0] = f + f19;
                    fArr[z2 ? 1 : 0] = f2 + f20;
                    return z2;
                }
            }
        }
        return Ads_z;
    }

    public long whjgU(int i, int i2) {
        int i3;
        WorkMgr_kKz4q kkz4q = (WorkMgr_kKz4q) this.QVd7WzeM;
        int[] iArr = (int[]) kkz4q.AAWjF6fH;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) kkz4q.QVd7WzeM;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            Fdx0M1wO.f6rOkeW("width must be >= 0");
        }
        return WbezOwy.pCMOplmOO(i3, i3, 0, Integer.MAX_VALUE);
    }

    public h3kLAdYFg(WorkMgr_kKz4q kkz4q, int i, int i2, PoseTrack_Wq7yZGdm wq7yZGdm, TPc1B tPc1B) {
        this.ETXmI = kkz4q;
        this.QVd7WzeM = kkz4q;
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.yzolvGg = wq7yZGdm;
        this.LyrUgTu = tPc1B;
    }

    public /* synthetic */ h3kLAdYFg(int i, int i2, WebView webView, String str, String str2, String str3) {
        this.QVd7WzeM = str;
        this.ADIKda = i;
        this.ETXmI = str2;
        this.yzolvGg = webView;
        this.LyrUgTu = str3;
        this.AAWjF6fH = i2;
    }
}
