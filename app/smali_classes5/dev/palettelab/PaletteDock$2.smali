.class Ldev/palettelab/PaletteDock$2;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$host:Landroid/app/Activity;

.field final synthetic val$panel:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;Landroid/app/Activity;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 97
    iput-object p1, p0, Ldev/palettelab/PaletteDock$2;->val$panel:Ldev/palettelab/PaletteLabPanel;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$2;->val$host:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .prologue
    .line 99
    iget-object v0, p0, Ldev/palettelab/PaletteDock$2;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel;->scanStarted()V

    .line 100
    iget-object v0, p0, Ldev/palettelab/PaletteDock$2;->val$host:Landroid/app/Activity;

    iget-object v1, p0, Ldev/palettelab/PaletteDock$2;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v1}, Ldev/palettelab/PaletteLabPanel;->savedCrop()[F

    move-result-object v1

    const/4 v2, 0x0

    new-instance v3, Ldev/palettelab/PaletteDock$2$1;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteDock$2$1;-><init>(Ldev/palettelab/PaletteDock$2;)V

    # invokes: Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteDock;->access$000(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V

    .line 105
    return-void
.end method
