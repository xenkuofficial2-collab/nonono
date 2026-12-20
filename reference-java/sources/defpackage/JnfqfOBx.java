package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class JnfqfOBx extends EffectDef_uz {
    public final /* synthetic */ int rGxYDgGQl;

    public /* synthetic */ JnfqfOBx(int i) {
        this.rGxYDgGQl = i;
    }

    @Override // defpackage.EffectDef_uz
    public final Object jFnKp(Intent intent, int i) {
        int i2 = this.rGxYDgGQl;
        List list = iSrlW8ZYG.ADIKda;
        r3 = false;
        boolean Ads_z = false;
        switch (i2) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 2:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return list;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return list;
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i3 = 0; i3 < itemCount; i3++) {
                        Uri uri = clipData.getItemAt(i3).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            case 3:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data2 = intent.getData();
                if (data2 != null) {
                    return data2;
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Uri data3 = intent.getData();
                if (data3 != null) {
                    linkedHashSet2.add(data3);
                }
                ClipData clipData2 = intent.getClipData();
                if (clipData2 != null || !linkedHashSet2.isEmpty()) {
                    if (clipData2 != null) {
                        int itemCount2 = clipData2.getItemCount();
                        for (int i4 = 0; i4 < itemCount2; i4++) {
                            Uri uri2 = clipData2.getItemAt(i4).getUri();
                            if (uri2 != null) {
                                linkedHashSet2.add(uri2);
                            }
                        }
                    }
                    list = new ArrayList(linkedHashSet2);
                }
                return (Uri) BVWVeKmIb.Jtx7w0m(list);
            case 4:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i5 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i5 == 0));
                        }
                        return P70L5.M2b6zB(BVWVeKmIb.x54gS(vgE25n5N.krCyMP(stringArrayExtra), arrayList));
                    }
                }
                return LQieKsISC.ADIKda;
            case 5:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra2 != null) {
                    int length = intArrayExtra2.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            if (intArrayExtra2[i6] == 0) {
                                Ads_z = true;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(Ads_z);
            default:
                return new DataModel_s9gho(intent, i);
        }
    }

    @Override // defpackage.EffectDef_uz
    public UI_ld9AgrP2i wDcZsq(Context context, Object obj) {
        int i = 2;
        switch (this.rGxYDgGQl) {
            case 0:
                ((String) obj).getClass();
                return null;
            case 1:
                ((String[]) obj).getClass();
                return null;
            case 2:
                ((String[]) obj).getClass();
                return null;
            case 3:
                ((umkzn53g0) obj).getClass();
                return null;
            case 4:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    return new UI_ld9AgrP2i(i, LQieKsISC.ADIKda);
                }
                for (String str : strArr) {
                    if (EffectDef_ts0.HyZdy(context, str) != 0) {
                        return null;
                    }
                }
                int ABtCvv = P70L5.ABtCvv(strArr.length);
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new UI_ld9AgrP2i(i, linkedHashMap);
            case 5:
                String str3 = (String) obj;
                str3.getClass();
                if (EffectDef_ts0.HyZdy(context, str3) == 0) {
                    return new UI_ld9AgrP2i(i, Boolean.TRUE);
                }
                return null;
            default:
                return super.wDcZsq(context, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r5 >= 2) goto L17;
     */
    @Override // defpackage.EffectDef_uz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent wZgCypW(Context context, Object obj) {
        Intent intent;
        int extensionVersion;
        switch (this.rGxYDgGQl) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
                type.getClass();
                return type;
            case 1:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent type2 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
                type2.getClass();
                return type2;
            case 2:
                String[] strArr2 = (String[]) obj;
                strArr2.getClass();
                Intent type3 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr2).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                type3.getClass();
                return type3;
            case 3:
                umkzn53g0 umkzn53g0Var = (umkzn53g0) obj;
                umkzn53g0Var.getClass();
                int i = Build.VERSION.SDK_INT;
                if (i < 33) {
                    if (i >= 30) {
                        extensionVersion = SdkExtensions.getExtensionVersion(30);
                        break;
                    }
                    if (EffectDef_r20.j8bBm6Bc(context) != null) {
                        ResolveInfo j8bBm6Bc = EffectDef_r20.j8bBm6Bc(context);
                        if (j8bBm6Bc == null) {
                            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                            return null;
                        }
                        ActivityInfo activityInfo = j8bBm6Bc.activityInfo;
                        intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        intent.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                        return intent;
                    }
                    if (EffectDef_r20.JDp16(context) == null) {
                        Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent2.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                        if (intent2.getType() != null) {
                            return intent2;
                        }
                        intent2.setType("*/*");
                        intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                        return intent2;
                    }
                    ResolveInfo JDp16 = EffectDef_r20.JDp16(context);
                    if (JDp16 == null) {
                        Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                        return null;
                    }
                    ActivityInfo activityInfo2 = JDp16.activityInfo;
                    intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                    intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                    intent.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                    return intent;
                }
                Intent intent3 = new Intent("android.provider.action.PICK_IMAGES");
                intent3.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                return intent3;
            case 4:
                String[] strArr3 = (String[]) obj;
                strArr3.getClass();
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr3);
                putExtra.getClass();
                return putExtra;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                Intent putExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str2});
                putExtra2.getClass();
                return putExtra2;
            default:
                DataModel_dJDuY7 djduy7 = (DataModel_dJDuY7) obj;
                djduy7.getClass();
                Intent putExtra3 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", djduy7);
                putExtra3.getClass();
                return putExtra3;
        }
    }
}
