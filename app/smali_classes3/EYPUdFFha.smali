.class public final LEYPUdFFha;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNg6MklTX5;


# virtual methods
.method public final f6rOkeW()V
    .locals 3

    sget-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->RgszFzzQd:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    const/4 v0, 0x0

    sput-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->Pklcmu2:Z

    sput-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->bt1LRXd93:Z

    const/4 v0, 0x0

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->GEi5BTC:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->G6qHT2S:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->b41aE3Xw6x:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->rGbTXx59A:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->f7PKgqLlb0:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->oNyrbkj3mb:F

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->Zzys6L4:F

    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->OoSFfuaRsz:Ljava/lang/ref/WeakReference;

    sput-object v1, Lcom/alluka/keyflawx/ui/PickWhipManager;->rebHBOT7M:LrEq5Nkpx;

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->CGCJaHsiIM:Z

    if-nez v0, :cond_1

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->UHRdfFZU:Z

    if-nez v0, :cond_1

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->c3kDDFvK3:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->VjuiSz15:Lcom/alluka/keyflawx/ui/PickWhipManager;

    invoke-static {}, Lcom/alluka/keyflawx/ui/PickWhipManager;->rGbTXx59A()V

    return-void

    :cond_1
    :goto_0
    sget-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->GNJJJSAf:Landroid/os/Handler;

    new-instance v1, LUI_rfDOEE8y6;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, LUI_rfDOEE8y6;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
