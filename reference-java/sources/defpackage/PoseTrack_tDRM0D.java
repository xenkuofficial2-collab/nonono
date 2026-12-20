package defpackage;

import android.graphics.Rect;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.focus.FocusOwnerImpl$modifier$1;
import defpackage.WPeoRG;
import defpackage.PoseTrack_tDRM0D;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_tDRM0D implements fFCP1 {
    public AArSfRn UgSSdblux;
    public final Graphics_x1Yof7A f6rOkeW;
    public WQHbpS pCMOplmOO;
    public final OCoEC5iW ul9uLJUM;
    public final Graphics_x1Yof7A whjgU;
    public final WQHbpS ezDzCv6 = new WQHbpS(2, 6, null);
    public final FocusOwnerImpl$modifier$1 l844Z = new pGtTvCWjs() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // defpackage.pGtTvCWjs
        public final /* bridge */ /* synthetic */ void ADIKda(WPeoRG wPeoRG) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return PoseTrack_tDRM0D.this.ezDzCv6.hashCode();
        }

        @Override // defpackage.pGtTvCWjs
        public final WPeoRG pCMOplmOO() {
            return PoseTrack_tDRM0D.this.ezDzCv6;
        }
    };
    public final V4v3QFHZ HFMOOd6dn = new V4v3QFHZ(1);

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public PoseTrack_tDRM0D(Graphics_x1Yof7A x1yof7a, Graphics_x1Yof7A x1yof7a2) {
        this.f6rOkeW = x1yof7a;
        this.whjgU = x1yof7a2;
        this.ul9uLJUM = new OCoEC5iW(this, x1yof7a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        r33 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        r0 = r4.whjgU(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        if (r4.l844Z != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
    
        if (((r4.f6rOkeW[r0 >> 3] >> ((r0 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
    
        r0 = r4.ezDzCv6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (r0 <= 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r4.ul9uLJUM * 32, r0 * 25) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        r0 = r4.f6rOkeW;
        UI_r6 = r4.ezDzCv6;
        r12 = r4.whjgU;
        r13 = (UI_r6 + 7) >> 3;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e5, code lost:
    
        if (r14 >= r13) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e7, code lost:
    
        r8 = r0[r14] & (-9187201950435737472L);
        r0[r14] = ((~r8) + (r8 >>> 7)) & (-72340172838076674L);
        r14 = r14 + 1;
        r5 = r5;
        UI_r6 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
    
        r15 = r5;
        r16 = UI_r6;
        r40 = 128;
        r5 = defpackage.vgE25n5N.y5Wb1RRUB(r0);
        UI_r6 = r5 - 1;
        r13 = 72057594037927935L;
        r0[UI_r6] = (r0[UI_r6] & 72057594037927935L) | (-72057594037927936L);
        r0[r5] = r0[0];
        r5 = r16;
        UI_r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0123, code lost:
    
        if (UI_r6 == r5) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0125, code lost:
    
        r8 = UI_r6 >> 3;
        r9 = (UI_r6 & 7) << 3;
        r16 = (r0[r8] >> r9) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0133, code lost:
    
        if (r16 != 128) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013a, code lost:
    
        if (r16 == 254) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013d, code lost:
    
        r16 = java.lang.Long.hashCode(r12[UI_r6]) * r28;
        r16 = r16 ^ (r16 << 16);
        r17 = r13;
        r13 = r16 >>> 7;
        r14 = r4.whjgU(r13);
        r13 = r13 & r5;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0161, code lost:
    
        if ((((r14 - r13) & r5) / 8) != (((UI_r6 - r13) & r5) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0163, code lost:
    
        r37 = r7;
        r0[r8] = ((~(255 << r9)) & r0[r8]) | ((r16 & org.mozilla.javascript.Token.WITH) << r9);
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        UI_r6 = UI_r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0181, code lost:
    
        r13 = r17;
        r15 = r29;
        r7 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0188, code lost:
    
        r37 = r7;
        r7 = r14 >> 3;
        r26 = r0[r7];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        if (((r26 >> r8) & 255) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x019c, code lost:
    
        r15 = r5;
        r35 = UI_r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & org.mozilla.javascript.Token.WITH) << r8);
        r0[r8] = (r0[r8] & (~(255 << r9))) | (128 << r9);
        r12[r14] = r12[r35];
        r12[r35] = r33;
        UI_r6 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01df, code lost:
    
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        UI_r6 = UI_r6 + 1;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01c3, code lost:
    
        r15 = r5;
        r35 = UI_r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & org.mozilla.javascript.Token.WITH) << r8);
        r5 = r12[r14];
        r12[r14] = r12[r35];
        r12[r35] = r5;
        UI_r6 = r35 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0135, code lost:
    
        UI_r6 = UI_r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ee, code lost:
    
        r37 = r7;
        r4.l844Z = defpackage.aJJ4oDESN.f6rOkeW(r4.ezDzCv6) - r4.ul9uLJUM;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0276, code lost:
    
        r0 = r4.whjgU(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x027a, code lost:
    
        r14 = r0;
        r4.ul9uLJUM++;
        r0 = r4.l844Z;
        r3 = r4.f6rOkeW;
        r5 = r14 >> 3;
        UI_r6 = r3[r5];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0293, code lost:
    
        if (((UI_r6 >> r8) & 255) != r40) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0295, code lost:
    
        r21 = r37 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0297, code lost:
    
        r4.l844Z = r0 - r21;
        r0 = r4.ezDzCv6;
        UI_r6 = (UI_r6 & (~(255 << r8))) | (r10 << r8);
        r3[r5] = UI_r6;
        r3[(((r14 - 7) & r0) + (r0 & 7)) >> 3] = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01fd, code lost:
    
        r37 = true;
        r40 = 128;
        r0 = defpackage.aJJ4oDESN.whjgU(r4.ezDzCv6);
        r5 = r4.f6rOkeW;
        UI_r6 = r4.whjgU;
        r7 = r4.ezDzCv6;
        r4.ezDzCv6(r0);
        r0 = r4.f6rOkeW;
        r8 = r4.whjgU;
        r9 = r4.ezDzCv6;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0218, code lost:
    
        if (r12 >= r7) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0227, code lost:
    
        if (((r5[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= 128) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0229, code lost:
    
        r13 = UI_r6[r12];
        r15 = java.lang.Long.hashCode(r13) * r28;
        r15 = r15 ^ (r15 << 16);
        r16 = r0;
        r0 = r4.whjgU(r15 >>> 7);
        r17 = r5;
        r18 = UI_r6;
        r5 = r15 & org.mozilla.javascript.Token.WITH;
        r15 = r0 >> 3;
        r19 = (r0 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r19))) | (r5 << r19);
        r16[r15] = r5;
        r16[(((r0 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r0] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x026d, code lost:
    
        r12 = r12 + 1;
        r0 = r16;
        r5 = r17;
        UI_r6 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0267, code lost:
    
        r16 = r0;
        r17 = r5;
        r18 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00be, code lost:
    
        r37 = true;
        r40 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x033f, code lost:
    
        if (((UI_r6 & ((~UI_r6) << 6)) & (-9187201950435737472L)) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0341, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ADIKda(KeyEvent keyEvent) {
        int i;
        long j;
        boolean Ads_z;
        int i2;
        long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
        int jFnKp = EffectDef_ahYTF0COw.jFnKp(keyEvent);
        int i3 = -862048943;
        long j2 = 0;
        char c = '\Ads_b';
        int i4 = 0;
        boolean z2 = true;
        if (jFnKp == 2) {
            AArSfRn aArSfRn = this.UgSSdblux;
            if (aArSfRn == null) {
                aArSfRn = new AArSfRn(3);
                this.UgSSdblux = aArSfRn;
            }
            AArSfRn aArSfRn2 = aArSfRn;
            int hashCode = Long.hashCode(rDKpR1) * (-862048943);
            int i5 = hashCode ^ (hashCode << 16);
            int i6 = i5 >>> 7;
            int i7 = i5 & Token.WITH;
            int Ads_i8 = aArSfRn2.ezDzCv6;
            int UI_i9 = i6 & Ads_i8;
            int i10 = 0;
            loop0: while (true) {
                long[] jArr = aArSfRn2.f6rOkeW;
                int i11 = UI_i9 >> 3;
                int i12 = (UI_i9 & 7) << 3;
                long j3 = (jArr[i11] >>> i12) | ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
                int i13 = i3;
                long j4 = i7;
                long j5 = j3 ^ (j4 * 72340172838076673L);
                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                while (true) {
                    if (j6 == j2) {
                        break;
                    }
                    i2 = (UI_i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & Ads_i8;
                    long j7 = j2;
                    if (aArSfRn2.whjgU[i2] == rDKpR1) {
                        Ads_z = true;
                        break loop0;
                    }
                    j6 &= j6 - 1;
                    j2 = j7;
                }
                i10 += 8;
                UI_i9 = (UI_i9 + i10) & Ads_i8;
                i3 = i13;
                j2 = j;
            }
            aArSfRn2.whjgU[i2] = rDKpR1;
            return Ads_z;
        }
        if (jFnKp != 1) {
            return true;
        }
        AArSfRn aArSfRn3 = this.UgSSdblux;
        if (aArSfRn3 == null || !aArSfRn3.f6rOkeW(rDKpR1)) {
            return false;
        }
        AArSfRn aArSfRn4 = this.UgSSdblux;
        if (aArSfRn4 != null) {
            int hashCode2 = Long.hashCode(rDKpR1) * (-862048943);
            int i14 = hashCode2 ^ (hashCode2 << 16);
            int i15 = i14 & Token.WITH;
            int i16 = aArSfRn4.ezDzCv6;
            int i17 = i14 >>> 7;
            loop5: while (true) {
                int i18 = i17 & i16;
                long[] jArr2 = aArSfRn4.f6rOkeW;
                int i19 = i18 >> 3;
                int i20 = (i18 & 7) << 3;
                long j8 = ((jArr2[i19 + 1] << (64 - i20)) & ((-i20) >> 63)) | (jArr2[i19] >>> i20);
                long j9 = (i15 * 72340172838076673L) ^ j8;
                long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j10 == 0) {
                        break;
                    }
                    i = ((Long.numberOfTrailingZeros(j10) >> 3) + i18) & i16;
                    if (aArSfRn4.whjgU[i] == rDKpR1) {
                        break loop5;
                    }
                    j10 &= j10 - 1;
                }
                i4 += 8;
                i17 = i18 + i4;
            }
            if (i >= 0) {
                aArSfRn4.ul9uLJUM--;
                long[] jArr3 = aArSfRn4.f6rOkeW;
                int DataModel_i21 = aArSfRn4.ezDzCv6;
                int i22 = i >> 3;
                int i23 = (i & 7) << 3;
                long j11 = (jArr3[i22] & (~(255 << i23))) | (254 << i23);
                jArr3[i22] = j11;
                jArr3[(((i - 7) & DataModel_i21) + (DataModel_i21 & 7)) >> 3] = j11;
                return true;
            }
        }
        return true;
    }

    public final boolean HFMOOd6dn(int i) {
        boolean Ads_z;
        View view;
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = Boolean.FALSE;
        WQHbpS wQHbpS = this.pCMOplmOO;
        Graphics_x1Yof7A x1yof7a = this.f6rOkeW;
        Boolean UgSSdblux = UgSSdblux(i, x1yof7a.getEmbeddedViewFocusRect(), new r2hvBhHUP(i, eyVXRY));
        if (!EffectDef_kpF3wsvz.efpUr(UgSSdblux, Boolean.TRUE) || wQHbpS == this.pCMOplmOO) {
            if (UgSSdblux != null && eyVXRY.ADIKda != null) {
                if (!UgSSdblux.booleanValue() || !((Boolean) eyVXRY.ADIKda).booleanValue()) {
                    int i2 = 2;
                    if (i != 1 && i != 2) {
                        if (i != 7 && i != 8) {
                            Integer oi1me3gJ = EffectDef_Vc02bE4.oi1me3gJ(i);
                            if (oi1me3gJ != null) {
                                int intValue = oi1me3gJ.intValue();
                                G47j96X embeddedViewFocusRect = x1yof7a.getEmbeddedViewFocusRect();
                                Rect LyrUgTu = embeddedViewFocusRect != null ? PoseTrack_uoUWWh.LyrUgTu(embeddedViewFocusRect) : null;
                                Object obj = UI_puijAQLyF.UgSSdblux.get();
                                obj.getClass();
                                UI_puijAQLyF puijaqlyf = (UI_puijAQLyF) obj;
                                if (LyrUgTu == null) {
                                    view = puijaqlyf.whjgU(intValue, x1yof7a.findFocus(), x1yof7a);
                                } else {
                                    puijaqlyf.f6rOkeW.set(LyrUgTu);
                                    Rect rect = puijaqlyf.f6rOkeW;
                                    ArrayList<View> arrayList = puijaqlyf.l844Z;
                                    try {
                                        arrayList.clear();
                                        x1yof7a.addFocusables(arrayList, intValue, x1yof7a.isInTouchMode() ? 1 : 0);
                                        View f6rOkeW = arrayList.isEmpty() ? null : puijaqlyf.f6rOkeW(intValue, rect, null, x1yof7a, arrayList);
                                        arrayList.clear();
                                        view = f6rOkeW;
                                    } catch (Throwable th) {
                                        arrayList.clear();
                                        throw th;
                                    }
                                }
                                if (view != null) {
                                    Ads_z = EffectDef_Vc02bE4.ABtCvv(view, Integer.valueOf(intValue), LyrUgTu);
                                    if (!Ads_z) {
                                    }
                                }
                            } else {
                                Analytics_xd5R7wH.UgSSdblux("Invalid focus direction");
                            }
                        }
                        Ads_z = false;
                        if (!Ads_z) {
                        }
                    } else if (ezDzCv6(i, false, false)) {
                        Boolean UgSSdblux2 = UgSSdblux(i, null, new UI_jHGTk(i, i2));
                        if (UgSSdblux2 != null ? UgSSdblux2.booleanValue() : false) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean UgSSdblux(int i, G47j96X g47j96X, dLG4I dlg4i) {
        Boolean bool;
        Boolean bool2;
        boolean ADIKda;
        WQHbpS wQHbpS;
        wCoRN wcorn;
        WQHbpS wQHbpS2 = this.ezDzCv6;
        WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(wQHbpS2);
        int i2 = 5;
        Graphics_x1Yof7A x1yof7a = this.whjgU;
        if (HFMOOd6dn != null) {
            bf7HG layoutDirection = x1yof7a.getLayoutDirection();
            bool2 = null;
            bool2 = null;
            bool = 0;
            gVXK2 tDwmhV29 = HFMOOd6dn.tDwmhV29();
            DhbmbeV dhbmbeV = tDwmhV29.pCMOplmOO;
            DhbmbeV dhbmbeV2 = tDwmhV29.ADIKda;
            if (i == 1) {
                dhbmbeV = tDwmhV29.whjgU;
            } else if (i == 2) {
                dhbmbeV = tDwmhV29.ezDzCv6;
            } else if (i == 5) {
                dhbmbeV = tDwmhV29.ul9uLJUM;
            } else if (i == 6) {
                dhbmbeV = tDwmhV29.l844Z;
            } else if (i == 3) {
                int ordinal = layoutDirection.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    dhbmbeV = dhbmbeV2;
                }
                if (dhbmbeV == DhbmbeV.whjgU) {
                    dhbmbeV = null;
                }
                if (dhbmbeV == null) {
                    dhbmbeV = tDwmhV29.UgSSdblux;
                }
            } else if (i == 4) {
                int ordinal2 = layoutDirection.ordinal();
                if (ordinal2 == 0) {
                    dhbmbeV = dhbmbeV2;
                } else if (ordinal2 != 1) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                if (dhbmbeV == DhbmbeV.whjgU) {
                    dhbmbeV = null;
                }
                if (dhbmbeV == null) {
                    dhbmbeV = tDwmhV29.HFMOOd6dn;
                }
            } else {
                if (i != 7 && i != 8) {
                    Analytics_xd5R7wH.UgSSdblux("invalid FocusDirection");
                    return null;
                }
                nrNHv nrnhv = new nrNHv(i);
                fFCP1 focusOwner = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(HFMOOd6dn)).getFocusOwner();
                WQHbpS wQHbpS3 = ((PoseTrack_tDRM0D) focusOwner).pCMOplmOO;
                if (i == 7) {
                    tDwmhV29.AAWjF6fH.invoke(nrnhv);
                } else {
                    tDwmhV29.QVd7WzeM.invoke(nrnhv);
                }
                dhbmbeV = nrnhv.whjgU ? DhbmbeV.ezDzCv6 : wQHbpS3 != ((PoseTrack_tDRM0D) focusOwner).pCMOplmOO ? DhbmbeV.ul9uLJUM : DhbmbeV.whjgU;
            }
            if (!EffectDef_kpF3wsvz.efpUr(dhbmbeV, DhbmbeV.ezDzCv6)) {
                if (EffectDef_kpF3wsvz.efpUr(dhbmbeV, DhbmbeV.ul9uLJUM)) {
                    WQHbpS HFMOOd6dn2 = EffectDef_t4.HFMOOd6dn(wQHbpS2);
                    if (HFMOOd6dn2 != null) {
                        return (Boolean) dlg4i.invoke(HFMOOd6dn2);
                    }
                } else if (!EffectDef_kpF3wsvz.efpUr(dhbmbeV, DhbmbeV.whjgU)) {
                    return Boolean.valueOf(dhbmbeV.f6rOkeW(dlg4i));
                }
            }
            return bool2;
        }
        bool = 0;
        HFMOOd6dn = null;
        bf7HG layoutDirection2 = x1yof7a.getLayoutDirection();
        Graphics_a7iScCOR0 a7isccor0 = new Graphics_a7iScCOR0(i2, HFMOOd6dn, this, dlg4i);
        if (i == 1 || i == 2) {
            if (i == 1) {
                ADIKda = EffectDef_AzTh91e.v1apS(wQHbpS2, a7isccor0);
            } else {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("This function should only be used for 1-D focus search");
                    return bool;
                }
                ADIKda = EffectDef_AzTh91e.ADIKda(wQHbpS2, a7isccor0);
            }
            return Boolean.valueOf(ADIKda);
        }
        if (i != 3) {
            int i3 = 4;
            if (i != 4 && i != 5 && i != 6) {
                if (i == 7) {
                    int ordinal3 = layoutDirection2.ordinal();
                    if (ordinal3 != 0) {
                        if (ordinal3 != 1) {
                            Analytics_hLre3N.ADIKda();
                            return bool;
                        }
                        i3 = 3;
                    }
                    WQHbpS HFMOOd6dn3 = EffectDef_t4.HFMOOd6dn(wQHbpS2);
                    bool2 = bool;
                    if (HFMOOd6dn3 != null) {
                        return EffectDef_BglaSBzKQ.Nz1TwXGk(i3, a7isccor0, HFMOOd6dn3, g47j96X);
                    }
                    return bool2;
                }
                if (i != 8) {
                    throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) dckJoht.f6rOkeW(i))).toString());
                }
                WQHbpS HFMOOd6dn4 = EffectDef_t4.HFMOOd6dn(wQHbpS2);
                boolean Ads_z = false;
                if (HFMOOd6dn4 != null) {
                    if (!HFMOOd6dn4.ADIKda.v1apS) {
                        C7CkTP.whjgU("visitAncestors called on an unattached node");
                    }
                    WPeoRG wPeoRG = HFMOOd6dn4.ADIKda.yzolvGg;
                    MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(HFMOOd6dn4);
                    loop0: while (tGbU5au != null) {
                        if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 1024) != 0) {
                            while (wPeoRG != null) {
                                if ((wPeoRG.QVd7WzeM & 1024) != 0) {
                                    WPeoRG wPeoRG2 = wPeoRG;
                                    vu2EyTO vu2eyto = bool;
                                    while (wPeoRG2 != null) {
                                        if (wPeoRG2 instanceof WQHbpS) {
                                            WQHbpS wQHbpS4 = (WQHbpS) wPeoRG2;
                                            if (wQHbpS4.tDwmhV29().f6rOkeW) {
                                                wQHbpS = wQHbpS4;
                                                break loop0;
                                            }
                                        } else if ((wPeoRG2.QVd7WzeM & 1024) != 0 && (wPeoRG2 instanceof QHaOL)) {
                                            int i4 = 0;
                                            for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG2).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                                if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        wPeoRG2 = wPeoRG3;
                                                    } else {
                                                        if (vu2eyto == null) {
                                                            vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                        }
                                                        if (wPeoRG2 != null) {
                                                            vu2eyto.ezDzCv6(wPeoRG2);
                                                            wPeoRG2 = bool;
                                                        }
                                                        vu2eyto.ezDzCv6(wPeoRG3);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        wPeoRG2 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                                    }
                                }
                                wPeoRG = wPeoRG.yzolvGg;
                            }
                        }
                        tGbU5au = tGbU5au.O6GpiiET();
                        wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? bool : (ZIqgK) wcorn.LyrUgTu;
                    }
                }
                wQHbpS = bool;
                if (wQHbpS != null && wQHbpS != wQHbpS2) {
                    Ads_z = ((Boolean) a7isccor0.invoke(wQHbpS)).booleanValue();
                }
                return Boolean.valueOf(Ads_z);
            }
        }
        return EffectDef_BglaSBzKQ.Nz1TwXGk(i, a7isccor0, wQHbpS2, g47j96X);
    }

    public final boolean ezDzCv6(int i, boolean Ads_z, boolean z2) {
        boolean z3 = true;
        if (Ads_z) {
            whjgU(Ads_z);
        } else {
            int ordinal = EffectDef_s4.krCyMP(this.ezDzCv6, i).ordinal();
            if (ordinal == 0) {
                whjgU(Ads_z);
            } else {
                if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                    Analytics_hLre3N.ADIKda();
                    return false;
                }
                z3 = false;
            }
        }
        if (z3 && z2) {
            ul9uLJUM();
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        if (r7 == null) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016f A[Catch: all -> 0x02ea, TryCatch #0 {all -> 0x02ea, blocks: (B:3:0x0007, B:5:0x000e, B:9:0x0019, B:13:0x0023, B:16:0x002f, B:18:0x0035, B:19:0x003a, B:21:0x0042, B:23:0x0047, B:25:0x004d, B:29:0x0053, B:34:0x016f, B:36:0x0175, B:37:0x0178, B:39:0x0183, B:42:0x0191, B:46:0x019b, B:81:0x01a1, B:82:0x01a6, B:75:0x01e0, B:48:0x01aa, B:50:0x01b0, B:52:0x01b4, B:54:0x01bc, B:56:0x01c2, B:62:0x01ca, B:64:0x01d3, B:65:0x01d7, B:60:0x01da, B:84:0x01e5, B:87:0x01e8, B:89:0x01ee, B:96:0x01f2, B:101:0x01fb, B:103:0x0203, B:111:0x021a, B:113:0x021f, B:147:0x0223, B:142:0x0265, B:115:0x022f, B:117:0x0235, B:119:0x0239, B:121:0x0241, B:123:0x0247, B:129:0x024f, B:131:0x0258, B:132:0x025c, B:127:0x025f, B:153:0x026a, B:157:0x027a, B:159:0x027f, B:193:0x0283, B:188:0x02c5, B:161:0x028f, B:163:0x0295, B:165:0x0299, B:167:0x02a1, B:169:0x02a7, B:175:0x02af, B:177:0x02b8, B:178:0x02bc, B:173:0x02bf, B:200:0x02cc, B:202:0x02d3, B:215:0x005b, B:217:0x0061, B:218:0x0064, B:220:0x006c, B:223:0x007a, B:227:0x0084, B:262:0x00d9, B:264:0x00dd, B:229:0x0089, B:231:0x008f, B:233:0x0093, B:235:0x009b, B:237:0x00a1, B:243:0x00a9, B:245:0x00b2, B:246:0x00b6, B:241:0x00b9, B:252:0x00bf, B:266:0x00c4, B:269:0x00c7, B:271:0x00cd, B:278:0x00d1, B:283:0x00e3, B:285:0x00e9, B:286:0x00ec, B:288:0x00f6, B:291:0x0104, B:295:0x010e, B:330:0x0163, B:332:0x0167, B:297:0x0113, B:299:0x0119, B:301:0x011d, B:303:0x0125, B:305:0x012b, B:311:0x0133, B:313:0x013c, B:314:0x0140, B:309:0x0143, B:320:0x0149, B:335:0x014e, B:338:0x0151, B:340:0x0157, B:347:0x015b), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v25, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v29, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v30, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v34, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(KeyEvent keyEvent, OeH2scV0n oeH2scV0n) {
        Object obj;
        WPeoRG wPeoRG;
        wCoRN wcorn;
        Object obj2;
        wCoRN wcorn2;
        int size;
        wCoRN wcorn3;
        WQHbpS wQHbpS = this.ezDzCv6;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.ul9uLJUM.l844Z) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system Net_is invalidated.");
                return false;
            }
            if (!ADIKda(keyEvent)) {
                return false;
            }
            WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(wQHbpS);
            if (HFMOOd6dn != null) {
                if (!HFMOOd6dn.ADIKda.v1apS) {
                    C7CkTP.whjgU("visitLocalDescendants called on an unattached node");
                }
                WPeoRG wPeoRG2 = HFMOOd6dn.ADIKda;
                if ((wPeoRG2.ETXmI & 9216) != 0) {
                    wPeoRG = null;
                    for (WPeoRG wPeoRG3 = wPeoRG2.LyrUgTu; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                        int i = wPeoRG3.QVd7WzeM;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            wPeoRG = wPeoRG3;
                        }
                    }
                } else {
                    wPeoRG = null;
                }
            }
            if (HFMOOd6dn != null) {
                if (!HFMOOd6dn.ADIKda.v1apS) {
                    C7CkTP.whjgU("visitAncestors called on an unattached node");
                }
                WPeoRG wPeoRG4 = HFMOOd6dn.ADIKda;
                MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(HFMOOd6dn);
                loop11: while (true) {
                    if (tGbU5au == null) {
                        obj2 = null;
                        break;
                    }
                    if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 8192) != 0) {
                        while (wPeoRG4 != null) {
                            if ((wPeoRG4.QVd7WzeM & 8192) != 0) {
                                vu2EyTO vu2eyto = null;
                                WPeoRG wPeoRG5 = wPeoRG4;
                                while (wPeoRG5 != null) {
                                    if (wPeoRG5 instanceof RGrZI0c) {
                                        obj2 = wPeoRG5;
                                        break loop11;
                                    }
                                    if ((wPeoRG5.QVd7WzeM & 8192) != 0 && (wPeoRG5 instanceof QHaOL)) {
                                        WPeoRG wPeoRG6 = ((QHaOL) wPeoRG5).kYyJL6z;
                                        int i2 = 0;
                                        wPeoRG5 = wPeoRG5;
                                        vu2eyto = vu2eyto;
                                        while (wPeoRG6 != null) {
                                            if ((wPeoRG6.QVd7WzeM & 8192) != 0) {
                                                i2++;
                                                vu2eyto = vu2eyto;
                                                if (i2 == 1) {
                                                    wPeoRG5 = wPeoRG6;
                                                } else {
                                                    if (vu2eyto == null) {
                                                        vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                    }
                                                    if (wPeoRG5 != null) {
                                                        vu2eyto.ezDzCv6(wPeoRG5);
                                                        wPeoRG5 = null;
                                                    }
                                                    vu2eyto.ezDzCv6(wPeoRG6);
                                                }
                                            }
                                            wPeoRG6 = wPeoRG6.LyrUgTu;
                                            wPeoRG5 = wPeoRG5;
                                            vu2eyto = vu2eyto;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    wPeoRG5 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                                }
                            }
                            wPeoRG4 = wPeoRG4.yzolvGg;
                        }
                    }
                    tGbU5au = tGbU5au.O6GpiiET();
                    wPeoRG4 = (tGbU5au == null || (wcorn2 = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn2.LyrUgTu;
                }
                Object obj3 = (RGrZI0c) obj2;
                if (obj3 != null) {
                    wPeoRG = ((WPeoRG) obj3).ADIKda;
                    if (wPeoRG != null) {
                        if (!wPeoRG.ADIKda.v1apS) {
                            C7CkTP.whjgU("visitAncestors called on an unattached node");
                        }
                        WPeoRG wPeoRG7 = wPeoRG.ADIKda.yzolvGg;
                        MKA2OqNGg tGbU5au2 = EffectDef_ts0.tGbU5au(wPeoRG);
                        ArrayList arrayList = null;
                        while (tGbU5au2 != null) {
                            if ((((WPeoRG) tGbU5au2.HyZdy.wZgCypW).ETXmI & 8192) != 0) {
                                while (wPeoRG7 != null) {
                                    if ((wPeoRG7.QVd7WzeM & 8192) != 0) {
                                        WPeoRG wPeoRG8 = wPeoRG7;
                                        vu2EyTO vu2eyto2 = null;
                                        while (wPeoRG8 != null) {
                                            if (wPeoRG8 instanceof RGrZI0c) {
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                arrayList.add(wPeoRG8);
                                            } else if ((wPeoRG8.QVd7WzeM & 8192) != 0 && (wPeoRG8 instanceof QHaOL)) {
                                                int i3 = 0;
                                                for (WPeoRG wPeoRG9 = ((QHaOL) wPeoRG8).kYyJL6z; wPeoRG9 != null; wPeoRG9 = wPeoRG9.LyrUgTu) {
                                                    if ((wPeoRG9.QVd7WzeM & 8192) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
                                                            wPeoRG8 = wPeoRG9;
                                                        } else {
                                                            if (vu2eyto2 == null) {
                                                                vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
                                                            }
                                                            if (wPeoRG8 != null) {
                                                                vu2eyto2.ezDzCv6(wPeoRG8);
                                                                wPeoRG8 = null;
                                                            }
                                                            vu2eyto2.ezDzCv6(wPeoRG9);
                                                        }
                                                    }
                                                }
                                                if (i3 == 1) {
                                                }
                                            }
                                            wPeoRG8 = EffectDef_ts0.j8bBm6Bc(vu2eyto2);
                                        }
                                    }
                                    wPeoRG7 = wPeoRG7.yzolvGg;
                                }
                            }
                            tGbU5au2 = tGbU5au2.O6GpiiET();
                            wPeoRG7 = (tGbU5au2 == null || (wcorn3 = tGbU5au2.HyZdy) == null) ? null : (ZIqgK) wcorn3.LyrUgTu;
                        }
                        if (arrayList != null && arrayList.size() - 1 >= 0) {
                            while (true) {
                                int i4 = size - 1;
                                if (((RGrZI0c) arrayList.get(size)).ETXmI(keyEvent)) {
                                    return true;
                                }
                                if (i4 < 0) {
                                    break;
                                }
                                size = i4;
                            }
                        }
                        QHaOL qHaOL = wPeoRG.ADIKda;
                        ?? r0 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof RGrZI0c) {
                                if (((RGrZI0c) qHaOL).ETXmI(keyEvent)) {
                                    return true;
                                }
                            } else if ((qHaOL.QVd7WzeM & 8192) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG10 = qHaOL.kYyJL6z;
                                int i5 = 0;
                                r0 = r0;
                                qHaOL = qHaOL;
                                while (wPeoRG10 != null) {
                                    if ((wPeoRG10.QVd7WzeM & 8192) != 0) {
                                        i5++;
                                        r0 = r0;
                                        if (i5 == 1) {
                                            qHaOL = wPeoRG10;
                                        } else {
                                            if (r0 == 0) {
                                                r0 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                r0.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            r0.ezDzCv6(wPeoRG10);
                                        }
                                    }
                                    wPeoRG10 = wPeoRG10.LyrUgTu;
                                    r0 = r0;
                                    qHaOL = qHaOL;
                                }
                                if (i5 == 1) {
                                }
                            }
                            qHaOL = EffectDef_ts0.j8bBm6Bc(r0);
                        }
                        if (((Boolean) oeH2scV0n.f6rOkeW()).booleanValue()) {
                            return true;
                        }
                        QHaOL qHaOL2 = wPeoRG.ADIKda;
                        ?? r14 = 0;
                        while (qHaOL2 != 0) {
                            if (qHaOL2 instanceof RGrZI0c) {
                                if (((RGrZI0c) qHaOL2).j8bBm6Bc(keyEvent)) {
                                    return true;
                                }
                            } else if ((qHaOL2.QVd7WzeM & 8192) != 0 && (qHaOL2 instanceof QHaOL)) {
                                WPeoRG wPeoRG11 = qHaOL2.kYyJL6z;
                                int i6 = 0;
                                qHaOL2 = qHaOL2;
                                r14 = r14;
                                while (wPeoRG11 != null) {
                                    if ((wPeoRG11.QVd7WzeM & 8192) != 0) {
                                        i6++;
                                        r14 = r14;
                                        if (i6 == 1) {
                                            qHaOL2 = wPeoRG11;
                                        } else {
                                            if (r14 == 0) {
                                                r14 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL2 != 0) {
                                                r14.ezDzCv6(qHaOL2);
                                                qHaOL2 = 0;
                                            }
                                            r14.ezDzCv6(wPeoRG11);
                                        }
                                    }
                                    wPeoRG11 = wPeoRG11.LyrUgTu;
                                    qHaOL2 = qHaOL2;
                                    r14 = r14;
                                }
                                if (i6 == 1) {
                                }
                            }
                            qHaOL2 = EffectDef_ts0.j8bBm6Bc(r14);
                        }
                        if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                if (((RGrZI0c) arrayList.get(i7)).j8bBm6Bc(keyEvent)) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
            }
            if (!wQHbpS.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG12 = wQHbpS.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au3 = EffectDef_ts0.tGbU5au(wQHbpS);
            loop15: while (true) {
                if (tGbU5au3 == null) {
                    obj = null;
                    break;
                }
                if ((((WPeoRG) tGbU5au3.HyZdy.wZgCypW).ETXmI & 8192) != 0) {
                    while (wPeoRG12 != null) {
                        if ((wPeoRG12.QVd7WzeM & 8192) != 0) {
                            WPeoRG wPeoRG13 = wPeoRG12;
                            vu2EyTO vu2eyto3 = null;
                            while (wPeoRG13 != null) {
                                if (wPeoRG13 instanceof RGrZI0c) {
                                    obj = wPeoRG13;
                                    break loop15;
                                }
                                if ((wPeoRG13.QVd7WzeM & 8192) != 0 && (wPeoRG13 instanceof QHaOL)) {
                                    WPeoRG wPeoRG14 = ((QHaOL) wPeoRG13).kYyJL6z;
                                    int Ads_i8 = 0;
                                    wPeoRG13 = wPeoRG13;
                                    vu2eyto3 = vu2eyto3;
                                    while (wPeoRG14 != null) {
                                        if ((wPeoRG14.QVd7WzeM & 8192) != 0) {
                                            Ads_i8++;
                                            vu2eyto3 = vu2eyto3;
                                            if (Ads_i8 == 1) {
                                                wPeoRG13 = wPeoRG14;
                                            } else {
                                                if (vu2eyto3 == null) {
                                                    vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG13 != null) {
                                                    vu2eyto3.ezDzCv6(wPeoRG13);
                                                    wPeoRG13 = null;
                                                }
                                                vu2eyto3.ezDzCv6(wPeoRG14);
                                            }
                                        }
                                        wPeoRG14 = wPeoRG14.LyrUgTu;
                                        wPeoRG13 = wPeoRG13;
                                        vu2eyto3 = vu2eyto3;
                                    }
                                    if (Ads_i8 == 1) {
                                    }
                                }
                                wPeoRG13 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                            }
                        }
                        wPeoRG12 = wPeoRG12.yzolvGg;
                    }
                }
                tGbU5au3 = tGbU5au3.O6GpiiET();
                wPeoRG12 = (tGbU5au3 == null || (wcorn = tGbU5au3.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
            Object obj4 = (RGrZI0c) obj;
            wPeoRG = obj4 != null ? ((WPeoRG) obj4).ADIKda : null;
            if (wPeoRG != null) {
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }

    public final void pCMOplmOO(WQHbpS wQHbpS) {
        MKA2OqNGg tGbU5au;
        ve0l8Zy8R kYyJL6z;
        MKA2OqNGg tGbU5au2;
        ve0l8Zy8R kYyJL6z2;
        WQHbpS wQHbpS2 = this.pCMOplmOO;
        this.pCMOplmOO = wQHbpS;
        V4v3QFHZ v4v3QFHZ = this.HFMOOd6dn;
        Object[] objArr = v4v3QFHZ.f6rOkeW;
        int i = v4v3QFHZ.whjgU;
        for (int i2 = 0; i2 < i; i2++) {
            c9yJgA c9yjga = (c9yJgA) objArr[i2];
            c9yjga.getClass();
            if (wQHbpS2 != null && (tGbU5au2 = EffectDef_ts0.tGbU5au(wQHbpS2)) != null && (kYyJL6z2 = tGbU5au2.kYyJL6z()) != null && kYyJL6z2.ADIKda.whjgU(cSlMYE7u.HFMOOd6dn)) {
                ((AutofillManager) c9yjga.f6rOkeW.AAWjF6fH).notifyViewExited(c9yjga.ezDzCv6, tGbU5au2.AAWjF6fH);
            }
            if (wQHbpS != null && (tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS)) != null && (kYyJL6z = tGbU5au.kYyJL6z()) != null && kYyJL6z.ADIKda.whjgU(cSlMYE7u.HFMOOd6dn)) {
                int i3 = tGbU5au.AAWjF6fH;
                c9yjga.ul9uLJUM.f6rOkeW.JDp16(i3, new q70JRyY61(c9yjga, i3));
            }
        }
    }

    public final void ul9uLJUM() {
        Graphics_x1Yof7A x1yof7a = this.f6rOkeW;
        if (x1yof7a.isFocused() || x1yof7a.hasFocus()) {
            x1yof7a.clearFocus();
        } else if (x1yof7a.hasFocus()) {
            View findFocus = x1yof7a.findFocus();
            if (findFocus != null) {
                findFocus.clearFocus();
            }
            x1yof7a.clearFocus();
        }
    }

    public final boolean whjgU(boolean Ads_z) {
        wCoRN wcorn;
        WQHbpS wQHbpS = this.pCMOplmOO;
        if (wQHbpS != null) {
            pCMOplmOO(null);
            EuNWYEeI euNWYEeI = EuNWYEeI.ADIKda;
            EuNWYEeI euNWYEeI2 = EuNWYEeI.ETXmI;
            wQHbpS.SVzd8(euNWYEeI, euNWYEeI2);
            if (!wQHbpS.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG = wQHbpS.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
            while (tGbU5au != null) {
                if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 1024) != 0) {
                    while (wPeoRG != null) {
                        if ((wPeoRG.QVd7WzeM & 1024) != 0) {
                            WPeoRG wPeoRG2 = wPeoRG;
                            vu2EyTO vu2eyto = null;
                            while (wPeoRG2 != null) {
                                if (wPeoRG2 instanceof WQHbpS) {
                                    ((WQHbpS) wPeoRG2).SVzd8(EuNWYEeI.AAWjF6fH, euNWYEeI2);
                                } else if ((wPeoRG2.QVd7WzeM & 1024) != 0 && (wPeoRG2 instanceof QHaOL)) {
                                    int i = 0;
                                    for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG2).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                        if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                wPeoRG2 = wPeoRG3;
                                            } else {
                                                if (vu2eyto == null) {
                                                    vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG2 != null) {
                                                    vu2eyto.ezDzCv6(wPeoRG2);
                                                    wPeoRG2 = null;
                                                }
                                                vu2eyto.ezDzCv6(wPeoRG3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                wPeoRG2 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                            }
                        }
                        wPeoRG = wPeoRG.yzolvGg;
                    }
                }
                tGbU5au = tGbU5au.O6GpiiET();
                wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
        }
        return true;
    }
}
