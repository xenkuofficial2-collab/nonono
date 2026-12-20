package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alluka.keyflawx.auth.AuthConfig;

/* loaded from: classes2.dex */
public final class c12 extends vxl0oNhg {
    public static final Parcelable.Creator<c12> CREATOR = new DataModel_bu1(9);
    public final int AAWjF6fH;
    public final String ADIKda;
    public final boolean ETXmI;
    public final boolean K9OlLG;
    public final boolean LjzdkTaiR;
    public final int LyrUgTu;
    public final boolean O6GpiiET;
    public final int QVd7WzeM;
    public final boolean VqSO4Lt;
    public final boolean kYyJL6z;
    public boolean qLct9R1Ik;
    public final boolean rGxYDgGQl;
    public final boolean rj2oTU;
    public final boolean v1apS;
    public final c12[] wZgCypW;
    public final int yzolvGg;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c12(Context context, bbMhSW[] bbmhswArr) {
        int i;
        int i2;
        String sb;
        int i3;
        double d;
        bbMhSW bbmhsw = bbmhswArr[0];
        this.ETXmI = false;
        int i4 = bbmhsw.f6rOkeW;
        int i5 = bbmhsw.whjgU;
        boolean Ads_z = i4 == -3 && i5 == -4;
        this.VqSO4Lt = Ads_z;
        this.O6GpiiET = false;
        boolean z2 = bbmhsw.ul9uLJUM;
        this.v1apS = z2;
        boolean z3 = bbmhsw.UgSSdblux;
        this.LjzdkTaiR = z3;
        this.kYyJL6z = false;
        if (Ads_z) {
            bbMhSW bbmhsw2 = bbMhSW.pCMOplmOO;
            this.yzolvGg = bbmhsw2.f6rOkeW;
            i5 = bbmhsw2.whjgU;
            this.AAWjF6fH = i5;
        } else if (z2) {
            this.yzolvGg = i4;
            i5 = bbmhsw.l844Z;
            this.AAWjF6fH = i5;
        } else if (z3) {
            this.yzolvGg = i4;
            i5 = bbmhsw.HFMOOd6dn;
            this.AAWjF6fH = i5;
        } else {
            this.yzolvGg = i4;
            this.AAWjF6fH = i5;
        }
        boolean Ads_z4 = this.yzolvGg == -1;
        boolean z5 = i5 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (Ads_z4) {
            pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
            if (context.getResources().getConfiguration().orientation == 2) {
                if (((int) (r12.heightPixels / context.getResources().getDisplayMetrics().density)) < 600) {
                    DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics2);
                        int i6 = displayMetrics2.heightPixels;
                        int i7 = displayMetrics2.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics2);
                        int Ads_i8 = displayMetrics2.heightPixels;
                        int UI_i9 = displayMetrics2.widthPixels;
                        if (Ads_i8 == i6 && UI_i9 == i7) {
                            int i10 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", AuthConfig.PLATFORM);
                            i3 = i10 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.LyrUgTu = i3;
                            d = i3 / displayMetrics.density;
                            i = (int) d;
                            if (d - i >= 0.01d) {
                                i++;
                            }
                        }
                    }
                }
            }
            i3 = displayMetrics.widthPixels;
            this.LyrUgTu = i3;
            d = i3 / displayMetrics.density;
            i = (int) d;
            if (d - i >= 0.01d) {
            }
        } else {
            i = this.yzolvGg;
            pj0 pj0Var2 = Ads_k3.HFMOOd6dn.f6rOkeW;
            this.LyrUgTu = pj0.K9OlLG(displayMetrics, i);
        }
        if (z5) {
            int i11 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i2 = i11 <= 400 ? 32 : i11 <= 720 ? 50 : 90;
        } else {
            i2 = this.AAWjF6fH;
        }
        pj0 pj0Var3 = Ads_k3.HFMOOd6dn.f6rOkeW;
        this.QVd7WzeM = pj0.K9OlLG(displayMetrics, i2);
        if (Ads_z4 || z5) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + np0.ezDzCv6(i, 1) + 3);
            sb2.append(i);
            sb2.append("x");
            sb2.append(i2);
            sb2.append("_as");
            this.ADIKda = sb2.toString();
        } else {
            if (z2 || z3) {
                int i12 = this.yzolvGg;
                int i13 = this.AAWjF6fH;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i13).length() + np0.ezDzCv6(i12, 1) + 3);
                sb3.append(i12);
                sb3.append("x");
                sb3.append(i13);
                sb3.append("_as");
                sb = sb3.toString();
            } else if (Ads_z) {
                sb = "320x50_mb";
            } else {
                this.ADIKda = bbmhsw.ezDzCv6;
            }
            this.ADIKda = sb;
        }
        int length = bbmhswArr.length;
        if (length > 1) {
            this.wZgCypW = new c12[length];
            for (int i14 = 0; i14 < bbmhswArr.length; i14++) {
                this.wZgCypW[i14] = new c12(context, bbmhswArr[i14]);
            }
        } else {
            this.wZgCypW = null;
        }
        this.K9OlLG = false;
        this.qLct9R1Ik = false;
    }

    public static c12 f6rOkeW() {
        return new c12("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false, false);
    }

    public static c12 whjgU() {
        return new c12("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(this.QVd7WzeM);
        PoseTrack_fr1.wDcZsq(parcel, 5, 4);
        parcel.writeInt(this.ETXmI ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 6, 4);
        parcel.writeInt(this.yzolvGg);
        PoseTrack_fr1.wDcZsq(parcel, 7, 4);
        parcel.writeInt(this.LyrUgTu);
        PoseTrack_fr1.kYyJL6z(parcel, 8, this.wZgCypW, i);
        PoseTrack_fr1.wDcZsq(parcel, 9, 4);
        parcel.writeInt(this.K9OlLG ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 10, 4);
        parcel.writeInt(this.VqSO4Lt ? 1 : 0);
        boolean Ads_z = this.qLct9R1Ik;
        PoseTrack_fr1.wDcZsq(parcel, 11, 4);
        parcel.writeInt(Ads_z ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 12, 4);
        parcel.writeInt(this.rj2oTU ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 13, 4);
        parcel.writeInt(this.rGxYDgGQl ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 14, 4);
        parcel.writeInt(this.O6GpiiET ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 15, 4);
        parcel.writeInt(this.v1apS ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 16, 4);
        parcel.writeInt(this.LjzdkTaiR ? 1 : 0);
        PoseTrack_fr1.wDcZsq(parcel, 17, 4);
        parcel.writeInt(this.kYyJL6z ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    public c12(String str, int i, int i2, boolean Ads_z, int i3, int i4, c12[] c12VarArr, boolean z2, boolean z3, boolean Ads_z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.ADIKda = str;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = Ads_z;
        this.yzolvGg = i3;
        this.LyrUgTu = i4;
        this.wZgCypW = c12VarArr;
        this.K9OlLG = z2;
        this.VqSO4Lt = z3;
        this.qLct9R1Ik = Ads_z4;
        this.rj2oTU = z5;
        this.rGxYDgGQl = z6;
        this.O6GpiiET = z7;
        this.v1apS = z8;
        this.LjzdkTaiR = z9;
        this.kYyJL6z = z10;
    }

    public c12() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public c12(Context context, bbMhSW bbmhsw) {
        this(context, new bbMhSW[]{bbmhsw});
    }
}
