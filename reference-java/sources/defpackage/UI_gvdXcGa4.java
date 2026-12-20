package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.Character;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class UI_gvdXcGa4 {
    public int ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public Object l844Z;
    public Object ul9uLJUM;
    public int whjgU;

    public UI_gvdXcGa4(CharSequence charSequence, int i, Locale locale) {
        this.f6rOkeW = 3;
        this.ul9uLJUM = charSequence;
        if (charSequence.length() < 0) {
            ZI9iNdU.f6rOkeW("input start index Net_is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            ZI9iNdU.f6rOkeW("input end index Net_is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.l844Z = wordInstance;
        this.whjgU = Math.max(0, -50);
        this.ezDzCv6 = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new tQXtczqNl(charSequence, i));
    }

    public static UI_gvdXcGa4 LyrUgTu(xi0 xi0Var) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            if (xi0Var.whjgU() != 0) {
                throw y.f6rOkeW(null, "Unsupported VVC version");
            }
            int BeCsUfuE = xi0Var.BeCsUfuE();
            int i6 = BeCsUfuE >> 1;
            int i7 = 1;
            str = "L";
            if ((BeCsUfuE & 1) != 0) {
                xi0Var.lfEweIeJ(1);
                int BeCsUfuE2 = xi0Var.BeCsUfuE() >> 4;
                i = xi0Var.BeCsUfuE() >> 5;
                int BeCsUfuE3 = xi0Var.BeCsUfuE() & 63;
                int BeCsUfuE4 = xi0Var.BeCsUfuE();
                i3 = BeCsUfuE4 >> 1;
                str = (BeCsUfuE4 & 1) != 0 ? "H" : "L";
                i2 = xi0Var.BeCsUfuE();
                xi0Var.lfEweIeJ(BeCsUfuE3);
                int Ads_i8 = BeCsUfuE2 & 7;
                if (Ads_i8 > 1) {
                    int BeCsUfuE5 = xi0Var.BeCsUfuE();
                    for (int UI_i9 = 0; UI_i9 < Ads_i8 - 1; UI_i9++) {
                        if (((BeCsUfuE5 >> (7 - UI_i9)) & 1) != 0) {
                            xi0Var.lfEweIeJ(1);
                        }
                    }
                }
                xi0Var.lfEweIeJ(xi0Var.BeCsUfuE() * 4);
                xi0Var.lfEweIeJ(6);
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            int BeCsUfuE6 = xi0Var.BeCsUfuE();
            int i10 = xi0Var.whjgU;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                i4 = 12;
                i5 = 13;
                if (i11 >= BeCsUfuE6) {
                    break;
                }
                int BeCsUfuE7 = xi0Var.BeCsUfuE() & 31;
                int jFnKp = (BeCsUfuE7 == 13 || BeCsUfuE7 == 12) ? 1 : xi0Var.jFnKp();
                for (int i13 = 0; i13 < jFnKp; i13++) {
                    int jFnKp2 = xi0Var.jFnKp();
                    i12 = jFnKp2 + 4 + i12;
                    xi0Var.lfEweIeJ(jFnKp2);
                }
                i11++;
            }
            xi0Var.JDp16(i10);
            byte[] bArr = new byte[i12];
            int i14 = 0;
            int i15 = 0;
            while (i14 < BeCsUfuE6) {
                int BeCsUfuE8 = xi0Var.BeCsUfuE() & 31;
                int jFnKp3 = (BeCsUfuE8 == i5 || BeCsUfuE8 == i4) ? i7 : xi0Var.jFnKp();
                int i16 = i7;
                for (int i17 = 0; i17 < jFnKp3; i17++) {
                    int jFnKp4 = xi0Var.jFnKp();
                    System.arraycopy(Timeline_vOY1MgJ.wZgCypW, 0, bArr, i15, 4);
                    int i18 = i15 + 4;
                    xi0Var.j8bBm6Bc(bArr, i18, jFnKp4);
                    i15 = i18 + jFnKp4;
                }
                i14++;
                i7 = i16;
                i4 = 12;
                i5 = 13;
            }
            Locale locale = Locale.US;
            return new UI_gvdXcGa4(h41.VqSO4Lt(bArr), (i6 & 3) + 1, "vvc1." + i3 + "." + str + i2, i + 8);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw y.f6rOkeW(e, "Error parsing VVC configuration");
        }
    }

    public static int j8bBm6Bc(long j) {
        return H6OWkXZ5h.UgSSdblux(j, 9, 640) >>> 6;
    }

    public static int lfEweIeJ(int i) {
        return H6OWkXZ5h.ul9uLJUM(i, 9, 352) >>> 6;
    }

    public int AAWjF6fH(int i) {
        whjgU(i);
        int following = ((BreakIterator) this.l844Z).following(i);
        return (pCMOplmOO(following + (-1)) && pCMOplmOO(following) && !HFMOOd6dn(following)) ? AAWjF6fH(following) : following;
    }

    public boolean ADIKda(int i) {
        int i2 = this.whjgU;
        if (i >= this.ezDzCv6 || i2 > i) {
            return false;
        }
        return PoseTrack_hIZMnwM.qLct9R1Ik(Character.codePointAt((CharSequence) this.ul9uLJUM, i));
    }

    public int ETXmI(int i) {
        whjgU(i);
        int preceding = ((BreakIterator) this.l844Z).preceding(i);
        return (pCMOplmOO(preceding) && ul9uLJUM(preceding) && !HFMOOd6dn(preceding)) ? ETXmI(preceding) : preceding;
    }

    public boolean HFMOOd6dn(int i) {
        CharSequence charSequence = (CharSequence) this.ul9uLJUM;
        int i2 = i - 1;
        Character.UnicodeBlock Ads_of = Character.UnicodeBlock.Ads_of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (EffectDef_kpF3wsvz.efpUr(Ads_of, unicodeBlock) && EffectDef_kpF3wsvz.efpUr(Character.UnicodeBlock.Ads_of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return EffectDef_kpF3wsvz.efpUr(Character.UnicodeBlock.Ads_of(charSequence.charAt(i)), unicodeBlock) && EffectDef_kpF3wsvz.efpUr(Character.UnicodeBlock.Ads_of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public void JDp16(int i, long j) {
        wDcZsq(i << 3);
        rDKpR1(j);
    }

    public void K9OlLG(byte Ads_b) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.ezDzCv6;
        try {
            int i2 = i + 1;
            try {
                ((byte[]) this.l844Z)[i] = Ads_b;
                this.ezDzCv6 = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new orx3nr(i, this.whjgU, 1, indexOutOfBoundsException, 4);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    public void LjzdkTaiR(int i) {
        int i2 = this.ezDzCv6;
        try {
            byte[] bArr = (byte[]) this.l844Z;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.ezDzCv6 = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new orx3nr(i2, this.whjgU, 4, e, 4);
        }
    }

    public Object O6GpiiET() {
        PoseTrack_ATPsxy9L.QsFrG(this.ezDzCv6 > 0);
        Object[] objArr = (Object[]) this.l844Z;
        int i = this.whjgU;
        Object obj = objArr[i];
        objArr[i] = null;
        this.whjgU = (i + 1) % objArr.length;
        this.ezDzCv6--;
        return obj;
    }

    public void QVd7WzeM(Typeface typeface) {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.whjgU) != -1) {
            typeface = zNnvaSI.f6rOkeW(typeface, i, (this.ezDzCv6 & 2) != 0);
        }
        Graphics_Ss7vX8B ss7vX8B = (Graphics_Ss7vX8B) this.l844Z;
        WeakReference weakReference = (WeakReference) this.ul9uLJUM;
        if (ss7vX8B.whjgU) {
            ss7vX8B.yzolvGg = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                Field field = UI_YLklNBk9A.f6rOkeW;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i3 = ss7vX8B.f6rOkeW;
                if (isAttachedToWindow) {
                    textView.post(new UI_ddjPYwV(textView, typeface, i3, i2));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }

    public boolean UgSSdblux(int i) {
        whjgU(i);
        if (!((BreakIterator) this.l844Z).isBoundary(i)) {
            return false;
        }
        if (pCMOplmOO(i) && pCMOplmOO(i - 1) && pCMOplmOO(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.ul9uLJUM).length() - 1 || !(HFMOOd6dn(i) || HFMOOd6dn(i + 1));
    }

    public synchronized int VqSO4Lt() {
        return this.ezDzCv6;
    }

    public void YjE2wtb2(int i, int i2) {
        wDcZsq(i << 3);
        wDcZsq(i2);
    }

    public void efpUr(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        if (i >= 0) {
            wDcZsq(i);
            return;
        }
        int i5 = this.ezDzCv6;
        try {
            bArr = (byte[]) this.l844Z;
            long j = i;
            i2 = i5 + 1;
            try {
                bArr[i5] = (byte) (((int) j) | Token.CATCH);
                int i6 = i5 + 2;
                try {
                    bArr[i2] = (byte) (((int) (j >>> 7)) | Token.CATCH);
                    int i7 = i5 + 3;
                    bArr[i6] = (byte) (((int) (j >>> 14)) | Token.CATCH);
                    i6 = i5 + 4;
                    bArr[i7] = (byte) (((int) (j >>> 21)) | Token.CATCH);
                    i3 = i5 + 5;
                    bArr[i6] = (byte) (((int) (j >>> 28)) | Token.CATCH);
                    i4 = i5 + 6;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i5 = i6;
                }
            } catch (IndexOutOfBoundsException e2) {
                i5 = i2;
                indexOutOfBoundsException = e2;
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
        try {
            bArr[i3] = -1;
            int Ads_i8 = i5 + 7;
            bArr[i4] = -1;
            i4 = i5 + 8;
            bArr[Ads_i8] = -1;
            i2 = i5 + 9;
            bArr[i4] = -1;
            i5 += 10;
            bArr[i2] = 1;
            this.ezDzCv6 = i5;
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
            i5 = i4;
            throw new orx3nr(i5, this.whjgU, 10, indexOutOfBoundsException, 4);
        }
    }

    public int ezDzCv6() {
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) this.l844Z;
        String str = (String) this.ul9uLJUM;
        if (zsGXTw2sM == null) {
            return str.length();
        }
        return (zsGXTw2sM.AAWjF6fH - zsGXTw2sM.ezDzCv6()) + (str.length() - (this.ezDzCv6 - this.whjgU));
    }

    public void f6rOkeW(int i) {
        new Handler(Looper.getMainLooper()).post(new GLRender_jWmbC7V0(this, i));
    }

    public void kYyJL6z(int i, long j) {
        wDcZsq((i << 3) | 1);
        u7AVZt5(j);
    }

    public boolean l844Z(int i) {
        int i2 = this.whjgU + 1;
        if (i > this.ezDzCv6 || i2 > i) {
            return false;
        }
        return PoseTrack_hIZMnwM.qLct9R1Ik(Character.codePointBefore((CharSequence) this.ul9uLJUM, i));
    }

    public void nccOKIk2y(int i, int i2) {
        wDcZsq(i << 3);
        efpUr(i2);
    }

    public boolean pCMOplmOO(int i) {
        CharSequence charSequence = (CharSequence) this.ul9uLJUM;
        int i2 = this.whjgU;
        if (i >= this.ezDzCv6 || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!nJkLoz.ul9uLJUM()) {
                return false;
            }
            nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
            if (f6rOkeW.ezDzCv6() != 1 || f6rOkeW.whjgU(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public void qLct9R1Ik(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, (byte[]) this.l844Z, this.ezDzCv6, i2);
            this.ezDzCv6 += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new orx3nr(this.ezDzCv6, this.whjgU, i2, e, 4);
        }
    }

    public void rDKpR1(long j) {
        long j2 = j & (-128);
        int i = this.ezDzCv6;
        byte[] bArr = (byte[]) this.l844Z;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.ezDzCv6 = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | Token.CATCH);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.ezDzCv6 = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | Token.CATCH);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.ezDzCv6 = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | Token.CATCH);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.ezDzCv6 = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | Token.CATCH);
            int Ads_i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int UI_i9 = (int) j9;
            if (j10 == 0) {
                bArr[Ads_i8] = (byte) UI_i9;
                this.ezDzCv6 = i + 5;
                return;
            }
            bArr[Ads_i8] = (byte) (UI_i9 | Token.CATCH);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.ezDzCv6 = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | Token.CATCH);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.ezDzCv6 = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | Token.CATCH);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.ezDzCv6 = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | Token.CATCH);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.ezDzCv6 = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | Token.CATCH);
                bArr[i + 9] = (byte) (j >>> 63);
                this.ezDzCv6 = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new orx3nr(i, this.whjgU, 1, e, 4);
        }
    }

    public synchronized Object rGxYDgGQl(long j) {
        Object obj;
        obj = null;
        while (this.ezDzCv6 > 0 && j - ((long[]) this.ul9uLJUM)[this.whjgU] >= 0) {
            obj = O6GpiiET();
        }
        return obj;
    }

    public synchronized Object rj2oTU() {
        if (this.ezDzCv6 == 0) {
            return null;
        }
        return O6GpiiET();
    }

    public String toString() {
        switch (this.f6rOkeW) {
            case 1:
                ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) this.l844Z;
                String str = (String) this.ul9uLJUM;
                if (zsGXTw2sM == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.whjgU);
                sb.append((char[]) zsGXTw2sM.yzolvGg, 0, zsGXTw2sM.QVd7WzeM);
                char[] cArr = (char[]) zsGXTw2sM.yzolvGg;
                int i = zsGXTw2sM.ETXmI;
                sb.append(cArr, i, zsGXTw2sM.AAWjF6fH - i);
                String str2 = (String) this.ul9uLJUM;
                sb.append((CharSequence) str2, this.ezDzCv6, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u7AVZt5(long j) {
        int i = this.ezDzCv6;
        try {
            byte[] bArr = (byte[]) this.l844Z;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.ezDzCv6 = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new orx3nr(i, this.whjgU, 8, e, 4);
        }
    }

    public boolean ul9uLJUM(int i) {
        CharSequence charSequence = (CharSequence) this.ul9uLJUM;
        int i2 = this.whjgU + 1;
        if (i > this.ezDzCv6 || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!nJkLoz.ul9uLJUM()) {
                    return false;
                }
                nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
                if (f6rOkeW.ezDzCv6() != 1 || f6rOkeW.whjgU(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public void v1apS(int i, int i2) {
        wDcZsq((i << 3) | 5);
        LjzdkTaiR(i2);
    }

    public void wDcZsq(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.ezDzCv6;
        int i3 = i & (-128);
        byte[] bArr = (byte[]) this.l844Z;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.ezDzCv6 = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | Token.CATCH);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.ezDzCv6 = i7;
                    return;
                }
                int Ads_i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | Token.CATCH);
                    int UI_i9 = i >>> 14;
                    if ((UI_i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[Ads_i8] = (byte) UI_i9;
                        this.ezDzCv6 = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[Ads_i8] = (byte) (UI_i9 | Token.CATCH);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.ezDzCv6 = i13;
                        } else {
                            Ads_i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | Token.CATCH);
                            int i14 = i2 + 5;
                            bArr[Ads_i8] = (byte) (i >>> 28);
                            this.ezDzCv6 = i14;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                        throw new orx3nr(i3, this.whjgU, 1, indexOutOfBoundsException, 4);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = Ads_i8;
                }
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void wG8XtF(int i, int i2) {
        wDcZsq((i << 3) | i2);
    }

    public synchronized void wZgCypW(long j, Object obj) {
        try {
            if (this.ezDzCv6 > 0) {
                if (j <= ((long[]) this.ul9uLJUM)[((this.whjgU + r0) - 1) % ((Object[]) this.l844Z).length]) {
                    synchronized (this) {
                        this.whjgU = 0;
                        this.ezDzCv6 = 0;
                        Arrays.fill((Object[]) this.l844Z, (Object) null);
                    }
                }
            }
            int length = ((Object[]) this.l844Z).length;
            if (this.ezDzCv6 >= length) {
                int i = length + length;
                long[] jArr = new long[i];
                Object[] objArr = new Object[i];
                int i2 = this.whjgU;
                int i3 = length - i2;
                System.arraycopy((long[]) this.ul9uLJUM, i2, jArr, 0, i3);
                System.arraycopy((Object[]) this.l844Z, this.whjgU, objArr, 0, i3);
                int i4 = this.whjgU;
                if (i4 > 0) {
                    System.arraycopy((long[]) this.ul9uLJUM, 0, jArr, i3, i4);
                    System.arraycopy((Object[]) this.l844Z, 0, objArr, i3, this.whjgU);
                }
                this.ul9uLJUM = jArr;
                this.l844Z = objArr;
                this.whjgU = 0;
            }
            int i5 = this.whjgU;
            int i6 = this.ezDzCv6;
            Object[] objArr2 = (Object[]) this.l844Z;
            int length2 = (i5 + i6) % objArr2.length;
            ((long[]) this.ul9uLJUM)[length2] = j;
            objArr2[length2] = obj;
            this.ezDzCv6 = i6 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void whjgU(int i) {
        int i2 = this.whjgU;
        int i3 = this.ezDzCv6;
        boolean Ads_z = false;
        if (i <= i3 && i2 <= i) {
            Ads_z = true;
        }
        if (Ads_z) {
            return;
        }
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("Invalid offset: ", ". Valid range Net_is [", i, " , ", i2);
        qLct9R1Ik.append(i3);
        qLct9R1Ik.append(']');
        ZI9iNdU.f6rOkeW(qLct9R1Ik.toString());
    }

    public void yzolvGg(int i, int i2, String str) {
        if (i > i2) {
            ZI9iNdU.f6rOkeW("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            ZI9iNdU.f6rOkeW("start must be non-negative, but was " + i);
        }
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) this.l844Z;
        if (zsGXTw2sM == null) {
            int max = Math.max(255, str.length() + Token.CATCH);
            char[] cArr = new char[max];
            int min = Math.min(i, 64);
            int min2 = Math.min(((String) this.ul9uLJUM).length() - i2, 64);
            String str2 = (String) this.ul9uLJUM;
            int i3 = i - min;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.ul9uLJUM;
            int i4 = max - min2;
            int i5 = min2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            ZsGXTw2sM zsGXTw2sM2 = new ZsGXTw2sM(2);
            zsGXTw2sM2.AAWjF6fH = max;
            zsGXTw2sM2.yzolvGg = cArr;
            zsGXTw2sM2.QVd7WzeM = length;
            zsGXTw2sM2.ETXmI = i4;
            this.l844Z = zsGXTw2sM2;
            this.whjgU = i3;
            this.ezDzCv6 = i5;
            return;
        }
        int i6 = this.whjgU;
        int i7 = i - i6;
        int Ads_i8 = i2 - i6;
        if (i7 < 0 || Ads_i8 > zsGXTw2sM.AAWjF6fH - zsGXTw2sM.ezDzCv6()) {
            this.ul9uLJUM = toString();
            this.l844Z = null;
            this.whjgU = -1;
            this.ezDzCv6 = -1;
            yzolvGg(i, i2, str);
            return;
        }
        int length2 = str.length() - (Ads_i8 - i7);
        if (length2 > zsGXTw2sM.ezDzCv6()) {
            int ezDzCv6 = length2 - zsGXTw2sM.ezDzCv6();
            int UI_i9 = zsGXTw2sM.AAWjF6fH * 2;
            while (UI_i9 - zsGXTw2sM.AAWjF6fH < ezDzCv6) {
                UI_i9 *= 2;
            }
            char[] cArr2 = new char[UI_i9];
            System.arraycopy((char[]) zsGXTw2sM.yzolvGg, 0, cArr2, 0, zsGXTw2sM.QVd7WzeM);
            int i10 = zsGXTw2sM.AAWjF6fH;
            int i11 = zsGXTw2sM.ETXmI;
            int i12 = i10 - i11;
            int i13 = UI_i9 - i12;
            System.arraycopy((char[]) zsGXTw2sM.yzolvGg, i11, cArr2, i13, (i12 + i11) - i11);
            zsGXTw2sM.yzolvGg = cArr2;
            zsGXTw2sM.AAWjF6fH = UI_i9;
            zsGXTw2sM.ETXmI = i13;
        }
        int i14 = zsGXTw2sM.QVd7WzeM;
        if (i7 < i14 && Ads_i8 <= i14) {
            int i15 = i14 - Ads_i8;
            char[] cArr3 = (char[]) zsGXTw2sM.yzolvGg;
            System.arraycopy(cArr3, Ads_i8, cArr3, zsGXTw2sM.ETXmI - i15, i15);
            zsGXTw2sM.QVd7WzeM = i7;
            zsGXTw2sM.ETXmI -= i15;
        } else if (i7 >= i14 || Ads_i8 < i14) {
            int ezDzCv62 = zsGXTw2sM.ezDzCv6() + i7;
            int ezDzCv63 = zsGXTw2sM.ezDzCv6() + Ads_i8;
            int i16 = zsGXTw2sM.ETXmI;
            int i17 = ezDzCv62 - i16;
            char[] cArr4 = (char[]) zsGXTw2sM.yzolvGg;
            System.arraycopy(cArr4, i16, cArr4, zsGXTw2sM.QVd7WzeM, i17);
            zsGXTw2sM.QVd7WzeM += i17;
            zsGXTw2sM.ETXmI = ezDzCv63;
        } else {
            zsGXTw2sM.ETXmI = zsGXTw2sM.ezDzCv6() + Ads_i8;
            zsGXTw2sM.QVd7WzeM = i7;
        }
        str.getChars(0, str.length(), (char[]) zsGXTw2sM.yzolvGg, zsGXTw2sM.QVd7WzeM);
        zsGXTw2sM.QVd7WzeM = str.length() + zsGXTw2sM.QVd7WzeM;
    }

    public UI_gvdXcGa4(int i, ArrayList arrayList, int i2, Net_a1 a1Var) {
        this.f6rOkeW = 6;
        this.whjgU = i;
        this.ul9uLJUM = arrayList;
        this.ezDzCv6 = i2;
        this.l844Z = a1Var;
    }

    public UI_gvdXcGa4(int i, byte[] bArr) {
        this.f6rOkeW = 8;
        int length = bArr.length;
        if (((length - i) | i) >= 0) {
            this.l844Z = bArr;
            this.ezDzCv6 = 0;
            this.whjgU = i;
        } else {
            Locale locale = Locale.US;
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Array range Net_is invalid. Buffer.length=", length, ", offset=0, length=", i));
            throw null;
        }
    }

    public UI_gvdXcGa4(l51 l51Var, int i, String str, int i2) {
        this.f6rOkeW = 4;
        this.ul9uLJUM = l51Var;
        this.whjgU = i;
        this.l844Z = str;
        this.ezDzCv6 = i2;
    }

    public UI_gvdXcGa4(int i) {
        this.f6rOkeW = 5;
        this.ul9uLJUM = new TqOssQTz[i];
        this.ezDzCv6 = 0;
    }

    public UI_gvdXcGa4(int i, byte Ads_b) {
        this.f6rOkeW = i;
        switch (i) {
            case 2:
                this.whjgU = Integer.MIN_VALUE;
                this.ezDzCv6 = -1;
                this.ul9uLJUM = new LinkedHashMap();
                this.l844Z = new HashSet();
                break;
            case 7:
                this.ul9uLJUM = new long[10];
                this.l844Z = new Object[10];
                break;
        }
    }

    public UI_gvdXcGa4(Graphics_Ss7vX8B ss7vX8B, int i, int i2, WeakReference weakReference) {
        this.f6rOkeW = 0;
        this.l844Z = ss7vX8B;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = weakReference;
    }
}
