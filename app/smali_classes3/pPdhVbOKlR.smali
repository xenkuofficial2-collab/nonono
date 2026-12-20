.class public final LpPdhVbOKlR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNg6MklTX5;


# virtual methods
.method public final f6rOkeW()V
    .locals 3

    sget-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->VjuiSz15:Lcom/alluka/keyflawx/ui/PickWhipManager;

    sget v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->YlnM712G:I

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    sput v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->YlnM712G:I

    sget v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->YlnM712G:I

    if-nez v0, :cond_1

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->CGCJaHsiIM:Z

    if-nez v0, :cond_0

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->UHRdfFZU:Z

    if-nez v0, :cond_0

    sget-boolean v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->c3kDDFvK3:Z

    if-eqz v0, :cond_1

    :cond_0
    sget-object v0, Lcom/alluka/keyflawx/ui/PickWhipManager;->GNJJJSAf:Landroid/os/Handler;

    new-instance v1, LUI_rfDOEE8y6;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, LUI_rfDOEE8y6;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method
