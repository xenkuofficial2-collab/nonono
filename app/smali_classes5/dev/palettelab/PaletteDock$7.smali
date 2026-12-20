.class Ldev/palettelab/PaletteDock$7;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$dlg:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Landroid/app/Dialog;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 132
    iput-object p1, p0, Ldev/palettelab/PaletteDock$7;->val$dlg:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .registers 4

    .prologue
    .line 133
    # getter for: Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;
    invoke-static {}, Ldev/palettelab/PaletteDock;->access$100()Landroid/app/Dialog;

    move-result-object v0

    iget-object v1, p0, Ldev/palettelab/PaletteDock$7;->val$dlg:Landroid/app/Dialog;

    if-ne v0, v1, :cond_c

    const/4 v0, 0x0

    # setter for: Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;
    invoke-static {v0}, Ldev/palettelab/PaletteDock;->access$102(Landroid/app/Dialog;)Landroid/app/Dialog;

    :cond_c
    return-void
.end method
