package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.eureka.keytools.R;
import java.Ads_io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class Graphics_he0 extends n8 implements ql {
    public static final /* synthetic */ int K9OlLG = 0;
    public final Context AAWjF6fH;
    public final HashMap ADIKda;
    public final Net_w32 ETXmI;
    public String LyrUgTu;
    public final da0 QVd7WzeM;
    public String wZgCypW;
    public final be0 yzolvGg;

    public Graphics_he0(Context context, be0 be0Var, Net_w32 w32Var, da0 da0Var) {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        this.ADIKda = new HashMap();
        this.AAWjF6fH = context;
        this.QVd7WzeM = da0Var;
        this.ETXmI = w32Var;
        this.yzolvGg = be0Var;
    }

    public static void RWmEqU2p(Context context, da0 da0Var, be0 be0Var, String str, String str2, Map map) {
        String str3;
        h32 h32Var = h32.YjE2wtb2;
        String str4 = true != h32Var.pCMOplmOO.ADIKda(context) ? "offline" : "online";
        if (da0Var != null) {
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("gqi", str);
            f6rOkeW.kYyJL6z("action", str2);
            f6rOkeW.kYyJL6z("device_connectivity", str4);
            h32Var.QVd7WzeM.getClass();
            f6rOkeW.kYyJL6z("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                f6rOkeW.kYyJL6z((String) entry.getKey(), (String) entry.getValue());
            }
            str3 = ((da0) f6rOkeW.QVd7WzeM).f6rOkeW.UgSSdblux.whjgU((ConcurrentHashMap) f6rOkeW.AAWjF6fH);
        } else {
            str3 = "";
        }
        String str5 = str3;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        HRz2F9a hRz2F9a = new HRz2F9a(2, System.currentTimeMillis(), str, str5);
        be0Var.getClass();
        be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
    }

    public static final PendingIntent hO8gI(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        intent.setData(new Uri.Builder().scheme("offline").authority(str2).build());
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return PendingIntent.getService(context, 0, g11.f6rOkeW(intent, 1140850688), 1140850688);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return PendingIntent.getActivity(context, 0, g11.f6rOkeW(intent, 201326592), 201326592);
    }

    public static String mtpd5pOCx(int i, String str) {
        Resources ezDzCv6 = h32.YjE2wtb2.pCMOplmOO.ezDzCv6();
        if (ezDzCv6 == null) {
            return str;
        }
        try {
            return ezDzCv6.getString(i);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    public final void HEa3aGKs(Activity activity, UI_qPOQV9uC qpoqv9uc) {
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        if (new UBMYtm9M(activity).f6rOkeW.areNotificationsEnabled()) {
            kcz1d();
            OK3eyrL(activity, qpoqv9uc);
            return;
        }
        int i = Build.VERSION.SDK_INT;
        r51 r51Var = r51.ETXmI;
        if (i >= 33) {
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            ufnX8BM(this.LyrUgTu, "asnpdi", r51Var);
            return;
        }
        AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(activity);
        int i2 = 1;
        QVd7WzeM.setTitle(mtpd5pOCx(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(mtpd5pOCx(R.string.notifications_permission_confirm, "Allow"), new fe0(this, activity, qpoqv9uc, 0)).setNegativeButton(mtpd5pOCx(R.string.notifications_permission_decline, "Don't allow"), new de0(this, qpoqv9uc, i2)).setOnCancelListener(new ee0(this, qpoqv9uc, i2));
        QVd7WzeM.create().show();
        ufnX8BM(this.LyrUgTu, "rtsdi", r51Var);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                Intent intent = (Intent) o8.whjgU(parcel, Intent.CREATOR);
                o8.UgSSdblux(parcel);
                krCyMP(intent);
                break;
            case 2:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                tbvUv(MknLd6D, new yKA2A(readString, readString2, ""));
                break;
            case 3:
                l844Z();
                break;
            case 4:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                QsFrG(MknLd6D2);
                break;
            case 5:
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                xTazqb(createStringArray, createIntArray, MknLd6D3);
                break;
            case 6:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                yKA2A yka2a = (yKA2A) o8.whjgU(parcel, yKA2A.CREATOR);
                o8.UgSSdblux(parcel);
                tbvUv(MknLd6D4, yka2a);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void OK3eyrL(Activity activity, UI_qPOQV9uC qpoqv9uc) {
        XmlResourceParser layout;
        AlertDialog create;
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        AlertDialog.Builder onCancelListener = UI_d22.QVd7WzeM(activity).setOnCancelListener(new Oj5adOSk(4, qpoqv9uc));
        Resources ezDzCv6 = h32Var.pCMOplmOO.ezDzCv6();
        if (ezDzCv6 != null) {
            try {
                layout = ezDzCv6.getLayout(R.layout.offline_ads_dialog);
            } catch (Resources.NotFoundException unused) {
            }
            if (layout != null) {
                onCancelListener.setMessage(mtpd5pOCx(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
                create = onCancelListener.create();
            } else {
                try {
                    View inflate = activity.getLayoutInflater().inflate(layout, (ViewGroup) null);
                    onCancelListener.setView(inflate);
                    String str = this.LyrUgTu;
                    HashMap hashMap = this.ADIKda;
                    zd0 zd0Var = (zd0) hashMap.get(str);
                    String str2 = zd0Var == null ? "" : zd0Var.f6rOkeW;
                    if (!TextUtils.isEmpty(str2)) {
                        TextView textView = (TextView) inflate.findViewById(R.id.offline_dialog_advertiser_name);
                        textView.setVisibility(0);
                        textView.setText(str2);
                    }
                    zd0 zd0Var2 = (zd0) hashMap.get(this.LyrUgTu);
                    Drawable drawable = zd0Var2 != null ? zd0Var2.ezDzCv6 : null;
                    if (drawable != null) {
                        ((ImageView) inflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawable);
                    }
                    create = onCancelListener.create();
                    create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                } catch (Resources.NotFoundException unused2) {
                    onCancelListener.setMessage(mtpd5pOCx(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
                    create = onCancelListener.create();
                }
            }
            create.show();
            Timer timer = new Timer();
            timer.schedule(new ce0(this, create, timer, qpoqv9uc), 3000L);
        }
        layout = null;
        if (layout != null) {
        }
        create.show();
        Timer timer2 = new Timer();
        timer2.schedule(new ce0(this, create, timer2, qpoqv9uc), 3000L);
    }

    @Override // defpackage.ql
    public final void QsFrG(PXDHu pXDHu) {
        ae0 ae0Var = (ae0) Pb4JcqXq.VyNX2(pXDHu);
        Activity activity = ae0Var.f6rOkeW;
        UI_qPOQV9uC qpoqv9uc = ae0Var.whjgU;
        this.LyrUgTu = ae0Var.ezDzCv6;
        this.wZgCypW = ae0Var.ul9uLJUM;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CfP6GR1)).booleanValue()) {
            HEa3aGKs(activity, qpoqv9uc);
            return;
        }
        ufnX8BM(this.LyrUgTu, "dialog_impression", r51.ETXmI);
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(activity);
        int i = 0;
        QVd7WzeM.setTitle(mtpd5pOCx(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(mtpd5pOCx(R.string.offline_opt_in_message, "We'UI_ll send you a notification with a link to the advertiser site.")).setPositiveButton(mtpd5pOCx(R.string.offline_opt_in_confirm, "OK"), new fe0(this, activity, qpoqv9uc, 1)).setNegativeButton(mtpd5pOCx(R.string.offline_opt_in_decline, "No thanks"), new de0(this, qpoqv9uc, i)).setOnCancelListener(new ee0(this, qpoqv9uc, i));
        QVd7WzeM.create().show();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void kcz1d() {
        boolean Ads_z;
        boolean z2;
        try {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            Context context = this.AAWjF6fH;
            vf whjgU = UI_d22.whjgU(context);
            Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
            String str = this.wZgCypW;
            String str2 = this.LyrUgTu;
            zd0 zd0Var = (zd0) this.ADIKda.get(str2);
            Ads_z = whjgU.zzg(pb4JcqXq, new yKA2A(str, str2, zd0Var == null ? "" : zd0Var.whjgU));
            if (Ads_z) {
                z2 = true;
            } else {
                try {
                    z2 = whjgU.zze(new Pb4JcqXq(context), this.wZgCypW, this.LyrUgTu);
                } catch (RemoteException unused) {
                    int i = s90.whjgU;
                    s90.l844Z();
                    z2 = Ads_z;
                    if (z2) {
                    }
                }
            }
        } catch (RemoteException unused2) {
            Ads_z = false;
        }
        if (z2) {
            this.yzolvGg.whjgU(this.LyrUgTu);
            ufnX8BM(this.LyrUgTu, "offline_notification_worker_not_scheduled", r51.ETXmI);
        }
    }

    @Override // defpackage.ql
    public final void krCyMP(Intent intent) {
        be0 be0Var = this.yzolvGg;
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                eq eqVar = h32.YjE2wtb2.pCMOplmOO;
                Context context = this.AAWjF6fH;
                boolean ADIKda = eqVar.ADIKda(context);
                HashMap hashMap = new HashMap();
                if (stringExtra.equals("offline_notification_clicked")) {
                    hashMap.put("offline_notification_action", "offline_notification_clicked");
                    r10 = true == ADIKda ? (char) 1 : (char) 2;
                    hashMap.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    hashMap.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        hashMap.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        hashMap.put("olaa", "olaf");
                    }
                } else {
                    hashMap.put("offline_notification_action", "offline_notification_dismissed");
                }
                ufnX8BM(stringExtra2, "offline_notification_action", hashMap);
                try {
                    SQLiteDatabase writableDatabase = be0Var.getWritableDatabase();
                    if (r10 == 1) {
                        be0Var.AAWjF6fH.execute(new WorkMgr_Kbtp3P(18, writableDatabase, stringExtra2, this.ETXmI));
                    } else {
                        writableDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{stringExtra2, Integer.toString(0)});
                    }
                } catch (SQLiteException e) {
                    String concat = "Failed to get writable offline buffering database: ".concat(e.toString());
                    int i = s90.whjgU;
                    s90.ul9uLJUM(concat);
                }
            }
        }
    }

    public final void kwUGX(String str, UI_u50 u50Var) {
        jf jfVar;
        String str2 = "";
        String UgSSdblux = u50Var.UgSSdblux();
        String f6rOkeW = u50Var.f6rOkeW();
        if (TextUtils.isEmpty(UgSSdblux)) {
            UgSSdblux = f6rOkeW != null ? f6rOkeW : "";
        }
        jf whjgU = u50Var.whjgU();
        if (whjgU != null) {
            try {
                str2 = whjgU.ul9uLJUM().toString();
            } catch (RemoteException unused) {
            }
        }
        synchronized (u50Var) {
            jfVar = u50Var.rj2oTU;
        }
        Drawable drawable = null;
        if (jfVar != null) {
            try {
                PXDHu f6rOkeW2 = jfVar.f6rOkeW();
                if (f6rOkeW2 != null) {
                    drawable = (Drawable) Pb4JcqXq.VyNX2(f6rOkeW2);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.ADIKda.put(str, new zd0(UgSSdblux, str2, drawable));
    }

    @Override // defpackage.ql
    public final void l844Z() {
        this.yzolvGg.f6rOkeW(new UI_kt(8, this.ETXmI));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(1:3)(1:32)|4|(1:6)(1:31)|7|(9:11|12|(2:24|25)|14|15|16|17|18|19)|30|(0)|14|15|16|17|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0111, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0112, code lost:
    
        r10.put("notification_not_shown_reason", r9.getMessage());
        r9 = "offline_notification_failed";
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.ql
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void tbvUv(PXDHu pXDHu, yKA2A yka2a) {
        Bitmap bitmap;
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        String str = yka2a.ADIKda;
        String str2 = yka2a.AAWjF6fH;
        String str3 = yka2a.QVd7WzeM;
        zd0 zd0Var = (zd0) this.ADIKda.get(this.LyrUgTu);
        String str4 = zd0Var == null ? "" : zd0Var.f6rOkeW;
        h32.YjE2wtb2.UgSSdblux.getClass();
        qc qcVar = PoseTrack_tc.nZGTs;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) scVar.f6rOkeW(qcVar)).intValue());
        notificationChannel.setShowBadge(false);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        PendingIntent hO8gI = hO8gI(context, "offline_notification_clicked", str2, str);
        PendingIntent hO8gI2 = hO8gI(context, "offline_notification_dismissed", str2, str);
        gWYV1 gwyv1 = new gWYV1(context, "offline_notification_channel");
        if (TextUtils.isEmpty(str4)) {
            gwyv1.l844Z = gWYV1.whjgU(mtpd5pOCx(R.string.offline_notification_title, "You are back online! Let's pick Ads_up where Ads_we left off"));
        } else {
            gwyv1.l844Z = gWYV1.whjgU(String.format(mtpd5pOCx(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), str4));
        }
        Notification notification = gwyv1.K9OlLG;
        notification.flags |= 16;
        notification.deleteIntent = hO8gI2;
        gwyv1.HFMOOd6dn = hO8gI;
        notification.icon = context.getApplicationInfo().icon;
        gwyv1.ADIKda = ((Integer) scVar2.f6rOkeW(PoseTrack_tc.hhnaPsco)).intValue();
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.A13FfAlK)).booleanValue() && !str3.isEmpty()) {
            try {
                bitmap = BitmapFactory.decodeStream(new URL(str3).openConnection().getInputStream());
            } catch (IOException unused) {
            }
            if (bitmap != null) {
                try {
                    IconCompat iconCompat = new IconCompat(1);
                    iconCompat.whjgU = bitmap;
                    gwyv1.pCMOplmOO = iconCompat;
                    Graphics_d9KP7Em d9kp7em = new Graphics_d9KP7Em();
                    IconCompat iconCompat2 = new IconCompat(1);
                    iconCompat2.whjgU = bitmap;
                    d9kp7em.AAWjF6fH = iconCompat2;
                    d9kp7em.QVd7WzeM = null;
                    d9kp7em.ETXmI = true;
                    gwyv1.ezDzCv6(d9kp7em);
                } catch (Resources.NotFoundException unused2) {
                }
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            HashMap hashMap = new HashMap();
            notificationManager.notify(str2, 54321, gwyv1.f6rOkeW());
            String str5 = "offline_notification_impression";
            ufnX8BM(str2, str5, hashMap);
        }
        bitmap = null;
        if (bitmap != null) {
        }
        NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
        HashMap hashMap2 = new HashMap();
        notificationManager2.notify(str2, 54321, gwyv1.f6rOkeW());
        String str52 = "offline_notification_impression";
        ufnX8BM(str2, str52, hashMap2);
    }

    public final void ufnX8BM(String str, String str2, Map map) {
        RWmEqU2p(this.AAWjF6fH, this.QVd7WzeM, this.yzolvGg, str, str2, map);
    }

    @Override // defpackage.ql
    public final void xTazqb(String[] strArr, int[] iArr, PXDHu pXDHu) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals("android.permission.POST_NOTIFICATIONS")) {
                ae0 ae0Var = (ae0) Pb4JcqXq.VyNX2(pXDHu);
                Activity activity = ae0Var.f6rOkeW;
                UI_qPOQV9uC qpoqv9uc = ae0Var.whjgU;
                HashMap hashMap = new HashMap();
                if (iArr[i] == 0) {
                    hashMap.put("dialog_action", "confirm");
                    kcz1d();
                    OK3eyrL(activity, qpoqv9uc);
                } else {
                    hashMap.put("dialog_action", "dismiss");
                    if (qpoqv9uc != null) {
                        qpoqv9uc.wZgCypW();
                    }
                }
                ufnX8BM(this.LyrUgTu, "asnpdc", hashMap);
                return;
            }
        }
    }
}
