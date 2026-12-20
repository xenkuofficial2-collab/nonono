package defpackage;

import android.R;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class UI_INEnK {
    public final bnN0lI0vq ezDzCv6;
    public final dCNUUu f6rOkeW;
    public final View ul9uLJUM;
    public final bnN0lI0vq whjgU;

    public UI_INEnK(dCNUUu dcnuuu, bnN0lI0vq bnn0li0vq, bnN0lI0vq bnn0li0vq2, View view) {
        this.f6rOkeW = dcnuuu;
        this.whjgU = bnn0li0vq;
        this.ezDzCv6 = bnn0li0vq2;
        this.ul9uLJUM = view;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:
    
        if (r7 != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(Menu menu) {
        int i;
        List actions;
        boolean shouldShowIcon;
        x1eZIHhAu x1ezihhau = (x1eZIHhAu) this.whjgU.f6rOkeW();
        final int i2 = 0;
        if (EffectDef_kpF3wsvz.efpUr(x1ezihhau, null)) {
            return false;
        }
        menu.clear();
        List list = x1ezihhau.f6rOkeW;
        int size = list.size();
        final int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        int i6 = 1;
        while (i4 < size) {
            SV7Utj sV7Utj = (SV7Utj) list.get(i4);
            if (sV7Utj instanceof IBgmF) {
                i = i5 + 1;
                final IBgmF iBgmF = (IBgmF) sV7Utj;
                MenuItem add = menu.add(i6, i5, i5, iBgmF.whjgU);
                add.setShowAsAction(2);
                add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: rbGo5hr
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        ActivityOptions pendingIntentBackgroundActivityStartMode;
                        int i7 = i2;
                        Object obj = this;
                        Object obj2 = iBgmF;
                        switch (i7) {
                            case 0:
                                ((IBgmF) obj2).ul9uLJUM.invoke(((UI_INEnK) obj).f6rOkeW);
                                break;
                            default:
                                Context context = (Context) obj2;
                                TextClassification textClassification = (TextClassification) obj;
                                String text = textClassification.getText();
                                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                                if (Build.VERSION.SDK_INT < 34) {
                                    activity.send();
                                    break;
                                } else {
                                    try {
                                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                        activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                        break;
                                    } catch (PendingIntent.CanceledException e) {
                                        Objects.toString(activity);
                                        e.toString();
                                        break;
                                    }
                                }
                        }
                        return true;
                    }
                });
            } else {
                if (sV7Utj instanceof gWZSyKa3) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = i5 + 1;
                        final Context context = this.ul9uLJUM.getContext();
                        gWZSyKa3 gwzsyka3 = (gWZSyKa3) sV7Utj;
                        final TextClassification textClassification = gwzsyka3.whjgU;
                        int i7 = gwzsyka3.ezDzCv6;
                        if (i7 < 0) {
                            MenuItem add2 = menu.add(R.id.textAssist, R.id.textAssist, i5, textClassification.getLabel());
                            add2.setShowAsAction(2);
                            add2.setIcon(textClassification.getIcon());
                            add2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: rbGo5hr
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    ActivityOptions pendingIntentBackgroundActivityStartMode;
                                    int i72 = i3;
                                    Object obj = textClassification;
                                    Object obj2 = context;
                                    switch (i72) {
                                        case 0:
                                            ((IBgmF) obj2).ul9uLJUM.invoke(((UI_INEnK) obj).f6rOkeW);
                                            break;
                                        default:
                                            Context context2 = (Context) obj2;
                                            TextClassification textClassification2 = (TextClassification) obj;
                                            String text = textClassification2.getText();
                                            PendingIntent activity = PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592);
                                            if (Build.VERSION.SDK_INT < 34) {
                                                activity.send();
                                                break;
                                            } else {
                                                try {
                                                    pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                                    activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                                    break;
                                                } catch (PendingIntent.CanceledException e) {
                                                    Objects.toString(activity);
                                                    e.toString();
                                                    break;
                                                }
                                            }
                                    }
                                    return true;
                                }
                            });
                        } else {
                            int Ads_i8 = i7 == 0 ? 1 : i2;
                            actions = textClassification.getActions();
                            final RemoteAction remoteAction = (RemoteAction) actions.get(i7);
                            MenuItem add3 = menu.add(R.id.textAssist, Ads_i8 != 0 ? 16908353 : i2, i5, remoteAction.getTitle());
                            add3.setShowAsAction(Ads_i8 == 0 ? 0 : 2);
                            if (Ads_i8 == 0) {
                                shouldShowIcon = remoteAction.shouldShowIcon();
                            }
                            add3.setIcon(remoteAction.getIcon().loadDrawable(context));
                            add3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: piIuN9N
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) {
                                    ActivityOptions pendingIntentBackgroundActivityStartMode;
                                    PendingIntent actionIntent = remoteAction.getActionIntent();
                                    if (Build.VERSION.SDK_INT < 34) {
                                        actionIntent.send();
                                        return true;
                                    }
                                    try {
                                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                                        actionIntent.send(pendingIntentBackgroundActivityStartMode.toBundle());
                                    } catch (PendingIntent.CanceledException e) {
                                        Objects.toString(actionIntent);
                                        e.toString();
                                    }
                                    return true;
                                }
                            });
                        }
                    }
                } else if (sV7Utj instanceof pF8d9X7) {
                    i6++;
                }
                i4++;
                i2 = 0;
            }
            i5 = i;
            i4++;
            i2 = 0;
        }
        return true;
    }
}
