.class public Landroidx/work/impl/diagnostics/DiagnosticsReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DiagnosticsRcvr"

    invoke-static {v0}, LDepthMeshTextureRenderer;->A05T2PMh(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-static {p1}, LWorkMgr_w6epFAJOX;->whjgU(Landroid/content/Context;)LWorkMgr_w6epFAJOX;

    move-result-object p0

    const-class p1, Landroidx/work/impl/workers/DiagnosticsWorker;

    new-instance p2, LUI_un0;

    invoke-direct {p2, p1}, LUI_un0;-><init>(Ljava/lang/Class;)V

    invoke-virtual {p2}, LUI_un0;->ADIKda()LRHzaV3u;

    move-result-object p1

    invoke-virtual {p0, p1}, LWorkMgr_w6epFAJOX;->f6rOkeW(LRHzaV3u;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    invoke-static {}, LDepthMeshTextureRenderer;->wDcZsq()LDepthMeshTextureRenderer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
