.class public abstract Lh8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LEffectDef_b7;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    new-instance v0, LEffectDef_b7;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LEffectDef_b7;-><init>(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    new-instance v0, LEffectDef_b7;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LEffectDef_b7;-><init>(I)V

    :goto_0
    sput-object v0, Lh8;->f6rOkeW:LEffectDef_b7;

    return-void
.end method
