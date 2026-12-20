.class Ldev/palettelab/PaletteDock$1;
.super Landroid/app/Dialog;
.source "PaletteDock.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$panel:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Landroid/content/Context;Ldev/palettelab/PaletteLabPanel;)V
    .registers 3

    .prologue
    .line 41
    iput-object p2, p0, Ldev/palettelab/PaletteDock$1;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .registers 2

    .prologue
    .line 42
    iget-object v0, p0, Ldev/palettelab/PaletteDock$1;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel;->handleBack()Z

    move-result v0

    if-nez v0, :cond_b

    invoke-virtual {p0}, Ldev/palettelab/PaletteDock$1;->dismiss()V

    :cond_b
    return-void
.end method
