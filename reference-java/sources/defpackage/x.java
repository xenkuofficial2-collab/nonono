package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class x {
    public PointF AAWjF6fH;
    public PointF ADIKda;
    public final PtZjJ QVd7WzeM;
    public String UgSSdblux;
    public String ezDzCv6;
    public final Context f6rOkeW;
    public String l844Z;
    public final int pCMOplmOO;
    public String ul9uLJUM;
    public final sb0 whjgU;
    public int HFMOOd6dn = 0;
    public final yUAlgnD ETXmI = new yUAlgnD(this, 6);

    public x(Context context) {
        this.f6rOkeW = context;
        this.pCMOplmOO = ViewConfiguration.get(context).getScaledTouchSlop();
        h32 h32Var = h32.YjE2wtb2;
        h32Var.rGxYDgGQl.l844Z();
        this.QVd7WzeM = (PtZjJ) h32Var.rGxYDgGQl.ETXmI;
        this.whjgU = h32Var.wZgCypW.HFMOOd6dn;
    }

    public static final int l844Z(ArrayList arrayList, String str, boolean Ads_z) {
        if (!Ads_z) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final boolean ezDzCv6(float f, float f2, float f3, float f4) {
        float abs = Math.abs(this.ADIKda.x - f);
        int i = this.pCMOplmOO;
        return abs < ((float) i) && Math.abs(this.ADIKda.y - f2) < ((float) i) && Math.abs(this.AAWjF6fH.x - f3) < ((float) i) && Math.abs(this.AAWjF6fH.y - f4) < ((float) i);
    }

    public final void f6rOkeW(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.HFMOOd6dn = 0;
            this.ADIKda = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i = this.HFMOOd6dn;
        if (i == -1) {
            return;
        }
        yUAlgnD yualgnd = this.ETXmI;
        PtZjJ ptZjJ = this.QVd7WzeM;
        if (i == 0) {
            if (actionMasked == 5) {
                this.HFMOOd6dn = 5;
                this.AAWjF6fH = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                ptZjJ.postDelayed(yualgnd, ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Ndtjd)).longValue());
                return;
            }
            return;
        }
        if (i == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean Ads_z = false;
                for (int i2 = 0; i2 < historySize; i2++) {
                    Ads_z |= !ezDzCv6(motionEvent.getHistoricalX(0, i2), motionEvent.getHistoricalY(0, i2), motionEvent.getHistoricalX(1, i2), motionEvent.getHistoricalY(1, i2));
                }
                if (ezDzCv6(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !Ads_z) {
                    return;
                }
            }
            this.HFMOOd6dn = -1;
            ptZjJ.removeCallbacks(yualgnd);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{Dialog: ");
        sb.append(this.ezDzCv6);
        sb.append(",DebugSignal: ");
        sb.append(this.UgSSdblux);
        sb.append(",AFMA Version: ");
        sb.append(this.l844Z);
        sb.append(",Ad Unit ID: ");
        return H6OWkXZ5h.rGxYDgGQl(this.ul9uLJUM, "}", sb);
    }

    public final void ul9uLJUM(Context context) {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int l844Z = l844Z(arrayList, "None", true);
        final int l844Z2 = l844Z(arrayList, "Shake", true);
        final int l844Z3 = l844Z(arrayList, "Flick", true);
        int ordinal = this.whjgU.qLct9R1Ik.ordinal();
        final int i2 = ordinal != 1 ? ordinal != 2 ? l844Z : l844Z3 : l844Z2;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i2);
        QVd7WzeM.setTitle("Setup gesture");
        QVd7WzeM.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i2, new s5v6GhhX(0, atomicInteger));
        QVd7WzeM.setNegativeButton("Dismiss", new s5v6GhhX(i, this));
        QVd7WzeM.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: pcRdcVJdv
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                x xVar = x.this;
                sb0 sb0Var = xVar.whjgU;
                AtomicInteger atomicInteger2 = atomicInteger;
                if (atomicInteger2.get() != i2) {
                    if (atomicInteger2.get() == l844Z2) {
                        sb0Var.pCMOplmOO(nb0.AAWjF6fH, true);
                    } else if (atomicInteger2.get() == l844Z3) {
                        sb0Var.pCMOplmOO(nb0.QVd7WzeM, true);
                    } else {
                        sb0Var.pCMOplmOO(nb0.ADIKda, true);
                    }
                }
                xVar.whjgU();
            }
        });
        QVd7WzeM.setOnCancelListener(new Oj5adOSk(i, this));
        QVd7WzeM.create().show();
    }

    public final void whjgU() {
        String str;
        try {
            Context context = this.f6rOkeW;
            if (!(context instanceof Activity)) {
                int i = s90.whjgU;
                s90.UgSSdblux("Can not create dialog without Activity Context");
                return;
            }
            h32 h32Var = h32.YjE2wtb2;
            m2 m2Var = h32Var.wZgCypW;
            synchronized (m2Var.f6rOkeW) {
                str = m2Var.ezDzCv6;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = true != h32Var.wZgCypW.pCMOplmOO() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int l844Z = l844Z(arrayList, "Ad information", true);
            final int l844Z2 = l844Z(arrayList, str2, true);
            final int l844Z3 = l844Z(arrayList, str3, true);
            boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue();
            final int l844Z4 = l844Z(arrayList, "Open ad inspector", booleanValue);
            final int l844Z5 = l844Z(arrayList, "Ad inspector settings", booleanValue);
            AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(context);
            QVd7WzeM.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: ApsYq0W
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    x xVar = x.this;
                    sb0 sb0Var = xVar.whjgU;
                    int i3 = 0;
                    if (i2 != l844Z) {
                        if (i2 == l844Z2) {
                            int i4 = s90.whjgU;
                            s90.ezDzCv6("Debug mode [Creative Preview] selected.");
                            kq.f6rOkeW.execute(new yUAlgnD(xVar, 1));
                            return;
                        }
                        if (i2 == l844Z3) {
                            int i5 = s90.whjgU;
                            s90.ezDzCv6("Debug mode [Troubleshooting] selected.");
                            kq.f6rOkeW.execute(new yUAlgnD(xVar, 2));
                            return;
                        }
                        if (i2 == l844Z4) {
                            jq jqVar = kq.UgSSdblux;
                            jq jqVar2 = kq.f6rOkeW;
                            if (sb0Var.UgSSdblux()) {
                                jqVar.execute(new yUAlgnD(xVar, 5));
                                return;
                            } else {
                                jqVar2.execute(new Ads_z71(xVar, 16, jqVar));
                                return;
                            }
                        }
                        if (i2 == l844Z5) {
                            jq jqVar3 = kq.UgSSdblux;
                            jq jqVar4 = kq.f6rOkeW;
                            if (sb0Var.UgSSdblux()) {
                                jqVar3.execute(new yUAlgnD(xVar, i3));
                                return;
                            } else {
                                jqVar4.execute(new Graphics_d10(xVar, 15, jqVar3));
                                return;
                            }
                        }
                        return;
                    }
                    Context context2 = xVar.f6rOkeW;
                    if (!(context2 instanceof Activity)) {
                        int i6 = s90.whjgU;
                        s90.UgSSdblux("Can not create dialog without Activity Context");
                        return;
                    }
                    String str4 = xVar.ezDzCv6;
                    String str5 = "No debug information";
                    if (!TextUtils.isEmpty(str4)) {
                        Uri build = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                        StringBuilder sb = new StringBuilder();
                        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                        HashMap wZgCypW = UI_d22.wZgCypW(build);
                        for (String str6 : wZgCypW.keySet()) {
                            sb.append(str6);
                            sb.append(" = ");
                            sb.append((String) wZgCypW.get(str6));
                            sb.append("\n\n");
                        }
                        String trim = sb.toString().trim();
                        if (!TextUtils.isEmpty(trim)) {
                            str5 = trim;
                        }
                    }
                    UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                    AlertDialog.Builder QVd7WzeM2 = UI_d22.QVd7WzeM(context2);
                    QVd7WzeM2.setMessage(str5);
                    QVd7WzeM2.setTitle("Ad Information");
                    QVd7WzeM2.setPositiveButton("Share", new UI_Do1fNAo9(xVar, i3, str5));
                    QVd7WzeM2.setNegativeButton("Close", IbsNhO.f6rOkeW);
                    QVd7WzeM2.create().show();
                }
            });
            QVd7WzeM.create().show();
        } catch (WindowManager.BadTokenException unused) {
            s90.whjgU();
        }
    }
}
