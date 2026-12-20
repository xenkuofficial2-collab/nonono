package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class UI_jTFKwsnk9 {
    public static TextView CGCJaHsiIM = null;
    public static String GKq38MfC = "";
    public static LinearLayout GNJJJSAf;
    public static final HashSet IIZXRTC = new HashSet();
    public static EditText UHRdfFZU;
    public static Dialog VjuiSz15;
    public static String c3kDDFvK3;
    public static TextView gF9zmS4;
    public static boolean sJLpDVHI;

    public static final void CGCJaHsiIM(String str, boolean Ads_z) {
        c3kDDFvK3 = str;
        sJLpDVHI = Ads_z;
        new Handler(Looper.getMainLooper()).post(new UI_rfDOEE8y6(13));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0595, code lost:
    
        if (defpackage.DtCPkAhvHS.RgszFzzQd(r7, r12) == true) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x05ae, code lost:
    
        if (defpackage.DtCPkAhvHS.RgszFzzQd(r3, r12) == true) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x05c5, code lost:
    
        if (defpackage.DtCPkAhvHS.RgszFzzQd(r3, r12) == true) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x06a5, code lost:
    
        if (r5 == null) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01d6, code lost:
    
        if (defpackage.DtCPkAhvHS.RgszFzzQd(r1, r7) == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x01ea, code lost:
    
        if (defpackage.DtCPkAhvHS.RgszFzzQd(r1, r7) == r2) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x03cc, code lost:
    
        if (r3 == null) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04bd  */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v27, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r24v0, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v43, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v61, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void GNJJJSAf(final Activity activity) {
        List unmodifiableList;
        String str;
        Iterator it;
        int i;
        boolean Ads_z;
        int i2;
        int i3;
        Object obj;
        String str2;
        boolean z2;
        String str3;
        String str4;
        String str5;
        String str6;
        StringBuilder sb;
        String sb2;
        String str7;
        int i4;
        String str8;
        String sb3;
        String str9;
        int i5 = 1;
        ?? r3 = GNJJJSAf;
        if (r3 == 0 || activity == null) {
            return;
        }
        r3.removeAllViews();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        boolean GKq38MfC2 = KeyflawUiKit.GKq38MfC(null);
        int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics, 14.0f);
        int UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(displayMetrics, 12.0f);
        int UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
        int UHRdfFZU5 = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
        UI_mkTB6dO mktb6do = UI_mkTB6dO.VjuiSz15;
        synchronized (UI_mkTB6dO.class) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(UI_mkTB6dO.gF9zmS4));
        }
        Iterator it2 = unmodifiableList.iterator();
        int i6 = 0;
        while (it2.hasNext()) {
            i6 += ((RVOPG4v9f) it2.next()).gF9zmS4.size();
        }
        int size = unmodifiableList.size();
        TextView textView = CGCJaHsiIM;
        if (textView != null) {
            if (!GKq38MfC2) {
                if (size == 0) {
                    sb3 = "No suites installed";
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(size);
                    sb4.append(' ');
                    sb4.append(size == 1 ? "suite installed" : "suites installed");
                    sb4.append("  ·  ");
                    sb4.append(i6);
                    sb4.append(' ');
                    sb4.append(i6 == 1 ? "effect" : "effects");
                    sb3 = sb4.toString();
                }
                str9 = sb3;
            } else if (size == 0) {
                str9 = "Belum ada suite terpasang";
            } else {
                str9 = size + " suite terpasang  ·  " + i6 + " efek aktif";
            }
            textView.setText(str9);
        }
        if (unmodifiableList.isEmpty()) {
            ?? linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(UHRdfFZU2, KeyflawUiKit.UHRdfFZU(displayMetrics, 32.0f), UHRdfFZU2, KeyflawUiKit.UHRdfFZU(displayMetrics, 24.0f));
            int UHRdfFZU6 = KeyflawUiKit.UHRdfFZU(displayMetrics, 72.0f);
            int UHRdfFZU7 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
            FrameLayout frameLayout = new FrameLayout(activity);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU6, UHRdfFZU6));
            frameLayout.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 20.0f, 1.0f));
            frameLayout.addView(new Graphics_iJuSCbeMzi(activity, 3, -5000269), new FrameLayout.LayoutParams(UHRdfFZU7, UHRdfFZU7, 17));
            linearLayout.addView(frameLayout);
            TextView textView2 = new TextView(activity);
            textView2.setText(GKq38MfC2 ? "Belum ada effect suite" : "No effect suites yet");
            textView2.setTextColor(-855310);
            textView2.setTextSize(2, 17.0f);
            Typeface typeface = Typeface.SANS_SERIF;
            textView2.setTypeface(typeface, 1);
            textView2.setGravity(17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = UHRdfFZU2;
            textView2.setLayoutParams(layoutParams);
            linearLayout.addView(textView2);
            TextView textView3 = new TextView(activity);
            textView3.setText(GKq38MfC2 ? "Impor file .kfpack untuk menambahkan shader dan efek kustom ke Keyflaw, atau pindai folder Unduhan dan Telegram." : "A suite packs extra shader effects and controls in one .kfpack file. Import a bundle or scan your Downloads folder below.");
            textView3.setTextColor(-5000269);
            textView3.setTextSize(2, 13.0f);
            textView3.setTypeface(typeface, 0);
            textView3.setLineSpacing(TypedValue.applyDimension(1, 3.0f, displayMetrics), 1.0f);
            textView3.setGravity(17);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = UHRdfFZU5;
            textView3.setLayoutParams(layoutParams2);
            linearLayout.addView(textView3);
            r3.addView(linearLayout);
            return;
        }
        String lowerCase = GKq38MfC.toLowerCase(Locale.ROOT);
        SpeIa36AK.UHRdfFZU(lowerCase, "toLowerCase(...)");
        Iterator it3 = unmodifiableList.iterator();
        int i7 = 0;
        Object obj2 = r3;
        while (it3.hasNext()) {
            final RVOPG4v9f rVOPG4v9f = (RVOPG4v9f) it3.next();
            if (lowerCase.length() != 0) {
                String str10 = rVOPG4v9f.GKq38MfC;
                if (str10 != null) {
                    String lowerCase2 = str10.toLowerCase(Locale.ROOT);
                    SpeIa36AK.UHRdfFZU(lowerCase2, "toLowerCase(...)");
                }
                String str11 = rVOPG4v9f.VjuiSz15;
                if (str11 != null) {
                    String lowerCase3 = str11.toLowerCase(Locale.ROOT);
                    SpeIa36AK.UHRdfFZU(lowerCase3, "toLowerCase(...)");
                }
                ArrayList arrayList = rVOPG4v9f.gF9zmS4;
                if (arrayList == null || !arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int Ads_i8 = i5;
                    int UI_i9 = 0;
                    obj2 = obj2;
                    while (UI_i9 < size2) {
                        Object obj3 = arrayList.get(UI_i9);
                        int i10 = UI_i9 + 1;
                        ArrayList arrayList2 = arrayList;
                        M4FSz2N1fE m4FSz2N1fE = (M4FSz2N1fE) obj3;
                        String str12 = m4FSz2N1fE.gF9zmS4;
                        it = it3;
                        if (str12 != null) {
                            String lowerCase4 = str12.toLowerCase(Locale.ROOT);
                            SpeIa36AK.UHRdfFZU(lowerCase4, "toLowerCase(...)");
                            i = Ads_i8;
                            if (DtCPkAhvHS.RgszFzzQd(lowerCase4, lowerCase) == i) {
                                int i11 = i7 + i;
                                str2 = rVOPG4v9f.UHRdfFZU;
                                if (str2 == null && (str2 = rVOPG4v9f.GKq38MfC) == null) {
                                    str2 = "";
                                }
                                boolean z3 = lowerCase.length() > 0 || IIZXRTC.contains(str2);
                                int size3 = rVOPG4v9f.gF9zmS4.size();
                                ?? linearLayout2 = new LinearLayout(activity);
                                linearLayout2.setOrientation(1);
                                z2 = z3;
                                ?? r24 = obj2;
                                Ads_z = GKq38MfC2;
                                linearLayout2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
                                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                                layoutParams3.bottomMargin = UHRdfFZU4;
                                linearLayout2.setLayoutParams(layoutParams3);
                                linearLayout2.setOnLongClickListener(new View.OnLongClickListener() { // from class: ScbZRBVhS0
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                                        UI_jTFKwsnk9.VjuiSz15(activity, rVOPG4v9f);
                                        return true;
                                    }
                                });
                                ?? linearLayout3 = new LinearLayout(activity);
                                linearLayout3.setOrientation(0);
                                linearLayout3.setGravity(16);
                                linearLayout3.setPadding(UHRdfFZU2, UHRdfFZU3, UHRdfFZU4, UHRdfFZU3);
                                linearLayout3.setClickable(true);
                                linearLayout3.setFocusable(true);
                                linearLayout3.setOnClickListener(new UI_YjJqHGCjcE(4, str2, activity));
                                int UHRdfFZU8 = KeyflawUiKit.UHRdfFZU(displayMetrics, 40.0f);
                                int UHRdfFZU9 = KeyflawUiKit.UHRdfFZU(displayMetrics, 21.0f);
                                FrameLayout frameLayout2 = new FrameLayout(activity);
                                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(UHRdfFZU8, UHRdfFZU8);
                                layoutParams4.rightMargin = UHRdfFZU3;
                                frameLayout2.setLayoutParams(layoutParams4);
                                i2 = UHRdfFZU3;
                                frameLayout2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 10.0f, 1.0f));
                                frameLayout2.addView(new Graphics_iJuSCbeMzi(activity, 3, size3 <= 0 ? ThemeColorManager.iAaOLnv() : -9276814), new FrameLayout.LayoutParams(UHRdfFZU9, UHRdfFZU9, 17));
                                linearLayout3.addView(frameLayout2);
                                ?? linearLayout4 = new LinearLayout(activity);
                                linearLayout4.setOrientation(1);
                                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams5.rightMargin = UHRdfFZU5;
                                linearLayout4.setLayoutParams(layoutParams5);
                                ?? linearLayout5 = new LinearLayout(activity);
                                linearLayout5.setOrientation(0);
                                linearLayout5.setGravity(16);
                                TextView textView4 = new TextView(activity);
                                str3 = rVOPG4v9f.GKq38MfC;
                                if (str3 == null) {
                                    str3 = Ads_z ? "Suite Tanpa Nama" : "Unnamed Suite";
                                }
                                textView4.setText(str3);
                                textView4.setTextColor(size3 <= 0 ? -855310 : -9276814);
                                textView4.setTextSize(2, 15.0f);
                                Typeface typeface2 = Typeface.SANS_SERIF;
                                textView4.setTypeface(typeface2, 1);
                                textView4.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView4.setEllipsize(truncateAt);
                                String str13 = lowerCase;
                                int i12 = UHRdfFZU2;
                                i3 = UHRdfFZU4;
                                textView4.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                                linearLayout5.addView(textView4);
                                TextView textView5 = new TextView(activity);
                                str4 = rVOPG4v9f.c3kDDFvK3;
                                if (str4 != null || str4.length() == 0) {
                                    str5 = ".kfpack";
                                } else {
                                    str5 = "v" + rVOPG4v9f.c3kDDFvK3;
                                }
                                textView5.setText(str5);
                                KeyflawUiKit.IIZXRTC(textView5, displayMetrics, -13092808, -5000269);
                                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams6.leftMargin = UHRdfFZU5;
                                textView5.setLayoutParams(layoutParams6);
                                linearLayout5.addView(textView5);
                                linearLayout4.addView(linearLayout5);
                                str6 = rVOPG4v9f.VjuiSz15;
                                if (str6 != null) {
                                    if (str6.length() <= 0) {
                                        str6 = null;
                                    }
                                }
                                str6 = "Community";
                                TextView textView6 = new TextView(activity);
                                textView6.setText((!Ads_z ? "Oleh " : "By ").concat(str6));
                                textView6.setTextColor(-5000269);
                                textView6.setTextSize(2, 12.0f);
                                textView6.setTypeface(typeface2, 0);
                                textView6.setSingleLine(true);
                                textView6.setEllipsize(truncateAt);
                                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams7.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.5f);
                                textView6.setLayoutParams(layoutParams7);
                                linearLayout4.addView(textView6);
                                TextView textView7 = new TextView(activity);
                                if (Ads_z) {
                                    sb = new StringBuilder();
                                    sb.append(size3);
                                    sb.append(' ');
                                    sb.append(size3 == 1 ? "GLSL effect" : "GLSL effects");
                                    sb2 = sb.toString();
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(size3);
                                    sb.append(" efek GLSL");
                                    sb2 = sb.toString();
                                }
                                textView7.setText(sb2);
                                textView7.setTextColor(-7303024);
                                textView7.setTextSize(2, 12.0f);
                                textView7.setTypeface(typeface2, 0);
                                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams8.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
                                textView7.setLayoutParams(layoutParams8);
                                linearLayout4.addView(textView7);
                                linearLayout3.addView(linearLayout4);
                                int UHRdfFZU10 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
                                int UHRdfFZU11 = KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f);
                                FrameLayout frameLayout3 = new FrameLayout(activity);
                                frameLayout3.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU10, UHRdfFZU10));
                                frameLayout3.addView(new Graphics_iJuSCbeMzi(activity, !z2 ? 6 : 5, -5000269), new FrameLayout.LayoutParams(UHRdfFZU11, UHRdfFZU11, 17));
                                linearLayout3.addView(frameLayout3);
                                FrameLayout frameLayout4 = new FrameLayout(activity);
                                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(UHRdfFZU10, UHRdfFZU10);
                                layoutParams9.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
                                frameLayout4.setLayoutParams(layoutParams9);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(!Ads_z ? "Hapus suite " : "Remove suite ");
                                sb5.append(rVOPG4v9f.GKq38MfC);
                                frameLayout4.setContentDescription(sb5.toString());
                                frameLayout4.setClickable(true);
                                frameLayout4.setFocusable(true);
                                frameLayout4.setBackground(KeyflawUiKit.VjuiSz15(0, -12837347));
                                frameLayout4.addView(new Graphics_iJuSCbeMzi(activity, 4, -7303024), new FrameLayout.LayoutParams(UHRdfFZU11, UHRdfFZU11, 17));
                                frameLayout4.setOnClickListener(new UI_YjJqHGCjcE(activity, rVOPG4v9f));
                                linearLayout3.addView(frameLayout4);
                                linearLayout2.addView(linearLayout3);
                                if (z2) {
                                    str7 = str13;
                                    i4 = i12;
                                } else {
                                    linearLayout2.addView(KeyflawUiKit.GNJJJSAf(activity, displayMetrics));
                                    ?? linearLayout6 = new LinearLayout(activity);
                                    linearLayout6.setOrientation(1);
                                    i4 = i12;
                                    int i13 = i3;
                                    linearLayout6.setPadding(i4, UHRdfFZU5, i4, i13);
                                    String str14 = rVOPG4v9f.GNJJJSAf;
                                    String obj4 = str14 != null ? DtCPkAhvHS.YlnM712G(str14).toString() : null;
                                    if (obj4 != null && obj4.length() != 0) {
                                        TextView textView8 = new TextView(activity);
                                        textView8.setText(obj4);
                                        textView8.setTextColor(-7303024);
                                        textView8.setTextSize(2, 12.0f);
                                        textView8.setTypeface(typeface2, 0);
                                        textView8.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics), 1.0f);
                                        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
                                        layoutParams10.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f);
                                        textView8.setLayoutParams(layoutParams10);
                                        linearLayout6.addView(textView8);
                                    }
                                    ArrayList arrayList3 = rVOPG4v9f.gF9zmS4;
                                    int size4 = arrayList3.size();
                                    int i14 = 0;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 >= size4) {
                                            str7 = str13;
                                            break;
                                        }
                                        Object obj5 = arrayList3.get(i15);
                                        i15++;
                                        M4FSz2N1fE m4FSz2N1fE2 = (M4FSz2N1fE) obj5;
                                        if (str13.length() > 0) {
                                            String str15 = m4FSz2N1fE2.gF9zmS4;
                                            if (str15 != null) {
                                                String lowerCase5 = str15.toLowerCase(Locale.ROOT);
                                                SpeIa36AK.UHRdfFZU(lowerCase5, "toLowerCase(...)");
                                                str7 = str13;
                                            } else {
                                                str7 = str13;
                                            }
                                            String str16 = m4FSz2N1fE2.VjuiSz15;
                                            if (str16 != null) {
                                                String lowerCase6 = str16.toLowerCase(Locale.ROOT);
                                                SpeIa36AK.UHRdfFZU(lowerCase6, "toLowerCase(...)");
                                            }
                                            String str17 = rVOPG4v9f.GKq38MfC;
                                            if (str17 != null) {
                                                String lowerCase7 = str17.toLowerCase(Locale.ROOT);
                                                SpeIa36AK.UHRdfFZU(lowerCase7, "toLowerCase(...)");
                                            }
                                            str13 = str7;
                                        } else {
                                            str7 = str13;
                                        }
                                        if (i14 >= 40) {
                                            int size5 = rVOPG4v9f.gF9zmS4.size() - i14;
                                            TextView textView9 = new TextView(activity);
                                            if (Ads_z) {
                                                str8 = "+ " + size5 + " efek lainnya (gunakan pencarian untuk menyaring)";
                                            } else {
                                                str8 = "+ " + size5 + " more effects (use search above to narrow)";
                                            }
                                            textView9.setText(str8);
                                            textView9.setTextColor(KeyflawUiKit.CGCJaHsiIM);
                                            textView9.setTextSize(2, 12.0f);
                                            textView9.setPadding(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f));
                                            linearLayout6.addView(textView9);
                                        } else {
                                            int i16 = i14 + 1;
                                            ?? linearLayout7 = new LinearLayout(activity);
                                            linearLayout7.setOrientation(0);
                                            linearLayout7.setGravity(16);
                                            ArrayList arrayList4 = arrayList3;
                                            int i17 = i13;
                                            linearLayout7.setPadding(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f));
                                            TextView textView10 = new TextView(activity);
                                            String str18 = m4FSz2N1fE2.gF9zmS4;
                                            if (str18 == null) {
                                                str18 = m4FSz2N1fE2.CGCJaHsiIM;
                                            }
                                            textView10.setText(str18);
                                            textView10.setTextColor(-855310);
                                            textView10.setTextSize(2, 13.0f);
                                            Typeface typeface3 = Typeface.SANS_SERIF;
                                            textView10.setTypeface(typeface3, 1);
                                            textView10.setSingleLine(true);
                                            textView10.setEllipsize(TextUtils.TruncateAt.END);
                                            int i18 = size4;
                                            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                            layoutParams11.rightMargin = UHRdfFZU5;
                                            textView10.setLayoutParams(layoutParams11);
                                            linearLayout7.addView(textView10);
                                            String str19 = m4FSz2N1fE2.VjuiSz15;
                                            if (str19 != null) {
                                                if (str19.length() <= 0) {
                                                    str19 = null;
                                                }
                                            }
                                            str19 = "Effect";
                                            int size6 = m4FSz2N1fE2.UHRdfFZU.size();
                                            int size7 = !m4FSz2N1fE2.GKq38MfC.isEmpty() ? m4FSz2N1fE2.GKq38MfC.size() : 1;
                                            StringBuilder sb6 = new StringBuilder();
                                            sb6.append(str19);
                                            if (size6 > 0) {
                                                sb6.append("  ·  ");
                                                sb6.append(size6);
                                                sb6.append(Ads_z ? " param" : " ctrl");
                                            }
                                            if (size7 > 1) {
                                                sb6.append("  ·  ");
                                                sb6.append(size7);
                                                sb6.append(" pass");
                                            }
                                            String sb7 = sb6.toString();
                                            TextView textView11 = new TextView(activity);
                                            textView11.setText(sb7);
                                            textView11.setTextColor(-9276814);
                                            textView11.setTextSize(2, 12.0f);
                                            textView11.setTypeface(typeface3, 0);
                                            linearLayout7.addView(textView11);
                                            linearLayout6.addView(linearLayout7);
                                            arrayList3 = arrayList4;
                                            size4 = i18;
                                            i13 = i17;
                                            i14 = i16;
                                            i15 = i15;
                                            str13 = str7;
                                        }
                                    }
                                    i3 = i13;
                                    linearLayout2.addView(linearLayout6);
                                }
                                r24.addView(linearLayout2);
                                obj = r24;
                                UHRdfFZU2 = i4;
                                lowerCase = str7;
                                i7 = i11;
                                it3 = it;
                                GKq38MfC2 = Ads_z;
                                UHRdfFZU3 = i2;
                                UHRdfFZU4 = i3;
                                i5 = 1;
                                obj2 = obj;
                            }
                        } else {
                            i = Ads_i8;
                        }
                        String str20 = m4FSz2N1fE.VjuiSz15;
                        if (str20 != null) {
                            String lowerCase8 = str20.toLowerCase(Locale.ROOT);
                            SpeIa36AK.UHRdfFZU(lowerCase8, "toLowerCase(...)");
                            if (DtCPkAhvHS.RgszFzzQd(lowerCase8, lowerCase) == i) {
                                int i112 = i7 + i;
                                str2 = rVOPG4v9f.UHRdfFZU;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                if (lowerCase.length() > 0) {
                                    int size32 = rVOPG4v9f.gF9zmS4.size();
                                    ?? linearLayout22 = new LinearLayout(activity);
                                    linearLayout22.setOrientation(1);
                                    z2 = z3;
                                    ?? r242 = obj2;
                                    Ads_z = GKq38MfC2;
                                    linearLayout22.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
                                    LinearLayout.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(-1, -2);
                                    layoutParams32.bottomMargin = UHRdfFZU4;
                                    linearLayout22.setLayoutParams(layoutParams32);
                                    linearLayout22.setOnLongClickListener(new View.OnLongClickListener() { // from class: ScbZRBVhS0
                                        @Override // android.view.View.OnLongClickListener
                                        public final boolean onLongClick(View view) {
                                            Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                                            UI_jTFKwsnk9.VjuiSz15(activity, rVOPG4v9f);
                                            return true;
                                        }
                                    });
                                    ?? linearLayout32 = new LinearLayout(activity);
                                    linearLayout32.setOrientation(0);
                                    linearLayout32.setGravity(16);
                                    linearLayout32.setPadding(UHRdfFZU2, UHRdfFZU3, UHRdfFZU4, UHRdfFZU3);
                                    linearLayout32.setClickable(true);
                                    linearLayout32.setFocusable(true);
                                    linearLayout32.setOnClickListener(new UI_YjJqHGCjcE(4, str2, activity));
                                    int UHRdfFZU82 = KeyflawUiKit.UHRdfFZU(displayMetrics, 40.0f);
                                    int UHRdfFZU92 = KeyflawUiKit.UHRdfFZU(displayMetrics, 21.0f);
                                    FrameLayout frameLayout22 = new FrameLayout(activity);
                                    LinearLayout.LayoutParams layoutParams42 = new LinearLayout.LayoutParams(UHRdfFZU82, UHRdfFZU82);
                                    layoutParams42.rightMargin = UHRdfFZU3;
                                    frameLayout22.setLayoutParams(layoutParams42);
                                    i2 = UHRdfFZU3;
                                    frameLayout22.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 10.0f, 1.0f));
                                    frameLayout22.addView(new Graphics_iJuSCbeMzi(activity, 3, size32 <= 0 ? ThemeColorManager.iAaOLnv() : -9276814), new FrameLayout.LayoutParams(UHRdfFZU92, UHRdfFZU92, 17));
                                    linearLayout32.addView(frameLayout22);
                                    ?? linearLayout42 = new LinearLayout(activity);
                                    linearLayout42.setOrientation(1);
                                    LinearLayout.LayoutParams layoutParams52 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                    layoutParams52.rightMargin = UHRdfFZU5;
                                    linearLayout42.setLayoutParams(layoutParams52);
                                    ?? linearLayout52 = new LinearLayout(activity);
                                    linearLayout52.setOrientation(0);
                                    linearLayout52.setGravity(16);
                                    TextView textView42 = new TextView(activity);
                                    str3 = rVOPG4v9f.GKq38MfC;
                                    if (str3 == null) {
                                    }
                                    textView42.setText(str3);
                                    textView42.setTextColor(size32 <= 0 ? -855310 : -9276814);
                                    textView42.setTextSize(2, 15.0f);
                                    Typeface typeface22 = Typeface.SANS_SERIF;
                                    textView42.setTypeface(typeface22, 1);
                                    textView42.setSingleLine(true);
                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                    textView42.setEllipsize(truncateAt2);
                                    String str132 = lowerCase;
                                    int i122 = UHRdfFZU2;
                                    i3 = UHRdfFZU4;
                                    textView42.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                                    linearLayout52.addView(textView42);
                                    TextView textView52 = new TextView(activity);
                                    str4 = rVOPG4v9f.c3kDDFvK3;
                                    if (str4 != null) {
                                    }
                                    str5 = ".kfpack";
                                    textView52.setText(str5);
                                    KeyflawUiKit.IIZXRTC(textView52, displayMetrics, -13092808, -5000269);
                                    LinearLayout.LayoutParams layoutParams62 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams62.leftMargin = UHRdfFZU5;
                                    textView52.setLayoutParams(layoutParams62);
                                    linearLayout52.addView(textView52);
                                    linearLayout42.addView(linearLayout52);
                                    str6 = rVOPG4v9f.VjuiSz15;
                                    if (str6 != null) {
                                    }
                                    str6 = "Community";
                                    TextView textView62 = new TextView(activity);
                                    textView62.setText((!Ads_z ? "Oleh " : "By ").concat(str6));
                                    textView62.setTextColor(-5000269);
                                    textView62.setTextSize(2, 12.0f);
                                    textView62.setTypeface(typeface22, 0);
                                    textView62.setSingleLine(true);
                                    textView62.setEllipsize(truncateAt2);
                                    LinearLayout.LayoutParams layoutParams72 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams72.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.5f);
                                    textView62.setLayoutParams(layoutParams72);
                                    linearLayout42.addView(textView62);
                                    TextView textView72 = new TextView(activity);
                                    if (Ads_z) {
                                    }
                                    textView72.setText(sb2);
                                    textView72.setTextColor(-7303024);
                                    textView72.setTextSize(2, 12.0f);
                                    textView72.setTypeface(typeface22, 0);
                                    LinearLayout.LayoutParams layoutParams82 = new LinearLayout.LayoutParams(-2, -2);
                                    layoutParams82.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
                                    textView72.setLayoutParams(layoutParams82);
                                    linearLayout42.addView(textView72);
                                    linearLayout32.addView(linearLayout42);
                                    int UHRdfFZU102 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
                                    int UHRdfFZU112 = KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f);
                                    FrameLayout frameLayout32 = new FrameLayout(activity);
                                    frameLayout32.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU102, UHRdfFZU102));
                                    frameLayout32.addView(new Graphics_iJuSCbeMzi(activity, !z2 ? 6 : 5, -5000269), new FrameLayout.LayoutParams(UHRdfFZU112, UHRdfFZU112, 17));
                                    linearLayout32.addView(frameLayout32);
                                    FrameLayout frameLayout42 = new FrameLayout(activity);
                                    LinearLayout.LayoutParams layoutParams92 = new LinearLayout.LayoutParams(UHRdfFZU102, UHRdfFZU102);
                                    layoutParams92.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
                                    frameLayout42.setLayoutParams(layoutParams92);
                                    StringBuilder sb52 = new StringBuilder();
                                    sb52.append(!Ads_z ? "Hapus suite " : "Remove suite ");
                                    sb52.append(rVOPG4v9f.GKq38MfC);
                                    frameLayout42.setContentDescription(sb52.toString());
                                    frameLayout42.setClickable(true);
                                    frameLayout42.setFocusable(true);
                                    frameLayout42.setBackground(KeyflawUiKit.VjuiSz15(0, -12837347));
                                    frameLayout42.addView(new Graphics_iJuSCbeMzi(activity, 4, -7303024), new FrameLayout.LayoutParams(UHRdfFZU112, UHRdfFZU112, 17));
                                    frameLayout42.setOnClickListener(new UI_YjJqHGCjcE(activity, rVOPG4v9f));
                                    linearLayout32.addView(frameLayout42);
                                    linearLayout22.addView(linearLayout32);
                                    if (z2) {
                                    }
                                    r242.addView(linearLayout22);
                                    obj = r242;
                                    UHRdfFZU2 = i4;
                                    lowerCase = str7;
                                    i7 = i112;
                                    it3 = it;
                                    GKq38MfC2 = Ads_z;
                                    UHRdfFZU3 = i2;
                                    UHRdfFZU4 = i3;
                                    i5 = 1;
                                    obj2 = obj;
                                }
                                int size322 = rVOPG4v9f.gF9zmS4.size();
                                ?? linearLayout222 = new LinearLayout(activity);
                                linearLayout222.setOrientation(1);
                                z2 = z3;
                                ?? r2422 = obj2;
                                Ads_z = GKq38MfC2;
                                linearLayout222.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
                                LinearLayout.LayoutParams layoutParams322 = new LinearLayout.LayoutParams(-1, -2);
                                layoutParams322.bottomMargin = UHRdfFZU4;
                                linearLayout222.setLayoutParams(layoutParams322);
                                linearLayout222.setOnLongClickListener(new View.OnLongClickListener() { // from class: ScbZRBVhS0
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                                        UI_jTFKwsnk9.VjuiSz15(activity, rVOPG4v9f);
                                        return true;
                                    }
                                });
                                ?? linearLayout322 = new LinearLayout(activity);
                                linearLayout322.setOrientation(0);
                                linearLayout322.setGravity(16);
                                linearLayout322.setPadding(UHRdfFZU2, UHRdfFZU3, UHRdfFZU4, UHRdfFZU3);
                                linearLayout322.setClickable(true);
                                linearLayout322.setFocusable(true);
                                linearLayout322.setOnClickListener(new UI_YjJqHGCjcE(4, str2, activity));
                                int UHRdfFZU822 = KeyflawUiKit.UHRdfFZU(displayMetrics, 40.0f);
                                int UHRdfFZU922 = KeyflawUiKit.UHRdfFZU(displayMetrics, 21.0f);
                                FrameLayout frameLayout222 = new FrameLayout(activity);
                                LinearLayout.LayoutParams layoutParams422 = new LinearLayout.LayoutParams(UHRdfFZU822, UHRdfFZU822);
                                layoutParams422.rightMargin = UHRdfFZU3;
                                frameLayout222.setLayoutParams(layoutParams422);
                                i2 = UHRdfFZU3;
                                frameLayout222.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 10.0f, 1.0f));
                                frameLayout222.addView(new Graphics_iJuSCbeMzi(activity, 3, size322 <= 0 ? ThemeColorManager.iAaOLnv() : -9276814), new FrameLayout.LayoutParams(UHRdfFZU922, UHRdfFZU922, 17));
                                linearLayout322.addView(frameLayout222);
                                ?? linearLayout422 = new LinearLayout(activity);
                                linearLayout422.setOrientation(1);
                                LinearLayout.LayoutParams layoutParams522 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                layoutParams522.rightMargin = UHRdfFZU5;
                                linearLayout422.setLayoutParams(layoutParams522);
                                ?? linearLayout522 = new LinearLayout(activity);
                                linearLayout522.setOrientation(0);
                                linearLayout522.setGravity(16);
                                TextView textView422 = new TextView(activity);
                                str3 = rVOPG4v9f.GKq38MfC;
                                if (str3 == null) {
                                }
                                textView422.setText(str3);
                                textView422.setTextColor(size322 <= 0 ? -855310 : -9276814);
                                textView422.setTextSize(2, 15.0f);
                                Typeface typeface222 = Typeface.SANS_SERIF;
                                textView422.setTypeface(typeface222, 1);
                                textView422.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
                                textView422.setEllipsize(truncateAt22);
                                String str1322 = lowerCase;
                                int i1222 = UHRdfFZU2;
                                i3 = UHRdfFZU4;
                                textView422.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                                linearLayout522.addView(textView422);
                                TextView textView522 = new TextView(activity);
                                str4 = rVOPG4v9f.c3kDDFvK3;
                                if (str4 != null) {
                                }
                                str5 = ".kfpack";
                                textView522.setText(str5);
                                KeyflawUiKit.IIZXRTC(textView522, displayMetrics, -13092808, -5000269);
                                LinearLayout.LayoutParams layoutParams622 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams622.leftMargin = UHRdfFZU5;
                                textView522.setLayoutParams(layoutParams622);
                                linearLayout522.addView(textView522);
                                linearLayout422.addView(linearLayout522);
                                str6 = rVOPG4v9f.VjuiSz15;
                                if (str6 != null) {
                                }
                                str6 = "Community";
                                TextView textView622 = new TextView(activity);
                                textView622.setText((!Ads_z ? "Oleh " : "By ").concat(str6));
                                textView622.setTextColor(-5000269);
                                textView622.setTextSize(2, 12.0f);
                                textView622.setTypeface(typeface222, 0);
                                textView622.setSingleLine(true);
                                textView622.setEllipsize(truncateAt22);
                                LinearLayout.LayoutParams layoutParams722 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams722.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.5f);
                                textView622.setLayoutParams(layoutParams722);
                                linearLayout422.addView(textView622);
                                TextView textView722 = new TextView(activity);
                                if (Ads_z) {
                                }
                                textView722.setText(sb2);
                                textView722.setTextColor(-7303024);
                                textView722.setTextSize(2, 12.0f);
                                textView722.setTypeface(typeface222, 0);
                                LinearLayout.LayoutParams layoutParams822 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams822.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
                                textView722.setLayoutParams(layoutParams822);
                                linearLayout422.addView(textView722);
                                linearLayout322.addView(linearLayout422);
                                int UHRdfFZU1022 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
                                int UHRdfFZU1122 = KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f);
                                FrameLayout frameLayout322 = new FrameLayout(activity);
                                frameLayout322.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU1022, UHRdfFZU1022));
                                frameLayout322.addView(new Graphics_iJuSCbeMzi(activity, !z2 ? 6 : 5, -5000269), new FrameLayout.LayoutParams(UHRdfFZU1122, UHRdfFZU1122, 17));
                                linearLayout322.addView(frameLayout322);
                                FrameLayout frameLayout422 = new FrameLayout(activity);
                                LinearLayout.LayoutParams layoutParams922 = new LinearLayout.LayoutParams(UHRdfFZU1022, UHRdfFZU1022);
                                layoutParams922.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
                                frameLayout422.setLayoutParams(layoutParams922);
                                StringBuilder sb522 = new StringBuilder();
                                sb522.append(!Ads_z ? "Hapus suite " : "Remove suite ");
                                sb522.append(rVOPG4v9f.GKq38MfC);
                                frameLayout422.setContentDescription(sb522.toString());
                                frameLayout422.setClickable(true);
                                frameLayout422.setFocusable(true);
                                frameLayout422.setBackground(KeyflawUiKit.VjuiSz15(0, -12837347));
                                frameLayout422.addView(new Graphics_iJuSCbeMzi(activity, 4, -7303024), new FrameLayout.LayoutParams(UHRdfFZU1122, UHRdfFZU1122, 17));
                                frameLayout422.setOnClickListener(new UI_YjJqHGCjcE(activity, rVOPG4v9f));
                                linearLayout322.addView(frameLayout422);
                                linearLayout222.addView(linearLayout322);
                                if (z2) {
                                }
                                r2422.addView(linearLayout222);
                                obj = r2422;
                                UHRdfFZU2 = i4;
                                lowerCase = str7;
                                i7 = i112;
                                it3 = it;
                                GKq38MfC2 = Ads_z;
                                UHRdfFZU3 = i2;
                                UHRdfFZU4 = i3;
                                i5 = 1;
                                obj2 = obj;
                            }
                        }
                        UHRdfFZU2 = UHRdfFZU2;
                        size2 = size2;
                        lowerCase = lowerCase;
                        UI_i9 = i10;
                        it3 = it;
                        GKq38MfC2 = GKq38MfC2;
                        UHRdfFZU3 = UHRdfFZU3;
                        UHRdfFZU4 = UHRdfFZU4;
                        Ads_i8 = 1;
                        obj2 = obj2;
                        arrayList = arrayList2;
                    }
                }
                it = it3;
                Ads_z = GKq38MfC2;
                i2 = UHRdfFZU3;
                i3 = UHRdfFZU4;
                obj = obj2;
                UHRdfFZU2 = UHRdfFZU2;
                lowerCase = lowerCase;
                it3 = it;
                GKq38MfC2 = Ads_z;
                UHRdfFZU3 = i2;
                UHRdfFZU4 = i3;
                i5 = 1;
                obj2 = obj;
            }
            it = it3;
            i = i5;
            int i1122 = i7 + i;
            str2 = rVOPG4v9f.UHRdfFZU;
            if (str2 == null) {
            }
            if (lowerCase.length() > 0) {
            }
            int size3222 = rVOPG4v9f.gF9zmS4.size();
            ?? linearLayout2222 = new LinearLayout(activity);
            linearLayout2222.setOrientation(1);
            z2 = z3;
            ?? r24222 = obj2;
            Ads_z = GKq38MfC2;
            linearLayout2222.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
            LinearLayout.LayoutParams layoutParams3222 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3222.bottomMargin = UHRdfFZU4;
            linearLayout2222.setLayoutParams(layoutParams3222);
            linearLayout2222.setOnLongClickListener(new View.OnLongClickListener() { // from class: ScbZRBVhS0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
                    UI_jTFKwsnk9.VjuiSz15(activity, rVOPG4v9f);
                    return true;
                }
            });
            ?? linearLayout3222 = new LinearLayout(activity);
            linearLayout3222.setOrientation(0);
            linearLayout3222.setGravity(16);
            linearLayout3222.setPadding(UHRdfFZU2, UHRdfFZU3, UHRdfFZU4, UHRdfFZU3);
            linearLayout3222.setClickable(true);
            linearLayout3222.setFocusable(true);
            linearLayout3222.setOnClickListener(new UI_YjJqHGCjcE(4, str2, activity));
            int UHRdfFZU8222 = KeyflawUiKit.UHRdfFZU(displayMetrics, 40.0f);
            int UHRdfFZU9222 = KeyflawUiKit.UHRdfFZU(displayMetrics, 21.0f);
            FrameLayout frameLayout2222 = new FrameLayout(activity);
            LinearLayout.LayoutParams layoutParams4222 = new LinearLayout.LayoutParams(UHRdfFZU8222, UHRdfFZU8222);
            layoutParams4222.rightMargin = UHRdfFZU3;
            frameLayout2222.setLayoutParams(layoutParams4222);
            i2 = UHRdfFZU3;
            frameLayout2222.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 10.0f, 1.0f));
            frameLayout2222.addView(new Graphics_iJuSCbeMzi(activity, 3, size3222 <= 0 ? ThemeColorManager.iAaOLnv() : -9276814), new FrameLayout.LayoutParams(UHRdfFZU9222, UHRdfFZU9222, 17));
            linearLayout3222.addView(frameLayout2222);
            ?? linearLayout4222 = new LinearLayout(activity);
            linearLayout4222.setOrientation(1);
            LinearLayout.LayoutParams layoutParams5222 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams5222.rightMargin = UHRdfFZU5;
            linearLayout4222.setLayoutParams(layoutParams5222);
            ?? linearLayout5222 = new LinearLayout(activity);
            linearLayout5222.setOrientation(0);
            linearLayout5222.setGravity(16);
            TextView textView4222 = new TextView(activity);
            str3 = rVOPG4v9f.GKq38MfC;
            if (str3 == null) {
            }
            textView4222.setText(str3);
            textView4222.setTextColor(size3222 <= 0 ? -855310 : -9276814);
            textView4222.setTextSize(2, 15.0f);
            Typeface typeface2222 = Typeface.SANS_SERIF;
            textView4222.setTypeface(typeface2222, 1);
            textView4222.setSingleLine(true);
            TextUtils.TruncateAt truncateAt222 = TextUtils.TruncateAt.END;
            textView4222.setEllipsize(truncateAt222);
            String str13222 = lowerCase;
            int i12222 = UHRdfFZU2;
            i3 = UHRdfFZU4;
            textView4222.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout5222.addView(textView4222);
            TextView textView5222 = new TextView(activity);
            str4 = rVOPG4v9f.c3kDDFvK3;
            if (str4 != null) {
            }
            str5 = ".kfpack";
            textView5222.setText(str5);
            KeyflawUiKit.IIZXRTC(textView5222, displayMetrics, -13092808, -5000269);
            LinearLayout.LayoutParams layoutParams6222 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams6222.leftMargin = UHRdfFZU5;
            textView5222.setLayoutParams(layoutParams6222);
            linearLayout5222.addView(textView5222);
            linearLayout4222.addView(linearLayout5222);
            str6 = rVOPG4v9f.VjuiSz15;
            if (str6 != null) {
            }
            str6 = "Community";
            TextView textView6222 = new TextView(activity);
            textView6222.setText((!Ads_z ? "Oleh " : "By ").concat(str6));
            textView6222.setTextColor(-5000269);
            textView6222.setTextSize(2, 12.0f);
            textView6222.setTypeface(typeface2222, 0);
            textView6222.setSingleLine(true);
            textView6222.setEllipsize(truncateAt222);
            LinearLayout.LayoutParams layoutParams7222 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams7222.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.5f);
            textView6222.setLayoutParams(layoutParams7222);
            linearLayout4222.addView(textView6222);
            TextView textView7222 = new TextView(activity);
            if (Ads_z) {
            }
            textView7222.setText(sb2);
            textView7222.setTextColor(-7303024);
            textView7222.setTextSize(2, 12.0f);
            textView7222.setTypeface(typeface2222, 0);
            LinearLayout.LayoutParams layoutParams8222 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams8222.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 1.5f);
            textView7222.setLayoutParams(layoutParams8222);
            linearLayout4222.addView(textView7222);
            linearLayout3222.addView(linearLayout4222);
            int UHRdfFZU10222 = KeyflawUiKit.UHRdfFZU(displayMetrics, 34.0f);
            int UHRdfFZU11222 = KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f);
            FrameLayout frameLayout3222 = new FrameLayout(activity);
            frameLayout3222.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU10222, UHRdfFZU10222));
            frameLayout3222.addView(new Graphics_iJuSCbeMzi(activity, !z2 ? 6 : 5, -5000269), new FrameLayout.LayoutParams(UHRdfFZU11222, UHRdfFZU11222, 17));
            linearLayout3222.addView(frameLayout3222);
            FrameLayout frameLayout4222 = new FrameLayout(activity);
            LinearLayout.LayoutParams layoutParams9222 = new LinearLayout.LayoutParams(UHRdfFZU10222, UHRdfFZU10222);
            layoutParams9222.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 2.0f);
            frameLayout4222.setLayoutParams(layoutParams9222);
            StringBuilder sb5222 = new StringBuilder();
            sb5222.append(!Ads_z ? "Hapus suite " : "Remove suite ");
            sb5222.append(rVOPG4v9f.GKq38MfC);
            frameLayout4222.setContentDescription(sb5222.toString());
            frameLayout4222.setClickable(true);
            frameLayout4222.setFocusable(true);
            frameLayout4222.setBackground(KeyflawUiKit.VjuiSz15(0, -12837347));
            frameLayout4222.addView(new Graphics_iJuSCbeMzi(activity, 4, -7303024), new FrameLayout.LayoutParams(UHRdfFZU11222, UHRdfFZU11222, 17));
            frameLayout4222.setOnClickListener(new UI_YjJqHGCjcE(activity, rVOPG4v9f));
            linearLayout3222.addView(frameLayout4222);
            linearLayout2222.addView(linearLayout3222);
            if (z2) {
            }
            r24222.addView(linearLayout2222);
            obj = r24222;
            UHRdfFZU2 = i4;
            lowerCase = str7;
            i7 = i1122;
            it3 = it;
            GKq38MfC2 = Ads_z;
            UHRdfFZU3 = i2;
            UHRdfFZU4 = i3;
            i5 = 1;
            obj2 = obj;
        }
        ?? r1 = obj2;
        boolean Ads_z4 = GKq38MfC2;
        int i19 = UHRdfFZU2;
        if (i7 == 0) {
            ?? linearLayout8 = new LinearLayout(activity);
            linearLayout8.setOrientation(1);
            linearLayout8.setGravity(1);
            linearLayout8.setPadding(i19, KeyflawUiKit.UHRdfFZU(displayMetrics, 22.0f), i19, KeyflawUiKit.UHRdfFZU(displayMetrics, 22.0f));
            linearLayout8.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 14.0f, 1.0f));
            TextView textView12 = new TextView(activity);
            textView12.setText(Ads_z4 ? "Suite atau efek tidak ditemukan" : "No matching suites");
            textView12.setTextColor(-855310);
            textView12.setTextSize(2, 15.0f);
            textView12.setTypeface(Typeface.SANS_SERIF, 1);
            linearLayout8.addView(textView12);
            TextView textView13 = new TextView(activity);
            if (Ads_z4) {
                str = "Tidak ada suite atau efek yang cocok dengan \"" + GKq38MfC + "\".";
            } else {
                str = "No installed suite or effect matched \"" + GKq38MfC + "\".";
            }
            textView13.setText(str);
            textView13.setTextColor(-5000269);
            textView13.setTextSize(2, 13.0f);
            textView13.setGravity(17);
            LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams12.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 6.0f);
            textView13.setLayoutParams(layoutParams12);
            linearLayout8.addView(textView13);
            r1.addView(linearLayout8);
        }
    }

    public static void UHRdfFZU() {
        TextView textView = gF9zmS4;
        if (textView == null) {
            return;
        }
        String str = c3kDDFvK3;
        String obj = str != null ? DtCPkAhvHS.YlnM712G(str).toString() : null;
        if (obj == null || obj.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        DisplayMetrics displayMetrics = textView.getResources().getDisplayMetrics();
        textView.setVisibility(0);
        textView.setText(obj);
        if (sJLpDVHI) {
            textView.setTextColor(-38559);
            textView.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -12837347, -9752016, 12.0f, 1.0f));
        } else {
            textView.setTextColor(KeyflawUiKit.CGCJaHsiIM);
            textView.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, KeyflawUiKit.gF9zmS4, ThemeColorManager.iAaOLnv(), 12.0f, 1.0f));
        }
    }

    public static void VjuiSz15(Activity activity, RVOPG4v9f rVOPG4v9f) {
        String str;
        if (activity != null) {
            boolean GKq38MfC2 = KeyflawUiKit.GKq38MfC(null);
            int size = rVOPG4v9f.gF9zmS4.size();
            String str2 = GKq38MfC2 ? "Hapus Effect Suite?" : "Remove Effect Suite?";
            if (GKq38MfC2) {
                str = "Hapus \"" + rVOPG4v9f.GKq38MfC + "\" beserta " + size + " efek GLSL-nya dari daftar suite terpasang?";
            } else {
                str = "Remove \"" + rVOPG4v9f.GKq38MfC + "\" and unregister its " + size + " effects from KeyflawX?";
            }
            String str3 = GKq38MfC2 ? "Batal" : "Cancel";
            String str4 = GKq38MfC2 ? "Hapus" : "Remove";
            UI_OMGi4GY oMGi4GY = new UI_OMGi4GY(activity, GKq38MfC2, rVOPG4v9f, 2);
            if (activity.isFinishing()) {
                return;
            }
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(17);
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(new ColorDrawable(-1728053248));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            frameLayout.setOnClickListener(new UI_J2BdU9Gt(dialog, 7));
            int min = Math.min(KeyflawUiKit.UHRdfFZU(displayMetrics, 360.0f), displayMetrics.widthPixels - KeyflawUiKit.UHRdfFZU(displayMetrics, 48.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, 20.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 20.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 20.0f), KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f));
            linearLayout.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 20.0f, 1.0f));
            linearLayout.setClickable(true);
            linearLayout.setOnClickListener(new UI_rXuU0aTj(0));
            TextView textView = new TextView(activity);
            textView.setText(str2);
            textView.setTextColor(-1);
            textView.setTextSize(2, 17.0f);
            Typeface typeface = Typeface.SANS_SERIF;
            textView.setTypeface(typeface, 1);
            linearLayout.addView(textView);
            TextView textView2 = new TextView(activity);
            textView2.setText(str);
            textView2.setTextColor(-5000269);
            textView2.setTextSize(2, 13.5f);
            textView2.setLineSpacing(TypedValue.applyDimension(1, 3.0f, displayMetrics), 1.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10.0f);
            layoutParams.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 18.0f);
            textView2.setLayoutParams(layoutParams);
            linearLayout.addView(textView2);
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(8388629);
            String str5 = str3;
            View gF9zmS42 = KeyflawUiKit.gF9zmS4(activity, displayMetrics, str5, str5, 42.0f, 12.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 42.0f), 1.0f);
            layoutParams2.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8.0f);
            gF9zmS42.setLayoutParams(layoutParams2);
            gF9zmS42.setOnClickListener(new UI_J2BdU9Gt(dialog, 8));
            linearLayout2.addView(gF9zmS42);
            TextView textView3 = new TextView(activity);
            textView3.setText(str4);
            textView3.setContentDescription(str4);
            textView3.setTextSize(2, 14.0f);
            textView3.setTypeface(typeface, 1);
            textView3.setGravity(17);
            textView3.setSingleLine(true);
            textView3.setClickable(true);
            textView3.setFocusable(true);
            textView3.setTextColor(-38559);
            textView3.setBackground(KeyflawUiKit.sJLpDVHI(displayMetrics, -12837347, -11261913, -9752016, -47814, 12.0f));
            textView3.setLayoutParams(new LinearLayout.LayoutParams(0, KeyflawUiKit.UHRdfFZU(displayMetrics, 42.0f), 1.0f));
            textView3.setOnClickListener(new UI_YjJqHGCjcE(3, dialog, oMGi4GY));
            linearLayout2.addView(textView3);
            linearLayout.addView(linearLayout2);
            frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(min, -2, 17));
            dialog.setContentView(frameLayout);
            dialog.setCanceledOnTouchOutside(true);
            dialog.show();
        }
    }

    public static final void gF9zmS4(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new UI_HtnQgChI(activity, str, 2));
    }
}
