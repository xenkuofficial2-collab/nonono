package defpackage;

import android.media.MediaCodecInfo;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class MediaCodec_CMVPZf8S implements hFrXrc7c, US2fhEs {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public int ETXmI;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public int yzolvGg;

    public MediaCodec_CMVPZf8S(Zmx3Uz2p zmx3Uz2p, long j) {
        this.ADIKda = 0;
        String str = zmx3Uz2p.AAWjF6fH;
        UI_gvdXcGa4 gvdxcga4 = new UI_gvdXcGa4(1, (byte) 0);
        gvdxcga4.ul9uLJUM = str;
        gvdxcga4.whjgU = -1;
        gvdxcga4.ezDzCv6 = -1;
        this.LyrUgTu = gvdxcga4;
        this.AAWjF6fH = daAp3zg.UgSSdblux(j);
        this.QVd7WzeM = daAp3zg.l844Z(j);
        this.ETXmI = -1;
        this.yzolvGg = -1;
        int UgSSdblux = daAp3zg.UgSSdblux(j);
        int l844Z = daAp3zg.l844Z(j);
        if (UgSSdblux < 0 || UgSSdblux > str.length()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(UgSSdblux, "start (", ") offset Net_is outside Ads_of text region "), str.length());
            throw null;
        }
        if (l844Z < 0 || l844Z > str.length()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(l844Z, "end (", ") offset Net_is outside Ads_of text region "), str.length());
            throw null;
        }
        if (UgSSdblux <= l844Z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Do not set reversed range: ", UgSSdblux, " > ", l844Z));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d5, code lost:
    
        if (r4.pCMOplmOO(1) > 0) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0204 A[Catch: RuntimeException -> 0x0249, TryCatch #0 {RuntimeException -> 0x0249, blocks: (B:3:0x0008, B:5:0x0019, B:8:0x0037, B:12:0x005b, B:15:0x007f, B:17:0x00c5, B:19:0x00d1, B:21:0x00db, B:23:0x0103, B:25:0x0109, B:27:0x011a, B:29:0x0123, B:31:0x012b, B:33:0x013c, B:35:0x0149, B:37:0x015a, B:39:0x0160, B:41:0x0171, B:43:0x0177, B:45:0x0188, B:47:0x0190, B:49:0x019c, B:51:0x019f, B:54:0x01a2, B:56:0x01b8, B:57:0x01be, B:59:0x01c7, B:60:0x01ca, B:63:0x01d7, B:65:0x01dd, B:67:0x01e2, B:68:0x01e5, B:71:0x01f0, B:72:0x01f7, B:75:0x01fe, B:77:0x0204, B:79:0x0210, B:86:0x0234, B:89:0x023f, B:94:0x0230, B:99:0x01d1), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210 A[Catch: RuntimeException -> 0x0249, TryCatch #0 {RuntimeException -> 0x0249, blocks: (B:3:0x0008, B:5:0x0019, B:8:0x0037, B:12:0x005b, B:15:0x007f, B:17:0x00c5, B:19:0x00d1, B:21:0x00db, B:23:0x0103, B:25:0x0109, B:27:0x011a, B:29:0x0123, B:31:0x012b, B:33:0x013c, B:35:0x0149, B:37:0x015a, B:39:0x0160, B:41:0x0171, B:43:0x0177, B:45:0x0188, B:47:0x0190, B:49:0x019c, B:51:0x019f, B:54:0x01a2, B:56:0x01b8, B:57:0x01be, B:59:0x01c7, B:60:0x01ca, B:63:0x01d7, B:65:0x01dd, B:67:0x01e2, B:68:0x01e5, B:71:0x01f0, B:72:0x01f7, B:75:0x01fe, B:77:0x0204, B:79:0x0210, B:86:0x0234, B:89:0x023f, B:94:0x0230, B:99:0x01d1), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaCodec_CMVPZf8S VqSO4Lt(byte[] bArr) {
        int i;
        int i2;
        int pCMOplmOO;
        try {
            tg0 tg0Var = new tg0(bArr.length, bArr);
            tg0Var.l844Z();
            int pCMOplmOO2 = tg0Var.pCMOplmOO(7);
            if (pCMOplmOO2 != 1) {
                StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO2).length() + 26);
                sb.append("Unsupported av1C version: ");
                sb.append(pCMOplmOO2);
                EffectDef_ZbzY8.EdgpIq(sb.toString());
                return null;
            }
            int pCMOplmOO3 = tg0Var.pCMOplmOO(3);
            int pCMOplmOO4 = tg0Var.pCMOplmOO(5);
            boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
            int i3 = tg0Var.HFMOOd6dn() ? true != tg0Var.HFMOOd6dn() ? 10 : 12 : 8;
            tg0Var.UgSSdblux(13);
            Object[] objArr = {Integer.valueOf(pCMOplmOO4)};
            String str = to0.f6rOkeW;
            Locale locale = Locale.US;
            String format = String.format(locale, "%02d", objArr);
            String str2 = true != HFMOOd6dn ? "M" : "H";
            String format2 = String.format(locale, "%02d", Integer.valueOf(i3));
            StringBuilder sb2 = new StringBuilder(String.valueOf(pCMOplmOO3).length() + 6 + format.length() + 2 + format2.length());
            sb2.append("av01.");
            sb2.append(pCMOplmOO3);
            sb2.append(".");
            sb2.append(format);
            sb2.append(str2);
            sb2.append(".");
            sb2.append(format2);
            String sb3 = sb2.toString();
            if (tg0Var.whjgU() <= 0) {
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            tg0Var.l844Z();
            int pCMOplmOO5 = tg0Var.pCMOplmOO(4);
            if (pCMOplmOO5 != 1) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(pCMOplmOO5).length() + 22);
                sb4.append("Unsupported obu_type: ");
                sb4.append(pCMOplmOO5);
                EffectDef_ZbzY8.UhKhm3qDn(sb4.toString());
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            if (tg0Var.HFMOOd6dn()) {
                EffectDef_ZbzY8.UhKhm3qDn("Unsupported obu_extension_flag");
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
            tg0Var.l844Z();
            if (HFMOOd6dn2 && tg0Var.pCMOplmOO(8) > 127) {
                EffectDef_ZbzY8.UhKhm3qDn("Excessive obu_size");
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            int pCMOplmOO6 = tg0Var.pCMOplmOO(3);
            tg0Var.l844Z();
            if (tg0Var.HFMOOd6dn()) {
                EffectDef_ZbzY8.UhKhm3qDn("Unsupported reduced_still_picture_header");
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            if (tg0Var.HFMOOd6dn()) {
                EffectDef_ZbzY8.UhKhm3qDn("Unsupported timing_info_present_flag");
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            if (tg0Var.HFMOOd6dn()) {
                EffectDef_ZbzY8.UhKhm3qDn("Unsupported initial_display_delay_present_flag");
                return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
            }
            int pCMOplmOO7 = tg0Var.pCMOplmOO(5);
            boolean Ads_z = false;
            for (int i4 = 0; i4 <= pCMOplmOO7; i4++) {
                tg0Var.UgSSdblux(12);
                if (tg0Var.pCMOplmOO(5) > 7) {
                    tg0Var.l844Z();
                }
            }
            int pCMOplmOO8 = tg0Var.pCMOplmOO(4);
            int pCMOplmOO9 = tg0Var.pCMOplmOO(4);
            tg0Var.UgSSdblux(pCMOplmOO8 + 1);
            tg0Var.UgSSdblux(pCMOplmOO9 + 1);
            if (tg0Var.HFMOOd6dn()) {
                i = 7;
                tg0Var.UgSSdblux(7);
            } else {
                i = 7;
            }
            tg0Var.UgSSdblux(i);
            boolean HFMOOd6dn3 = tg0Var.HFMOOd6dn();
            if (HFMOOd6dn3) {
                tg0Var.UgSSdblux(2);
            }
            if (!tg0Var.HFMOOd6dn()) {
            }
            if (!tg0Var.HFMOOd6dn()) {
                tg0Var.UgSSdblux(1);
            }
            if (HFMOOd6dn3) {
                tg0Var.UgSSdblux(3);
            }
            tg0Var.UgSSdblux(3);
            boolean HFMOOd6dn4 = tg0Var.HFMOOd6dn();
            if (pCMOplmOO6 == 2) {
                if (HFMOOd6dn4) {
                    tg0Var.l844Z();
                }
            } else if (pCMOplmOO6 == 1) {
                if (tg0Var.HFMOOd6dn()) {
                    return new MediaCodec_CMVPZf8S(i3, -1, -1, -1, sb3);
                }
                int pCMOplmOO10 = tg0Var.pCMOplmOO(8);
                int pCMOplmOO11 = tg0Var.pCMOplmOO(8);
                int pCMOplmOO12 = tg0Var.pCMOplmOO(8);
                if (Ads_z || pCMOplmOO10 != 1) {
                    i2 = pCMOplmOO11;
                } else {
                    if (pCMOplmOO11 != 13) {
                        i2 = pCMOplmOO11;
                    } else {
                        if (pCMOplmOO12 == 0) {
                            i2 = 13;
                            pCMOplmOO10 = 1;
                            pCMOplmOO = 1;
                            return new MediaCodec_CMVPZf8S(i3, ak1.whjgU(pCMOplmOO10), pCMOplmOO != 1 ? 1 : 2, ak1.ezDzCv6(i2), sb3);
                        }
                        i2 = 13;
                    }
                    pCMOplmOO10 = 1;
                }
                pCMOplmOO = tg0Var.pCMOplmOO(1);
                return new MediaCodec_CMVPZf8S(i3, ak1.whjgU(pCMOplmOO10), pCMOplmOO != 1 ? 1 : 2, ak1.ezDzCv6(i2), sb3);
            }
            if (tg0Var.HFMOOd6dn()) {
                Ads_z = true;
            }
            if (tg0Var.HFMOOd6dn()) {
            }
        } catch (RuntimeException e) {
            throw y.f6rOkeW(e, "Error parsing AV1 config");
        }
    }

    @Override // defpackage.hFrXrc7c
    public int AAWjF6fH() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.hFrXrc7c
    public int ADIKda() {
        return this.QVd7WzeM;
    }

    public void ETXmI(int i, int i2, String str) {
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) this.LyrUgTu;
        if (i < 0 || i > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i, "start (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
            return;
        }
        if (i2 < 0 || i2 > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i2, "end (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
            return;
        }
        if (i > i2) {
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Do not set reversed range: ", i, " > ", i2));
            return;
        }
        gvdxcga4.yzolvGg(i, i2, str);
        K9OlLG(str.length() + i);
        wZgCypW(str.length() + i);
        this.ETXmI = -1;
        this.yzolvGg = -1;
    }

    public char HFMOOd6dn(int i) {
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) this.LyrUgTu;
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) gvdxcga4.l844Z;
        if (zsGXTw2sM != null && i >= gvdxcga4.whjgU) {
            int ezDzCv6 = zsGXTw2sM.AAWjF6fH - zsGXTw2sM.ezDzCv6();
            int i2 = gvdxcga4.whjgU;
            if (i >= ezDzCv6 + i2) {
                return ((String) gvdxcga4.ul9uLJUM).charAt(i - ((ezDzCv6 - gvdxcga4.ezDzCv6) + i2));
            }
            int i3 = i - i2;
            int i4 = zsGXTw2sM.QVd7WzeM;
            char[] cArr = (char[]) zsGXTw2sM.yzolvGg;
            return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + zsGXTw2sM.ETXmI];
        }
        return ((String) gvdxcga4.ul9uLJUM).charAt(i);
    }

    public void K9OlLG(int i) {
        if (!(i >= 0)) {
            ZI9iNdU.f6rOkeW("Cannot set selectionStart to a negative value: " + i);
        }
        this.AAWjF6fH = i;
    }

    public int LjzdkTaiR(int i) {
        int i2;
        byte[] bArr = (byte[]) this.LyrUgTu;
        this.yzolvGg += i;
        int i3 = 0;
        while (true) {
            i2 = this.yzolvGg;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.yzolvGg = i4;
            int i5 = this.ETXmI;
            i3 |= (bArr[i5] & 255) << i4;
            if (true != nccOKIk2y(i5 + 1)) {
                r4 = 1;
            }
            this.ETXmI = i5 + r4;
        }
        int i6 = this.ETXmI;
        int i7 = ((bArr[i6] & 255) >> (8 - i2)) | i3;
        int Ads_i8 = 32 - i;
        if (i2 == 8) {
            this.yzolvGg = 0;
            this.ETXmI = i6 + (true != nccOKIk2y(i6 + 1) ? 1 : 2);
        }
        int UI_i9 = ((-1) >>> Ads_i8) & i7;
        efpUr();
        return UI_i9;
    }

    public void LyrUgTu(int i, int i2) {
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) this.LyrUgTu;
        if (i < 0 || i > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i, "start (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
            return;
        }
        if (i2 < 0 || i2 > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i2, "end (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
        } else if (i > i2) {
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Do not set reversed range: ", i, " > ", i2));
        } else {
            K9OlLG(i);
            wZgCypW(i2);
        }
    }

    public boolean O6GpiiET(int i) {
        int i2 = this.AAWjF6fH;
        int i3 = this.ETXmI;
        int i4 = i / 8;
        int i5 = i3 + i4;
        int i6 = (this.yzolvGg + i) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 > i2) {
                break;
            }
            if (nccOKIk2y(i3)) {
                i5++;
                i3 += 2;
            }
        }
        if (i5 >= i2) {
            return i5 == i2 && i6 == 0;
        }
        return true;
    }

    public daAp3zg QVd7WzeM() {
        int i = this.ETXmI;
        if (i != -1) {
            return new daAp3zg(PoseTrack_ATPsxy9L.HFMOOd6dn(i, this.yzolvGg));
        }
        return null;
    }

    @Override // defpackage.US2fhEs
    public int UgSSdblux() {
        xi0 xi0Var = (xi0) this.LyrUgTu;
        int i = this.QVd7WzeM;
        if (i == 8) {
            return xi0Var.BeCsUfuE();
        }
        if (i == 16) {
            return xi0Var.jFnKp();
        }
        int i2 = this.ETXmI;
        this.ETXmI = i2 + 1;
        if (i2 % 2 != 0) {
            return this.yzolvGg & 15;
        }
        int BeCsUfuE = xi0Var.BeCsUfuE();
        this.yzolvGg = BeCsUfuE;
        return (BeCsUfuE & 240) >> 4;
    }

    public void efpUr() {
        int i;
        int i2 = this.ETXmI;
        boolean Ads_z = false;
        if (i2 >= 0 && (i2 < (i = this.AAWjF6fH) || (i2 == i && this.yzolvGg == 0))) {
            Ads_z = true;
        }
        PoseTrack_ATPsxy9L.QsFrG(Ads_z);
    }

    public void ezDzCv6(int i, int i2) {
        long HFMOOd6dn = PoseTrack_ATPsxy9L.HFMOOd6dn(i, i2);
        ((UI_gvdXcGa4) this.LyrUgTu).yzolvGg(i, i2, "");
        long EdgpIq = EffectDef_VVuLd.EdgpIq(PoseTrack_ATPsxy9L.HFMOOd6dn(this.AAWjF6fH, this.QVd7WzeM), HFMOOd6dn);
        K9OlLG(daAp3zg.UgSSdblux(EdgpIq));
        wZgCypW(daAp3zg.l844Z(EdgpIq));
        int i3 = this.ETXmI;
        if (i3 != -1) {
            long EdgpIq2 = EffectDef_VVuLd.EdgpIq(PoseTrack_ATPsxy9L.HFMOOd6dn(i3, this.yzolvGg), HFMOOd6dn);
            if (daAp3zg.ezDzCv6(EdgpIq2)) {
                this.ETXmI = -1;
                this.yzolvGg = -1;
            } else {
                this.ETXmI = daAp3zg.UgSSdblux(EdgpIq2);
                this.yzolvGg = daAp3zg.l844Z(EdgpIq2);
            }
        }
    }

    @Override // defpackage.US2fhEs
    public int f6rOkeW() {
        return this.AAWjF6fH;
    }

    public int kYyJL6z() {
        int u7AVZt5 = u7AVZt5();
        int i = u7AVZt5 % 2;
        return ((u7AVZt5 + 1) / 2) * (i == 0 ? -1 : 1);
    }

    @Override // defpackage.hFrXrc7c
    public boolean l844Z(int i, int i2) {
        Object qTFpCLH;
        try {
            qTFpCLH = Boolean.valueOf(((MediaCodecInfo.VideoCapabilities) this.LyrUgTu).isSizeSupported(i, i2));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        return ((Boolean) qTFpCLH).booleanValue();
    }

    public boolean nccOKIk2y(int i) {
        int i2 = i - 2;
        if (this.QVd7WzeM > i2 || i >= this.AAWjF6fH) {
            return false;
        }
        byte[] bArr = (byte[]) this.LyrUgTu;
        return bArr[i] == 3 && bArr[i2] == 0 && bArr[i + (-1)] == 0;
    }

    @Override // defpackage.hFrXrc7c
    public int pCMOplmOO() {
        return this.yzolvGg;
    }

    public void qLct9R1Ik() {
        int i = this.yzolvGg + 1;
        this.yzolvGg = i;
        if (i == 8) {
            this.yzolvGg = 0;
            int i2 = this.ETXmI;
            this.ETXmI = i2 + (true == nccOKIk2y(i2 + 1) ? 2 : 1);
        }
        efpUr();
    }

    public void rGxYDgGQl(int i) {
        int i2 = this.ETXmI;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.ETXmI = i4;
        int i5 = (i - (i3 * 8)) + this.yzolvGg;
        this.yzolvGg = i5;
        if (i5 > 7) {
            this.ETXmI = i4 + 1;
            this.yzolvGg = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.ETXmI) {
                efpUr();
                return;
            } else if (nccOKIk2y(i2)) {
                this.ETXmI++;
                i2 += 2;
            }
        }
    }

    public long rj2oTU() {
        int i = this.ETXmI;
        if (i == 0) {
            Analytics_hLre3N.yzolvGg();
            return 0L;
        }
        long[] jArr = (long[]) this.LyrUgTu;
        int i2 = this.AAWjF6fH;
        long j = jArr[i2];
        this.AAWjF6fH = this.yzolvGg & (i2 + 1);
        this.ETXmI = i - 1;
        return j;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                return ((UI_gvdXcGa4) this.LyrUgTu).toString();
            default:
                return super.toString();
        }
    }

    public int u7AVZt5() {
        int i = 0;
        while (!v1apS()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? LjzdkTaiR(i) : 0);
    }

    @Override // defpackage.US2fhEs
    public int ul9uLJUM() {
        return -1;
    }

    public boolean v1apS() {
        int i = ((byte[]) this.LyrUgTu)[this.ETXmI] & (Token.CATCH >> this.yzolvGg);
        qLct9R1Ik();
        return i != 0;
    }

    public void wZgCypW(int i) {
        if (!(i >= 0)) {
            ZI9iNdU.f6rOkeW("Cannot set selectionEnd to a negative value: " + i);
        }
        this.QVd7WzeM = i;
    }

    @Override // defpackage.hFrXrc7c
    public int whjgU() {
        return this.ETXmI;
    }

    public void yzolvGg(int i, int i2) {
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) this.LyrUgTu;
        if (i < 0 || i > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i, "start (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
            return;
        }
        if (i2 < 0 || i2 > gvdxcga4.ezDzCv6()) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(i2, "end (", ") offset Net_is outside Ads_of text region "), gvdxcga4.ezDzCv6());
        } else if (i >= i2) {
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Do not set reversed or empty range: ", i, " > ", i2));
        } else {
            this.ETXmI = i;
            this.yzolvGg = i2;
        }
    }

    public MediaCodec_CMVPZf8S(int i, int i2, int i3, int i4, String str) {
        this.ADIKda = 2;
        this.AAWjF6fH = i;
        this.LyrUgTu = str;
        this.QVd7WzeM = i2;
        this.ETXmI = i3;
        this.yzolvGg = i4;
    }

    public MediaCodec_CMVPZf8S(cv0 cv0Var) {
        this.ADIKda = 3;
        xi0 xi0Var = cv0Var.ezDzCv6;
        this.LyrUgTu = xi0Var;
        xi0Var.JDp16(12);
        this.QVd7WzeM = xi0Var.pCMOplmOO() & 255;
        this.AAWjF6fH = xi0Var.pCMOplmOO();
    }

    public MediaCodec_CMVPZf8S(byte[] bArr, int i, int i2) {
        this.ADIKda = 5;
        this.LyrUgTu = bArr;
        this.QVd7WzeM = i;
        this.ETXmI = i;
        this.AAWjF6fH = i2;
        this.yzolvGg = 0;
        efpUr();
    }

    public MediaCodec_CMVPZf8S(MediaCodecInfo.VideoCapabilities videoCapabilities) {
        this.ADIKda = 1;
        videoCapabilities.getClass();
        this.LyrUgTu = videoCapabilities;
        Integer upper = videoCapabilities.getSupportedWidths().getUpper();
        upper.getClass();
        this.AAWjF6fH = upper.intValue();
        Integer upper2 = videoCapabilities.getSupportedHeights().getUpper();
        upper2.getClass();
        this.QVd7WzeM = upper2.intValue();
        this.ETXmI = videoCapabilities.getWidthAlignment();
        this.yzolvGg = videoCapabilities.getHeightAlignment();
    }
}
