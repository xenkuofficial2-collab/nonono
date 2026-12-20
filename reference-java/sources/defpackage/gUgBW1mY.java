package defpackage;

import android.net.Uri;
import android.os.RemoteException;
import android.os.SystemClock;
import android.webkit.WebView;
import java.Ads_io.EOFException;
import java.lang.reflect.InvocationHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.typedarrays.NativeArrayBuffer;

/* loaded from: classes2.dex */
public final class gUgBW1mY implements WebMessageListenerBoundaryInterface, m6fd1, B1IL0ID, fj0NI, hXeIg6i, INDktqpx, j81, ZqhwpIqb, rq, dPByL, y71, h30, cy1 {
    public static final HjxE9 QVd7WzeM = new HjxE9(1);
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        if (r8 == 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[LOOP:1: B:14:0x0048->B:15:0x004a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gUgBW1mY(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int length;
        int i2;
        this.ADIKda = 2;
        int length2 = fArr.length - 1;
        RPUIAl[][] rPUIAlArr = new RPUIAl[length2][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length2) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            i7 = 4;
                            if (i6 != 4) {
                                i7 = 5;
                                if (i6 != 5) {
                                    i = i4;
                                    float[] fArr3 = fArr2[i5];
                                    int Ads_i8 = i5 + 1;
                                    float[] fArr4 = fArr2[Ads_i8];
                                    float f = fArr[i5];
                                    float f2 = fArr[Ads_i8];
                                    length = (fArr3.length / 2) + (fArr3.length % 2);
                                    RPUIAl[] rPUIAlArr2 = new RPUIAl[length];
                                    i2 = 0;
                                    while (i2 < length) {
                                        int UI_i9 = i2 * 2;
                                        float[] fArr5 = fArr3;
                                        int i10 = length;
                                        float f3 = fArr5[UI_i9];
                                        int i11 = UI_i9 + 1;
                                        RPUIAl[] rPUIAlArr3 = rPUIAlArr2;
                                        float f4 = fArr5[i11];
                                        float f5 = fArr4[UI_i9];
                                        float f6 = fArr4[i11];
                                        int i12 = i2;
                                        rPUIAlArr3[i12] = new RPUIAl(f, f2, f3, f4, f5, f6, i);
                                        i2 = i12 + 1;
                                        fArr3 = fArr5;
                                        length = i10;
                                        rPUIAlArr2 = rPUIAlArr3;
                                    }
                                    rPUIAlArr[i5] = rPUIAlArr2;
                                    i4 = i;
                                    i5 = Ads_i8;
                                }
                            }
                        }
                    }
                    i3 = 2;
                    i = i3;
                    float[] fArr32 = fArr2[i5];
                    int i82 = i5 + 1;
                    float[] fArr42 = fArr2[i82];
                    float UI_f7 = fArr[i5];
                    float f22 = fArr[i82];
                    length = (fArr32.length / 2) + (fArr32.length % 2);
                    RPUIAl[] rPUIAlArr22 = new RPUIAl[length];
                    i2 = 0;
                    while (i2 < length) {
                    }
                    rPUIAlArr[i5] = rPUIAlArr22;
                    i4 = i;
                    i5 = i82;
                }
                i3 = 1;
                i = i3;
                float[] fArr322 = fArr2[i5];
                int i822 = i5 + 1;
                float[] fArr422 = fArr2[i822];
                float f72 = fArr[i5];
                float f222 = fArr[i822];
                length = (fArr322.length / 2) + (fArr322.length % 2);
                RPUIAl[] rPUIAlArr222 = new RPUIAl[length];
                i2 = 0;
                while (i2 < length) {
                }
                rPUIAlArr[i5] = rPUIAlArr222;
                i4 = i;
                i5 = i822;
            }
            i = i7;
            float[] fArr3222 = fArr2[i5];
            int i8222 = i5 + 1;
            float[] fArr4222 = fArr2[i8222];
            float f722 = fArr[i5];
            float f2222 = fArr[i8222];
            length = (fArr3222.length / 2) + (fArr3222.length % 2);
            RPUIAl[] rPUIAlArr2222 = new RPUIAl[length];
            i2 = 0;
            while (i2 < length) {
            }
            rPUIAlArr[i5] = rPUIAlArr2222;
            i4 = i;
            i5 = i8222;
        }
        this.AAWjF6fH = rPUIAlArr;
    }

    private final void fOimT(Throwable th) {
    }

    private final void krCyMP(Throwable th) {
    }

    public void A05T2PMh() {
        ((ReentrantLock) this.AAWjF6fH).unlock();
    }

    public void ABtCvv(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            HashMap hashMap2 = (HashMap) this.AAWjF6fH;
            if (value == null) {
                hashMap2.put(str, null);
            } else {
                Class<?> cls = value.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    hashMap2.put(str, value);
                } else {
                    int i = 0;
                    if (cls == boolean[].class) {
                        boolean[] zArr = (boolean[]) value;
                        z3SpmYI z3spmyi = z3SpmYI.whjgU;
                        Boolean[] boolArr = new Boolean[zArr.length];
                        while (i < zArr.length) {
                            boolArr[i] = Boolean.valueOf(zArr[i]);
                            i++;
                        }
                        hashMap2.put(str, boolArr);
                    } else if (cls == byte[].class) {
                        byte[] bArr = (byte[]) value;
                        z3SpmYI z3spmyi2 = z3SpmYI.whjgU;
                        Byte[] bArr2 = new Byte[bArr.length];
                        while (i < bArr.length) {
                            bArr2[i] = Byte.valueOf(bArr[i]);
                            i++;
                        }
                        hashMap2.put(str, bArr2);
                    } else if (cls == int[].class) {
                        int[] iArr = (int[]) value;
                        z3SpmYI z3spmyi3 = z3SpmYI.whjgU;
                        Integer[] numArr = new Integer[iArr.length];
                        while (i < iArr.length) {
                            numArr[i] = Integer.valueOf(iArr[i]);
                            i++;
                        }
                        hashMap2.put(str, numArr);
                    } else if (cls == long[].class) {
                        long[] jArr = (long[]) value;
                        z3SpmYI z3spmyi4 = z3SpmYI.whjgU;
                        Long[] lArr = new Long[jArr.length];
                        while (i < jArr.length) {
                            lArr[i] = Long.valueOf(jArr[i]);
                            i++;
                        }
                        hashMap2.put(str, lArr);
                    } else if (cls == float[].class) {
                        float[] fArr = (float[]) value;
                        z3SpmYI z3spmyi5 = z3SpmYI.whjgU;
                        Float[] fArr2 = new Float[fArr.length];
                        while (i < fArr.length) {
                            fArr2[i] = Float.valueOf(fArr[i]);
                            i++;
                        }
                        hashMap2.put(str, fArr2);
                    } else {
                        if (cls != double[].class) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
                        }
                        double[] dArr = (double[]) value;
                        z3SpmYI z3spmyi6 = z3SpmYI.whjgU;
                        Double[] dArr2 = new Double[dArr.length];
                        while (i < dArr.length) {
                            dArr2[i] = Double.valueOf(dArr[i]);
                            i++;
                        }
                        hashMap2.put(str, dArr2);
                    }
                }
            }
        }
    }

    @Override // defpackage.hXeIg6i
    public float BeCsUfuE(float f, float f2) {
        double ezDzCv6 = ((oz6QaakP) this.AAWjF6fH).ezDzCv6(f2);
        double d = Muak8PF.f6rOkeW;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * ezDzCv6) * r8.ADIKda * r8.AAWjF6fH))) + f;
    }

    public void DeqBrqJkz() {
        ((ReentrantLock) this.AAWjF6fH).lock();
    }

    @Override // defpackage.hXeIg6i
    public float HyZdy(long j, float f) {
        long j2 = j / 1000000;
        gkaB2qL f6rOkeW = ((oz6QaakP) this.AAWjF6fH).f6rOkeW(f);
        long j3 = f6rOkeW.ezDzCv6;
        return (((Math.signum(f6rOkeW.f6rOkeW) * A212o.f6rOkeW(j3 > 0 ? j2 / j3 : 1.0f).whjgU) * f6rOkeW.whjgU) / j3) * 1000.0f;
    }

    @Override // defpackage.cy1
    public void JDp16() {
        m20 m20Var = ((r80) this.AAWjF6fH).HFMOOd6dn;
        synchronized (m20Var) {
            try {
                if (m20Var.VqSO4Lt) {
                    return;
                }
                ScheduledFuture scheduledFuture = m20Var.qLct9R1Ik;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    m20Var.wZgCypW = -1L;
                } else {
                    m20Var.qLct9R1Ik.cancel(false);
                    long j = m20Var.yzolvGg;
                    m20Var.QVd7WzeM.getClass();
                    m20Var.wZgCypW = j - SystemClock.elapsedRealtime();
                }
                ScheduledFuture scheduledFuture2 = m20Var.rj2oTU;
                if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                    m20Var.K9OlLG = -1L;
                } else {
                    m20Var.rj2oTU.cancel(false);
                    long j2 = m20Var.LyrUgTu;
                    m20Var.QVd7WzeM.getClass();
                    m20Var.K9OlLG = j2 - SystemClock.elapsedRealtime();
                }
                m20Var.VqSO4Lt = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        switch (this.ADIKda) {
            case 4:
                ((CountDownLatch) this.AAWjF6fH).countDown();
                break;
            default:
                ((HOSPPx) this.AAWjF6fH).f();
                break;
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 24:
                break;
            case 27:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HFHAhMtLz)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("omid native display exp", th);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        return new QJu39(((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // defpackage.j81
    public /* synthetic */ void l844Z(long j, xi0 xi0Var) {
        EffectDef_SzY3wFc.j8bBm6Bc(j, xi0Var, ((wWhYZlND) this.AAWjF6fH).Nz1TwXGk);
    }

    @Override // defpackage.cy1
    public void lfEweIeJ() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        m20 m20Var = ((r80) this.AAWjF6fH).HFMOOd6dn;
        synchronized (m20Var) {
            try {
                if (m20Var.VqSO4Lt) {
                    if (m20Var.wZgCypW > 0 && (scheduledFuture2 = m20Var.qLct9R1Ik) != null && scheduledFuture2.isCancelled()) {
                        m20Var.E9Jdjt(m20Var.wZgCypW);
                    }
                    if (m20Var.K9OlLG > 0 && (scheduledFuture = m20Var.rj2oTU) != null && scheduledFuture.isCancelled()) {
                        m20Var.ISKYepzJ(m20Var.K9OlLG);
                    }
                    m20Var.VqSO4Lt = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        r1.JDp16(r9);
        UI_r6 = r1.whjgU;
        r1.lfEweIeJ(6);
        r9 = r1.HFMOOd6dn();
        r15 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r21.qLct9R1Ik() == (-1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        if ((r21.yzolvGg() + r9) <= r21.qLct9R1Ik()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        r1 = r21.qLct9R1Ik();
        r7 = new java.lang.StringBuilder((java.lang.String.valueOf(r15).length() + 59) + java.lang.String.valueOf(r1).length());
        r7.append("Skipping ID3 tag with tagLength=");
        r7.append(r15);
        r7.append(" greater than input length=");
        r7.append(r1);
        defpackage.EffectDef_ZbzY8.EdgpIq(r7.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        if (r4 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
    
        r4 = new byte[r15];
        java.lang.System.arraycopy(r1.f6rOkeW, UI_r6, r4, 0, 10);
        r21.kYyJL6z(r4, 10, r9);
        UI_r6 = new java.util.ArrayList();
        r9 = new defpackage.xi0(r15, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cd, code lost:
    
        if (r9.wG8XtF() >= 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cf, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Data too short to be an ID3 tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d4, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0162, code lost:
    
        if (r12 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0164, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0168, code lost:
    
        r4 = r12.f6rOkeW;
        r10 = r9.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x016c, code lost:
    
        if (r4 != 2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x016e, code lost:
    
        r8 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x016f, code lost:
    
        r7 = r12.whjgU;
        r11 = r12.ezDzCv6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0173, code lost:
    
        if (r7 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0175, code lost:
    
        r11 = defpackage.EffectDef_s4NUsDJA4.rDKpR1(r11, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0179, code lost:
    
        r9.YjE2wtb2(r10 + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0181, code lost:
    
        if (defpackage.EffectDef_s4NUsDJA4.nccOKIk2y(r9, r4, r8, false) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0183, code lost:
    
        if (r4 != 4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0185, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x018a, code lost:
    
        if (defpackage.EffectDef_s4NUsDJA4.nccOKIk2y(r9, 4, r8, true) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a7, code lost:
    
        if (r9.wG8XtF() < r8) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a9, code lost:
    
        r11 = defpackage.EffectDef_s4NUsDJA4.wG8XtF(r4, r9, r10, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01af, code lost:
    
        if (r11 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b1, code lost:
    
        UI_r6.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01b5, code lost:
    
        r4 = new defpackage.KQeVqO(UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018d, code lost:
    
        defpackage.cJndfciT.u7AVZt5("Failed to validate ID3 tag with majorVersion=", r4, new java.lang.StringBuilder(java.lang.String.valueOf(r4).length() + 45));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a2, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        r4 = r9.nxY6Wnl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00db, code lost:
    
        if (r4 == 4801587) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dd, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Unexpected first three bytes Ads_of ID3 tag header: 0x".concat(java.lang.String.format("%06X", java.lang.Integer.valueOf(r4))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f5, code lost:
    
        r4 = r9.BeCsUfuE();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f9, code lost:
    
        if (r4 < 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fb, code lost:
    
        if (r4 > 4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        r9.lfEweIeJ(1);
        r10 = r9.BeCsUfuE();
        r11 = r9.HFMOOd6dn();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0109, code lost:
    
        if (r4 != 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x010d, code lost:
    
        if ((r10 & 64) == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010f, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x013d, code lost:
    
        if (r4 >= 4) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0141, code lost:
    
        if ((r10 & org.mozilla.javascript.Token.CATCH) == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0143, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0146, code lost:
    
        r12 = new defpackage.g50(r4, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0145, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        if (r4 != 3) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x011a, code lost:
    
        if ((r10 & 64) == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x011c, code lost:
    
        r12 = r9.whjgU();
        r9.lfEweIeJ(r12);
        r11 = r11 - (r12 + 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0126, code lost:
    
        if (r4 != 4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x012a, code lost:
    
        if ((r10 & 64) == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x012c, code lost:
    
        r4 = r9.HFMOOd6dn();
        r9.lfEweIeJ(r4 - 4);
        r11 = r11 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0138, code lost:
    
        if ((r10 & 16) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013a, code lost:
    
        r11 = r11 - 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x013c, code lost:
    
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x014c, code lost:
    
        defpackage.cJndfciT.u7AVZt5("Skipped ID3 tag with unsupported majorVersion=", r4, new java.lang.StringBuilder(java.lang.String.valueOf(r4).length() + 46));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bd, code lost:
    
        r21.rj2oTU(r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public KQeVqO oi1me3gJ(wxsYeFdA7 wxsyefda7, PoseTrack_SidGeT8 sidGeT8, int i) {
        int i2;
        int i3;
        xi0 xi0Var = (xi0) this.AAWjF6fH;
        KQeVqO kQeVqO = null;
        int i4 = 0;
        loop0: while (true) {
            int i5 = 0;
            while (true) {
                int i6 = i5 % 10;
                int i7 = 10;
                if (i6 == 0) {
                    if (i5 != 0) {
                        byte[] bArr = xi0Var.f6rOkeW;
                        System.arraycopy(bArr, 10, bArr, 0, 9);
                    }
                    i2 = 0;
                } else {
                    i2 = i6;
                }
                int Ads_i8 = i5 == 0 ? 10 : 1;
                try {
                    int UI_i9 = i6 + 10;
                    wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, UI_i9 - Ads_i8, Ads_i8);
                    xi0Var.JDp16(i2);
                    xi0Var.YjE2wtb2(UI_i9);
                    if (xi0Var.wG8XtF() < 3) {
                        int i10 = xi0Var.whjgU;
                        int i11 = xi0Var.ezDzCv6;
                        Analytics_xd5R7wH.pCMOplmOO(x81uH1X.pCMOplmOO(i10, i11, "position=", ", limit=", new StringBuilder(String.valueOf(i10).length() + 17 + String.valueOf(i11).length())));
                        return null;
                    }
                    xi0Var.whjgU -= 3;
                    if (xi0Var.nxY6Wnl() != 4801587) {
                        if (Timeline_vOY1MgJ.oi1me3gJ(xi0Var.IexGxNR()) != -1) {
                            break loop0;
                        }
                    } else {
                        xi0Var.lfEweIeJ(3);
                        int BeCsUfuE = xi0Var.BeCsUfuE();
                        if (BeCsUfuE >= 2 && BeCsUfuE <= 4) {
                            break;
                        }
                    }
                    if (i5 == 0) {
                        xi0Var.efpUr(20);
                    }
                    i5++;
                    if (i5 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i4 += i3;
        }
        wxsyefda7.QVd7WzeM();
        wxsyefda7.rj2oTU(i4);
        return kQeVqO;
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.AAWjF6fH).countDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb A[ORIG_RETURN, RETURN] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean Ads_z, InvocationHandler invocationHandler2) {
        K6fzuJ k6fzuJ;
        K6fzuJ k6fzuJ2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) EffectDef_P7QN3tBz.yzolvGg(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        WorkMgr_ODfsaj[] oDfsajArr = new WorkMgr_ODfsaj[ports.length];
        char c = 0;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(c, 19);
            oDfsaj.AAWjF6fH = (WebMessagePortBoundaryInterface) EffectDef_P7QN3tBz.yzolvGg(WebMessagePortBoundaryInterface.class, invocationHandler3);
            oDfsajArr[i] = oDfsaj;
        }
        if (so0X0XY.f6rOkeW.whjgU()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) EffectDef_P7QN3tBz.yzolvGg(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                k6fzuJ = new K6fzuJ(5, webMessagePayloadBoundaryInterface.getAsString(), false);
            } else {
                if (type != 1) {
                    k6fzuJ2 = null;
                    if (k6fzuJ2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) EffectDef_P7QN3tBz.yzolvGg(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        v01 v01Var = (v01) ((z30) this.AAWjF6fH).AAWjF6fH;
                        int i2 = k6fzuJ2.f6rOkeW;
                        if (i2 != 0) {
                            throw new IllegalStateException(lwH0w.LyrUgTu(i2 != 0 ? i2 != 1 ? "Unknown" : NativeArrayBuffer.CLASS_NAME : "String", " expected, but got ", "String", new StringBuilder("Wrong data accessor type detected. ")));
                        }
                        String str = k6fzuJ2.whjgU;
                        v01Var.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            ((ns0) v01Var.QVd7WzeM).HFMOOd6dn(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
                            return;
                        } catch (JSONException unused) {
                            return;
                        }
                    }
                    return;
                }
                k6fzuJ = new K6fzuJ(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            k6fzuJ = new K6fzuJ(5, webMessageBoundaryInterface.getData(), false);
        }
        k6fzuJ2 = k6fzuJ;
        if (k6fzuJ2 == null) {
        }
    }

    @Override // defpackage.hXeIg6i
    public long rDKpR1(float f) {
        return ((long) (Math.exp(((oz6QaakP) this.AAWjF6fH).ezDzCv6(f) / (Muak8PF.f6rOkeW - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 24:
                UI_hx hxVar = (UI_hx) this.AAWjF6fH;
                qq0 qq0Var = hxVar.wZgCypW;
                in0 in0Var = hxVar.yzolvGg;
                zm0 zm0Var = hxVar.LyrUgTu;
                hxVar.K9OlLG.whjgU(true == h32.YjE2wtb2.pCMOplmOO.ADIKda(hxVar.ADIKda) ? 2 : 1, qq0Var.f6rOkeW(in0Var, zm0Var, false, "", (String) obj, zm0Var.ezDzCv6, null, null));
                break;
            case 27:
                try {
                    UI_zs zsVar = (UI_zs) ((List) obj).get(0);
                    if (zsVar != null) {
                        try {
                            s60 s60Var = (s60) this.AAWjF6fH;
                            s60Var.getClass();
                            s60Var.QVd7WzeM.execute(new jt(zsVar, 5));
                            break;
                        } catch (ClassCastException e) {
                            e = e;
                            Throwable th = e;
                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HFHAhMtLz)).booleanValue()) {
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("omid native display exp", th);
                                return;
                            }
                            return;
                        }
                    }
                } catch (ClassCastException | IndexOutOfBoundsException e2) {
                    e = e2;
                }
                break;
            default:
                ((jb0) obj).v1apS = true;
                ((UI_zb0) this.AAWjF6fH).ETXmI.whjgU();
                break;
        }
    }

    @Override // defpackage.fj0NI
    public void rj2oTU() {
        ((CountDownLatch) this.AAWjF6fH).countDown();
    }

    @Override // defpackage.hXeIg6i
    public float ul9uLJUM(float f, float f2, long j) {
        long j2 = j / 1000000;
        gkaB2qL f6rOkeW = ((oz6QaakP) this.AAWjF6fH).f6rOkeW(f2);
        long j3 = f6rOkeW.ezDzCv6;
        return (Math.signum(f6rOkeW.f6rOkeW) * f6rOkeW.whjgU * A212o.f6rOkeW(j3 > 0 ? j2 / j3 : 1.0f).f6rOkeW) + f;
    }

    public void vm8bbaTX(int i, Object obj, XLjnt xLjnt) {
        AWlPVa7dD aWlPVa7dD = (AWlPVa7dD) this.AAWjF6fH;
        aWlPVa7dD.wG8XtF(i, 3);
        xLjnt.UgSSdblux((AXBD2JJD) obj, aWlPVa7dD.f6rOkeW);
        aWlPVa7dD.wG8XtF(i, 4);
    }

    @Override // defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.AAWjF6fH;
        synchronized (oJUnVTXYQ.QVd7WzeM) {
            try {
                oJUnVTXYQ.LyrUgTu = null;
                if (((Ads_ca) oJUnVTXYQ.ETXmI) != null) {
                    oJUnVTXYQ.ETXmI = null;
                }
                oJUnVTXYQ.QVd7WzeM.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            ((pk) this.AAWjF6fH).rGxYDgGQl(kyvkgun.UgSSdblux());
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public void mo303wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 21:
                oi oiVar = (oi) obj;
                s90.f6rOkeW("Getting a new session for JS Engine.");
                oiVar.getClass();
                ((pq) ((vi) this.AAWjF6fH).whjgU).f6rOkeW(new bj(oiVar));
                break;
            case 25:
                ((o10) obj).ul9uLJUM((Ads_q90) this.AAWjF6fH);
                break;
            default:
                ((i20) obj).UgSSdblux((c32) this.AAWjF6fH);
                break;
        }
    }

    @Override // defpackage.hXeIg6i
    public float whjgU() {
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public /* synthetic */ gUgBW1mY(int i, boolean Ads_z) {
        this.ADIKda = i;
    }

    public gUgBW1mY(QaVInR qaVInR) {
        this.ADIKda = 8;
        qaVInR.getClass();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new pBbhew(qaVInR));
        while (arrayList.size() < 4) {
            qaVInR = qaVInR.f6rOkeW();
            if (qaVInR.f6rOkeW < 32 || qaVInR.whjgU < 32) {
                break;
            } else {
                arrayList.add(new pBbhew(qaVInR));
            }
        }
        this.AAWjF6fH = arrayList;
    }

    public gUgBW1mY(wi wiVar, vi viVar) {
        this.ADIKda = 21;
        this.AAWjF6fH = viVar;
        Objects.requireNonNull(wiVar);
    }

    public gUgBW1mY(Ads_al alVar, pk pkVar) {
        this.ADIKda = 22;
        this.AAWjF6fH = pkVar;
    }

    public gUgBW1mY(RIs4oPKOG rIs4oPKOG) {
        this.ADIKda = 10;
        this.AAWjF6fH = new oz6QaakP(nKjK4vwB.f6rOkeW, rIs4oPKOG);
    }

    public gUgBW1mY(AWlPVa7dD aWlPVa7dD) {
        this.ADIKda = 3;
        rrq6Us.f6rOkeW(aWlPVa7dD, "output");
        this.AAWjF6fH = aWlPVa7dD;
        aWlPVa7dD.f6rOkeW = this;
    }

    public /* synthetic */ gUgBW1mY(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public gUgBW1mY(int i) {
        aZe0rq84c aze0rq84c;
        this.ADIKda = i;
        switch (i) {
            case 4:
                this.AAWjF6fH = new CountDownLatch(1);
                break;
            case 5:
                this.AAWjF6fH = new HashMap();
                break;
            case 7:
                this.AAWjF6fH = new ReentrantLock();
                break;
            case 17:
                this.AAWjF6fH = new xi0(10);
                break;
            default:
                try {
                    aze0rq84c = (aZe0rq84c) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    aze0rq84c = QVd7WzeM;
                }
                aZe0rq84c[] aze0rq84cArr = {HjxE9.whjgU, aze0rq84c};
                oj3rCXq oj3rcxq = new oj3rCXq();
                oj3rcxq.f6rOkeW = aze0rq84cArr;
                Charset charset = piv5era.f6rOkeW;
                this.AAWjF6fH = oj3rcxq;
                break;
        }
    }
}
